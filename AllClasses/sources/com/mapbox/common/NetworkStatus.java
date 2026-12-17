package com.mapbox.common;

/* loaded from: classes.dex */
public enum NetworkStatus extends Enum<NetworkStatus> {
    private static final /* synthetic */ NetworkStatus[] $VALUES = null;
    public static final NetworkStatus NOT_REACHABLE = null;
    public static final NetworkStatus REACHABLE_VIA_ETHERNET = null;
    public static final NetworkStatus REACHABLE_VIA_WI_FI = null;
    public static final NetworkStatus REACHABLE_VIA_WWAN = null;
    private String str;

    private static /* synthetic */ NetworkStatus[] $values() {
        return new NetworkStatus[]{NOT_REACHABLE, REACHABLE_VIA_WI_FI, REACHABLE_VIA_ETHERNET, REACHABLE_VIA_WWAN};
    }

    static {
        NOT_REACHABLE = new NetworkStatus("NOT_REACHABLE", 0, "NotReachable");
        REACHABLE_VIA_WI_FI = new NetworkStatus("REACHABLE_VIA_WI_FI", 1, "ReachableViaWiFi");
        REACHABLE_VIA_ETHERNET = new NetworkStatus("REACHABLE_VIA_ETHERNET", 2, "ReachableViaEthernet");
        REACHABLE_VIA_WWAN = new NetworkStatus("REACHABLE_VIA_WWAN", 3, "ReachableViaWWAN");
        $VALUES = $values();
    }

    NetworkStatus(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static NetworkStatus valueOf(String r12) {
        return (NetworkStatus) Enum.valueOf(NetworkStatus.class, r12);
    }

    public static NetworkStatus[] values() {
        return (NetworkStatus[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
