package com.google.gson;

import com.google.gson.internal.bind.JsonTreeReader;
import com.google.gson.internal.bind.JsonTreeWriter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;

/* loaded from: classes.dex */
public abstract class TypeAdapter<T> {

    /* renamed from: com.google.gson.TypeAdapter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public final class NullSafeTypeAdapter extends TypeAdapter<T> {
        final /* synthetic */ TypeAdapter this$0;

        private NullSafeTypeAdapter(TypeAdapter r12) {
            this.this$0 = r12;
        }

        @Override // com.google.gson.TypeAdapter
        public T read(JsonReader r32) {
            if (r32.peek() != JsonToken.NULL) goto L7;
            r32.nextNull();
            return null;
        L7:
            return (T) this.this$0.read(r32);
        }

        public String toString() {
            return "NullSafeTypeAdapter[" + this.this$0 + "]";
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter r22, T r32) {
            if (r32 != null) goto L4;
            r22.nullValue();
            return;
        L4:
            this.this$0.write(r22, r32);
        }

        public /* synthetic */ NullSafeTypeAdapter(TypeAdapter r12, AnonymousClass1 r22) {
            this(r12);
        }
    }

    public TypeAdapter() {
    }

    public final T fromJson(Reader r22) {
        return read(new JsonReader(r22));
    }

    public final T fromJsonTree(JsonElement r22) {
        return read(new JsonTreeReader(r22));
    L4:
        e = move-exception;
        throw new JsonIOException(e);
    }

    public final TypeAdapter<T> nullSafe() {
        if ((this instanceof NullSafeTypeAdapter) == false) goto L5;
        return this;
    L5:
        return new NullSafeTypeAdapter(this, null);
    }

    public abstract T read(JsonReader r12);

    public final void toJson(Writer r22, T r32) {
        write(new JsonWriter(r22), r32);
    }

    public final JsonElement toJsonTree(T r22) {
        JsonTreeWriter r02 = new JsonTreeWriter();     // Catch: IOException -> L4
        write(r02, r22);     // Catch: IOException -> L4
        return r02.get();
    L4:
        e = move-exception;
        throw new JsonIOException(e);
    }

    public abstract void write(JsonWriter r12, T r22);

    public final T fromJson(String r22) {
        return fromJson(new StringReader(r22));
    }

    public final String toJson(T r22) {
        StringWriter r02 = new StringWriter();
        toJson(r02, r22);     // Catch: IOException -> L6
        return r02.toString();
    L6:
        e = move-exception;
        throw new JsonIOException(e);
    }
}
