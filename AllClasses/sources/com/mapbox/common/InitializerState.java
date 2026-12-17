package com.mapbox.common;

/* loaded from: classes.dex */
public enum InitializerState extends Enum<InitializerState> {
    private static final /* synthetic */ InitializerState[] $VALUES = null;
    public static final InitializerState FAILURE = null;
    public static final InitializerState IN_PROGRESS = null;
    public static final InitializerState SUCCESS = null;

    private static final /* synthetic */ InitializerState[] $values() {
        return new InitializerState[]{IN_PROGRESS, SUCCESS, FAILURE};
    }

    static {
        IN_PROGRESS = new InitializerState("IN_PROGRESS", 0);
        SUCCESS = new InitializerState("SUCCESS", 1);
        FAILURE = new InitializerState("FAILURE", 2);
        $VALUES = $values();
    }

    InitializerState(String r12, int r22) {
    }

    public static InitializerState valueOf(String r12) {
        return (InitializerState) Enum.valueOf(InitializerState.class, r12);
    }

    public static InitializerState[] values() {
        return (InitializerState[]) $VALUES.clone();
    }
}
