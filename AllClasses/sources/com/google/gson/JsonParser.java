package com.google.gson;

import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* loaded from: classes.dex */
public final class JsonParser {
    @Deprecated
    public JsonParser() {
    }

    public static JsonElement parseReader(Reader r22) {
        JsonReader r02 = new JsonReader(r22);     // Catch: IOException -> L9 NumberFormatException -> L11 MalformedJsonException -> L13
        JsonElement r23 = parseReader(r02);     // Catch: IOException -> L9 NumberFormatException -> L11 MalformedJsonException -> L13
        if (r23.isJsonNull() == false) goto L5;
    L15:
        return r23;
    L5:
        if (r02.peek() == JsonToken.END_DOCUMENT) goto L15;
        throw new JsonSyntaxException("Did not consume the entire document.");     // Catch: IOException -> L9 NumberFormatException -> L11 MalformedJsonException -> L13
    L13:
        e = e;
    L19:
        throw new JsonSyntaxException(e);
    L9:
        e = move-exception;
        throw new JsonIOException(e);
    L11:
        e = e;
        goto L19
    }

    public static JsonElement parseString(String r12) {
        return parseReader(new StringReader(r12));
    }

    @Deprecated
    public JsonElement parse(String r12) {
        return parseString(r12);
    }

    @Deprecated
    public JsonElement parse(Reader r12) {
        return parseReader(r12);
    }

    @Deprecated
    public JsonElement parse(JsonReader r12) {
        return parseReader(r12);
    }

    public static JsonElement parseReader(JsonReader r52) {
        Strictness r12 = r52.getStrictness();
        if (r12 != Strictness.LEGACY_STRICT) goto L17;
        r52.setStrictness(Strictness.LENIENT);
    L17:
        JsonElement r02 = Streams.parse(r52);     // Catch: Throwable -> L8 Throwable -> L10 StackOverflowError -> L12
        r52.setStrictness(r12);
        return r02;
    L8:
        th = move-exception;
        r52.setStrictness(r12);
        throw th;
    L10:
        e = move-exception;
        throw new JsonParseException("Failed parsing JSON source: " + r52 + " to Json", e);     // Catch: Throwable -> L8
    }
}
