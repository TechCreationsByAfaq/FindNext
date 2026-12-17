package com.google.gson.internal;

import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonNull;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Streams {

    /* renamed from: com.google.gson.internal.Streams$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class AppendableWriter extends Writer {
        private final Appendable appendable;
        private final CurrentWrite currentWrite;

        public static class CurrentWrite implements CharSequence {
            private String cachedString;
            private char[] chars;

            private CurrentWrite() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int r22) {
                return this.chars[r22];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.chars.length;
            }

            public void setChars(char[] r12) {
                this.chars = r12;
                this.cachedString = null;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int r32, int r42) {
                return new String(this.chars, r32, r42 - r32);
            }

            @Override // java.lang.CharSequence
            public String toString() {
                if (this.cachedString != null) goto L6;
                this.cachedString = new String(this.chars);
            L6:
                return this.cachedString;
            }

            public /* synthetic */ CurrentWrite(AnonymousClass1 r12) {
                this();
            }
        }

        public AppendableWriter(Appendable r32) {
            this.currentWrite = new CurrentWrite(null);
            this.appendable = r32;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public /* bridge */ /* synthetic */ Appendable append(CharSequence r12) {
            return append(r12);
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(char[] r22, int r32, int r42) {
            this.currentWrite.setChars(r22);
            this.appendable.append(this.currentWrite, r32, r42 + r32);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public /* bridge */ /* synthetic */ Appendable append(CharSequence r12, int r22, int r32) {
            return append(r12, r22, r32);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence r22) {
            this.appendable.append(r22);
            return this;
        }

        @Override // java.io.Writer
        public void write(int r22) {
            this.appendable.append((char) r22);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence r22, int r32, int r42) {
            this.appendable.append(r22, r32, r42);
            return this;
        }

        @Override // java.io.Writer
        public void write(String r22, int r32, int r42) {
            Objects.requireNonNull(r22);
            this.appendable.append(r22, r32, r42 + r32);
        }
    }

    private Streams() {
        throw new UnsupportedOperationException();
    }

    public static JsonElement parse(JsonReader r22) {
        r22.peek();     // Catch: NumberFormatException -> L6 IOException -> L8 MalformedJsonException -> L10 EOFException -> L20
        boolean r02 = false;
        return TypeAdapters.JSON_ELEMENT.read(r22);
    L12:
        e = e;
    L22:
        if (r02 == false) goto L26;
        return JsonNull.INSTANCE;
    L26:
        throw new JsonSyntaxException(e);
    L20:
        e = e;
        r02 = true;
    L10:
        e = move-exception;
        throw new JsonSyntaxException(e);
    L8:
        e = move-exception;
        throw new JsonIOException(e);
    L6:
        e = move-exception;
        throw new JsonSyntaxException(e);
    }

    public static void write(JsonElement r12, JsonWriter r22) {
        TypeAdapters.JSON_ELEMENT.write(r22, r12);
    }

    public static Writer writerForAppendable(Appendable r12) {
        if ((r12 instanceof Writer) == false) goto L6;
        return (Writer) r12;
    L6:
        return new AppendableWriter(r12);
    }
}
