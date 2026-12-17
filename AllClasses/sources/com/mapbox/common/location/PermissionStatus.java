package com.mapbox.common.location;

/* loaded from: classes.dex */
public enum PermissionStatus extends Enum<PermissionStatus> {
    private static final /* synthetic */ PermissionStatus[] $VALUES = null;
    public static final PermissionStatus BACKGROUND = null;
    public static final PermissionStatus DENIED = null;
    public static final PermissionStatus FOREGROUND = null;
    public static final PermissionStatus GRANTED = null;
    private String str;

    private static /* synthetic */ PermissionStatus[] $values() {
        return new PermissionStatus[]{DENIED, GRANTED, FOREGROUND, BACKGROUND};
    }

    static {
        DENIED = new PermissionStatus("DENIED", 0, "Denied");
        GRANTED = new PermissionStatus("GRANTED", 1, "Granted");
        FOREGROUND = new PermissionStatus("FOREGROUND", 2, "Foreground");
        BACKGROUND = new PermissionStatus("BACKGROUND", 3, "Background");
        $VALUES = $values();
    }

    PermissionStatus(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static PermissionStatus valueOf(String r12) {
        return (PermissionStatus) Enum.valueOf(PermissionStatus.class, r12);
    }

    public static PermissionStatus[] values() {
        return (PermissionStatus[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
