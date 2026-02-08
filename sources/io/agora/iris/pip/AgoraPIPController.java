package io.agora.iris.pip;

import android.app.PictureInPictureParams;
import android.app.PictureInPictureUiState;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Rational;
import com.unity3d.player.J$$ExternalSyntheticApiModelOutline0;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* loaded from: classes2.dex */
public class AgoraPIPController implements AgoraPIPActivityListener {
    private static final long CHECK_INTERVAL_MS = 100;
    private final WeakReference<AgoraPIPActivityProxy> mActivityProxy;
    private Runnable mCheckStateTask;
    private boolean mIsAutoEnterSupported;
    private boolean mIsSupported;
    private final PIPStateChangedListener mListener;
    private PIPParams mPIPParams;
    private PictureInPictureParams.Builder mParamsBuilder;
    private boolean mLastPIPState = false;
    private Handler mHandler = new Handler(Looper.getMainLooper());

    public interface PIPStateChangedListener {
        void onPIPStateChangedListener(PIPState pIPState, String str);
    }

    @Override // io.agora.iris.pip.AgoraPIPActivityListener
    public boolean onPictureInPictureRequested() {
        return false;
    }

    @Override // io.agora.iris.pip.AgoraPIPActivityListener
    public void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
    }

    public enum PIPState {
        Started(0),
        Stopped(1),
        Failed(2);

        private final int value;

        PIPState(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    private static class PIPParams {
        private final Rational aspectRatio;
        private final Boolean autoEnterEnabled;
        private final Integer externalStateMonitorInterval;
        private final Boolean seamlessResizeEnabled;
        private final Rect sourceRectHint;
        private final Boolean useExternalStateMonitor;

        public PIPParams(Rational rational, Boolean bool, Rect rect, Boolean bool2, Boolean bool3, Integer num) {
            this.aspectRatio = rational;
            this.autoEnterEnabled = bool;
            this.sourceRectHint = rect;
            this.seamlessResizeEnabled = bool2;
            this.useExternalStateMonitor = bool3;
            this.externalStateMonitorInterval = num;
        }
    }

    public AgoraPIPController(AgoraPIPActivityProxy agoraPIPActivityProxy, PIPStateChangedListener pIPStateChangedListener) {
        this.mIsSupported = false;
        this.mIsAutoEnterSupported = false;
        this.mListener = pIPStateChangedListener;
        if (agoraPIPActivityProxy != null) {
            this.mActivityProxy = new WeakReference<>(agoraPIPActivityProxy);
            agoraPIPActivityProxy.setAgoraPIPActivityListener(this);
            this.mIsSupported = checkPIPSupport();
            this.mIsAutoEnterSupported = checkAutoEnterSupport();
            return;
        }
        this.mIsSupported = false;
        this.mIsAutoEnterSupported = false;
        this.mActivityProxy = new WeakReference<>(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkPIPState() {
        boolean zIsActivated = isActivated();
        if (zIsActivated != this.mLastPIPState) {
            this.mLastPIPState = zIsActivated;
            notifyPIPStateChanged(zIsActivated ? PIPState.Started : PIPState.Stopped, null);
        }
    }

    private boolean isPIPEnabled() {
        return (this.mPIPParams == null || this.mParamsBuilder == null) ? false : true;
    }

    private void notifyPIPStateChanged(PIPState pIPState, String str) {
        PIPStateChangedListener pIPStateChangedListener = this.mListener;
        if (pIPStateChangedListener != null) {
            pIPStateChangedListener.onPIPStateChangedListener(pIPState, str);
        }
    }

    private boolean checkPIPSupport() {
        PackageManager packageManager;
        AgoraPIPActivityProxy agoraPIPActivityProxy = this.mActivityProxy.get();
        if (agoraPIPActivityProxy == null || Build.VERSION.SDK_INT < 26 || (packageManager = agoraPIPActivityProxy.getApplicationContext().getPackageManager()) == null) {
            return false;
        }
        return packageManager.hasSystemFeature("android.software.picture_in_picture");
    }

    private boolean checkAutoEnterSupport() {
        return Build.VERSION.SDK_INT >= 31 || this.mActivityProxy.get() != null;
    }

    public boolean isSupported() {
        return this.mIsSupported;
    }

    public boolean isAutoEnterSupported() {
        return this.mIsAutoEnterSupported;
    }

    public boolean isActivated() {
        AgoraPIPActivityProxy agoraPIPActivityProxy = this.mActivityProxy.get();
        return agoraPIPActivityProxy != null && Build.VERSION.SDK_INT >= 24 && isSupported() && agoraPIPActivityProxy.isInPictureInPictureMode();
    }

    public boolean setup(Rational rational, Boolean bool, Rect rect, Boolean bool2, Boolean bool3, Integer num) {
        if (!isSupported()) {
            notifyPIPStateChanged(PIPState.Failed, "PIP is not supported");
            return false;
        }
        AgoraPIPActivityProxy agoraPIPActivityProxy = this.mActivityProxy.get();
        if (agoraPIPActivityProxy == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            if (this.mParamsBuilder == null) {
                this.mParamsBuilder = J$$ExternalSyntheticApiModelOutline0.m();
            }
            PIPParams pIPParams = this.mPIPParams;
            if (pIPParams == null || !Objects.equals(pIPParams.aspectRatio, rational) || !Objects.equals(this.mPIPParams.autoEnterEnabled, bool) || !Objects.equals(this.mPIPParams.sourceRectHint, rect) || !Objects.equals(this.mPIPParams.seamlessResizeEnabled, bool2) || !Objects.equals(this.mPIPParams.useExternalStateMonitor, bool3) || !Objects.equals(this.mPIPParams.externalStateMonitorInterval, num)) {
                this.mPIPParams = new PIPParams(rational, bool, rect, bool2, bool3, num);
            }
            if (this.mPIPParams.aspectRatio != null) {
                this.mParamsBuilder.setAspectRatio(this.mPIPParams.aspectRatio);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                this.mParamsBuilder.setAutoEnterEnabled(Boolean.TRUE.equals(this.mPIPParams.autoEnterEnabled));
            }
            if (this.mPIPParams.sourceRectHint != null) {
                this.mParamsBuilder.setSourceRectHint(this.mPIPParams.sourceRectHint);
            }
            if (Build.VERSION.SDK_INT >= 31 && this.mPIPParams.seamlessResizeEnabled != null) {
                this.mParamsBuilder.setSeamlessResizeEnabled(Boolean.TRUE.equals(this.mPIPParams.seamlessResizeEnabled));
            }
            agoraPIPActivityProxy.setPictureInPictureParams(this.mParamsBuilder.build());
        }
        startStateMonitoring();
        return true;
    }

    public boolean start() {
        if (!isSupported()) {
            notifyPIPStateChanged(PIPState.Failed, "PIP is not supported");
            return false;
        }
        boolean zEnterPictureInPictureMode = true;
        if (isActivated()) {
            return true;
        }
        AgoraPIPActivityProxy agoraPIPActivityProxy = this.mActivityProxy.get();
        if (agoraPIPActivityProxy == null) {
            return false;
        }
        if (!isPIPEnabled()) {
            notifyPIPStateChanged(PIPState.Failed, "PIP is not setup");
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            zEnterPictureInPictureMode = agoraPIPActivityProxy.enterPictureInPictureMode(this.mParamsBuilder.build());
        } else if (Build.VERSION.SDK_INT >= 24) {
            agoraPIPActivityProxy.enterPictureInPictureMode();
        }
        if (!zEnterPictureInPictureMode) {
            notifyPIPStateChanged(PIPState.Failed, "Failed to enter PiP mode");
        }
        return zEnterPictureInPictureMode;
    }

    public void stop() {
        if (!isSupported() || !isActivated()) {
            notifyPIPStateChanged(PIPState.Failed, "PIP is not supported or not activated");
            return;
        }
        AgoraPIPActivityProxy agoraPIPActivityProxy = this.mActivityProxy.get();
        if (agoraPIPActivityProxy == null) {
            return;
        }
        agoraPIPActivityProxy.moveTaskToBack(false);
    }

    public void dispose() {
        stopStateMonitoring();
        AgoraPIPActivityProxy agoraPIPActivityProxy = this.mActivityProxy.get();
        if (agoraPIPActivityProxy != null && Build.VERSION.SDK_INT >= 31) {
            agoraPIPActivityProxy.setPictureInPictureParams(J$$ExternalSyntheticApiModelOutline0.m().setAutoEnterEnabled(false).build());
        }
        this.mPIPParams = null;
        this.mParamsBuilder = null;
        this.mHandler = null;
        this.mLastPIPState = false;
        this.mCheckStateTask = null;
    }

    private void startStateMonitoring() {
        if (this.mActivityProxy.get() == null || Boolean.TRUE.equals(this.mPIPParams.useExternalStateMonitor)) {
            if (this.mHandler == null) {
                this.mHandler = new Handler(Looper.getMainLooper());
            }
            if (this.mCheckStateTask != null) {
                return;
            }
            Runnable runnable = new Runnable() { // from class: io.agora.iris.pip.AgoraPIPController.1
                @Override // java.lang.Runnable
                public void run() {
                    AgoraPIPController.this.checkPIPState();
                    AgoraPIPController.this.mHandler.postDelayed(this, AgoraPIPController.this.mPIPParams.externalStateMonitorInterval != null ? AgoraPIPController.this.mPIPParams.externalStateMonitorInterval.longValue() : AgoraPIPController.CHECK_INTERVAL_MS);
                }
            };
            this.mCheckStateTask = runnable;
            this.mHandler.post(runnable);
        }
    }

    private void stopStateMonitoring() {
        Runnable runnable;
        Handler handler = this.mHandler;
        if (handler == null || (runnable = this.mCheckStateTask) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    @Override // io.agora.iris.pip.AgoraPIPActivityListener
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        if (this.mPIPParams == null || !Boolean.TRUE.equals(this.mPIPParams.useExternalStateMonitor)) {
            if (z) {
                notifyPIPStateChanged(PIPState.Started, null);
            } else {
                notifyPIPStateChanged(PIPState.Stopped, null);
            }
        }
    }

    @Override // io.agora.iris.pip.AgoraPIPActivityListener
    public void onUserLeaveHint() {
        if (Build.VERSION.SDK_INT >= 31 || this.mPIPParams == null || !Boolean.TRUE.equals(this.mPIPParams.autoEnterEnabled)) {
            return;
        }
        start();
    }
}
