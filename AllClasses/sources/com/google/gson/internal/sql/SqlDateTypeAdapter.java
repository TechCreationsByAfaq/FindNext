package com.google.gson.internal.sql;

import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* loaded from: classes.dex */
final class SqlDateTypeAdapter extends TypeAdapter<Date> {
    static final TypeAdapterFactory FACTORY = null;
    private final DateFormat format;

    static {
        FACTORY = new AnonymousClass1();
    }

    public /* synthetic */ SqlDateTypeAdapter(AnonymousClass1 r12) {
        this();
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ Date read(JsonReader r12) {
        return read2(r12);
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter r12, Date r22) {
        write2(r12, r22);
    }

    private SqlDateTypeAdapter() {
        this.format = new SimpleDateFormat("MMM d, yyyy");
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read, reason: avoid collision after fix types in other method */
    public Date read2(JsonReader r8) {
        if (r8.peek() != JsonToken.NULL) goto L6;
        r8.nextNull();
        return null;
    L6:
        String r12 = r8.nextString();
        monitor-enter(this);
        TimeZone r22 = this.format.getTimeZone();     // Catch: Throwable -> L13
        Date r42 = new Date(this.format.parse(r12).getTime());     // Catch: Throwable -> L15 ParseException -> L17
        this.format.setTimeZone(r22);     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r42;
    L15:
        th = move-exception;
        this.format.setTimeZone(r22);     // Catch: Throwable -> L13
        throw th;     // Catch: Throwable -> L13
    L17:
        e = move-exception;
        throw new JsonSyntaxException("Failed parsing '" + r12 + "' as SQL Date; at path " + r8.getPreviousPath(), e);     // Catch: Throwable -> L15
    L13:
        th = move-exception;
        throw th;
    }

    /* renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(JsonWriter r22, Date r32) {
        if (r32 != null) goto L5;
        r22.nullValue();
        return;
    L5:
        monitor-enter(this);
        String r33 = this.format.format(r32);     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        r22.value(r33);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
