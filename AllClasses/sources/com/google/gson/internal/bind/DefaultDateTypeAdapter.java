package com.google.gson.internal.bind;

import S0.r;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.JavaVersion;
import com.google.gson.internal.PreJava9DateFormatProvider;
import com.google.gson.internal.bind.util.ISO8601Utils;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;

/* loaded from: classes.dex */
public final class DefaultDateTypeAdapter<T extends Date> extends TypeAdapter<T> {
    public static final TypeAdapterFactory DEFAULT_STYLE_FACTORY = null;
    private static final String SIMPLE_NAME = "DefaultDateTypeAdapter";
    private final List<DateFormat> dateFormats;
    private final DateType<T> dateType;

    public static abstract class DateType<T extends Date> {
        public static final DateType<Date> DATE = null;
        private final Class<T> dateClass;

        static {
            final Class<Date> r12 = Date.class;
            DATE = new AnonymousClass1(r12);
        }

        public DateType(Class<T> r12) {
            this.dateClass = r12;
        }

        private TypeAdapterFactory createFactory(DefaultDateTypeAdapter<T> r22) {
            return TypeAdapters.newFactory(this.dateClass, r22);
        }

        public final TypeAdapterFactory createAdapterFactory(String r32) {
            return createFactory(new DefaultDateTypeAdapter(this, r32, null));
        }

        public abstract T deserialize(Date r12);

        public final TypeAdapterFactory createAdapterFactory(int r32, int r42) {
            return createFactory(new DefaultDateTypeAdapter(this, r32, r42, null));
        }
    }

    static {
        DEFAULT_STYLE_FACTORY = new AnonymousClass1();
    }

    public /* synthetic */ DefaultDateTypeAdapter(DateType r12, int r22, int r32, AnonymousClass1 r42) {
        this(r12, r22, r32);
    }

    private Date deserializeToDate(JsonReader r6) {
        String r02 = r6.nextString();
        List<DateFormat> r12 = this.dateFormats;
        monitor-enter(r12);
        Iterator<DateFormat> r22 = this.dateFormats.iterator();     // Catch: Throwable -> L12
    L6:
        if (r22.hasNext() == false) goto L18;
        DateFormat r32 = r22.next();     // Catch: Throwable -> L12
        TimeZone r42 = r32.getTimeZone();     // Catch: Throwable -> L12
        Date r62 = r32.parse(r02);     // Catch: Throwable -> L14 ParseException -> L17
    L9:
        r32.setTimeZone(r42);     // Catch: Throwable -> L12
        monitor-exit(r12);     // Catch: Throwable -> L12
        return r62;
    L14:
        th = move-exception;
        r32.setTimeZone(r42);     // Catch: Throwable -> L12
        throw th;     // Catch: Throwable -> L12
    L17:
        r32.setTimeZone(r42);     // Catch: Throwable -> L12
        goto L6
    L18:
        monitor-exit(r12);     // Catch: Throwable -> L12
        return ISO8601Utils.parse(r02, new ParsePosition(0));
    L21:
        e = move-exception;
        StringBuilder r03 = r.v("Failed parsing '", r02, "' as Date; at path ");
        r03.append(r6.getPreviousPath());
        throw new JsonSyntaxException(r03.toString(), e);
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ Object read(JsonReader r12) {
        return read(r12);
    }

    public String toString() {
        DateFormat r02 = this.dateFormats.get(0);
        if ((r02 instanceof SimpleDateFormat) == false) goto L7;
        return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) r02).toPattern() + ')';
    L7:
        return "DefaultDateTypeAdapter(" + r02.getClass().getSimpleName() + ')';
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter r12, Object r22) {
        write(r12, (Date) r22);
    }

    public /* synthetic */ DefaultDateTypeAdapter(DateType r12, String r22, AnonymousClass1 r32) {
        this(r12, r22);
    }

    @Override // com.google.gson.TypeAdapter
    public T read(JsonReader r32) {
        if (r32.peek() != JsonToken.NULL) goto L6;
        r32.nextNull();
        return null;
    L6:
        Date r33 = deserializeToDate(r32);
        return (T) this.dateType.deserialize(r33);
    }

    public void write(JsonWriter r32, Date r42) {
        if (r42 != null) goto L5;
        r32.nullValue();
        return;
    L5:
        DateFormat r02 = this.dateFormats.get(0);
        List<DateFormat> r12 = this.dateFormats;
        monitor-enter(r12);
        String r43 = r02.format(r42);     // Catch: Throwable -> L11
        monitor-exit(r12);     // Catch: Throwable -> L11
        r32.value(r43);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    private DefaultDateTypeAdapter(DateType<T> r32, String r42) {
        ArrayList r02 = new ArrayList();
        this.dateFormats = r02;
        Objects.requireNonNull(r32);
        this.dateType = r32;
        Locale r12 = Locale.US;
        r02.add(new SimpleDateFormat(r42, r12));
        if (Locale.getDefault().equals(r12) == true) goto L6;
        r02.add(new SimpleDateFormat(r42));
        return;
    }

    private DefaultDateTypeAdapter(DateType<T> r32, int r42, int r52) {
        ArrayList r02 = new ArrayList();
        this.dateFormats = r02;
        Objects.requireNonNull(r32);
        this.dateType = r32;
        Locale r33 = Locale.US;
        r02.add(DateFormat.getDateTimeInstance(r42, r52, r33));
        if (Locale.getDefault().equals(r33) == true) goto L6;
        r02.add(DateFormat.getDateTimeInstance(r42, r52));
    L6:
        if (JavaVersion.isJava9OrLater() == false) goto L9;
        r02.add(PreJava9DateFormatProvider.getUsDateTimeFormat(r42, r52));
        return;
    }
}
