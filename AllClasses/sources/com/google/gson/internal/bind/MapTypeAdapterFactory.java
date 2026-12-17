package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.GsonTypes;
import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.Streams;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class MapTypeAdapterFactory implements TypeAdapterFactory {
    final boolean complexMapKeySerialization;
    private final ConstructorConstructor constructorConstructor;

    public final class Adapter<K, V> extends TypeAdapter<Map<K, V>> {
        private final ObjectConstructor<? extends Map<K, V>> constructor;
        private final TypeAdapter<K> keyTypeAdapter;
        final /* synthetic */ MapTypeAdapterFactory this$0;
        private final TypeAdapter<V> valueTypeAdapter;

        public Adapter(MapTypeAdapterFactory r12, TypeAdapter<K> r22, TypeAdapter<V> r32, ObjectConstructor<? extends Map<K, V>> r42) {
            this.this$0 = r12;
            this.keyTypeAdapter = r22;
            this.valueTypeAdapter = r32;
            this.constructor = r42;
        }

        private String keyToString(JsonElement r22) {
            if (r22.isJsonPrimitive() == false) goto L19;
            JsonPrimitive r23 = r22.getAsJsonPrimitive();
            if (r23.isNumber() == false) goto L9;
            return String.valueOf(r23.getAsNumber());
        L9:
            if (r23.isBoolean() == false) goto L13;
            return Boolean.toString(r23.getAsBoolean());
        L13:
            if (r23.isString() == false) goto L17;
            return r23.getAsString();
        L17:
            throw new AssertionError();
        L19:
            if (r22.isJsonNull() == false) goto L23;
            return "null";
        L23:
            throw new AssertionError();
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ Object read(JsonReader r12) {
            return read(r12);
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ void write(JsonWriter r12, Object r22) {
            write(r12, (Map) r22);
        }

        @Override // com.google.gson.TypeAdapter
        public Map<K, V> read(JsonReader r52) {
            JsonToken r02 = r52.peek();
            if (r02 != JsonToken.NULL) goto L6;
            r52.nextNull();
            return null;
        L6:
            Map<K, V> r12 = this.constructor.construct();
            if (r02 != JsonToken.BEGIN_ARRAY) goto L17;
            r52.beginArray();
        L10:
            if (r52.hasNext() == false) goto L16;
            r52.beginArray();
            K r03 = this.keyTypeAdapter.read(r52);
            if (r12.put(r03, this.valueTypeAdapter.read(r52)) != null) goto L15;
            r52.endArray();
            goto L10
        L15:
            throw new JsonSyntaxException("duplicate key: " + r03);
        L16:
            r52.endArray();
        L26:
            return r12;
        L17:
            r52.beginObject();
        L19:
            if (r52.hasNext() == false) goto L25;
            JsonReaderInternalAccess.INSTANCE.promoteNameToValue(r52);
            K r04 = this.keyTypeAdapter.read(r52);
            if (r12.put(r04, this.valueTypeAdapter.read(r52)) == null) goto L19;
            throw new JsonSyntaxException("duplicate key: " + r04);
        L25:
            r52.endObject();
            goto L26
        }

        public void write(JsonWriter r8, Map<K, V> r9) {
            if (r9 != null) goto L6;
            r8.nullValue();
            return;
        L6:
            if (this.this$0.complexMapKeySerialization == true) goto L13;
            r8.beginObject();
            Iterator<Map.Entry<K, V>> r92 = r9.entrySet().iterator();
        L9:
            if (r92.hasNext() == false) goto L11;
            Map.Entry<K, V> r02 = r92.next();
            r8.name(String.valueOf(r02.getKey()));
            this.valueTypeAdapter.write(r8, r02.getValue());
            goto L9
        L11:
            r8.endObject();
            return;
        L13:
            ArrayList r03 = new ArrayList(r9.size());
            ArrayList r12 = new ArrayList(r9.size());
            Iterator<Map.Entry<K, V>> r93 = r9.entrySet().iterator();
            int r22 = 0;
            boolean r32 = false;
        L15:
            if (r93.hasNext() == false) goto L24;
            Map.Entry<K, V> r42 = r93.next();
            JsonElement r52 = this.keyTypeAdapter.toJsonTree(r42.getKey());
            r03.add(r52);
            r12.add(r42.getValue());
            if (r52.isJsonArray() == false) goto L19;
        L22:
            boolean r43 = true;
        L23:
            r32 = r32 | r43;
            goto L15
        L19:
            if (r52.isJsonObject() == true) goto L22;
            r43 = false;
            goto L23
        L24:
            if (r32 == false) goto L29;
            r8.beginArray();
            int r94 = r03.size();
        L26:
            if (r22 >= r94) goto L28;
            r8.beginArray();
            Streams.write((JsonElement) r03.get(r22), r8);
            this.valueTypeAdapter.write(r8, r12.get(r22));
            r8.endArray();
            r22 = r22 + 1;
            goto L26
        L28:
            r8.endArray();
            return;
        L29:
            r8.beginObject();
            int r95 = r03.size();
        L30:
            if (r22 >= r95) goto L32;
            r8.name(keyToString((JsonElement) r03.get(r22)));
            this.valueTypeAdapter.write(r8, r12.get(r22));
            r22 = r22 + 1;
            goto L30
        L32:
            r8.endObject();
        }
    }

    public MapTypeAdapterFactory(ConstructorConstructor r12, boolean r22) {
        this.constructorConstructor = r12;
        this.complexMapKeySerialization = r22;
    }

    private TypeAdapter<?> getKeyAdapter(Gson r22, Type r32) {
        if (r32 == Boolean.TYPE) goto L9;
        if (r32 == Boolean.class) goto L9;
        return r22.getAdapter(TypeToken.get(r32));
    L9:
        return TypeAdapters.BOOLEAN_AS_STRING;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson r6, TypeToken<T> r7) {
        Type r02 = r7.getType();
        Class<? super T> r12 = r7.getRawType();
        if (Map.class.isAssignableFrom(r12) == true) goto L6;
        return null;
    L6:
        Type[] r03 = GsonTypes.getMapKeyAndValueTypes(r02, r12);
        Type r22 = r03[0];
        Type r04 = r03[1];
        return new Adapter(this, new TypeAdapterRuntimeTypeWrapper(r6, getKeyAdapter(r6, r22), r22), new TypeAdapterRuntimeTypeWrapper(r6, r6.getAdapter(TypeToken.get(r04)), r04), this.constructorConstructor.get(r7, false));
    }
}
