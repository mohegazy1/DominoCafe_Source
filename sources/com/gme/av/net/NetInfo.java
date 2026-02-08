package com.gme.av.net;

import com.facebook.internal.security.CertificateUtil;
import com.gme.av.utils.QLog;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class NetInfo {
    private static final int MAX_TRACE_COUNT = 30;
    private static final String PING_FROM = "from";
    private static final String PING_PAREN_THESE_CLOSE = ")";
    private static final String PING_PAREN_THESE_OPEN = "(";
    private static final String tagString = "NetInfo";

    private NetInfo() {
    }

    public static boolean isNullOrEmpty(String str) {
        return str == null || str.length() == 0;
    }

    public static List<String> getDNSServers() throws InterruptedException, IOException {
        int iIndexOf;
        int iIndexOf2;
        ArrayList arrayList = new ArrayList();
        try {
            Process processExec = Runtime.getRuntime().exec("/system/bin/getprop");
            InputStreamReader inputStreamReader = new InputStreamReader(processExec.getInputStream());
            LineNumberReader lineNumberReader = new LineNumberReader(inputStreamReader);
            while (true) {
                try {
                    processExec.waitFor();
                    break;
                } catch (InterruptedException e) {
                    QLog.e("GMENetDiagnoseHelper|DoSSONetDiagno", e.toString());
                }
            }
            int i = 0;
            while (true) {
                String line = lineNumberReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.startsWith("[net.dns1]") || line.startsWith("[net.dns2]")) {
                    int iIndexOf3 = line.indexOf(58);
                    if (iIndexOf3 > 0 && (iIndexOf2 = line.indexOf(93, iIndexOf3)) > (iIndexOf = line.indexOf(91, iIndexOf3))) {
                        String strSubstring = line.substring(iIndexOf + 1, iIndexOf2);
                        if (!isNullOrEmpty(strSubstring)) {
                            arrayList.add(strSubstring);
                        }
                        i++;
                        if (i >= 2) {
                            break;
                        }
                    }
                }
            }
            lineNumberReader.close();
            inputStreamReader.close();
            return arrayList;
        } catch (IOException e2) {
            QLog.e(tagString, e2.toString());
            return null;
        }
    }

    public static void tracerout(String str, ArrayList<String> arrayList) throws InterruptedException, IOException {
        for (int i = 1; i <= 30; i++) {
            long[] jArr = new long[3];
            jArr[0] = -1;
            jArr[1] = -1;
            jArr[2] = -1;
            String str2 = null;
            for (int i2 = 0; i2 < 3; i2++) {
                String str3 = String.format("/system/bin/ping -i 0.2 -c 1 -s 0 -t %d -W 3 %s", Integer.valueOf(i), str);
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strDoDetect = doDetect(str3);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (strDoDetect != null) {
                    jArr[i2] = jCurrentTimeMillis2 - jCurrentTimeMillis;
                    str2 = strDoDetect;
                }
            }
            if (jArr[0] + jArr[1] + jArr[2] == -3 || isNullOrEmpty(str2)) {
                arrayList.add(String.format("trace   ttl:#%2d            **********", Integer.valueOf(i)));
            } else {
                String strReplace = str2.replace(" ", "");
                String str4 = String.format("trace   ttl:#%2d  %20s cost:   ", Integer.valueOf(i), strReplace);
                for (int i3 = 0; i3 < 3; i3++) {
                    long j = jArr[i3];
                    if (j == -1) {
                        str4 = str4 + "   *    ";
                    } else if (j <= 1) {
                        str4 = str4 + "  <1  ms ";
                    } else {
                        str4 = str4 + "  " + jArr[i3] + "ms  ";
                    }
                }
                arrayList.add(str4);
                if (strReplace.equals(str)) {
                    return;
                }
            }
        }
    }

    private static String doDetect(String str) throws InterruptedException, IOException {
        try {
            Process processExec = Runtime.getRuntime().exec(str);
            InputStreamReader inputStreamReader = new InputStreamReader(processExec.getInputStream());
            LineNumberReader lineNumberReader = new LineNumberReader(inputStreamReader);
            while (true) {
                try {
                    processExec.waitFor();
                    break;
                } catch (InterruptedException e) {
                    QLog.e(tagString, e.toString());
                }
            }
            String ip = null;
            while (true) {
                String line = lineNumberReader.readLine();
                if (line != null) {
                    String lowerCase = line.toLowerCase();
                    if (lowerCase.contains("from")) {
                        ip = parseIp(lowerCase);
                    }
                } else {
                    lineNumberReader.close();
                    inputStreamReader.close();
                    return ip;
                }
            }
        } catch (IOException e2) {
            QLog.e("GMENetDiagnoseHelper|GenTraceResult:", e2.toString());
            return null;
        }
    }

    private static String parseIp(String str) {
        int iIndexOf;
        String lowerCase = str.toLowerCase();
        try {
            if (!lowerCase.contains("from")) {
                return null;
            }
            String strSubstring = lowerCase.substring(lowerCase.indexOf("from") + 5);
            if (strSubstring.contains(PING_PAREN_THESE_OPEN)) {
                return strSubstring.substring(strSubstring.indexOf(PING_PAREN_THESE_OPEN) + 1, strSubstring.indexOf(PING_PAREN_THESE_CLOSE));
            }
            if (strSubstring.contains(CertificateUtil.DELIMITER)) {
                iIndexOf = strSubstring.indexOf(CertificateUtil.DELIMITER);
            } else {
                iIndexOf = strSubstring.indexOf(" ");
            }
            return strSubstring.substring(0, iIndexOf);
        } catch (Exception unused) {
            return "parseIp error";
        }
    }
}
