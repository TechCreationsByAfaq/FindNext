package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* loaded from: classes.dex */
final class TypeAdapterRuntimeTypeWrapper<T> extends TypeAdapter<T> {
    private final Gson context;
    private final TypeAdapter<T> delegate;
    private final Type type;

    public TypeAdapterRuntimeTypeWrapper(Gson r12, TypeAdapter<T> r22, Type r32) {
        this.context = r12;
        this.delegate = r22;
        this.type = r32;
    }

    private static Type getRuntimeTypeIfMoreSpecific(Type r12, Object r22) {
        if (r22 != null) goto L4;
        return r12;
    L4:
        if ((r12 instanceof Class) == true) goto L8;
        if ((r12 instanceof TypeVariable) == true) goto L8;
        return r12;
    L8:
        return r22.getClass();
    }

    private static boolean isReflective(TypeAdapter<?> r12) {
    L3:
        if ((r12 instanceof SerializationDelegatingTypeAdapter) == false) goto L9;
        TypeAdapter<?> r02 = ((SerializationDelegatingTypeAdapter) r12).getSerializationDelegate();
        if (r02 == r12) goto L9;
        r12 = r02;
    L9:
        return r12 instanceof ReflectiveTypeAdapterFactory.Adapter;
    }

    @Override // com.google.gson.TypeAdapter
    public T read(JsonReader r22) {
        return this.delegate.read(r22);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter r42, T r52) {
        TypeAdapter<T> r02 = this.delegate;
        Type r12 = getRuntimeTypeIfMoreSpecific(this.type, r52);
        if (r12 == this.type) goto L10;
        r02 = this.context.getAdapter(TypeToken.get(r12));
        if ((r02 instanceof ReflectiveTypeAdapterFactory.Adapter) == false) goto L10;
        if (isReflective(this.delegate) == true) goto L10;
        r02 = this.delegate;
    L10:
        r02.write(r42, r52);
    }
}
