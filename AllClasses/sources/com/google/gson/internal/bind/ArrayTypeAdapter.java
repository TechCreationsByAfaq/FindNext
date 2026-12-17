package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ArrayTypeAdapter<E> extends TypeAdapter<Object> {
    public static final TypeAdapterFactory FACTORY = null;
    private final Class<E> componentType;
    private final TypeAdapter<E> componentTypeAdapter;

    static {
        FACTORY = new AnonymousClass1();
    }

    public ArrayTypeAdapter(Gson r22, TypeAdapter<E> r32, Class<E> r42) {
        this.componentTypeAdapter = new TypeAdapterRuntimeTypeWrapper(r22, r32, r42);
        this.componentType = r42;
    }

    @Override // com.google.gson.TypeAdapter
    public Object read(JsonReader r52) {
        if (r52.peek() != JsonToken.NULL) goto L6;
        r52.nextNull();
        return null;
    L6:
        ArrayList r02 = new ArrayList();
        r52.beginArray();
    L8:
        if (r52.hasNext() == false) goto L10;
        r02.add(this.componentTypeAdapter.read(r52));
        goto L8
    L10:
        r52.endArray();
        int r53 = r02.size();
        if (this.componentType.isPrimitive() == false) goto L17;
        Object r12 = Array.newInstance(this.componentType, r53);
        int r22 = 0;
    L13:
        if (r22 >= r53) goto L15;
        Array.set(r12, r22, r02.get(r22));
        r22 = r22 + 1;
        goto L13
    L15:
        return r12;
    L17:
        return r02.toArray((Object[]) Array.newInstance(this.componentType, r53));
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter r52, Object r6) {
        if (r6 != null) goto L5;
        r52.nullValue();
        return;
    L5:
        r52.beginArray();
        int r02 = Array.getLength(r6);
        int r12 = 0;
    L6:
        if (r12 >= r02) goto L8;
        Object r22 = Array.get(r6, r12);
        this.componentTypeAdapter.write(r52, r22);
        r12 = r12 + 1;
        goto L6
    L8:
        r52.endArray();
    }
}
