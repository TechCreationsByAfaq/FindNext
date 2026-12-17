package com.mapbox.geojson.internal.typeadapters;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class RuntimeTypeAdapterFactory<T> implements TypeAdapterFactory {
    private final Class<?> baseType;
    private final Map<String, Class<?>> labelToSubtype;
    private final boolean maintainType;
    private final Map<Class<?>, String> subtypeToLabel;
    private final String typeFieldName;

    private RuntimeTypeAdapterFactory(Class<?> r22, String r32, boolean r42) {
        this.labelToSubtype = new LinkedHashMap();
        this.subtypeToLabel = new LinkedHashMap();
        if (r32 == null) goto L8;
        if (r22 == null) goto L8;
        this.baseType = r22;
        this.typeFieldName = r32;
        this.maintainType = r42;
        return;
    L8:
        throw null;
    }

    public static /* synthetic */ boolean access$000(RuntimeTypeAdapterFactory r02) {
        return r02.maintainType;
    }

    public static /* synthetic */ String access$100(RuntimeTypeAdapterFactory r02) {
        return r02.typeFieldName;
    }

    public static /* synthetic */ Class access$200(RuntimeTypeAdapterFactory r02) {
        return r02.baseType;
    }

    public static /* synthetic */ Map access$300(RuntimeTypeAdapterFactory r02) {
        return r02.subtypeToLabel;
    }

    public static <T> RuntimeTypeAdapterFactory<T> of(Class<T> r12, String r22, boolean r32) {
        return new RuntimeTypeAdapterFactory(r12, r22, r32);
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <R> TypeAdapter<R> create(Gson r6, TypeToken<R> r7) {
        if (r7.getRawType() == this.baseType) goto L6;
        return null;
    L6:
        final LinkedHashMap r72 = new LinkedHashMap();
        final LinkedHashMap r02 = new LinkedHashMap();
        Iterator<Map.Entry<String, Class<?>>> r12 = this.labelToSubtype.entrySet().iterator();
    L8:
        if (r12.hasNext() == false) goto L11;
        Map.Entry<String, Class<?>> r22 = r12.next();
        TypeAdapter<T> r32 = r6.getDelegateAdapter(this, TypeToken.get(r22.getValue()));
        r72.put(r22.getKey(), r32);
        r02.put(r22.getValue(), r32);
        goto L8
    L11:
        return new AnonymousClass1(this, r72, r02).nullSafe();
    }

    public RuntimeTypeAdapterFactory<T> registerSubtype(Class<? extends T> r22, String r32) {
        if (r22 == null) goto L13;
        if (r32 == null) goto L13;
        if (this.subtypeToLabel.containsKey(r22) == true) goto L11;
        if (this.labelToSubtype.containsKey(r32) == true) goto L11;
        this.labelToSubtype.put(r32, r22);
        this.subtypeToLabel.put(r22, r32);
        return this;
    L11:
        throw new IllegalArgumentException("types and labels must be unique");
    L13:
        throw null;
    }

    public static <T> RuntimeTypeAdapterFactory<T> of(Class<T> r22, String r32) {
        return new RuntimeTypeAdapterFactory(r22, r32, false);
    }

    public static <T> RuntimeTypeAdapterFactory<T> of(Class<T> r32) {
        return new RuntimeTypeAdapterFactory(r32, "type", false);
    }

    public RuntimeTypeAdapterFactory<T> registerSubtype(Class<? extends T> r22) {
        return registerSubtype(r22, r22.getSimpleName());
    }
}
