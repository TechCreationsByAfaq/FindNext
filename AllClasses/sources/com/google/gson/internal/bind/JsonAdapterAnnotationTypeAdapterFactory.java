package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.reflect.TypeToken;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements TypeAdapterFactory {
    private static final TypeAdapterFactory TREE_TYPE_CLASS_DUMMY_FACTORY = null;
    private static final TypeAdapterFactory TREE_TYPE_FIELD_DUMMY_FACTORY = null;
    private final ConcurrentMap<Class<?>, TypeAdapterFactory> adapterFactoryMap;
    private final ConstructorConstructor constructorConstructor;

    /* renamed from: com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static class DummyTypeAdapterFactory implements TypeAdapterFactory {
        private DummyTypeAdapterFactory() {
        }

        @Override // com.google.gson.TypeAdapterFactory
        public <T> TypeAdapter<T> create(Gson r12, TypeToken<T> r22) {
            throw new AssertionError("Factory should not be used");
        }

        public /* synthetic */ DummyTypeAdapterFactory(AnonymousClass1 r12) {
            this();
        }
    }

    static {
        AnonymousClass1 r12 = null;
        TREE_TYPE_CLASS_DUMMY_FACTORY = new DummyTypeAdapterFactory(r12);
        TREE_TYPE_FIELD_DUMMY_FACTORY = new DummyTypeAdapterFactory(r12);
    }

    public JsonAdapterAnnotationTypeAdapterFactory(ConstructorConstructor r12) {
        this.constructorConstructor = r12;
        this.adapterFactoryMap = new ConcurrentHashMap();
    }

    private static Object createAdapter(ConstructorConstructor r12, Class<?> r22) {
        return r12.get(TypeToken.get(r22), true).construct();
    }

    private static JsonAdapter getAnnotation(Class<?> r12) {
        return (JsonAdapter) r12.getAnnotation(JsonAdapter.class);
    }

    private TypeAdapterFactory putFactoryAndGetCurrent(Class<?> r22, TypeAdapterFactory r32) {
        TypeAdapterFactory r23 = this.adapterFactoryMap.putIfAbsent(r22, r32);
        if (r23 != null) goto L5;
        return r32;
    L5:
        return r23;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson r8, TypeToken<T> r9) {
        JsonAdapter r52 = getAnnotation(r9.getRawType());
        if (r52 != null) goto L7;
        return null;
    L7:
        return (TypeAdapter<T>) getTypeAdapter(this.constructorConstructor, r8, r9, r52, true);
    }

    public TypeAdapter<?> getTypeAdapter(ConstructorConstructor r8, Gson r9, TypeToken<?> r10, JsonAdapter r11, boolean r12) {
        Object r82 = createAdapter(r8, r11.value());
        boolean r6 = r11.nullSafe();
        if ((r82 instanceof TypeAdapter) == false) goto L6;
        TypeAdapter<?> r83 = (TypeAdapter) r82;
    L31:
        if (r83 == null) goto L35;
        if (r6 == true) goto L34;
        return r83;
    L34:
        return r83.nullSafe();
    L35:
        return r83;
    L6:
        if ((r82 instanceof TypeAdapterFactory) == false) goto L11;
        TypeAdapterFactory r84 = (TypeAdapterFactory) r82;
        if (r12 == false) goto L10;
        r84 = putFactoryAndGetCurrent(r10.getRawType(), r84);
    L10:
        r83 = r84.create(r9, r10);
        goto L31
    L11:
        boolean r112 = r82 instanceof JsonSerializer;
        if (r112 == true) goto L19;
        if ((r82 instanceof JsonDeserializer) == true) goto L19;
        throw new IllegalArgumentException("Invalid attempt to bind an instance of " + r82.getClass().getName() + " as a @JsonAdapter for " + r10.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
    L19:
        if (r112 == false) goto L21;
        JsonSerializer r13 = (JsonSerializer) r82;
    L23:
        if ((r82 instanceof JsonDeserializer) == false) goto L25;
        JsonDeserializer r22 = (JsonDeserializer) r82;
    L26:
        if (r12 == false) goto L29;
        TypeAdapterFactory r85 = TREE_TYPE_CLASS_DUMMY_FACTORY;
    L30:
        r83 = new TreeTypeAdapter(r13, r22, r9, r10, r85, r6);
        r6 = false;
        goto L31
    L29:
        r85 = TREE_TYPE_FIELD_DUMMY_FACTORY;
        goto L30
    L25:
        r22 = null;
        goto L26
    L21:
        r13 = null;
        goto L23
    }

    public boolean isClassJsonAdapterFactory(TypeToken<?> r52, TypeAdapterFactory r6) {
        Objects.requireNonNull(r52);
        Objects.requireNonNull(r6);
        if (r6 != TREE_TYPE_CLASS_DUMMY_FACTORY) goto L5;
        return true;
    L5:
        Class<? super Object> r53 = r52.getRawType();
        TypeAdapterFactory r02 = this.adapterFactoryMap.get(r53);
        if (r02 == null) goto L11;
        if (r02 != r6) goto L10;
        return true;
    L10:
        return false;
    L11:
        JsonAdapter r03 = getAnnotation(r53);
        if (r03 != null) goto L14;
        return false;
    L14:
        Class<?> r04 = r03.value();
        if (TypeAdapterFactory.class.isAssignableFrom(r04) == true) goto L18;
        return false;
    L18:
        if (putFactoryAndGetCurrent(r53, (TypeAdapterFactory) createAdapter(this.constructorConstructor, r04)) != r6) goto L21;
        return true;
    L21:
        return false;
    }
}
