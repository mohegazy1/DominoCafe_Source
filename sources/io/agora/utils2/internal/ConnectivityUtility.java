package io.agora.utils2.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.RouteInfo;
import android.net.TransportInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.telephony.TelephonyManager;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public class ConnectivityUtility {
    private static final boolean DEBUG = false;
    public static final String PREFERENCE_ACCESS_NETWORK_PERMISSION_KEY = "rtc_access_network_state_permission";
    public static final String PREFERENCE_CHANGE_NETWORK_PERMISSION_KEY = "rtc_change_network_state_permission";
    private static final String TAG = "ConnectivityUtility";
    private static Method getTransportTypesMethod;
    private BroadcastReceiver connectionRecevier;
    private ConnectivityManager connectivityManager;
    private AgoraNetworkInfo defaultNetworkInfo;
    private SharedPreferences rtcSharedPreferences;
    private TelephonyManager telephonyManager;
    private WifiManager wifiManager;
    private CustomNetworkCallback callback = null;
    private VpnNetworkCallback vpnCallback = null;
    private ConnectivityManager.NetworkCallback cellularNetworkCallback = null;
    private Boolean vpnEnabled = null;
    private Boolean hasChangeNetworkStatePermission = null;
    private Boolean hasAccessNetworkStatePermission = null;
    private HashMap<String, AgoraNetworkInfo> activeNetworkInfoHashMap = new HashMap<>();
    private HashMap<Integer, AgoraNetworkInfo> networkInfoByCategoryHashMap = new HashMap<>();
    private CopyOnWriteArrayList<NetworkListener> networkListeners = new CopyOnWriteArrayList<>();

    /* renamed from: io.agora.utils2.internal.ConnectivityUtility$1, reason: invalid class name */
    class AnonymousClass1 extends BroadcastReceiver {
        AnonymousClass1() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ConnectivityUtility.logD("onReceive: CONNECTIVITY_ACTION + " + intent.getBooleanExtra("FAILOVER_CONNECTION", false) + " EXTRA_NO_CONNECTIVITY " + intent.getBooleanExtra("EXTRA_NO_CONNECTIVITY", false));
            Bundle extras = intent.getExtras();
            if (extras != null) {
                NetworkInfo networkInfo = (NetworkInfo) extras.getParcelable("networkInfo");
                ConnectivityUtility.logD("onReceive:  networkInfo " + networkInfo.toString());
                AgoraNetworkInfo agoraNetworkInfoBuildFromNetworkInfo = AgoraNetworkInfo.buildFromNetworkInfo(networkInfo);
                synchronized (ConnectivityUtility.this.activeNetworkInfoHashMap) {
                    ConnectivityUtility.this.activeNetworkInfoHashMap.put(agoraNetworkInfoBuildFromNetworkInfo.networkInfo.getTypeName(), agoraNetworkInfoBuildFromNetworkInfo);
                }
                Logging.i(ConnectivityUtility.TAG, "Network onReceive " + agoraNetworkInfoBuildFromNetworkInfo.toString());
            }
        }
    }

    public static class AgoraNetworkInfo {
        public String gatewayIp;
        public String interfaceName;
        public String localAddressIpV4;
        public String localAddressIpV6;
        public Network network;
        public NetworkInfo networkInfo;
        public int transportType;
        public int rssi = 0;
        public int signalLevel = 0;
        public int linkSpeed = 0;
        public int frequency = 0;
        public int networkSubtype = 0;
        public int networkType = 0;

        public AgoraNetworkInfo() {
        }

        public AgoraNetworkInfo(Network network, int transportType, String localAddressIpV4, String localAddressIpV6) {
            this.network = network;
            this.transportType = transportType;
            this.localAddressIpV4 = localAddressIpV4;
            this.localAddressIpV6 = localAddressIpV6;
        }

        public static AgoraNetworkInfo buildFromNetwork(ConnectivityManager manager, TelephonyManager telephonyManager, Network network) {
            AgoraNetworkInfo agoraNetworkInfo = new AgoraNetworkInfo();
            agoraNetworkInfo.network = network;
            int transportType = ConnectivityUtility.getTransportType(manager.getNetworkCapabilities(network));
            agoraNetworkInfo.transportType = transportType;
            agoraNetworkInfo.networkType = determineNetworkType(telephonyManager, transportType);
            LinkProperties linkProperties = manager.getLinkProperties(network);
            if (linkProperties != null) {
                agoraNetworkInfo.updateLinkProperties(linkProperties);
            }
            return agoraNetworkInfo;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(9:0|2|(2:4|(2:6|(1:8)(6:9|36|13|(6:16|(3:19|(4:46|24|(1:52)(3:49|28|53)|50)(4:47|23|54|50)|17)|44|29|(2:43|41)(1:40)|14)|38|35))(1:10))(1:11)|12|36|13|(1:14)|38|35) */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0088, code lost:
        
            io.agora.utils2.internal.Logging.e(io.agora.utils2.internal.ConnectivityUtility.TAG, "get inetaddress failed");
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0043 A[Catch: SocketException -> 0x0088, TryCatch #0 {SocketException -> 0x0088, blocks: (B:13:0x0031, B:14:0x003d, B:16:0x0043, B:17:0x0055, B:19:0x005b, B:21:0x0065, B:23:0x0069, B:24:0x0070, B:26:0x0074, B:28:0x0078, B:29:0x007f, B:31:0x0083), top: B:36:0x0031 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static io.agora.utils2.internal.ConnectivityUtility.AgoraNetworkInfo buildFromNetworkInfo(android.net.NetworkInfo r4) {
            /*
                io.agora.utils2.internal.ConnectivityUtility$AgoraNetworkInfo r0 = new io.agora.utils2.internal.ConnectivityUtility$AgoraNetworkInfo
                r0.<init>()
                r0.networkInfo = r4
                int r1 = r4.getSubtype()
                r0.networkSubtype = r1
                int r4 = r4.getType()
                if (r4 == 0) goto L26
                r1 = 1
                if (r4 == r1) goto L22
                r2 = 9
                if (r4 == r2) goto L1c
                r4 = -1
                goto L2f
            L1c:
                r4 = 3
                r0.transportType = r4
                r0.networkType = r1
                goto L31
            L22:
                r0.transportType = r1
                r4 = 2
                goto L2f
            L26:
                r4 = 0
                r0.transportType = r4
                int r4 = r0.networkSubtype
                int r4 = io.agora.utils2.internal.Connectivity.getNetworkTypeFromTelephonyNetworkType(r4)
            L2f:
                r0.networkType = r4
            L31:
                java.util.Enumeration r4 = java.net.NetworkInterface.getNetworkInterfaces()     // Catch: java.net.SocketException -> L88
                java.util.ArrayList r4 = java.util.Collections.list(r4)     // Catch: java.net.SocketException -> L88
                java.util.Iterator r4 = r4.iterator()     // Catch: java.net.SocketException -> L88
            L3d:
                boolean r1 = r4.hasNext()     // Catch: java.net.SocketException -> L88
                if (r1 == 0) goto L91
                java.lang.Object r1 = r4.next()     // Catch: java.net.SocketException -> L88
                java.net.NetworkInterface r1 = (java.net.NetworkInterface) r1     // Catch: java.net.SocketException -> L88
                java.util.Enumeration r1 = r1.getInetAddresses()     // Catch: java.net.SocketException -> L88
                java.util.ArrayList r1 = java.util.Collections.list(r1)     // Catch: java.net.SocketException -> L88
                java.util.Iterator r1 = r1.iterator()     // Catch: java.net.SocketException -> L88
            L55:
                boolean r2 = r1.hasNext()     // Catch: java.net.SocketException -> L88
                if (r2 == 0) goto L7f
                java.lang.Object r2 = r1.next()     // Catch: java.net.SocketException -> L88
                java.net.InetAddress r2 = (java.net.InetAddress) r2     // Catch: java.net.SocketException -> L88
                java.lang.String r3 = r0.localAddressIpV4     // Catch: java.net.SocketException -> L88
                if (r3 != 0) goto L70
                boolean r3 = r2 instanceof java.net.Inet4Address     // Catch: java.net.SocketException -> L88
                if (r3 == 0) goto L70
                java.lang.String r2 = r2.getHostAddress()     // Catch: java.net.SocketException -> L88
                r0.localAddressIpV4 = r2     // Catch: java.net.SocketException -> L88
                goto L55
            L70:
                java.lang.String r3 = r0.localAddressIpV6     // Catch: java.net.SocketException -> L88
                if (r3 != 0) goto L55
                boolean r3 = r2 instanceof java.net.Inet6Address     // Catch: java.net.SocketException -> L88
                if (r3 == 0) goto L55
                java.lang.String r2 = r2.getHostAddress()     // Catch: java.net.SocketException -> L88
                r0.localAddressIpV6 = r2     // Catch: java.net.SocketException -> L88
                goto L55
            L7f:
                java.lang.String r1 = r0.localAddressIpV4     // Catch: java.net.SocketException -> L88
                if (r1 == 0) goto L3d
                java.lang.String r1 = r0.localAddressIpV6     // Catch: java.net.SocketException -> L88
                if (r1 == 0) goto L3d
                goto L91
            L88:
                java.lang.String r4 = io.agora.utils2.internal.ConnectivityUtility.access$000()
                java.lang.String r1 = "get inetaddress failed"
                io.agora.utils2.internal.Logging.e(r4, r1)
            L91:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.utils2.internal.ConnectivityUtility.AgoraNetworkInfo.buildFromNetworkInfo(android.net.NetworkInfo):io.agora.utils2.internal.ConnectivityUtility$AgoraNetworkInfo");
        }

        public static int determineNetworkType(TelephonyManager telephonyManager, int transportType) {
            if (transportType != 0) {
                if (transportType != 1) {
                    return transportType != 3 ? -1 : 1;
                }
                return 2;
            }
            try {
                int networkType = telephonyManager.getNetworkType();
                if (networkType == 0) {
                    Logging.e(ConnectivityUtility.TAG, "seems app has no permission to get network type, use LTE as default");
                    networkType = 13;
                }
                return Connectivity.getNetworkTypeFromTelephonyNetworkType(networkType);
            } catch (Exception e) {
                Logging.e(ConnectivityUtility.TAG, "Failed to get cellular network type", e);
                return -1;
            }
        }

        public String toString() {
            return "AgoraNetworkInfo{network=" + this.network + ", networkInfo=" + this.networkInfo + ", transportType=" + this.transportType + ", localAddressIpV4='" + this.localAddressIpV4 + "', localAddressIpV6='" + this.localAddressIpV6 + "', rssi=" + this.rssi + ", signalLevel=" + this.signalLevel + ", linkSpeed=" + this.linkSpeed + ", frequency=" + this.frequency + ", networkSubtype=" + this.networkSubtype + ", networkType=" + this.networkType + ", interfaceName='" + this.interfaceName + "', gatewayIp='" + this.gatewayIp + "'}";
        }

        public void updateLinkProperties(LinkProperties properties) {
            if (properties == null) {
                return;
            }
            List<LinkAddress> linkAddresses = properties.getLinkAddresses();
            if (linkAddresses != null) {
                Iterator<LinkAddress> it = linkAddresses.iterator();
                while (it.hasNext()) {
                    InetAddress address = it.next().getAddress();
                    if (address != null) {
                        if (this.localAddressIpV4 == null && (address instanceof Inet4Address)) {
                            this.localAddressIpV4 = address.getHostAddress();
                        } else if (this.localAddressIpV6 == null && (address instanceof Inet6Address)) {
                            this.localAddressIpV6 = address.getHostAddress();
                        }
                    }
                }
            }
            List<RouteInfo> routes = properties.getRoutes();
            if (routes != null && !routes.isEmpty() && routes.get(0).getGateway() != null) {
                this.gatewayIp = routes.get(0).getGateway().getHostAddress();
            }
            this.interfaceName = properties.getInterfaceName();
        }

        public void updateNetworkCapabilities(NetworkCapabilities capabilities, WifiInfo wifiInfo) {
            if (this.transportType == 1) {
                if (Build.VERSION.SDK_INT < 29) {
                    if (wifiInfo != null) {
                        updateWifiInfo(wifiInfo);
                    }
                } else {
                    TransportInfo transportInfo = capabilities.getTransportInfo();
                    if (transportInfo instanceof WifiInfo) {
                        updateWifiInfo((WifiInfo) transportInfo);
                    }
                }
            }
        }

        public void updateWifiInfo(WifiInfo info) {
            int i;
            ConnectivityUtility.logD("updateWifiInfo");
            if (info != null) {
                this.rssi = info.getRssi();
                this.linkSpeed = info.getLinkSpeed();
                int frequency = info.getFrequency();
                this.frequency = frequency;
                if (frequency < 5000) {
                    i = frequency >= 2400 ? 100 : 101;
                    this.signalLevel = WifiManager.calculateSignalLevel(this.rssi, 5);
                    ConnectivityUtility.logD(String.format("updateWifiInfo: rssi=%d linkSpeed=%d frequency=%d networkSubtype=%d signalLevel=%d", Integer.valueOf(this.rssi), Integer.valueOf(this.linkSpeed), Integer.valueOf(this.frequency), Integer.valueOf(this.networkSubtype), Integer.valueOf(this.signalLevel)));
                }
                this.networkSubtype = i;
                this.signalLevel = WifiManager.calculateSignalLevel(this.rssi, 5);
                ConnectivityUtility.logD(String.format("updateWifiInfo: rssi=%d linkSpeed=%d frequency=%d networkSubtype=%d signalLevel=%d", Integer.valueOf(this.rssi), Integer.valueOf(this.linkSpeed), Integer.valueOf(this.frequency), Integer.valueOf(this.networkSubtype), Integer.valueOf(this.signalLevel)));
            }
        }
    }

    public interface CellularNetworkChangeListener {
        void onCellularNetworkChanged(int networkType);
    }

    public class CustomNetworkCallback extends ConnectivityManager.NetworkCallback {
        public CustomNetworkCallback() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            ConnectivityUtility.logD("onAvailable: " + ConnectivityUtility.this.getNetworkDescription(network));
            AgoraNetworkInfo agoraNetworkInfoBuildFromNetwork = AgoraNetworkInfo.buildFromNetwork(ConnectivityUtility.this.connectivityManager, ConnectivityUtility.this.telephonyManager, network);
            synchronized (ConnectivityUtility.this.activeNetworkInfoHashMap) {
                if (!ConnectivityUtility.this.activeNetworkInfoHashMap.containsKey(network.toString())) {
                    ConnectivityUtility.this.activeNetworkInfoHashMap.put(network.toString(), agoraNetworkInfoBuildFromNetwork);
                }
                if (ConnectivityUtility.this.defaultNetworkInfo == null || agoraNetworkInfoBuildFromNetwork.transportType == 1) {
                    ConnectivityUtility.this.defaultNetworkInfo = agoraNetworkInfoBuildFromNetwork;
                }
            }
            Logging.i(ConnectivityUtility.TAG, "Network onAvailable: " + agoraNetworkInfoBuildFromNetwork.toString());
            synchronized (ConnectivityUtility.this.networkListeners) {
                Iterator it = ConnectivityUtility.this.networkListeners.iterator();
                while (it.hasNext()) {
                    NetworkListener networkListener = (NetworkListener) it.next();
                    Logging.i(ConnectivityUtility.TAG, "Network onDefaultNetworkChanged: " + ConnectivityUtility.this.defaultNetworkInfo.toString());
                    networkListener.onDefaultNetworkChanged();
                }
            }
            synchronized (ConnectivityUtility.this.networkInfoByCategoryHashMap) {
                ConnectivityUtility.this.networkInfoByCategoryHashMap.put(Integer.valueOf(agoraNetworkInfoBuildFromNetwork.transportType), agoraNetworkInfoBuildFromNetwork);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            super.onCapabilitiesChanged(network, networkCapabilities);
            ConnectivityUtility.logD("onCapabilitiesChanged: " + networkCapabilities.toString());
            synchronized (ConnectivityUtility.this.activeNetworkInfoHashMap) {
                if (ConnectivityUtility.this.activeNetworkInfoHashMap.containsKey(network.toString())) {
                    ((AgoraNetworkInfo) ConnectivityUtility.this.activeNetworkInfoHashMap.get(network.toString())).updateNetworkCapabilities(networkCapabilities, null);
                }
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            super.onLinkPropertiesChanged(network, linkProperties);
            ConnectivityUtility.logD("onLinkPropertiesChanged: " + network.toString() + " properties " + linkProperties.toString());
            synchronized (ConnectivityUtility.this.activeNetworkInfoHashMap) {
                if (ConnectivityUtility.this.activeNetworkInfoHashMap.containsKey(network.toString())) {
                    ((AgoraNetworkInfo) ConnectivityUtility.this.activeNetworkInfoHashMap.get(network.toString())).updateLinkProperties(linkProperties);
                }
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            AgoraNetworkInfo agoraNetworkInfo;
            AgoraNetworkInfo agoraNetworkInfo2;
            super.onLost(network);
            Logging.i(ConnectivityUtility.TAG, "Network onLost: " + ConnectivityUtility.this.getNetworkDescription(network));
            synchronized (ConnectivityUtility.this.activeNetworkInfoHashMap) {
                if (ConnectivityUtility.this.activeNetworkInfoHashMap.containsKey(network.toString())) {
                    agoraNetworkInfo = (AgoraNetworkInfo) ConnectivityUtility.this.activeNetworkInfoHashMap.get(network.toString());
                    ConnectivityUtility.this.activeNetworkInfoHashMap.remove(network.toString());
                    Logging.i(ConnectivityUtility.TAG, "Network onLost: " + agoraNetworkInfo.toString());
                } else {
                    agoraNetworkInfo = null;
                }
                agoraNetworkInfo2 = ConnectivityUtility.this.activeNetworkInfoHashMap.size() > 0 ? (AgoraNetworkInfo) ConnectivityUtility.this.activeNetworkInfoHashMap.values().iterator().next() : null;
            }
            if ((ConnectivityUtility.this.defaultNetworkInfo != null && (agoraNetworkInfo2 == null || ConnectivityUtility.this.defaultNetworkInfo.transportType != agoraNetworkInfo2.transportType)) || (ConnectivityUtility.this.defaultNetworkInfo == null && agoraNetworkInfo2 != null)) {
                ConnectivityUtility.this.defaultNetworkInfo = agoraNetworkInfo2;
                synchronized (ConnectivityUtility.this.networkListeners) {
                    String str = ConnectivityUtility.TAG;
                    StringBuilder sb = new StringBuilder("Network onDefaultNetworkChanged: ");
                    sb.append(ConnectivityUtility.this.defaultNetworkInfo != null ? ConnectivityUtility.this.defaultNetworkInfo.toString() : "null");
                    Logging.i(str, sb.toString());
                    Iterator it = ConnectivityUtility.this.networkListeners.iterator();
                    while (it.hasNext()) {
                        ((NetworkListener) it.next()).onDefaultNetworkChanged();
                    }
                }
            }
            if (agoraNetworkInfo == null || agoraNetworkInfo.transportType == 0) {
                return;
            }
            synchronized (ConnectivityUtility.this.networkInfoByCategoryHashMap) {
                if (ConnectivityUtility.this.networkInfoByCategoryHashMap.containsKey(Integer.valueOf(agoraNetworkInfo.transportType))) {
                    ConnectivityUtility.this.networkInfoByCategoryHashMap.remove(Integer.valueOf(agoraNetworkInfo.transportType));
                }
            }
        }
    }

    public interface NetworkListener {
        void onDefaultNetworkChanged();
    }

    public class VpnNetworkCallback extends ConnectivityManager.NetworkCallback {
        public VpnNetworkCallback() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            NetworkCapabilities networkCapabilities = ConnectivityUtility.this.connectivityManager.getNetworkCapabilities(network);
            ConnectivityUtility.this.vpnEnabled = Boolean.valueOf(networkCapabilities == null ? false : networkCapabilities.hasTransport(4));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            ConnectivityUtility.this.vpnEnabled = false;
        }
    }

    public ConnectivityUtility(Context context) {
        initialize(context);
    }

    private boolean checkPermission(Context context, Boolean permission, String permissionKey, String premission) {
        if (permission == null) {
            if (this.rtcSharedPreferences.contains(permissionKey)) {
                permission = Boolean.valueOf(this.rtcSharedPreferences.getBoolean(permissionKey, false));
            } else {
                boolean z = context.checkPermission(premission, Process.myPid(), Process.myUid()) == 0;
                permission = Boolean.valueOf(z);
                SharedPreferences.Editor editorEdit = this.rtcSharedPreferences.edit();
                permission.getClass();
                editorEdit.putBoolean(permissionKey, z);
                editorEdit.apply();
            }
        }
        return permission.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getNetworkDescription(Network network) {
        NetworkCapabilities networkCapabilities = this.connectivityManager.getNetworkCapabilities(network);
        if (networkCapabilities == null) {
            return "id:" + network.toString();
        }
        return "id:" + network.toString() + " capabilities:" + networkCapabilities.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getTransportType(NetworkCapabilities capabilities) {
        String str;
        String str2;
        if (capabilities == null) {
            str = TAG;
            str2 = "NetworkCapabilities is null, returning TRANSPORT_WIFI by default";
        } else {
            int[] iArr = {3, 1, 0};
            for (int i = 0; i < 3; i++) {
                int i2 = iArr[i];
                if (capabilities.hasTransport(i2)) {
                    return i2;
                }
            }
            str = TAG;
            str2 = "No transport type found, returning TRANSPORT_WIFI by default";
        }
        Logging.e(str, str2);
        return 1;
    }

    private void initialize(Context context) {
        String str;
        String str2;
        if (context == null) {
            return;
        }
        this.connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.telephonyManager = (TelephonyManager) context.getSystemService("phone");
        this.rtcSharedPreferences = context.getSharedPreferences("shengwang_rtc_sdk", 0);
        this.wifiManager = (WifiManager) context.getSystemService("wifi");
        if (!checkAccessNetworkStatePermission(context)) {
            str = TAG;
            str2 = "startMonitor has no ACCESS_NETWORK_STATE permission";
        } else {
            if (this.telephonyManager != null && this.connectivityManager != null && this.wifiManager != null) {
                this.rtcSharedPreferences = context.getSharedPreferences("shengwang_rtc_sdk", 0);
                if (Build.VERSION.SDK_INT >= 23) {
                    updateNetworkInfo(this.connectivityManager.getActiveNetwork());
                    return;
                }
                NetworkInfo activeNetworkInfo = this.connectivityManager.getActiveNetworkInfo();
                logD("startMonitor: active networkInfo is " + activeNetworkInfo);
                if (activeNetworkInfo != null) {
                    AgoraNetworkInfo agoraNetworkInfoBuildFromNetworkInfo = AgoraNetworkInfo.buildFromNetworkInfo(activeNetworkInfo);
                    synchronized (this.activeNetworkInfoHashMap) {
                        logD("startMonitor:  put active network to map " + activeNetworkInfo.toString());
                        this.activeNetworkInfoHashMap.put(agoraNetworkInfoBuildFromNetworkInfo.networkInfo.getTypeName(), agoraNetworkInfoBuildFromNetworkInfo);
                    }
                    synchronized (this.networkInfoByCategoryHashMap) {
                        this.networkInfoByCategoryHashMap.put(Integer.valueOf(agoraNetworkInfoBuildFromNetworkInfo.transportType), agoraNetworkInfoBuildFromNetworkInfo);
                    }
                    this.defaultNetworkInfo = agoraNetworkInfoBuildFromNetworkInfo;
                    return;
                }
                return;
            }
            str = TAG;
            str2 = "startMonitor get system service failed";
        }
        Logging.e(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logD(String message) {
    }

    private void updateNetworkInfo(Network network) {
        AgoraNetworkInfo agoraNetworkInfoBuildFromNetwork;
        if (network == null || (agoraNetworkInfoBuildFromNetwork = AgoraNetworkInfo.buildFromNetwork(this.connectivityManager, this.telephonyManager, network)) == null) {
            return;
        }
        agoraNetworkInfoBuildFromNetwork.networkType = AgoraNetworkInfo.determineNetworkType(this.telephonyManager, agoraNetworkInfoBuildFromNetwork.transportType);
        updateNetworkMaps(network, agoraNetworkInfoBuildFromNetwork);
        if (agoraNetworkInfoBuildFromNetwork.transportType == 1) {
            updateWifiCapabilities(network, agoraNetworkInfoBuildFromNetwork);
        }
        this.defaultNetworkInfo = agoraNetworkInfoBuildFromNetwork;
    }

    private void updateNetworkMaps(Network network, AgoraNetworkInfo info) {
        synchronized (this.activeNetworkInfoHashMap) {
            logD("startMonitor: put active network to map " + network.toString());
            this.activeNetworkInfoHashMap.put(network.toString(), info);
        }
        synchronized (this.networkInfoByCategoryHashMap) {
            this.networkInfoByCategoryHashMap.put(Integer.valueOf(info.transportType), info);
        }
    }

    private void updateWifiCapabilities(Network network, AgoraNetworkInfo info) {
        NetworkCapabilities networkCapabilities = this.connectivityManager.getNetworkCapabilities(network);
        if (networkCapabilities != null && Build.VERSION.SDK_INT >= 29) {
            TransportInfo transportInfo = networkCapabilities.getTransportInfo();
            if (transportInfo instanceof WifiInfo) {
                info.updateWifiInfo((WifiInfo) transportInfo);
            }
        }
    }

    public void addNetworkListener(NetworkListener listener) {
        if (listener != null) {
            this.networkListeners.addIfAbsent(listener);
        }
    }

    public boolean checkAccessNetworkStatePermission(Context context) {
        return checkPermission(context, this.hasAccessNetworkStatePermission, PREFERENCE_ACCESS_NETWORK_PERMISSION_KEY, "android.permission.ACCESS_NETWORK_STATE");
    }

    public boolean checkChangeNetworkStatePermission(Context context) {
        return checkPermission(context, this.hasChangeNetworkStatePermission, PREFERENCE_CHANGE_NETWORK_PERMISSION_KEY, "android.permission.CHANGE_NETWORK_STATE");
    }

    public List<AgoraNetworkInfo> getCurrentActiveInfo() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.activeNetworkInfoHashMap) {
            arrayList.addAll(this.activeNetworkInfoHashMap.values());
        }
        logD("getCurrentActiveInfo: " + arrayList.toString());
        return arrayList;
    }

    public int getNetworkType() {
        int i;
        synchronized (this.activeNetworkInfoHashMap) {
            AgoraNetworkInfo agoraNetworkInfo = this.defaultNetworkInfo;
            i = agoraNetworkInfo != null ? agoraNetworkInfo.networkType : 0;
        }
        return i;
    }

    public boolean isVpnEnabled() {
        Boolean bool = this.vpnEnabled;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zHasTransport = false;
        if (Build.VERSION.SDK_INT >= 23) {
            NetworkCapabilities networkCapabilities = this.connectivityManager.getNetworkCapabilities(this.connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                zHasTransport = networkCapabilities.hasTransport(4);
            }
        } else {
            NetworkInfo networkInfo = this.connectivityManager.getNetworkInfo(17);
            if (networkInfo != null && networkInfo.isConnected()) {
                zHasTransport = true;
            }
        }
        this.vpnEnabled = Boolean.valueOf(zHasTransport);
        return this.vpnEnabled.booleanValue();
    }

    public void removeNetworkListener(NetworkListener listener) {
        if (listener != null) {
            this.networkListeners.remove(listener);
        }
    }

    public void requestCellularNetwork() {
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addTransportType(0);
        builder.addCapability(12);
        if (this.cellularNetworkCallback == null) {
            this.cellularNetworkCallback = new ConnectivityManager.NetworkCallback() { // from class: io.agora.utils2.internal.ConnectivityUtility.2
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    super.onAvailable(network);
                }
            };
        }
        this.connectivityManager.requestNetwork(builder.build(), this.cellularNetworkCallback);
    }

    public void startMonitor(Context context) {
        logD("startMonitor: ");
        if (this.connectivityManager == null || this.wifiManager == null || this.telephonyManager == null) {
            return;
        }
        if (this.callback == null) {
            this.callback = new CustomNetworkCallback();
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addCapability(12);
            this.connectivityManager.registerNetworkCallback(builder.build(), this.callback);
        }
        if (this.vpnCallback == null) {
            NetworkRequest.Builder builder2 = new NetworkRequest.Builder();
            builder2.addTransportType(4);
            builder2.removeCapability(15);
            this.vpnCallback = new VpnNetworkCallback();
            this.connectivityManager.registerNetworkCallback(builder2.build(), this.vpnCallback);
        }
    }

    public void stopMonitor(Context context) {
        if (Build.VERSION.SDK_INT <= 21) {
            BroadcastReceiver broadcastReceiver = this.connectionRecevier;
            if (broadcastReceiver != null) {
                try {
                    context.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException e) {
                    Logging.e(TAG, "Failed to unregister receiver", e);
                }
                this.connectionRecevier = null;
            }
        } else if (this.connectivityManager != null) {
            try {
                if (this.callback != null) {
                    logD("stopMonitor: unregisterNetworkCallback callback");
                    this.connectivityManager.unregisterNetworkCallback(this.callback);
                    this.callback = null;
                }
                if (this.cellularNetworkCallback != null) {
                    logD("stopMonitor: unregisterNetworkCallback cellularNetworkCallback");
                    this.connectivityManager.unregisterNetworkCallback(this.cellularNetworkCallback);
                    this.cellularNetworkCallback = null;
                }
                if (this.vpnCallback != null) {
                    logD("stopMonitor: unregisterNetworkCallback vpnCallback");
                    this.connectivityManager.unregisterNetworkCallback(this.vpnCallback);
                    this.vpnCallback = null;
                }
            } catch (IllegalArgumentException e2) {
                Logging.e(TAG, "Failed to unregister network callbacks", e2);
            }
        }
        synchronized (this.activeNetworkInfoHashMap) {
            this.activeNetworkInfoHashMap.clear();
        }
        synchronized (this.networkInfoByCategoryHashMap) {
            this.networkInfoByCategoryHashMap.clear();
        }
    }
}
