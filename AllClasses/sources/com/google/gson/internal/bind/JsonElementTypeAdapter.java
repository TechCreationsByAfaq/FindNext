package com.google.gson.internal.bind;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
class JsonElementTypeAdapter extends TypeAdapter<JsonElement> {
    static final JsonElementTypeAdapter ADAPTER = null;

    /* renamed from: com.google.gson.internal.bind.JsonElementTypeAdapter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$gson$stream$JsonToken = null;

        static {
            int[] r02 = new int[JsonToken.values().length];
            $SwitchMap$com$google$gson$stream$JsonToken = r02;
            r02[JsonToken.BEGIN_ARRAY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BEGIN_OBJECT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.STRING.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NUMBER.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BOOLEAN.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NULL.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    static {
        ADAPTER = new JsonElementTypeAdapter();
    }

    private JsonElementTypeAdapter() {
    }

    private JsonElement readTerminal(JsonReader r32, JsonToken r42) {
        int r02 = AnonymousClass1.$SwitchMap$com$google$gson$stream$JsonToken[r42.ordinal()];
        if (r02 == 3) goto L19;
        if (r02 == 4) goto L17;
        if (r02 == 5) goto L15;
        if (r02 != 6) goto L13;
        r32.nextNull();
        return JsonNull.INSTANCE;
    L13:
        throw new IllegalStateException("Unexpected token: " + r42);
    L15:
        return new JsonPrimitive(Boolean.valueOf(r32.nextBoolean()));
    L17:
        return new JsonPrimitive(new LazilyParsedNumber(r32.nextString()));
    L19:
        return new JsonPrimitive(r32.nextString());
    }

    private JsonElement tryBeginNesting(JsonReader r22, JsonToken r32) {
        int r33 = AnonymousClass1.$SwitchMap$com$google$gson$stream$JsonToken[r32.ordinal()];
        if (r33 != 1) goto L5;
        r22.beginArray();
        return new JsonArray();
    L5:
        if (r33 == 2) goto L8;
        return null;
    L8:
        r22.beginObject();
        return new JsonObject();
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ JsonElement read(JsonReader r12) {
        return read(r12);
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter r12, JsonElement r22) {
        write2(r12, r22);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public JsonElement read(JsonReader r7) {
        if ((r7 instanceof JsonTreeReader) == true) goto L5;
        JsonToken r02 = r7.peek();
        JsonElement r12 = tryBeginNesting(r7, r02);
        if (r12 == null) goto L9;
        ArrayDeque r03 = new ArrayDeque();
    L12:
        if (r7.hasNext() == true) goto L14;
        if ((r12 instanceof JsonArray) == false) goto L32;
        r7.endArray();
    L34:
        if (r03.isEmpty() == true) goto L35;
        r12 = (JsonElement) r03.removeLast();
        goto L12
    L35:
        return r12;
    L32:
        r7.endObject();
        goto L34
    L14:
        if ((r12 instanceof JsonObject) == false) goto L16;
        String r22 = r7.nextName();
    L17:
        JsonToken r32 = r7.peek();
        JsonElement r42 = tryBeginNesting(r7, r32);
        if (r42 == null) goto L20;
        boolean r52 = true;
    L21:
        if (r42 != null) goto L24;
        r42 = readTerminal(r7, r32);
    L24:
        if ((r12 instanceof JsonArray) == false) goto L26;
        ((JsonArray) r12).add(r42);
    L27:
        if (r52 == false) goto L12;
        r03.addLast(r12);
        r12 = r42;
        goto L12
    L26:
        ((JsonObject) r12).add(r22, r42);
        goto L27
    L20:
        r52 = false;
        goto L21
    L16:
        r22 = null;
        goto L17
    L9:
        return readTerminal(r7, r02);
    L5:
        return ((JsonTreeReader) r7).nextJsonElement();
    }

    /* renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(JsonWriter r32, JsonElement r42) {
        if (r42 != null) goto L4;
    L31:
        r32.nullValue();
        return;
    L4:
        if (r42.isJsonNull() == true) goto L31;
        if (r42.isJsonPrimitive() == false) goto L16;
        JsonPrimitive r43 = r42.getAsJsonPrimitive();
        if (r43.isNumber() == false) goto L12;
        r32.value(r43.getAsNumber());
        return;
    L12:
        if (r43.isBoolean() == false) goto L14;
        r32.value(r43.getAsBoolean());
        return;
    L14:
        r32.value(r43.getAsString());
        return;
    L16:
        if (r42.isJsonArray() == false) goto L23;
        r32.beginArray();
        Iterator<JsonElement> r44 = r42.getAsJsonArray().iterator();
    L19:
        if (r44.hasNext() == false) goto L21;
        write2(r32, r44.next());
        goto L19
    L21:
        r32.endArray();
        return;
    L23:
        if (r42.isJsonObject() == false) goto L30;
        r32.beginObject();
        Iterator<Map.Entry<String, JsonElement>> r45 = r42.getAsJsonObject().entrySet().iterator();
    L26:
        if (r45.hasNext() == false) goto L28;
        Map.Entry<String, JsonElement> r02 = r45.next();
        r32.name(r02.getKey());
        write2(r32, r02.getValue());
        goto L26
    L28:
        r32.endObject();
        return;
    L30:
        throw new IllegalArgumentException("Couldn't write " + r42.getClass());
    }
}
