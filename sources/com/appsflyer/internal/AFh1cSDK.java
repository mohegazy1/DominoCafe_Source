package com.appsflyer.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFh1cSDK {
    public AFi1uSDK getCurrencyIso4217Code;
    public final AFh1dSDK getMediationNetwork;
    public final AFi1xSDK getMonetizationNetwork;

    public AFh1cSDK(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "");
        this.getCurrencyIso4217Code = AFAdRevenueData(jSONObject);
        this.getMediationNetwork = getRevenue(jSONObject);
        this.getMonetizationNetwork = getMonetizationNetwork(jSONObject);
    }

    private static AFi1xSDK getMonetizationNetwork(JSONObject jSONObject) {
        Object objM781constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject revenue = getRevenue(jSONObject, "meta_data");
            objM781constructorimpl = Result.m781constructorimpl(revenue != null ? new AFi1xSDK(revenue.optDouble("send_rate", 1.0d)) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM781constructorimpl = Result.m781constructorimpl(ResultKt.createFailure(th));
        }
        return (AFi1xSDK) (Result.m787isFailureimpl(objM781constructorimpl) ? null : objM781constructorimpl);
    }

    private static AFh1dSDK getRevenue(JSONObject jSONObject) {
        Object objM781constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject revenue = getRevenue(jSONObject, "exc_mngr");
            objM781constructorimpl = Result.m781constructorimpl(revenue != null ? new AFh1dSDK(revenue.getString("sdk_ver"), revenue.optInt("min", -1), revenue.optInt("expire", -1), revenue.optLong("ttl", -1L)) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM781constructorimpl = Result.m781constructorimpl(ResultKt.createFailure(th));
        }
        return (AFh1dSDK) (Result.m787isFailureimpl(objM781constructorimpl) ? null : objM781constructorimpl);
    }

    private static AFi1uSDK AFAdRevenueData(JSONObject jSONObject) {
        Object objM781constructorimpl;
        AFi1uSDK aFi1uSDK;
        List listEmptyList;
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject revenue = getRevenue(jSONObject, "r_debugger");
            if (revenue != null) {
                long j = revenue.getLong("ttl");
                int i = revenue.getInt("counter");
                String strOptString = revenue.optString("app_ver", "");
                String strOptString2 = revenue.optString("sdk_ver", "");
                float fOptDouble = (float) revenue.optDouble("ratio", 1.0d);
                JSONArray jSONArrayOptJSONArray = revenue.optJSONArray("tags");
                if (jSONArrayOptJSONArray != null) {
                    Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "");
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        String string = jSONArrayOptJSONArray.getString(i2);
                        Intrinsics.checkNotNullExpressionValue(string, "");
                        arrayList.add(string);
                    }
                    listEmptyList = arrayList;
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                Intrinsics.checkNotNullExpressionValue(strOptString, "");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "");
                aFi1uSDK = new AFi1uSDK(j, fOptDouble, listEmptyList, i, strOptString, strOptString2);
            } else {
                aFi1uSDK = null;
            }
            objM781constructorimpl = Result.m781constructorimpl(aFi1uSDK);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM781constructorimpl = Result.m781constructorimpl(ResultKt.createFailure(th));
        }
        return (AFi1uSDK) (Result.m787isFailureimpl(objM781constructorimpl) ? null : objM781constructorimpl);
    }

    private static JSONObject getRevenue(JSONObject jSONObject, String str) throws JSONException, NullPointerException {
        JSONObject jSONObjectOptJSONObject;
        if (!jSONObject.has(str) || (jSONObjectOptJSONObject = jSONObject.getJSONArray(str).optJSONObject(0).optJSONObject("data")) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optJSONObject("v1");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "");
        AFh1cSDK aFh1cSDK = (AFh1cSDK) obj;
        return Intrinsics.areEqual(this.getMediationNetwork, aFh1cSDK.getMediationNetwork) && Intrinsics.areEqual(this.getMonetizationNetwork, aFh1cSDK.getMonetizationNetwork) && Intrinsics.areEqual(this.getCurrencyIso4217Code, aFh1cSDK.getCurrencyIso4217Code);
    }

    public final int hashCode() {
        AFh1dSDK aFh1dSDK = this.getMediationNetwork;
        int iHashCode = (aFh1dSDK != null ? aFh1dSDK.hashCode() : 0) * 31;
        AFi1xSDK aFi1xSDK = this.getMonetizationNetwork;
        int iHashCode2 = (iHashCode + (aFi1xSDK != null ? aFi1xSDK.hashCode() : 0)) * 31;
        AFi1uSDK aFi1uSDK = this.getCurrencyIso4217Code;
        return iHashCode2 + (aFi1uSDK != null ? aFi1uSDK.hashCode() : 0);
    }
}
