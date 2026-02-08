package com.gme.av.sdk;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.gme.av.config.Common;
import com.gme.av.utils.AVDeviceHelper;
import com.gme.av.utils.QLog;
import com.gme.av.wrapper.GMEJavaInstance;
import io.agora.rtc2.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class AVClientInfo {
    public static final int CHIP_ARM_V5 = 1;
    public static final int CHIP_ARM_V6 = 2;
    public static final int CHIP_ARM_V7_NENO = 4;
    public static final int CHIP_ARM_V7_NO_NENO = 3;
    public static final int CHIP_ARM_V8 = 5;
    public static final int CHIP_MIPS = 6;
    public static final int CHIP_UNKNOW = 0;
    public static final int CHIP_X86 = 7;
    static final String TAG = "AVClientInfo";
    static int mChip = 1;
    static int mCoreNumber = 1;
    static int mCpuArchitecture = 5;
    static String mFeature = "";
    static String mHardware = null;
    static boolean mIsMarvell = false;
    static boolean mIsSupportSharpAudio = true;
    static boolean mIsSupportSharpVideo = true;
    static long mMaxCpuFreq = 0;
    static int mOpenGLVersion = 2;
    static String mProcessorName = "";
    static String mVendorId = null;
    public static Context m_Context = null;
    static boolean mfReadCpuInfo = false;
    static long mgMaxCpuFreq;
    static int mgNumCores;

    public static int getDeviceType() {
        return 101;
    }

    public int getCameraFacing() {
        return 2;
    }

    public static void Init(Context context) {
        m_Context = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0213  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void getCpuInfo() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gme.av.sdk.AVClientInfo.getCpuInfo():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0088 A[Catch: Exception -> 0x0084, TRY_LEAVE, TryCatch #5 {Exception -> 0x0084, blocks: (B:41:0x0080, B:45:0x0088), top: B:56:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0095 A[LOOP:0: B:6:0x0010->B:52:0x0095, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0099 A[EDGE_INSN: B:67:0x0099->B:53:0x0099 BREAK  A[LOOP:0: B:6:0x0010->B:52:0x0095], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static long readMaxCpuFreq() throws java.lang.Throwable {
        /*
            int r0 = com.gme.av.sdk.AVClientInfo.mCoreNumber
            r1 = 1
            if (r0 >= r1) goto L9
            r0 = 8
            com.gme.av.sdk.AVClientInfo.mCoreNumber = r0
        L9:
            r0 = 0
            r1 = 0
            r3 = 0
            r3 = r0
            r5 = r1
            r4 = 0
        L10:
            int r7 = com.gme.av.sdk.AVClientInfo.mCoreNumber
            if (r4 >= r7) goto L99
            java.lang.String r7 = ""
            java.io.FileReader r8 = new java.io.FileReader     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L7d
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L7d
            r9.<init>()     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L7d
            java.lang.String r10 = "/sys/devices/system/cpu/cpu"
            r9.append(r10)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L7d
            r9.append(r4)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L7d
            java.lang.String r10 = "/cpufreq/cpuinfo_max_freq"
            r9.append(r10)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L7d
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L7d
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L7d
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L67
            r0.<init>(r8)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L67
            java.lang.String r3 = r0.readLine()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            boolean r9 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            if (r9 != 0) goto L44
            java.lang.String r7 = r3.trim()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
        L44:
            if (r7 == 0) goto L50
            int r3 = r7.length()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            if (r3 <= 0) goto L50
            long r5 = java.lang.Long.parseLong(r7)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
        L50:
            r0.close()     // Catch: java.lang.Exception -> L57
            r8.close()     // Catch: java.lang.Exception -> L57
            goto L5b
        L57:
            r3 = move-exception
            r3.printStackTrace()
        L5b:
            r3 = r0
            r0 = r8
            goto L90
        L5e:
            r1 = move-exception
            r3 = r0
            goto L65
        L61:
            r3 = r0
            goto L68
        L64:
            r1 = move-exception
        L65:
            r0 = r8
            goto L6b
        L67:
        L68:
            r0 = r8
            goto L7e
        L6a:
            r1 = move-exception
        L6b:
            if (r3 == 0) goto L73
            r3.close()     // Catch: java.lang.Exception -> L71
            goto L73
        L71:
            r0 = move-exception
            goto L79
        L73:
            if (r0 == 0) goto L7c
            r0.close()     // Catch: java.lang.Exception -> L71
            goto L7c
        L79:
            r0.printStackTrace()
        L7c:
            throw r1
        L7d:
        L7e:
            if (r3 == 0) goto L86
            r3.close()     // Catch: java.lang.Exception -> L84
            goto L86
        L84:
            r5 = move-exception
            goto L8c
        L86:
            if (r0 == 0) goto L8f
            r0.close()     // Catch: java.lang.Exception -> L84
            goto L8f
        L8c:
            r5.printStackTrace()
        L8f:
            r5 = r1
        L90:
            int r7 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r7 <= 0) goto L95
            goto L99
        L95:
            int r4 = r4 + 1
            goto L10
        L99:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gme.av.sdk.AVClientInfo.readMaxCpuFreq():long");
    }

    public static long getCurrentCpuFreq() throws Throwable {
        FileReader fileReader;
        BufferedReader bufferedReader;
        long j = 0;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                fileReader = new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq");
                try {
                    bufferedReader = new BufferedReader(fileReader);
                } catch (FileNotFoundException unused) {
                } catch (IOException unused2) {
                } catch (NumberFormatException unused3) {
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (FileNotFoundException unused4) {
            fileReader = null;
        } catch (IOException unused5) {
            fileReader = null;
        } catch (NumberFormatException unused6) {
            fileReader = null;
        } catch (Throwable th2) {
            th = th2;
            fileReader = null;
        }
        try {
            String line = bufferedReader.readLine();
            String strTrim = TextUtils.isEmpty(line) ? "" : line.trim();
            if (strTrim != null && strTrim.length() > 0) {
                j = Long.parseLong(strTrim);
            }
            bufferedReader.close();
            fileReader.close();
        } catch (FileNotFoundException unused7) {
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                bufferedReader2.close();
            }
            if (fileReader != null) {
                fileReader.close();
            }
            return j;
        } catch (IOException unused8) {
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                bufferedReader2.close();
            }
            if (fileReader != null) {
                fileReader.close();
            }
            return j;
        } catch (NumberFormatException unused9) {
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                bufferedReader2.close();
            }
            if (fileReader != null) {
                fileReader.close();
            }
            return j;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                    throw th;
                }
            }
            if (fileReader != null) {
                fileReader.close();
            }
            throw th;
        }
        return j;
    }

    static int readNumCores() {
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new FileFilter() { // from class: com.gme.av.sdk.AVClientInfo.1CpuFilter
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    return Pattern.matches("cpu[0-9]", file.getName());
                }
            });
            if (fileArrListFiles == null) {
                return 0;
            }
            return fileArrListFiles.length;
        } catch (Exception unused) {
            return 0;
        }
    }

    static int readCpuArchitecture() throws Throwable {
        if (mProcessorName.contains("ARMv6")) {
            return 2;
        }
        if (Build.CPU_ABI.equalsIgnoreCase("armeabi-v7a")) {
            return 4;
        }
        if (Build.CPU_ABI.equalsIgnoreCase("armeabi")) {
            return 2;
        }
        if (mCpuArchitecture == 7 && mFeature.indexOf("neon") < 0) {
            long maxCpuFreq = getMaxCpuFreq();
            int numCores = getNumCores();
            if (maxCpuFreq < 1100000 || numCores < 2) {
                return 3;
            }
        }
        if (Build.CPU_ABI.equalsIgnoreCase("x86")) {
            return 7;
        }
        int i = mCpuArchitecture;
        if (i == 5) {
            return 1;
        }
        if (i == 6) {
            return 2;
        }
        if (i == 7) {
            return 4;
        }
        if (i == 8) {
            return 5;
        }
        String str = mVendorId;
        if (str != null) {
            return (str.equalsIgnoreCase("AuthenticAMD") || mVendorId.equalsIgnoreCase("GenuineIntel")) ? 7 : 0;
        }
        return 0;
    }

    public static boolean isLowLevelDevice() {
        if (mgNumCores == 0) {
            mgNumCores = getNumCores();
        }
        if (mgMaxCpuFreq == 0) {
            mgMaxCpuFreq = getMaxCpuFreq();
        }
        return mgNumCores <= 1 && mgMaxCpuFreq <= 1025000;
    }

    public static String getDeviceName() {
        return Build.MODEL;
    }

    public static String getDeviceNameForConfigSystem() {
        return Build.MANUFACTURER + "_" + Build.MODEL;
    }

    public static long getMaxCpuFreq() throws Throwable {
        getCpuInfo();
        return mMaxCpuFreq;
    }

    public static int getNumCores() throws Throwable {
        getCpuInfo();
        return mCoreNumber;
    }

    public static int getCpuArchitecture() throws Throwable {
        getCpuInfo();
        return mChip;
    }

    public static String getCPUName() throws Throwable {
        getCpuInfo();
        return mProcessorName;
    }

    public static String getCpuReport() throws Throwable {
        getCpuInfo();
        return "prcs(" + mProcessorName + ") arch(" + mCpuArchitecture + ") hard(" + mHardware + ") chip(" + mChip + ") freq(" + mMaxCpuFreq + ") num(" + mCoreNumber + ")";
    }

    public static String getModelReport() throws Throwable {
        getCpuInfo();
        return "model(" + Build.MODEL + ") Mnfc(" + Build.MANUFACTURER + ") dev(" + Build.VERSION.INCREMENTAL + ") sdk(" + Build.VERSION.SDK_INT + ") gl(" + mOpenGLVersion + ")";
    }

    public static String getOSVersion() {
        return Build.VERSION.RELEASE;
    }

    public static String getAppVersion() {
        return Common.getVersion(m_Context);
    }

    public static int getOsType() {
        try {
            return Build.VERSION.RELEASE.equals("L") ? Constants.WARN_SET_CLIENT_ROLE_TIMEOUT : ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        } catch (Exception unused) {
            return ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        }
    }

    public static String getDeviceIdentifier() {
        try {
            m_Context = GMEJavaInstance.getmActivity();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (AVDeviceHelper.getDeviceIdentifier(m_Context).length() != 0) {
            return AVDeviceHelper.getDeviceIdentifier(m_Context);
        }
        return "UNKOWN";
    }

    public static String getPackageName() {
        try {
            m_Context = GMEJavaInstance.getmActivity();
        } catch (Exception e) {
            e.printStackTrace();
        }
        String str = "UNKOWN";
        if (m_Context == null) {
            QLog.e(TAG, "getPackageName context is null");
        } else {
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) m_Context.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        str = runningAppProcessInfo.processName;
                    }
                }
            }
            QLog.e(TAG, "getPackageName context is not null");
        }
        return str;
    }

    private static void sendBroadcast(String str, String str2) {
        if (m_Context != null) {
            Intent intent = new Intent();
            intent.setAction("com.gme.av.floattipsview.ACTION_UPDATE_TIPS");
            intent.putExtra(str, str2);
            m_Context.sendBroadcast(intent);
        }
    }
}
