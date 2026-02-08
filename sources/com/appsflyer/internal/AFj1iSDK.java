package com.appsflyer.internal;

import android.content.Intent;
import android.os.Parcelable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AFj1iSDK {
    final Intent getMediationNetwork;

    public AFj1iSDK(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "");
        this.getMediationNetwork = intent;
    }

    public final <T extends Parcelable> T J_(final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return (T) getCurrencyIso4217Code(new Function0<T>() { // from class: com.appsflyer.internal.AFj1iSDK.4
            /* JADX WARN: Incorrect return type in method signature: ()TT; */
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: L_, reason: merged with bridge method [inline-methods] */
            public final Parcelable invoke() {
                return AFj1iSDK.this.getMediationNetwork.getParcelableExtra(str);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        }, "Error while trying to read " + str + " extra from intent", null, true);
    }

    public final String AFAdRevenueData(final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return (String) getCurrencyIso4217Code(new Function0<String>() { // from class: com.appsflyer.internal.AFj1iSDK.1
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return AFj1iSDK.this.getMediationNetwork.getStringExtra(str);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        }, "Error while trying to read " + str + " extra from intent", null, true);
    }

    public final boolean getMediationNetwork(final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        Boolean bool = (Boolean) getCurrencyIso4217Code(new Function0<Boolean>() { // from class: com.appsflyer.internal.AFj1iSDK.5
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: getMonetizationNetwork, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(AFj1iSDK.this.getMediationNetwork.hasExtra(str));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        }, "Error while trying to check presence of " + str + " extra from intent", Boolean.TRUE, true);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final Intent K_(final String str, final long j) {
        Intrinsics.checkNotNullParameter(str, "");
        return (Intent) getCurrencyIso4217Code(new Function0<Intent>() { // from class: com.appsflyer.internal.AFj1iSDK.2
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: M_, reason: merged with bridge method [inline-methods] */
            public final Intent invoke() {
                return AFj1iSDK.this.getMediationNetwork.putExtra(str, j);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        }, "Error while trying to write " + str + " extra to intent", null, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final <T> T getCurrencyIso4217Code(kotlin.jvm.functions.Function0<? extends T> r7, java.lang.String r8, T r9, boolean r10) {
        /*
            r6 = this;
            android.content.Intent r0 = r6.getMediationNetwork
            monitor-enter(r0)
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L11
            r1 = r6
            com.appsflyer.internal.AFj1iSDK r1 = (com.appsflyer.internal.AFj1iSDK) r1     // Catch: java.lang.Throwable -> L11
            java.lang.Object r1 = r7.invoke()     // Catch: java.lang.Throwable -> L11
            java.lang.Object r1 = kotlin.Result.m781constructorimpl(r1)     // Catch: java.lang.Throwable -> L11
            goto L1c
        L11:
            r1 = move-exception
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> La0
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)     // Catch: java.lang.Throwable -> La0
            java.lang.Object r1 = kotlin.Result.m781constructorimpl(r1)     // Catch: java.lang.Throwable -> La0
        L1c:
            r2 = 2
            kotlin.reflect.KClass[] r2 = new kotlin.reflect.KClass[r2]     // Catch: java.lang.Throwable -> La0
            java.lang.Class<java.util.ConcurrentModificationException> r3 = java.util.ConcurrentModificationException.class
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)     // Catch: java.lang.Throwable -> La0
            r4 = 0
            r2[r4] = r3     // Catch: java.lang.Throwable -> La0
            java.lang.Class<java.lang.ArrayIndexOutOfBoundsException> r3 = java.lang.ArrayIndexOutOfBoundsException.class
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)     // Catch: java.lang.Throwable -> La0
            r5 = 1
            r2[r5] = r3     // Catch: java.lang.Throwable -> La0
            java.lang.Throwable r3 = kotlin.Result.m784exceptionOrNullimpl(r1)     // Catch: java.lang.Throwable -> La0
            if (r3 != 0) goto L38
            goto L65
        L38:
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L59
            java.lang.Class r1 = r3.getClass()     // Catch: java.lang.Throwable -> L59
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r1)     // Catch: java.lang.Throwable -> L59
            boolean r1 = kotlin.collections.ArraysKt.contains(r2, r1)     // Catch: java.lang.Throwable -> L59
            if (r1 == 0) goto L58
            if (r10 == 0) goto L4f
            java.lang.Object r7 = r6.getCurrencyIso4217Code(r7, r8, r9, r4)     // Catch: java.lang.Throwable -> L59
            goto L53
        L4f:
            com.appsflyer.AFLogger.afErrorLog(r8, r3, r4, r4)     // Catch: java.lang.Throwable -> L59
            r7 = r9
        L53:
            java.lang.Object r7 = kotlin.Result.m781constructorimpl(r7)     // Catch: java.lang.Throwable -> L59
            goto L64
        L58:
            throw r3     // Catch: java.lang.Throwable -> L59
        L59:
            r7 = move-exception
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> La0
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)     // Catch: java.lang.Throwable -> La0
            java.lang.Object r7 = kotlin.Result.m781constructorimpl(r7)     // Catch: java.lang.Throwable -> La0
        L64:
            r1 = r7
        L65:
            kotlin.reflect.KClass[] r7 = new kotlin.reflect.KClass[r5]     // Catch: java.lang.Throwable -> La0
            java.lang.Class<java.lang.RuntimeException> r10 = java.lang.RuntimeException.class
            kotlin.reflect.KClass r10 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r10)     // Catch: java.lang.Throwable -> La0
            r7[r4] = r10     // Catch: java.lang.Throwable -> La0
            java.lang.Throwable r10 = kotlin.Result.m784exceptionOrNullimpl(r1)     // Catch: java.lang.Throwable -> La0
            if (r10 != 0) goto L76
            goto L9b
        L76:
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L8f
            java.lang.Class r1 = r10.getClass()     // Catch: java.lang.Throwable -> L8f
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r1)     // Catch: java.lang.Throwable -> L8f
            boolean r7 = kotlin.collections.ArraysKt.contains(r7, r1)     // Catch: java.lang.Throwable -> L8f
            if (r7 == 0) goto L8e
            com.appsflyer.AFLogger.afErrorLog(r8, r10, r4, r4)     // Catch: java.lang.Throwable -> L8f
            java.lang.Object r7 = kotlin.Result.m781constructorimpl(r9)     // Catch: java.lang.Throwable -> L8f
            goto L9a
        L8e:
            throw r10     // Catch: java.lang.Throwable -> L8f
        L8f:
            r7 = move-exception
            kotlin.Result$Companion r8 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> La0
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)     // Catch: java.lang.Throwable -> La0
            java.lang.Object r7 = kotlin.Result.m781constructorimpl(r7)     // Catch: java.lang.Throwable -> La0
        L9a:
            r1 = r7
        L9b:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> La0
            monitor-exit(r0)
            return r1
        La0:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFj1iSDK.getCurrencyIso4217Code(kotlin.jvm.functions.Function0, java.lang.String, java.lang.Object, boolean):java.lang.Object");
    }
}
