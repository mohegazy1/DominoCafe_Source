package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NavigableSet;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AFe1aSDK {
    public Executor AFAdRevenueData;
    final Set<AFe1eSDK<?>> areAllFieldsValid;
    final Set<AFf1zSDK> component1;
    final List<AFe1eSDK<?>> component2;
    final NavigableSet<AFe1eSDK<?>> component3;
    final NavigableSet<AFe1eSDK<?>> component4;
    final ExecutorService getCurrencyIso4217Code;
    final Timer getMediationNetwork;
    final Set<AFf1zSDK> getMonetizationNetwork;
    public final List<AFe1dSDK> getRevenue;

    public AFe1aSDK(ExecutorService executorService) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "");
        this.AFAdRevenueData = executorServiceNewSingleThreadExecutor;
        this.getMediationNetwork = new Timer(true);
        this.getRevenue = new CopyOnWriteArrayList();
        this.getMonetizationNetwork = new CopyOnWriteArraySet();
        this.component1 = Collections.newSetFromMap(new ConcurrentHashMap());
        this.component3 = new ConcurrentSkipListSet();
        this.component4 = new ConcurrentSkipListSet();
        this.component2 = new ArrayList();
        this.areAllFieldsValid = Collections.newSetFromMap(new ConcurrentHashMap());
        this.getCurrencyIso4217Code = executorService;
    }

    /* renamed from: com.appsflyer.internal.AFe1aSDK$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {
        private /* synthetic */ AFe1eSDK getMediationNetwork;

        public AnonymousClass2(AFe1eSDK aFe1eSDK) {
            this.getMediationNetwork = aFe1eSDK;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean zAdd;
            synchronized (AFe1aSDK.this.component3) {
                if (AFe1aSDK.this.areAllFieldsValid.contains(this.getMediationNetwork)) {
                    AFLogger aFLogger = AFLogger.INSTANCE;
                    AFh1vSDK aFh1vSDK = AFh1vSDK.QUEUE;
                    StringBuilder sb = new StringBuilder("tried to add already running task: ");
                    sb.append(this.getMediationNetwork);
                    aFLogger.d(aFh1vSDK, sb.toString());
                    return;
                }
                if (!AFe1aSDK.this.component3.contains(this.getMediationNetwork) && !AFe1aSDK.this.component4.contains(this.getMediationNetwork)) {
                    AFe1aSDK aFe1aSDK = AFe1aSDK.this;
                    AFe1eSDK aFe1eSDK = this.getMediationNetwork;
                    for (AFf1zSDK aFf1zSDK : aFe1eSDK.getCurrencyIso4217Code) {
                        if (aFe1aSDK.component1.contains(aFf1zSDK)) {
                            aFe1eSDK.getRevenue.add(aFf1zSDK);
                        }
                    }
                    if (AFe1aSDK.this.getRevenue(this.getMediationNetwork)) {
                        zAdd = AFe1aSDK.this.component3.add(this.getMediationNetwork);
                    } else {
                        zAdd = AFe1aSDK.this.component4.add(this.getMediationNetwork);
                        if (zAdd) {
                            AFLogger aFLogger2 = AFLogger.INSTANCE;
                            AFh1vSDK aFh1vSDK2 = AFh1vSDK.QUEUE;
                            StringBuilder sb2 = new StringBuilder("new task was blocked: ");
                            sb2.append(this.getMediationNetwork);
                            aFLogger2.d(aFh1vSDK2, sb2.toString());
                            this.getMediationNetwork.getCurrencyIso4217Code();
                        }
                    }
                    if (zAdd) {
                        AFe1aSDK.this.component3.addAll(AFe1aSDK.this.component2);
                        AFe1aSDK.this.component2.clear();
                    } else {
                        AFLogger aFLogger3 = AFLogger.INSTANCE;
                        AFh1vSDK aFh1vSDK3 = AFh1vSDK.QUEUE;
                        StringBuilder sb3 = new StringBuilder("task not added, it's already in the queue: ");
                        sb3.append(this.getMediationNetwork);
                        aFLogger3.d(aFh1vSDK3, sb3.toString());
                    }
                    if (zAdd) {
                        AFe1aSDK.this.component1.add(this.getMediationNetwork.getMonetizationNetwork);
                        AFLogger aFLogger4 = AFLogger.INSTANCE;
                        AFh1vSDK aFh1vSDK4 = AFh1vSDK.QUEUE;
                        StringBuilder sb4 = new StringBuilder("new task added: ");
                        sb4.append(this.getMediationNetwork);
                        aFLogger4.d(aFh1vSDK4, sb4.toString());
                        for (AFe1dSDK aFe1dSDK : AFe1aSDK.this.getRevenue) {
                        }
                        AFe1aSDK aFe1aSDK2 = AFe1aSDK.this;
                        aFe1aSDK2.getCurrencyIso4217Code.submit(aFe1aSDK2.new AnonymousClass4());
                        AFe1aSDK aFe1aSDK3 = AFe1aSDK.this;
                        synchronized (aFe1aSDK3.component3) {
                            for (int size = (aFe1aSDK3.component3.size() + aFe1aSDK3.component4.size()) - 40; size > 0; size--) {
                                boolean z = !aFe1aSDK3.component4.isEmpty();
                                boolean z2 = !aFe1aSDK3.component3.isEmpty();
                                if (z2 && z) {
                                    if (aFe1aSDK3.component3.first().compareTo(aFe1aSDK3.component4.first()) > 0) {
                                        aFe1aSDK3.getMediationNetwork(aFe1aSDK3.component3);
                                    } else {
                                        aFe1aSDK3.getMediationNetwork(aFe1aSDK3.component4);
                                    }
                                } else if (z2) {
                                    aFe1aSDK3.getMediationNetwork(aFe1aSDK3.component3);
                                } else if (z) {
                                    aFe1aSDK3.getMediationNetwork(aFe1aSDK3.component4);
                                }
                            }
                        }
                        return;
                    }
                    AFLogger aFLogger5 = AFLogger.INSTANCE;
                    AFh1vSDK aFh1vSDK5 = AFh1vSDK.QUEUE;
                    StringBuilder sb5 = new StringBuilder("QUEUE: tried to add already pending task: ");
                    sb5.append(this.getMediationNetwork);
                    aFLogger5.w(aFh1vSDK5, sb5.toString());
                    return;
                }
                AFLogger aFLogger6 = AFLogger.INSTANCE;
                AFh1vSDK aFh1vSDK6 = AFh1vSDK.QUEUE;
                StringBuilder sb6 = new StringBuilder("tried to add already scheduled task: ");
                sb6.append(this.getMediationNetwork);
                aFLogger6.d(aFh1vSDK6, sb6.toString());
            }
        }
    }

    /* renamed from: com.appsflyer.internal.AFe1aSDK$4, reason: invalid class name */
    final class AnonymousClass4 implements Runnable {
        AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (AFe1aSDK.this.component3) {
                final AFe1eSDK<?> aFe1eSDKPollFirst = AFe1aSDK.this.component3.pollFirst();
                if (aFe1eSDKPollFirst == null) {
                    return;
                }
                AFe1aSDK.this.areAllFieldsValid.add(aFe1eSDKPollFirst);
                long monetizationNetwork = aFe1eSDKPollFirst.getMonetizationNetwork();
                AFf1xSDK aFf1xSDK = new AFf1xSDK(Thread.currentThread());
                if (monetizationNetwork > 0) {
                    AFe1aSDK.this.getMediationNetwork.schedule(aFf1xSDK, monetizationNetwork);
                }
                final AFe1aSDK aFe1aSDK = AFe1aSDK.this;
                aFe1aSDK.AFAdRevenueData.execute(new Runnable() { // from class: com.appsflyer.internal.AFe1aSDK.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        Iterator<AFe1dSDK> it = AFe1aSDK.this.getRevenue.iterator();
                        while (it.hasNext()) {
                            it.next().getCurrencyIso4217Code(aFe1eSDKPollFirst);
                        }
                    }
                });
                if (!AFe1aSDK.this.component3.isEmpty()) {
                    AFe1aSDK aFe1aSDK2 = AFe1aSDK.this;
                    aFe1aSDK2.getCurrencyIso4217Code.submit(aFe1aSDK2.new AnonymousClass4());
                }
                try {
                    AFLogger.INSTANCE.d(AFh1vSDK.QUEUE, "starting task execution: ".concat(String.valueOf(aFe1eSDKPollFirst)));
                    final AFe1cSDK aFe1cSDKCall = aFe1eSDKPollFirst.call();
                    aFf1xSDK.cancel();
                    final AFe1aSDK aFe1aSDK3 = AFe1aSDK.this;
                    aFe1aSDK3.AFAdRevenueData.execute(new Runnable() { // from class: com.appsflyer.internal.AFe1aSDK.5
                        @Override // java.lang.Runnable
                        public final void run() {
                            AFLogger aFLogger = AFLogger.INSTANCE;
                            AFh1vSDK aFh1vSDK = AFh1vSDK.QUEUE;
                            StringBuilder sb = new StringBuilder("execution finished for ");
                            sb.append(aFe1eSDKPollFirst);
                            sb.append(", result: ");
                            sb.append(aFe1cSDKCall);
                            aFLogger.d(aFh1vSDK, sb.toString());
                            AFe1aSDK.this.areAllFieldsValid.remove(aFe1eSDKPollFirst);
                            Iterator<AFe1dSDK> it = AFe1aSDK.this.getRevenue.iterator();
                            while (it.hasNext()) {
                                it.next().getMonetizationNetwork(aFe1eSDKPollFirst, aFe1cSDKCall);
                            }
                            if (aFe1cSDKCall == AFe1cSDK.SUCCESS) {
                                AFe1aSDK.this.getMonetizationNetwork.add(aFe1eSDKPollFirst.getMonetizationNetwork);
                                AFe1aSDK.this.getMonetizationNetwork();
                                return;
                            }
                            if (aFe1eSDKPollFirst.getMediationNetwork()) {
                                if (AFe1aSDK.getCurrencyIso4217Code(aFe1eSDKPollFirst)) {
                                    synchronized (AFe1aSDK.this.component3) {
                                        AFe1aSDK.this.component2.add(aFe1eSDKPollFirst);
                                        for (AFe1dSDK aFe1dSDK : AFe1aSDK.this.getRevenue) {
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            AFe1aSDK.this.getMonetizationNetwork.add(aFe1eSDKPollFirst.getMonetizationNetwork);
                            AFe1aSDK.this.getMonetizationNetwork();
                        }
                    });
                } catch (InterruptedIOException | InterruptedException unused) {
                    AFLogger.INSTANCE.d(AFh1vSDK.QUEUE, "task was interrupted: ".concat(String.valueOf(aFe1eSDKPollFirst)));
                    aFe1eSDKPollFirst.getMediationNetwork = AFe1cSDK.TIMEOUT;
                    final AFe1aSDK aFe1aSDK4 = AFe1aSDK.this;
                    final AFe1cSDK aFe1cSDK = AFe1cSDK.TIMEOUT;
                    aFe1aSDK4.AFAdRevenueData.execute(new Runnable() { // from class: com.appsflyer.internal.AFe1aSDK.5
                        @Override // java.lang.Runnable
                        public final void run() {
                            AFLogger aFLogger = AFLogger.INSTANCE;
                            AFh1vSDK aFh1vSDK = AFh1vSDK.QUEUE;
                            StringBuilder sb = new StringBuilder("execution finished for ");
                            sb.append(aFe1eSDKPollFirst);
                            sb.append(", result: ");
                            sb.append(aFe1cSDK);
                            aFLogger.d(aFh1vSDK, sb.toString());
                            AFe1aSDK.this.areAllFieldsValid.remove(aFe1eSDKPollFirst);
                            Iterator<AFe1dSDK> it = AFe1aSDK.this.getRevenue.iterator();
                            while (it.hasNext()) {
                                it.next().getMonetizationNetwork(aFe1eSDKPollFirst, aFe1cSDK);
                            }
                            if (aFe1cSDK == AFe1cSDK.SUCCESS) {
                                AFe1aSDK.this.getMonetizationNetwork.add(aFe1eSDKPollFirst.getMonetizationNetwork);
                                AFe1aSDK.this.getMonetizationNetwork();
                                return;
                            }
                            if (aFe1eSDKPollFirst.getMediationNetwork()) {
                                if (AFe1aSDK.getCurrencyIso4217Code(aFe1eSDKPollFirst)) {
                                    synchronized (AFe1aSDK.this.component3) {
                                        AFe1aSDK.this.component2.add(aFe1eSDKPollFirst);
                                        for (AFe1dSDK aFe1dSDK : AFe1aSDK.this.getRevenue) {
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            AFe1aSDK.this.getMonetizationNetwork.add(aFe1eSDKPollFirst.getMonetizationNetwork);
                            AFe1aSDK.this.getMonetizationNetwork();
                        }
                    });
                } catch (Throwable unused2) {
                    aFf1xSDK.cancel();
                    final AFe1aSDK aFe1aSDK5 = AFe1aSDK.this;
                    final AFe1cSDK aFe1cSDK2 = AFe1cSDK.FAILURE;
                    aFe1aSDK5.AFAdRevenueData.execute(new Runnable() { // from class: com.appsflyer.internal.AFe1aSDK.5
                        @Override // java.lang.Runnable
                        public final void run() {
                            AFLogger aFLogger = AFLogger.INSTANCE;
                            AFh1vSDK aFh1vSDK = AFh1vSDK.QUEUE;
                            StringBuilder sb = new StringBuilder("execution finished for ");
                            sb.append(aFe1eSDKPollFirst);
                            sb.append(", result: ");
                            sb.append(aFe1cSDK2);
                            aFLogger.d(aFh1vSDK, sb.toString());
                            AFe1aSDK.this.areAllFieldsValid.remove(aFe1eSDKPollFirst);
                            Iterator<AFe1dSDK> it = AFe1aSDK.this.getRevenue.iterator();
                            while (it.hasNext()) {
                                it.next().getMonetizationNetwork(aFe1eSDKPollFirst, aFe1cSDK2);
                            }
                            if (aFe1cSDK2 == AFe1cSDK.SUCCESS) {
                                AFe1aSDK.this.getMonetizationNetwork.add(aFe1eSDKPollFirst.getMonetizationNetwork);
                                AFe1aSDK.this.getMonetizationNetwork();
                                return;
                            }
                            if (aFe1eSDKPollFirst.getMediationNetwork()) {
                                if (AFe1aSDK.getCurrencyIso4217Code(aFe1eSDKPollFirst)) {
                                    synchronized (AFe1aSDK.this.component3) {
                                        AFe1aSDK.this.component2.add(aFe1eSDKPollFirst);
                                        for (AFe1dSDK aFe1dSDK : AFe1aSDK.this.getRevenue) {
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            AFe1aSDK.this.getMonetizationNetwork.add(aFe1eSDKPollFirst.getMonetizationNetwork);
                            AFe1aSDK.this.getMonetizationNetwork();
                        }
                    });
                }
            }
        }
    }

    final void getMonetizationNetwork() {
        synchronized (this.component3) {
            Iterator<AFe1eSDK<?>> it = this.component4.iterator();
            boolean z = false;
            while (it.hasNext()) {
                AFe1eSDK<?> next = it.next();
                if (getRevenue(next)) {
                    it.remove();
                    this.component3.add(next);
                    z = true;
                }
            }
            if (z) {
                this.getCurrencyIso4217Code.submit(new AnonymousClass4());
            }
        }
    }

    final void getMediationNetwork(NavigableSet<AFe1eSDK<?>> navigableSet) {
        AFe1eSDK<?> aFe1eSDKPollFirst = navigableSet.pollFirst();
        this.getMonetizationNetwork.add(aFe1eSDKPollFirst.getMonetizationNetwork);
        Iterator<AFe1dSDK> it = this.getRevenue.iterator();
        while (it.hasNext()) {
            it.next().getMediationNetwork(aFe1eSDKPollFirst);
        }
    }

    final boolean getRevenue(AFe1eSDK<?> aFe1eSDK) {
        return this.getMonetizationNetwork.containsAll(aFe1eSDK.getRevenue);
    }

    public static boolean getCurrencyIso4217Code(AFe1eSDK<?> aFe1eSDK) {
        return ((aFe1eSDK instanceof AFf1dSDK) && aFe1eSDK.getMonetizationNetwork == AFf1zSDK.ARS_VALIDATE) ? false : true;
    }
}
