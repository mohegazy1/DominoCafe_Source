package io.agora.rtc2;

/* loaded from: classes2.dex */
public interface IMediaExtensionObserver {

    /* compiled from: D8$$SyntheticClass */
    /* renamed from: io.agora.rtc2.IMediaExtensionObserver$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$onErrorWithContext(IMediaExtensionObserver _this, ExtensionContext extContext, int error, String message) {
        }

        public static void $default$onEventWithContext(IMediaExtensionObserver _this, ExtensionContext extContext, String key, String value) {
        }

        public static void $default$onStartedWithContext(IMediaExtensionObserver _this, ExtensionContext extContext) {
        }

        public static void $default$onStoppedWithContext(IMediaExtensionObserver _this, ExtensionContext extContext) {
        }
    }

    void onErrorWithContext(ExtensionContext extContext, int error, String message);

    void onEventWithContext(ExtensionContext extContext, String key, String value);

    void onStartedWithContext(ExtensionContext extContext);

    void onStoppedWithContext(ExtensionContext extContext);
}
