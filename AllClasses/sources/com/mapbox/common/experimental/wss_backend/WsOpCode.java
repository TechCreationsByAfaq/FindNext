package com.mapbox.common.experimental.wss_backend;

/* loaded from: classes.dex */
public enum WsOpCode extends Enum<WsOpCode> {
    private static final /* synthetic */ WsOpCode[] $VALUES = null;
    public static final WsOpCode BINARY = null;
    public static final WsOpCode CLOSE = null;
    public static final WsOpCode CONTINUATION = null;
    public static final WsOpCode PING = null;
    public static final WsOpCode PONG = null;
    public static final WsOpCode TEXT = null;

    private static /* synthetic */ WsOpCode[] $values() {
        return new WsOpCode[]{TEXT, BINARY, CONTINUATION, CLOSE, PING, PONG};
    }

    static {
        TEXT = new WsOpCode("TEXT", 0);
        BINARY = new WsOpCode("BINARY", 1);
        CONTINUATION = new WsOpCode("CONTINUATION", 2);
        CLOSE = new WsOpCode("CLOSE", 3);
        PING = new WsOpCode("PING", 4);
        PONG = new WsOpCode("PONG", 5);
        $VALUES = $values();
    }

    WsOpCode(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static WsOpCode valueOf(String r12) {
        return (WsOpCode) Enum.valueOf(WsOpCode.class, r12);
    }

    public static WsOpCode[] values() {
        return (WsOpCode[]) $VALUES.clone();
    }
}
