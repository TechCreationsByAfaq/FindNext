package com.google.gson;

import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.Reader;
import java.io.StringReader;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class JsonStreamParser implements Iterator<JsonElement> {
    private final Object lock;
    private final JsonReader parser;

    public JsonStreamParser(String r22) {
        this(new StringReader(r22));
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        Object r02 = this.lock;
        monitor-enter(r02);
        if (this.parser.peek() == JsonToken.END_DOCUMENT) goto L7;
        boolean r12 = true;
    L8:
        monitor-exit(r02);     // Catch: Throwable -> L10
        return r12;
    L7:
        r12 = false;
        goto L8
    L10:
        th = move-exception;
        throw th;
    L12:
        e = move-exception;
        throw new JsonIOException(e);     // Catch: Throwable -> L10
    L14:
        e = move-exception;
        throw new JsonSyntaxException(e);     // Catch: Throwable -> L10
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ JsonElement next() {
        return next();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    public JsonStreamParser(Reader r22) {
        JsonReader r02 = new JsonReader(r22);
        this.parser = r02;
        r02.setStrictness(Strictness.LENIENT);
        this.lock = new Object();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public JsonElement next() {
        if (hasNext() == false) goto L12;
        return Streams.parse(this.parser);
    L6:
        e = move-exception;
        throw new JsonParseException("Failed parsing JSON source to Json", e);
    L12:
        throw new NoSuchElementException();
    }
}
