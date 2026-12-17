package com.mapbox.maps;

/* loaded from: classes.dex */
public enum RequestPriorityType extends Enum<RequestPriorityType> {
    private static final /* synthetic */ RequestPriorityType[] $VALUES = null;
    public static final RequestPriorityType LOW = null;
    public static final RequestPriorityType REGULAR = null;
    private String str;

    private static /* synthetic */ RequestPriorityType[] $values() {
        return new RequestPriorityType[]{REGULAR, LOW};
    }

    static {
        REGULAR = new RequestPriorityType("REGULAR", 0, "Regular");
        LOW = new RequestPriorityType("LOW", 1, "Low");
        $VALUES = $values();
    }

    RequestPriorityType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static RequestPriorityType valueOf(String r12) {
        return (RequestPriorityType) Enum.valueOf(RequestPriorityType.class, r12);
    }

    public static RequestPriorityType[] values() {
        return (RequestPriorityType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
