package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.ToNumberPolicy;
import com.google.gson.ToNumberStrategy;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ObjectTypeAdapter extends TypeAdapter<Object> {
    private static final TypeAdapterFactory DOUBLE_FACTORY = null;
    private final Gson gson;
    private final ToNumberStrategy toNumberStrategy;

    /* renamed from: com.google.gson.internal.bind.ObjectTypeAdapter$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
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
        DOUBLE_FACTORY = newFactory(ToNumberPolicy.DOUBLE);
    }

    public /* synthetic */ ObjectTypeAdapter(Gson r12, ToNumberStrategy r22, AnonymousClass1 r32) {
        this(r12, r22);
    }

    public static TypeAdapterFactory getFactory(ToNumberStrategy r12) {
        if (r12 != ToNumberPolicy.DOUBLE) goto L7;
        return DOUBLE_FACTORY;
    L7:
        return newFactory(r12);
    }

    private static TypeAdapterFactory newFactory(final ToNumberStrategy r12) {
        return new AnonymousClass1(r12);
    }

    private Object readTerminal(JsonReader r32, JsonToken r42) {
        int r02 = AnonymousClass2.$SwitchMap$com$google$gson$stream$JsonToken[r42.ordinal()];
        if (r02 == 3) goto L19;
        if (r02 == 4) goto L17;
        if (r02 == 5) goto L15;
        if (r02 != 6) goto L13;
        r32.nextNull();
        return null;
    L13:
        throw new IllegalStateException("Unexpected token: " + r42);
    L15:
        return Boolean.valueOf(r32.nextBoolean());
    L17:
        return this.toNumberStrategy.readNumber(r32);
    L19:
        return r32.nextString();
    }

    private Object tryBeginNesting(JsonReader r22, JsonToken r32) {
        int r33 = AnonymousClass2.$SwitchMap$com$google$gson$stream$JsonToken[r32.ordinal()];
        if (r33 != 1) goto L5;
        r22.beginArray();
        return new ArrayList();
    L5:
        if (r33 == 2) goto L8;
        return null;
    L8:
        r22.beginObject();
        return new LinkedTreeMap();
    }

    @Override // com.google.gson.TypeAdapter
    public Object read(JsonReader r7) {
        JsonToken r02 = r7.peek();
        Object r12 = tryBeginNesting(r7, r02);
        if (r12 == null) goto L5;
        ArrayDeque r03 = new ArrayDeque();
    L8:
        if (r7.hasNext() == true) goto L10;
        if ((r12 instanceof List) == false) goto L28;
        r7.endArray();
    L30:
        if (r03.isEmpty() == true) goto L31;
        r12 = r03.removeLast();
        goto L8
    L31:
        return r12;
    L28:
        r7.endObject();
        goto L30
    L10:
        if ((r12 instanceof Map) == false) goto L12;
        String r22 = r7.nextName();
    L13:
        JsonToken r32 = r7.peek();
        Object r42 = tryBeginNesting(r7, r32);
        if (r42 == null) goto L16;
        boolean r52 = true;
    L17:
        if (r42 != null) goto L20;
        r42 = readTerminal(r7, r32);
    L20:
        if ((r12 instanceof List) == false) goto L22;
        ((List) r12).add(r42);
    L23:
        if (r52 == false) goto L8;
        r03.addLast(r12);
        r12 = r42;
        goto L8
    L22:
        ((Map) r12).put(r22, r42);
        goto L23
    L16:
        r52 = false;
        goto L17
    L12:
        r22 = null;
        goto L13
    L5:
        return readTerminal(r7, r02);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter r32, Object r42) {
        if (r42 != null) goto L5;
        r32.nullValue();
        return;
    L5:
        TypeAdapter r02 = this.gson.getAdapter(r42.getClass());
        if ((r02 instanceof ObjectTypeAdapter) == false) goto L9;
        r32.beginObject();
        r32.endObject();
        return;
    L9:
        r02.write(r32, r42);
    }

    private ObjectTypeAdapter(Gson r12, ToNumberStrategy r22) {
        this.gson = r12;
        this.toNumberStrategy = r22;
    }
}
