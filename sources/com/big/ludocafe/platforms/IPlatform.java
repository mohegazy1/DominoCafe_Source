package com.big.ludocafe.platforms;

import com.big.ludocafe.MainActivity;

/* loaded from: classes.dex */
public interface IPlatform {
    void consumeProduct();

    int getAgentId();

    float getLastAmountNum();

    String getLastOrderId();

    int getPlatformId();

    String getPlatformIndexPath();

    void initPlatform(MainActivity mainActivity);

    boolean isPaySetup();

    void openReview();

    void pay(String str);

    void queryPurchaseData();

    void querySkuDetail(String str, int i);

    void setAgentId(int i);

    void setPlatformId(int i);
}
