package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.GsonPreconditions;
import com.google.gson.internal.Streams;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public final class TreeTypeAdapter<T> extends SerializationDelegatingTypeAdapter<T> {
    private final TreeTypeAdapter<T>.GsonContextImpl context;
    private volatile TypeAdapter<T> delegate;
    private final JsonDeserializer<T> deserializer;
    final Gson gson;
    private final boolean nullSafe;
    private final JsonSerializer<T> serializer;
    private final TypeAdapterFactory skipPastForGetDelegateAdapter;
    private final TypeToken<T> typeToken;

    /* renamed from: com.google.gson.internal.bind.TreeTypeAdapter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public final class GsonContextImpl implements JsonSerializationContext, JsonDeserializationContext {
        final /* synthetic */ TreeTypeAdapter this$0;

        private GsonContextImpl(TreeTypeAdapter r12) {
            this.this$0 = r12;
        }

        @Override // com.google.gson.JsonDeserializationContext
        public <R> R deserialize(JsonElement r22, Type r32) {
            return (R) this.this$0.gson.fromJson(r22, r32);
        }

        @Override // com.google.gson.JsonSerializationContext
        public JsonElement serialize(Object r22) {
            return this.this$0.gson.toJsonTree(r22);
        }

        public /* synthetic */ GsonContextImpl(TreeTypeAdapter r12, AnonymousClass1 r22) {
            this(r12);
        }

        @Override // com.google.gson.JsonSerializationContext
        public JsonElement serialize(Object r22, Type r32) {
            return this.this$0.gson.toJsonTree(r22, r32);
        }
    }

    public static final class SingleTypeFactory implements TypeAdapterFactory {
        private final JsonDeserializer<?> deserializer;
        private final TypeToken<?> exactType;
        private final Class<?> hierarchyType;
        private final boolean matchRawType;
        private final JsonSerializer<?> serializer;

        public SingleTypeFactory(Object r42, TypeToken<?> r52, boolean r6, Class<?> r7) {
            JsonDeserializer<?> r12 = null;
            if ((r42 instanceof JsonSerializer) == false) goto L5;
            JsonSerializer<?> r02 = (JsonSerializer) r42;
        L6:
            this.serializer = r02;
            if ((r42 instanceof JsonDeserializer) == false) goto L9;
            r12 = (JsonDeserializer) r42;
        L9:
            this.deserializer = r12;
            if (r02 != null) goto L14;
            if (r12 != null) goto L14;
            boolean r43 = false;
        L15:
            GsonPreconditions.checkArgument(r43);
            this.exactType = r52;
            this.matchRawType = r6;
            this.hierarchyType = r7;
            return;
        L14:
            r43 = true;
            goto L15
        L5:
            r02 = null;
            goto L6
        }

        @Override // com.google.gson.TypeAdapterFactory
        public <T> TypeAdapter<T> create(Gson r8, TypeToken<T> r9) {
            TypeToken<?> r02 = this.exactType;
            if (r02 != null) goto L5;
            boolean r03 = this.hierarchyType.isAssignableFrom(r9.getRawType());
        L14:
            if (r03 == true) goto L18;
            return null;
        L18:
            return new TreeTypeAdapter(this.serializer, this.deserializer, r8, r9, this);
        L5:
            if (r02.equals(r9) == false) goto L7;
        L12:
            r03 = true;
            goto L14
        L7:
            if (this.matchRawType == true) goto L9;
        L11:
            r03 = false;
            goto L14
        L9:
            if (this.exactType.getType() != r9.getRawType()) goto L11;
            goto L11
        }
    }

    public TreeTypeAdapter(JsonSerializer<T> r32, JsonDeserializer<T> r42, Gson r52, TypeToken<T> r6, TypeAdapterFactory r7, boolean r8) {
        this.context = new GsonContextImpl(this, null);
        this.serializer = r32;
        this.deserializer = r42;
        this.gson = r52;
        this.typeToken = r6;
        this.skipPastForGetDelegateAdapter = r7;
        this.nullSafe = r8;
    }

    private TypeAdapter<T> delegate() {
        TypeAdapter<T> r02 = this.delegate;
        if (r02 != null) goto L6;
        TypeAdapter<T> r03 = this.gson.getDelegateAdapter(this.skipPastForGetDelegateAdapter, this.typeToken);
        this.delegate = r03;
        return r03;
    L6:
        return r02;
    }

    public static TypeAdapterFactory newFactory(TypeToken<?> r32, Object r42) {
        return new SingleTypeFactory(r42, r32, false, null);
    }

    public static TypeAdapterFactory newFactoryWithMatchRawType(TypeToken<?> r32, Object r42) {
        if (r32.getType() != r32.getRawType()) goto L5;
        boolean r02 = true;
    L7:
        return new SingleTypeFactory(r42, r32, r02, null);
    L5:
        r02 = false;
        goto L7
    }

    public static TypeAdapterFactory newTypeHierarchyFactory(Class<?> r32, Object r42) {
        return new SingleTypeFactory(r42, null, false, r32);
    }

    @Override // com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
    public TypeAdapter<T> getSerializationDelegate() {
        if (this.serializer == null) goto L6;
        return this;
    L6:
        return delegate();
    }

    @Override // com.google.gson.TypeAdapter
    public T read(JsonReader r42) {
        if (this.deserializer == null) goto L5;
        JsonElement r43 = Streams.parse(r42);
        if (this.nullSafe == false) goto L13;
        if (r43.isJsonNull() == false) goto L13;
        return null;
    L13:
        return this.deserializer.deserialize(r43, this.typeToken.getType(), this.context);
    L5:
        return delegate().read(r42);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter r42, T r52) {
        JsonSerializer<T> r02 = this.serializer;
        if (r02 != null) goto L7;
        delegate().write(r42, r52);
        return;
    L7:
        if (this.nullSafe == false) goto L11;
        if (r52 != null) goto L11;
        r42.nullValue();
        return;
    L11:
        Streams.write(r02.serialize(r52, this.typeToken.getType(), this.context), r42);
    }

    public TreeTypeAdapter(JsonSerializer<T> r8, JsonDeserializer<T> r9, Gson r10, TypeToken<T> r11, TypeAdapterFactory r12) {
        this(r8, r9, r10, r11, r12, true);
    }
}
