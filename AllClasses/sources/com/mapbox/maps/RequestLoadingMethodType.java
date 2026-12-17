package com.mapbox.maps;

/* loaded from: classes.dex */
public enum RequestLoadingMethodType extends Enum<RequestLoadingMethodType> {
    private static final /* synthetic */ RequestLoadingMethodType[] $VALUES = null;
    public static final RequestLoadingMethodType CACHE = null;
    public static final RequestLoadingMethodType NETWORK = null;
    private String str;

    private static /* synthetic */ RequestLoadingMethodType[] $values() {
        return new RequestLoadingMethodType[]{NETWORK, CACHE};
    }

    static {
        NETWORK = new RequestLoadingMethodType("NETWORK", 0, "Network");
        CACHE = new RequestLoadingMethodType("CACHE", 1, "Cache");
        $VALUES = $values();
    }

    RequestLoadingMethodType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static RequestLoadingMethodType valueOf(String r12) {
        return (RequestLoadingMethodType) Enum.valueOf(RequestLoadingMethodType.class, r12);
    }

    public static RequestLoadingMethodType[] values() {
        return (RequestLoadingMethodType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
