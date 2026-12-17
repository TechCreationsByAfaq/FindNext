package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.GsonTypes;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class CollectionTypeAdapterFactory implements TypeAdapterFactory {
    private final ConstructorConstructor constructorConstructor;

    public static final class Adapter<E> extends TypeAdapter<Collection<E>> {
        private final ObjectConstructor<? extends Collection<E>> constructor;
        private final TypeAdapter<E> elementTypeAdapter;

        public Adapter(TypeAdapter<E> r12, ObjectConstructor<? extends Collection<E>> r22) {
            this.elementTypeAdapter = r12;
            this.constructor = r22;
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ Object read(JsonReader r12) {
            return read(r12);
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ void write(JsonWriter r12, Object r22) {
            write(r12, (Collection) r22);
        }

        @Override // com.google.gson.TypeAdapter
        public Collection<E> read(JsonReader r32) {
            if (r32.peek() != JsonToken.NULL) goto L6;
            r32.nextNull();
            return null;
        L6:
            Collection<E> r02 = this.constructor.construct();
            r32.beginArray();
        L8:
            if (r32.hasNext() == false) goto L10;
            r02.add(this.elementTypeAdapter.read(r32));
            goto L8
        L10:
            r32.endArray();
            return r02;
        }

        public void write(JsonWriter r32, Collection<E> r42) {
            if (r42 != null) goto L5;
            r32.nullValue();
            return;
        L5:
            r32.beginArray();
            Iterator<E> r43 = r42.iterator();
        L7:
            if (r43.hasNext() == false) goto L9;
            E r02 = r43.next();
            this.elementTypeAdapter.write(r32, r02);
            goto L7
        L9:
            r32.endArray();
        }
    }

    public CollectionTypeAdapterFactory(ConstructorConstructor r12) {
        this.constructorConstructor = r12;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson r42, TypeToken<T> r52) {
        Type r02 = r52.getType();
        Class<? super T> r12 = r52.getRawType();
        if (Collection.class.isAssignableFrom(r12) == true) goto L6;
        return null;
    L6:
        Type r03 = GsonTypes.getCollectionElementType(r02, r12);
        return new Adapter(new TypeAdapterRuntimeTypeWrapper(r42, r42.getAdapter(TypeToken.get(r03)), r03), this.constructorConstructor.get(r52, false));
    }
}
