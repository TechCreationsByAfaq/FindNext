package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.lang.Enum;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
class EnumTypeAdapter<T extends Enum<T>> extends TypeAdapter<T> {
    static final TypeAdapterFactory FACTORY = null;
    private final Map<T, String> constantToName;
    private final Map<String, T> nameToConstant;
    private final Map<String, T> stringToConstant;

    static {
        FACTORY = new AnonymousClass1();
    }

    public /* synthetic */ EnumTypeAdapter(Class r12, AnonymousClass1 r22) {
        this(r12);
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ Object read(JsonReader r12) {
        return read(r12);
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter r12, Object r22) {
        write(r12, (Enum) r22);
    }

    private EnumTypeAdapter(Class<T> r12) {
        this.nameToConstant = new HashMap();
        this.stringToConstant = new HashMap();
        this.constantToName = new HashMap();
        Field[] r122 = r12.getDeclaredFields();     // Catch: IllegalAccessException -> L8
        int r02 = r122.length;     // Catch: IllegalAccessException -> L8
        int r22 = 0;
        int r32 = 0;
    L4:
        if (r22 >= r02) goto L11;
        Field r42 = r122[r22];     // Catch: IllegalAccessException -> L8
        if (r42.isEnumConstant() == false) goto L10;
        r122[r32] = r42;     // Catch: IllegalAccessException -> L8
        r32 = r32 + 1;     // Catch: IllegalAccessException -> L8
    L10:
        r22 = r22 + 1;     // Catch: IllegalAccessException -> L8
        goto L4
    L11:
        Field[] r123 = (Field[]) Arrays.copyOf(r122, r32);     // Catch: IllegalAccessException -> L8
        AccessibleObject.setAccessible(r123, true);     // Catch: IllegalAccessException -> L8
        int r03 = r123.length;     // Catch: IllegalAccessException -> L8
        int r23 = 0;
    L12:
        if (r23 >= r03) goto L20;
        Field r33 = r123[r23];     // Catch: IllegalAccessException -> L8
        Enum r43 = (Enum) r33.get(null);     // Catch: IllegalAccessException -> L8
        String r52 = r43.name();     // Catch: IllegalAccessException -> L8
        String r6 = r43.toString();     // Catch: IllegalAccessException -> L8
        SerializedName r34 = (SerializedName) r33.getAnnotation(SerializedName.class);     // Catch: IllegalAccessException -> L8
        if (r34 == null) goto L18;
        r52 = r34.value();     // Catch: IllegalAccessException -> L8
        String[] r35 = r34.alternate();     // Catch: IllegalAccessException -> L8
        int r7 = r35.length;     // Catch: IllegalAccessException -> L8
        int r8 = 0;
    L16:
        if (r8 >= r7) goto L18;
        this.nameToConstant.put(r35[r8], r43);     // Catch: IllegalAccessException -> L8
        r8 = r8 + 1;     // Catch: IllegalAccessException -> L8
    L18:
        this.nameToConstant.put(r52, r43);     // Catch: IllegalAccessException -> L8
        this.stringToConstant.put(r6, r43);     // Catch: IllegalAccessException -> L8
        this.constantToName.put(r43, r52);     // Catch: IllegalAccessException -> L8
        r23 = r23 + 1;
        goto L12
    L20:
        return;
    L8:
        e = move-exception;
        throw new AssertionError(e);
    }

    @Override // com.google.gson.TypeAdapter
    public T read(JsonReader r32) {
        if (r32.peek() != JsonToken.NULL) goto L6;
        r32.nextNull();
        return null;
    L6:
        String r33 = r32.nextString();
        T r02 = this.nameToConstant.get(r33);
        if (r02 == null) goto L9;
        return r02;
    L9:
        return this.stringToConstant.get(r33);
    }

    public void write(JsonWriter r22, T r32) {
        if (r32 != null) goto L4;
        String r33 = null;
    L5:
        r22.value(r33);
        return;
    L4:
        r33 = this.constantToName.get(r32);
        goto L5
    }
}
