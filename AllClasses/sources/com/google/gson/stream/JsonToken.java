package com.google.gson.stream;

/* loaded from: classes.dex */
public enum JsonToken extends Enum<JsonToken> {
    private static final /* synthetic */ JsonToken[] $VALUES = null;
    public static final JsonToken BEGIN_ARRAY = null;
    public static final JsonToken BEGIN_OBJECT = null;
    public static final JsonToken BOOLEAN = null;
    public static final JsonToken END_ARRAY = null;
    public static final JsonToken END_DOCUMENT = null;
    public static final JsonToken END_OBJECT = null;
    public static final JsonToken NAME = null;
    public static final JsonToken NULL = null;
    public static final JsonToken NUMBER = null;
    public static final JsonToken STRING = null;

    static {
        JsonToken r02 = new JsonToken("BEGIN_ARRAY", 0);
        BEGIN_ARRAY = r02;
        JsonToken r12 = new JsonToken("END_ARRAY", 1);
        END_ARRAY = r12;
        JsonToken r32 = new JsonToken("BEGIN_OBJECT", 2);
        BEGIN_OBJECT = r32;
        JsonToken r52 = new JsonToken("END_OBJECT", 3);
        END_OBJECT = r52;
        JsonToken r7 = new JsonToken("NAME", 4);
        NAME = r7;
        JsonToken r9 = new JsonToken("STRING", 5);
        STRING = r9;
        JsonToken r11 = new JsonToken("NUMBER", 6);
        NUMBER = r11;
        JsonToken r13 = new JsonToken("BOOLEAN", 7);
        BOOLEAN = r13;
        JsonToken r15 = new JsonToken("NULL", 8);
        NULL = r15;
        JsonToken r14 = new JsonToken("END_DOCUMENT", 9);
        END_DOCUMENT = r14;
        $VALUES = new JsonToken[]{r02, r12, r32, r52, r7, r9, r11, r13, r15, r14};
    }

    JsonToken(String r12, int r22) {
    }

    public static JsonToken valueOf(String r12) {
        return (JsonToken) Enum.valueOf(JsonToken.class, r12);
    }

    public static JsonToken[] values() {
        return (JsonToken[]) $VALUES.clone();
    }
}
