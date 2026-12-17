package com.mapbox.maps;

/* loaded from: classes.dex */
public enum RequestDataSourceType extends Enum<RequestDataSourceType> {
    private static final /* synthetic */ RequestDataSourceType[] $VALUES = null;
    public static final RequestDataSourceType ASSET = null;
    public static final RequestDataSourceType DATABASE = null;
    public static final RequestDataSourceType FILE_SYSTEM = null;
    public static final RequestDataSourceType NETWORK = null;
    public static final RequestDataSourceType RESOURCE_LOADER = null;
    private String str;

    private static /* synthetic */ RequestDataSourceType[] $values() {
        return new RequestDataSourceType[]{ASSET, DATABASE, FILE_SYSTEM, NETWORK, RESOURCE_LOADER};
    }

    static {
        ASSET = new RequestDataSourceType("ASSET", 0, "Asset");
        DATABASE = new RequestDataSourceType("DATABASE", 1, "Database");
        FILE_SYSTEM = new RequestDataSourceType("FILE_SYSTEM", 2, "FileSystem");
        NETWORK = new RequestDataSourceType("NETWORK", 3, "Network");
        RESOURCE_LOADER = new RequestDataSourceType("RESOURCE_LOADER", 4, "ResourceLoader");
        $VALUES = $values();
    }

    RequestDataSourceType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static RequestDataSourceType valueOf(String r12) {
        return (RequestDataSourceType) Enum.valueOf(RequestDataSourceType.class, r12);
    }

    public static RequestDataSourceType[] values() {
        return (RequestDataSourceType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
