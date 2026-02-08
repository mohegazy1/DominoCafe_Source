package com.big.ludocafe.report;

/* loaded from: classes.dex */
public interface IStartup {
    String getAfStateInfo();

    String getFBPlayerShare();

    boolean getHadGetEntryPointData();

    String getStartUpParams();

    void sendStatus();

    void setCurrentState(int i);

    void setHadGetEntryPointData(boolean z);

    void setStartupStatusCurrentState(int i);
}
