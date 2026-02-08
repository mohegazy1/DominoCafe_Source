package bitter.jnibridge;

import android.adservices.measurement.DeletionRequest;
import android.adservices.measurement.WebSourceParams;
import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import android.net.Uri;
import android.security.keystore.KeyGenParameterSpec;
import android.telephony.CellIdentityNr;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoTdscdma;
import android.telephony.CellSignalStrengthNr;
import java.lang.invoke.MethodHandles;

/* compiled from: D8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a$$ExternalSyntheticApiModelOutline0 {
    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ DeletionRequest.Builder m212m() {
        return new DeletionRequest.Builder();
    }

    public static /* synthetic */ WebSourceParams.Builder m(Uri uri) {
        return new WebSourceParams.Builder(uri);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ GetTopicsRequest.Builder m213m() {
        return new GetTopicsRequest.Builder();
    }

    public static /* bridge */ /* synthetic */ GetTopicsResponse m(Object obj) {
        return (GetTopicsResponse) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Topic m214m(Object obj) {
        return (Topic) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ TopicsManager m215m(Object obj) {
        return (TopicsManager) obj;
    }

    public static /* synthetic */ KeyGenParameterSpec.Builder m(String str, int i) {
        return new KeyGenParameterSpec.Builder(str, i);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ CellIdentityNr m217m(Object obj) {
        return (CellIdentityNr) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ CellInfoNr m218m(Object obj) {
        return (CellInfoNr) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ CellInfoTdscdma m219m(Object obj) {
        return (CellInfoTdscdma) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ CellSignalStrengthNr m221m(Object obj) {
        return (CellSignalStrengthNr) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Class m225m() {
        return TopicsManager.class;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ MethodHandles.Lookup m229m(Object obj) {
        return (MethodHandles.Lookup) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ void m230m() {
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ boolean m233m(Object obj) {
        return obj instanceof CellInfoTdscdma;
    }

    public static /* bridge */ /* synthetic */ Class m$1() {
        return MethodHandles.Lookup.class;
    }

    /* renamed from: m$1, reason: collision with other method in class */
    public static /* synthetic */ void m235m$1() {
    }

    public static /* bridge */ /* synthetic */ boolean m$1(Object obj) {
        return obj instanceof CellInfoNr;
    }
}
