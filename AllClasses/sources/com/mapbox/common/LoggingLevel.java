package com.mapbox.common;

/* loaded from: classes.dex */
public enum LoggingLevel extends Enum<LoggingLevel> {
    private static final /* synthetic */ LoggingLevel[] $VALUES = null;
    public static final LoggingLevel DEBUG = null;
    public static final LoggingLevel ERROR = null;
    public static final LoggingLevel INFO = null;
    public static final LoggingLevel WARNING = null;
    private String str;

    private static /* synthetic */ LoggingLevel[] $values() {
        return new LoggingLevel[]{DEBUG, INFO, WARNING, ERROR};
    }

    static {
        DEBUG = new LoggingLevel("DEBUG", 0, "Debug");
        INFO = new LoggingLevel("INFO", 1, "Info");
        WARNING = new LoggingLevel("WARNING", 2, "Warning");
        ERROR = new LoggingLevel("ERROR", 3, "Error");
        $VALUES = $values();
    }

    LoggingLevel(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static LoggingLevel valueOf(String r12) {
        return (LoggingLevel) Enum.valueOf(LoggingLevel.class, r12);
    }

    public static LoggingLevel[] values() {
        return (LoggingLevel[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
