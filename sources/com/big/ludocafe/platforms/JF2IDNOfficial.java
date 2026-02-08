package com.big.ludocafe.platforms;

import com.big.ludocafe.MainActivity;

/* loaded from: classes.dex */
public class JF2IDNOfficial implements IPlatform {
    private int platformId = 110000;
    private int agentId = 110000004;

    @Override // com.big.ludocafe.platforms.IPlatform
    public void consumeProduct() {
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public float getLastAmountNum() {
        return 0.0f;
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public String getLastOrderId() {
        return null;
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public void initPlatform(MainActivity mainActivity) {
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public boolean isPaySetup() {
        return true;
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public void openReview() {
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public void pay(String str) {
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public void queryPurchaseData() {
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public void querySkuDetail(String str, int i) {
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public String getPlatformIndexPath() {
        return "static/platform/gp/index.html";
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public void setPlatformId(int i) {
        this.platformId = i;
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public void setAgentId(int i) {
        this.agentId = i;
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public int getPlatformId() {
        return this.platformId;
    }

    @Override // com.big.ludocafe.platforms.IPlatform
    public int getAgentId() {
        return this.agentId;
    }
}
