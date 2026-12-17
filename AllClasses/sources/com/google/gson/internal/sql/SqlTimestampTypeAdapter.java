package com.google.gson.internal.sql;

import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.sql.Timestamp;
import java.util.Date;

/* loaded from: classes.dex */
class SqlTimestampTypeAdapter extends TypeAdapter<Timestamp> {
    static final TypeAdapterFactory FACTORY = null;
    private final TypeAdapter<Date> dateTypeAdapter;

    static {
        FACTORY = new AnonymousClass1();
    }

    public /* synthetic */ SqlTimestampTypeAdapter(TypeAdapter r12, AnonymousClass1 r22) {
        this(r12);
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ Timestamp read(JsonReader r12) {
        return read2(r12);
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter r12, Timestamp r22) {
        write2(r12, r22);
    }

    private SqlTimestampTypeAdapter(TypeAdapter<Date> r12) {
        this.dateTypeAdapter = r12;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read, reason: avoid collision after fix types in other method */
    public Timestamp read2(JsonReader r42) {
        Date r43 = this.dateTypeAdapter.read(r42);
        if (r43 != null) goto L7;
        return null;
    L7:
        return new Timestamp(r43.getTime());
    }

    /* renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(JsonWriter r22, Timestamp r32) {
        this.dateTypeAdapter.write(r22, r32);
    }
}
