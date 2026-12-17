package com.mapbox.bindgen;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class Value {
    private Object contents;

    /* renamed from: com.mapbox.bindgen.Value$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$gson$stream$JsonToken = null;

        static {
            int[] r02 = new int[JsonToken.values().length];
            $SwitchMap$com$google$gson$stream$JsonToken = r02;
            r02[JsonToken.STRING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L14
        L26:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NUMBER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L15
        L32:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BOOLEAN.ordinal()] = 3;     // Catch: NoSuchFieldError -> L16
        L42:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NULL.ordinal()] = 4;     // Catch: NoSuchFieldError -> L17
        L28:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BEGIN_ARRAY.ordinal()] = 5;     // Catch: NoSuchFieldError -> L18
        L34:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BEGIN_OBJECT.ordinal()] = 6;     // Catch: NoSuchFieldError -> L19
        L36:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.END_DOCUMENT.ordinal()] = 7;     // Catch: NoSuchFieldError -> L20
        L38:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NAME.ordinal()] = 8;     // Catch: NoSuchFieldError -> L21
        L24:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.END_OBJECT.ordinal()] = 9;     // Catch: NoSuchFieldError -> L22
        L30:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.END_ARRAY.ordinal()] = 10;     // Catch: NoSuchFieldError -> L23
            return;
        }
    }

    private Value(Object r12) {
        this.contents = r12;
    }

    private void buildJson(JsonWriter r42) {
        Object r02 = this.contents;
        if (r02 != null) goto L7;
        r42.nullValue();
        return;
    L7:
        if ((r02 instanceof Double) == false) goto L11;
        r42.value(((Double) r02).doubleValue());
        return;
    L11:
        if ((r02 instanceof Long) == false) goto L15;
        r42.value(((Long) r02).longValue());
        return;
    L15:
        if ((r02 instanceof Boolean) == false) goto L19;
        r42.value(((Boolean) r02).booleanValue());
        return;
    L19:
        if ((r02 instanceof String) == false) goto L23;
        r42.value((String) r02);
        return;
    L23:
        if ((r02 instanceof List) == false) goto L31;
        r42.beginArray();
        Iterator r03 = ((List) this.contents).iterator();
    L26:
        if (r03.hasNext() == false) goto L28;
        ((Value) r03.next()).buildJson(r42);
        goto L26
    L28:
        r42.endArray();
        return;
    L31:
        if ((r02 instanceof HashMap) == false) goto L39;
        r42.beginObject();
        Iterator r04 = ((HashMap) this.contents).entrySet().iterator();
    L34:
        if (r04.hasNext() == false) goto L36;
        Map.Entry r12 = (Map.Entry) r04.next();
        r42.name((String) r12.getKey());
        ((Value) r12.getValue()).buildJson(r42);
        goto L34
    L36:
        r42.endObject();
        return;
    L39:
        throw new RuntimeException("Unhandled value type");
    }

    public static Expected<String, Value> fromJson(String r02) {
        return ExpectedFactory.createValue(fromJsonHelper(r02));
    L4:
        e = move-exception;
        return ExpectedFactory.createError(e.getMessage());
    }

    private static Value fromJsonHelper(String r22) {
        return read(new JsonReader(new StringReader(r22)));
    }

    public static Value nullValue() {
        return new Value();
    }

    private static Value read(JsonReader r32) {
        switch(AnonymousClass1.$SwitchMap$com$google$gson$stream$JsonToken[r32.peek().ordinal()]) {
            case 1: goto L34;
            case 2: goto L22;
            case 3: goto L21;
            case 4: goto L18;
            case 5: goto L12;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        HashMap r02 = new HashMap();
        r32.beginObject();
    L8:
        if (r32.hasNext() == false) goto L10;
        r02.put(r32.nextName(), read(r32));
        goto L8
    L10:
        r32.endObject();
        return new Value(r02);
    L12:
        ArrayList r03 = new ArrayList();
        r32.beginArray();
    L14:
        if (r32.hasNext() == false) goto L16;
        r03.add(read(r32));
        goto L14
    L16:
        r32.endArray();
        return new Value(r03);
    L18:
        r32.nextNull();
        return new Value();
    L22:
        String r33 = r32.nextString();
        if (r33.indexOf(46) > (-1)) goto L32;
        if (r33.contains("e") == true) goto L32;
        if (r33.contains("E") == true) goto L32;
        return new Value(Long.valueOf(r33));
    L32:
        return new Value(Double.valueOf(r33));
    L5:
        throw new IllegalArgumentException("Invalid JSON string stream");
    L21:
        return new Value(r32.nextBoolean());
    L34:
        return new Value(r32.nextString());
    }

    public static Value valueOf(double r12) {
        return new Value(Double.valueOf(r12));
    }

    public boolean equals(Object r52) {
        if (r52 != null) goto L6;
        return false;
    L6:
        if ((r52 instanceof Value) == false) goto L23;
        Object r12 = this.contents;
        if (r12 == null) goto L10;
    L13:
        if (r12 != null) goto L15;
        return false;
    L15:
        Value r22 = (Value) r52;
        if (r22.contents != null) goto L19;
        return false;
    L19:
        if (r12.getClass().isAssignableFrom(r22.contents.getClass()) == false) goto L23;
        return this.contents.equals(r22.contents);
    L10:
        if (((Value) r52).contents != null) goto L13;
        return true;
    L23:
        return this.contents.equals(r52);
    }

    public Object getContents() {
        return this.contents;
    }

    public int hashCode() {
        Object r02 = this.contents;
        if (r02 != null) goto L6;
        return 0;
    L6:
        return r02.hashCode();
    }

    public String toJson() {
        StringWriter r02 = new StringWriter();
        JsonWriter r12 = new JsonWriter(r02);     // Catch: Exception -> L7
        buildJson(r12);     // Catch: Throwable -> L9
        r12.close();     // Catch: Exception -> L7
    L17:
        return r02.toString();
    L9:
        th = move-exception;
        r12.close();     // Catch: Throwable -> L12
    L14:
        throw th;     // Catch: Exception -> L7
    L12:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Exception -> L7
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L17
    }

    public String toString() {
        Object r02 = this.contents;
        if (r02 != null) goto L6;
        return "";
    L6:
        return r02.toString();
    }

    public static Value valueOf(long r12) {
        return new Value(Long.valueOf(r12));
    }

    public Value(double r12) {
        this.contents = Double.valueOf(r12);
    }

    public static Value valueOf(boolean r12) {
        return new Value(Boolean.valueOf(r12));
    }

    public static Value valueOf(String r12) {
        return new Value(r12);
    }

    public Value(long r12) {
        this.contents = Long.valueOf(r12);
    }

    public static Value valueOf(List<Value> r12) {
        return new Value(r12);
    }

    public static Value valueOf(HashMap<String, Value> r12) {
        return new Value(r12);
    }

    public Value(boolean r12) {
        this.contents = Boolean.valueOf(r12);
    }

    public Value(String r12) {
        this.contents = r12;
    }

    public Value(List<Value> r12) {
        this.contents = r12;
    }

    public Value(HashMap<String, Value> r12) {
        this.contents = r12;
    }

    private Value() {
        this.contents = null;
    }
}
