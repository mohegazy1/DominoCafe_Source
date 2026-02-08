package com.big.ludocafe.platforms;

import android.util.Log;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingConfig;
import com.android.billingclient.api.BillingConfigResponseListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeParams;
import com.android.billingclient.api.ConsumeResponseListener;
import com.android.billingclient.api.GetBillingConfigParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryPurchasesParams;
import com.android.billingclient.api.SkuDetails;
import com.android.billingclient.api.SkuDetailsParams;
import com.android.billingclient.api.SkuDetailsResponseListener;
import com.appsflyer.AppsFlyerProperties;
import com.big.ludocafe.JavaBridge;
import com.big.ludocafe.MainActivity;
import com.big.ludocafe.enums.ErrorMsgType;
import com.big.ludocafe.enums.LogType;
import com.big.ludocafe.enums.MsgType;
import com.big.ludocafe.utils.HttpUtil;
import com.big.ludocafe.utils.Tools;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import com.google.common.collect.ImmutableList;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.unity3d.player.UnityPlayer;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class JF2GooglePlay implements IPlatform {
    private static String dataSignature = "";
    private static String purchaseData = "";
    private BillingClient billingClient;
    private String currency;
    private ReviewInfo reviewInfo;
    private String SKU = "";
    private String mDeveloperPayload = "";
    private float mAmount = 0.0f;
    private String mCountryCode = "";
    private String mPriceCode = "";
    private boolean isGooglePlaySetup = false;
    private String TAG = LogType.TAG.getTypeValue();
    private int apkPlatformId = 110000;
    private int apkAgentId = 110000003;
    private int tryTimes = 0;
    private int mInitPlatformState = 0;

    @Override // com.big.ludocafe.platforms.IPlatform
    public void setAgentId(int i) {
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public void setPlatformId(int i) {
    }

    public static String getPurchaseData() {
        return purchaseData;
    }

    public static void setPurchaseData(String str) {
        purchaseData = str;
    }

    public static String getDataSignature() {
        return dataSignature;
    }

    public static void setDataSignature(String str) {
        dataSignature = str;
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public String getPlatformIndexPath() {
        return "static/platform/gp/index.html";
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public boolean isPaySetup() {
        return this.isGooglePlaySetup;
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public String getLastOrderId() {
        return this.mDeveloperPayload;
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public float getLastAmountNum() {
        return this.mAmount;
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public int getPlatformId() {
        return this.apkPlatformId;
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public int getAgentId() {
        return this.apkAgentId;
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public void initPlatform(MainActivity mainActivity) throws Throwable {
        String localPlatformInfo = getLocalPlatformInfo();
        if (!localPlatformInfo.equals("")) {
            onGetFinalPlatformId(localPlatformInfo);
        }
        googleInit(mainActivity);
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public void pay(String str) throws JSONException {
        Log.e(this.TAG, "googlePay start ============ " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.SKU = jSONObject.optString("sku");
            this.mDeveloperPayload = jSONObject.optString("centerOrderId");
            this.mAmount = Float.parseFloat(jSONObject.optString(FirebaseAnalytics.Param.PRICE)) / 100.0f;
            this.currency = jSONObject.optString(FirebaseAnalytics.Param.CURRENCY);
            Log.e(this.TAG, "googlePay launchPurchaseFlow: " + this.SKU + "|" + this.mDeveloperPayload);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("sku", this.SKU);
            querySkuDetail(jSONObject2.toString(), 0);
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(this.TAG, "googlePay Error Exception: " + e.getMessage());
            JavaBridge.backError(MsgType.GOOGLE_PAY, ErrorMsgType.ERROR_GOOGLE_PAY.getMsgType() + e.getMessage());
        }
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public void openReview() {
        final ReviewManager reviewManagerCreate = ReviewManagerFactory.create(MainActivity.getInstance());
        reviewManagerCreate.requestReviewFlow().addOnCompleteListener(new OnCompleteListener() { // from class: com.big.ludocafe.platforms.JF2GooglePlay$$ExternalSyntheticLambda0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) throws JSONException {
                this.f$0.lambda$openReview$0(reviewManagerCreate, task);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$openReview$0(ReviewManager reviewManager, Task task) throws JSONException {
        if (task.isSuccessful()) {
            this.reviewInfo = (ReviewInfo) task.getResult();
            reviewManager.launchReviewFlow(MainActivity.getInstance(), this.reviewInfo);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            String returnMsgType = JavaBridge.getReturnMsgType(MsgType.OPEN_REVIEW);
            if (returnMsgType.equals("")) {
                return;
            }
            try {
                jSONObject.put("returnFunStr", returnMsgType);
                jSONObject2.put("code", 0);
                jSONObject.put("data", jSONObject2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
            return;
        }
        Log.e(this.TAG, "Review Connection Failed : JumpToMarket");
        Tools.jumpToMarket();
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public void querySkuDetail(final String str, final int i) {
        try {
            final String strOptString = new JSONObject(str).optString("sku");
            QueryProductDetailsParams queryProductDetailsParamsBuild = QueryProductDetailsParams.newBuilder().setProductList(ImmutableList.of(QueryProductDetailsParams.Product.newBuilder().setProductId(strOptString).setProductType("inapp").build())).build();
            Log.e(this.TAG, i + "ID:" + strOptString);
            this.billingClient.isFeatureSupported(BillingClient.FeatureType.PRODUCT_DETAILS);
            this.billingClient.queryProductDetailsAsync(queryProductDetailsParamsBuild, new ProductDetailsResponseListener() { // from class: com.big.ludocafe.platforms.JF2GooglePlay.1
                @Override // com.android.billingclient.api.ProductDetailsResponseListener
                public void onProductDetailsResponse(BillingResult billingResult, List<ProductDetails> list) throws JSONException {
                    if (billingResult.getResponseCode() == 0 && list != null) {
                        JF2GooglePlay.this.querySkuSuccess(list, strOptString, i);
                        return;
                    }
                    if (billingResult.getResponseCode() == -2) {
                        JF2GooglePlay.this.querySkuDetailOld(str, i, strOptString);
                        return;
                    }
                    Log.e(JF2GooglePlay.this.TAG, "googlePay Error purchasing query: " + billingResult.getDebugMessage());
                    if (i == 2) {
                        JF2GooglePlay.this.onGetLocation(null);
                    } else {
                        JavaBridge.backError(MsgType.GOOGLE_PAY, ErrorMsgType.ERROR_GOOGLE_QUERY.getMsgType());
                    }
                }
            });
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void querySkuDetailOld(String str, final int i, final String str2) {
        SkuDetailsParams.Builder builderNewBuilder = SkuDetailsParams.newBuilder();
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        builderNewBuilder.setSkusList(arrayList).setType("inapp");
        this.billingClient.querySkuDetailsAsync(builderNewBuilder.build(), new SkuDetailsResponseListener() { // from class: com.big.ludocafe.platforms.JF2GooglePlay.2
            @Override // com.android.billingclient.api.SkuDetailsResponseListener
            public void onSkuDetailsResponse(BillingResult billingResult, List<SkuDetails> list) throws JSONException {
                if (billingResult.getResponseCode() == 0 && list != null) {
                    JF2GooglePlay.this.querySkuSuccessOld(list, str2, i);
                    return;
                }
                Log.e(JF2GooglePlay.this.TAG, "googlePay Error purchasing query: " + billingResult.getDebugMessage());
                if (i == 2) {
                    JF2GooglePlay.this.onGetLocation(null);
                } else {
                    JavaBridge.backError(MsgType.GOOGLE_PAY, ErrorMsgType.ERROR_GOOGLE_QUERY.getMsgType());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void querySkuSuccessOld(List<SkuDetails> list, String str, int i) throws JSONException {
        Log.e("skude:", list.toString());
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (SkuDetails skuDetails : list) {
            if (skuDetails.getSku().equals(str)) {
                if (i == 0) {
                    confirmBuyGoogleItemOld(skuDetails);
                    return;
                }
                if (i == 1) {
                    Log.e(this.TAG, "querySku|" + skuDetails.getPrice() + "_" + skuDetails.getPriceCurrencyCode());
                    Log.e(this.TAG, "SkuDetails->|" + skuDetails.getPriceAmountMicros() + "_" + skuDetails.getPriceCurrencyCode());
                    String returnMsgType = JavaBridge.getReturnMsgType(MsgType.QUERY_MONEY);
                    if (returnMsgType.equals("")) {
                        return;
                    }
                    try {
                        double priceAmountMicros = skuDetails.getPriceAmountMicros();
                        Double.valueOf(priceAmountMicros).getClass();
                        Double dValueOf = Double.valueOf(priceAmountMicros / 1000000.0d);
                        Log.e(this.TAG, "getPrice->" + dValueOf);
                        jSONObject.put("returnFunStr", returnMsgType);
                        jSONObject2.put(FirebaseAnalytics.Param.PRICE, dValueOf);
                        jSONObject2.put(AppsFlyerProperties.CURRENCY_CODE, skuDetails.getPriceCurrencyCode());
                        jSONObject.put("data", jSONObject2);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
                    return;
                }
                onGetLocation(skuDetails.getPriceCurrencyCode());
                return;
            }
        }
        Log.e(this.TAG, i + "googlePay Error purchasing query no such sku:" + str);
        if (i == 2) {
            onGetLocation(null);
        } else {
            JavaBridge.backError(MsgType.QUERY_MONEY, ErrorMsgType.ERROR_GOOGLE_QUERY_MONEY.getMsgType());
        }
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public void queryPurchaseData() {
        this.billingClient.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType("inapp").build(), new PurchasesResponseListener() { // from class: com.big.ludocafe.platforms.JF2GooglePlay.3
            @Override // com.android.billingclient.api.PurchasesResponseListener
            public void onQueryPurchasesResponse(BillingResult billingResult, List<Purchase> list) throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    String returnMsgType = JavaBridge.getReturnMsgType(MsgType.GOOGLE_QUERY);
                    if (!returnMsgType.equals("")) {
                        jSONObject.put("returnFunStr", returnMsgType);
                        if (list != null && list.size() > 0) {
                            Log.e(JF2GooglePlay.this.TAG, "googleUpdatePurchaseData result.isSuccess = true " + list.size());
                            jSONObject2.put("isHaveData", "1");
                            jSONObject2.put("centerOrderNo", list.get(0).getAccountIdentifiers().getObfuscatedAccountId());
                            jSONObject2.put("purchaseData", list.get(0).getOriginalJson());
                            jSONObject2.put("dataSignature", list.get(0).getSignature());
                            jSONObject.put("data", jSONObject2);
                            JF2GooglePlay.setPurchaseData(list.get(0).getOriginalJson());
                            JF2GooglePlay.setDataSignature(list.get(0).getSignature());
                            UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
                        } else {
                            jSONObject2.put("isHaveData", "0");
                            jSONObject.put("data", jSONObject2);
                            UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Log.e(JF2GooglePlay.this.TAG, "googleUpdatePurchaseData Exception " + e.getMessage());
                    JavaBridge.backError(MsgType.GOOGLE_QUERY, ErrorMsgType.ERROR_GOOGLE_QUERY_PURCHASE_DATA.getMsgType() + e.getMessage());
                }
            }
        });
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public void consumeProduct() throws JSONException {
        try {
            Purchase purchase = new Purchase(getPurchaseData(), getDataSignature());
            Log.e(this.TAG, "getOriginalJson consumeProduct->" + purchase.getOriginalJson());
            Log.e(this.TAG, "getSignature consumeProduct->" + purchase.getSignature());
            this.billingClient.consumeAsync(ConsumeParams.newBuilder().setPurchaseToken(purchase.getPurchaseToken()).build(), new ConsumeResponseListener() { // from class: com.big.ludocafe.platforms.JF2GooglePlay.4
                @Override // com.android.billingclient.api.ConsumeResponseListener
                public void onConsumeResponse(BillingResult billingResult, String str) throws JSONException {
                    if (billingResult.getResponseCode() == 0) {
                        JF2GooglePlay.this.consumeProductSuccess(billingResult);
                        return;
                    }
                    Log.e(JF2GooglePlay.this.TAG, billingResult.getDebugMessage() + "googleConsumeProduct Problem setting up In-app Billing Fail_" + billingResult.getResponseCode());
                }
            });
        } catch (JSONException e) {
            Log.e(this.TAG, "googleConsumeProduct Problem setting up In-app Billing JSONException " + e.getMessage());
            e.printStackTrace();
            JavaBridge.backError(MsgType.GOOGLE_CONSUME, ErrorMsgType.ERROR_GOOGLE_CONSUME_BILLING_JSON.getMsgType() + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void googleInit(MainActivity mainActivity) {
        Log.e(this.TAG, "billingClient->" + this.billingClient);
        if (this.billingClient == null) {
            this.billingClient = BillingClient.newBuilder(mainActivity).setListener(new PurchasesUpdatedListener() { // from class: com.big.ludocafe.platforms.JF2GooglePlay.5
                @Override // com.android.billingclient.api.PurchasesUpdatedListener
                public void onPurchasesUpdated(BillingResult billingResult, List<Purchase> list) throws JSONException {
                    String debugMessage = billingResult.getDebugMessage();
                    Log.e(JF2GooglePlay.this.TAG, "googlepay message:" + debugMessage);
                    if (list != null && list.size() > 0) {
                        if (billingResult.getResponseCode() == 0) {
                            Log.i(JF2GooglePlay.this.TAG, "购买成功，开始消耗商品");
                            JF2GooglePlay.this.isOkBilling(list);
                            return;
                        }
                        return;
                    }
                    Log.e(JF2GooglePlay.this.TAG, "googlePay Error purchasing: " + billingResult.getResponseCode());
                    JavaBridge.backError(MsgType.GOOGLE_PAY, ErrorMsgType.ERROR_GOOGLE_PURCHASING.getMsgType() + billingResult.getResponseCode());
                }
            }).enablePendingPurchases().build();
        }
        this.billingClient.startConnection(new BillingClientStateListener() { // from class: com.big.ludocafe.platforms.JF2GooglePlay.6
            @Override // com.android.billingclient.api.BillingClientStateListener
            public void onBillingSetupFinished(BillingResult billingResult) throws Throwable {
                Log.i(JF2GooglePlay.this.TAG, "onBillingSetupFinished: " + billingResult.getResponseCode());
                if (billingResult.getResponseCode() == 0) {
                    JF2GooglePlay.this.inIntGooglePaySuccess();
                    return;
                }
                String localPlatformInfo = JF2GooglePlay.this.getLocalPlatformInfo();
                if (localPlatformInfo.equals("")) {
                    JF2GooglePlay.this.onGetLocation(null);
                } else {
                    JF2GooglePlay.this.onGetFinalPlatformId(localPlatformInfo);
                }
            }

            @Override // com.android.billingclient.api.BillingClientStateListener
            public void onBillingServiceDisconnected() {
                JF2GooglePlay.this.tryTimes++;
                if (JF2GooglePlay.this.tryTimes >= 3) {
                    JF2GooglePlay.this.isGooglePlaySetup = false;
                } else {
                    JF2GooglePlay.this.googleInit(MainActivity.getInstance());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void isOkBilling(List<Purchase> list) throws JSONException {
        for (Purchase purchase : list) {
            Log.e(this.TAG, "PurchaseToken->" + purchase.getPurchaseToken() + "SKU->" + this.SKU);
            ArrayList<String> skus = purchase.getSkus();
            int i = 0;
            while (true) {
                if (i < skus.size()) {
                    Log.e(this.TAG, "skus->" + skus.get(i));
                    if (skus.get(i).equals(this.SKU)) {
                        Log.e(this.TAG, "GoogleCheck->" + purchase.getAccountIdentifiers().getObfuscatedAccountId() + "|" + purchase.getOriginalJson() + "|" + purchase.getSignature());
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        String returnMsgType = JavaBridge.getReturnMsgType(MsgType.GOOGLE_PAY);
                        if (!returnMsgType.equals("")) {
                            try {
                                jSONObject.put("returnFunStr", returnMsgType);
                                jSONObject2.put("centerOrderNo", purchase.getAccountIdentifiers().getObfuscatedAccountId());
                                jSONObject2.put("purchaseData", purchase.getOriginalJson());
                                jSONObject2.put("dataSignature", purchase.getSignature());
                                jSONObject.put("data", jSONObject2);
                                setPurchaseData(purchase.getOriginalJson());
                                setDataSignature(purchase.getSignature());
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                            UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
                        }
                    } else {
                        i++;
                    }
                } else {
                    JavaBridge.backError(MsgType.GOOGLE_PAY, ErrorMsgType.ERROR_GOOGLE_NO_PURCHASE.getMsgType());
                    break;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void consumeProductSuccess(BillingResult billingResult) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        Log.e(this.TAG, "googleConsumeProduct Problem setting up In-app Billing: " + billingResult.getResponseCode());
        try {
            String returnMsgType = JavaBridge.getReturnMsgType(MsgType.GOOGLE_CONSUME);
            if (returnMsgType.equals("")) {
                return;
            }
            jSONObject2.put("code", billingResult.getResponseCode());
            jSONObject.put("data", jSONObject2);
            jSONObject.put("returnFunStr", returnMsgType);
            UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
        } catch (JSONException e) {
            e.printStackTrace();
            JavaBridge.backError(MsgType.GOOGLE_CONSUME, ErrorMsgType.ERROR_GOOGLE_CONSUME_JSON.getMsgType());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void querySkuSuccess(List<ProductDetails> list, String str, int i) throws JSONException {
        Log.e("skude:", list.toString());
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (ProductDetails productDetails : list) {
            if (productDetails.getProductId().equals(str)) {
                if (i == 0) {
                    confirmBuyGoogleItem(productDetails);
                    return;
                }
                if (i == 1) {
                    ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
                    Log.e(this.TAG, "querySku|" + oneTimePurchaseOfferDetails.getFormattedPrice() + "_" + oneTimePurchaseOfferDetails.getPriceCurrencyCode());
                    Log.e(this.TAG, "SkuDetails->|" + oneTimePurchaseOfferDetails.getPriceAmountMicros() + "_" + oneTimePurchaseOfferDetails.getPriceCurrencyCode());
                    String returnMsgType = JavaBridge.getReturnMsgType(MsgType.QUERY_MONEY);
                    if (returnMsgType.equals("")) {
                        return;
                    }
                    try {
                        double priceAmountMicros = oneTimePurchaseOfferDetails.getPriceAmountMicros();
                        Double.valueOf(priceAmountMicros).getClass();
                        Double dValueOf = Double.valueOf(priceAmountMicros / 1000000.0d);
                        Log.e(this.TAG, "getPrice->" + dValueOf);
                        jSONObject.put("returnFunStr", returnMsgType);
                        jSONObject2.put(FirebaseAnalytics.Param.PRICE, dValueOf);
                        jSONObject2.put(AppsFlyerProperties.CURRENCY_CODE, oneTimePurchaseOfferDetails.getPriceCurrencyCode());
                        jSONObject.put("data", jSONObject2);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
                    return;
                }
                onGetLocation(productDetails.getOneTimePurchaseOfferDetails().getPriceCurrencyCode());
                return;
            }
        }
        Log.e(this.TAG, i + "googlePay Error purchasing query no such sku:" + str);
        if (i == 2) {
            onGetLocation(null);
        } else {
            JavaBridge.backError(MsgType.QUERY_MONEY, ErrorMsgType.ERROR_GOOGLE_QUERY_MONEY.getMsgType());
        }
    }

    private void confirmBuyGoogleItem(final ProductDetails productDetails) {
        MainActivity.getInstance().runOnUiThread(new Runnable() { // from class: com.big.ludocafe.platforms.JF2GooglePlay.7
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                Log.e("mDeveloperPayload:", JF2GooglePlay.this.mDeveloperPayload);
                int responseCode = JF2GooglePlay.this.billingClient.launchBillingFlow(MainActivity.getInstance(), BillingFlowParams.newBuilder().setProductDetailsParamsList(ImmutableList.of(BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(productDetails).build())).setObfuscatedAccountId(JF2GooglePlay.this.mDeveloperPayload).build()).getResponseCode();
                if (responseCode != 0) {
                    Log.e(JF2GooglePlay.this.TAG, "googlePay Error purchasing startup: " + responseCode);
                    JavaBridge.backError(MsgType.GOOGLE_PAY, ErrorMsgType.ERROR_GOOGLE_PURCHASING_STARTUP.getMsgType() + responseCode);
                }
            }
        });
    }

    private void confirmBuyGoogleItemOld(final SkuDetails skuDetails) {
        MainActivity.getInstance().runOnUiThread(new Runnable() { // from class: com.big.ludocafe.platforms.JF2GooglePlay.8
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                Log.e("mDeveloperPayload:", JF2GooglePlay.this.mDeveloperPayload);
                int responseCode = JF2GooglePlay.this.billingClient.launchBillingFlow(MainActivity.getInstance(), BillingFlowParams.newBuilder().setSkuDetails(skuDetails).setObfuscatedAccountId(JF2GooglePlay.this.mDeveloperPayload).build()).getResponseCode();
                if (responseCode != 0) {
                    Log.e(JF2GooglePlay.this.TAG, "googlePay Error purchasing startup: " + responseCode);
                    JavaBridge.backError(MsgType.GOOGLE_PAY, ErrorMsgType.ERROR_GOOGLE_PURCHASING_STARTUP.getMsgType() + responseCode);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void inIntGooglePaySuccess() throws Throwable {
        this.isGooglePlaySetup = true;
        this.tryTimes = 0;
        String localPlatformInfo = getLocalPlatformInfo();
        if (localPlatformInfo.equals("")) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("sku", "com.big.ludocafe.coupon10000");
            } catch (JSONException e) {
                e.printStackTrace();
            }
            this.billingClient.getBillingConfigAsync(GetBillingConfigParams.newBuilder().build(), new BillingConfigResponseListener() { // from class: com.big.ludocafe.platforms.JF2GooglePlay.9
                @Override // com.android.billingclient.api.BillingConfigResponseListener
                public void onBillingConfigResponse(BillingResult billingResult, BillingConfig billingConfig) {
                    if (billingResult.getResponseCode() == 0 && billingConfig != null) {
                        JF2GooglePlay.this.mCountryCode = billingConfig.getCountryCode();
                    }
                    JF2GooglePlay.this.onGetCountry();
                }
            });
            querySkuDetail(jSONObject.toString(), 2);
            return;
        }
        onGetFinalPlatformId(localPlatformInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getLocalPlatformInfo() throws Throwable {
        try {
            String sdcard = Tools.readSdcard("EgPlatform.txt");
            if (sdcard != null && sdcard.length() > 2) {
                new JSONObject(sdcard);
                return sdcard;
            }
        } catch (Exception unused) {
        }
        return "";
    }

    private void setLocalPlatformInfo(String str) throws Throwable {
        try {
            Tools.writeSdcard("EgPlatform.txt", str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void initIpLocation(final String str, final String str2) {
        this.mInitPlatformState = 0;
        new Thread(new Runnable() { // from class: com.big.ludocafe.platforms.JF2GooglePlay.10
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                try {
                    Log.i(JF2GooglePlay.this.TAG, "send checkLocation: " + str);
                    String str3 = "packageType=1&JQCode=" + HttpUtil.getEncodeValue(str) + "&projectId=1&countryCode=" + HttpUtil.getEncodeValue(str2);
                    JF2GooglePlay.this.onGetFinalPlatformId(HttpUtil.httpGet("login/getRegisterPlatformInfo.do?" + str3));
                } catch (Exception e) {
                    e.printStackTrace();
                    JF2GooglePlay.this.onGetFinalPlatformId(null);
                }
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGetFinalPlatformId(String str) throws Throwable {
        String str2 = this.TAG;
        StringBuilder sb = new StringBuilder("resp: ");
        sb.append(str == null ? "null" : str);
        Log.i(str2, sb.toString());
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.getInt("ret") != 0) {
                Log.i(this.TAG, "apkPlatformId: " + this.apkPlatformId + "apkAgentId:" + this.apkAgentId);
            } else {
                this.apkPlatformId = jSONObject.getJSONObject("data").getInt("platformId");
                this.apkAgentId = jSONObject.getJSONObject("data").getInt("agentId");
                Log.i(this.TAG, "apkPlatformId: " + this.apkPlatformId + "apkAgentId:" + this.apkAgentId);
                if (getLocalPlatformInfo().equals("")) {
                    setLocalPlatformInfo(str);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGetLocation(String str) {
        if (str == null) {
            this.mPriceCode = "";
        } else {
            this.mPriceCode = str;
        }
        int i = (this.mInitPlatformState % 10) + 10;
        this.mInitPlatformState = i;
        if (i == 11) {
            initIpLocation(this.mPriceCode, this.mCountryCode);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGetCountry() {
        int i = this.mInitPlatformState;
        int i2 = (i - (i % 10)) + 1;
        this.mInitPlatformState = i2;
        if (i2 == 11) {
            initIpLocation(this.mPriceCode, this.mCountryCode);
        }
    }
}
