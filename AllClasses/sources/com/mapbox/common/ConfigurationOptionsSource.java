package com.mapbox.common;

/* loaded from: classes.dex */
public enum ConfigurationOptionsSource extends Enum<ConfigurationOptionsSource> {
    private static final /* synthetic */ ConfigurationOptionsSource[] $VALUES = null;
    public static final ConfigurationOptionsSource LOCAL = null;
    public static final ConfigurationOptionsSource SERVER = null;
    private String str;

    private static /* synthetic */ ConfigurationOptionsSource[] $values() {
        return new ConfigurationOptionsSource[]{LOCAL, SERVER};
    }

    static {
        LOCAL = new ConfigurationOptionsSource("LOCAL", 0, "Local");
        SERVER = new ConfigurationOptionsSource("SERVER", 1, "Server");
        $VALUES = $values();
    }

    ConfigurationOptionsSource(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static ConfigurationOptionsSource valueOf(String r12) {
        return (ConfigurationOptionsSource) Enum.valueOf(ConfigurationOptionsSource.class, r12);
    }

    public static ConfigurationOptionsSource[] values() {
        return (ConfigurationOptionsSource[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
