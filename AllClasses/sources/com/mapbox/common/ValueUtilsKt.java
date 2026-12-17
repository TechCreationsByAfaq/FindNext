package com.mapbox.common;

import android.os.BaseBundle;
import android.os.Bundle;
import com.mapbox.bindgen.Value;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class ValueUtilsKt {
    private static final String TAG = "ValueUtils";

    private static final Value arrayToValue(Object r6) {
        int r12 = 0;
        if ((r6 instanceof boolean[]) == false) goto L8;
        boolean[] r62 = (boolean[]) r6;
        ArrayList r02 = new ArrayList(r62.length);
        int r32 = r62.length;
    L5:
        if (r12 >= r32) goto L33;
        r02.add(Value.valueOf(r62[r12]));
        r12 = r12 + 1;
    L33:
        if (r02 != null) goto L36;
        return null;
    L36:
        return Value.valueOf(r02);
    L8:
        if ((r6 instanceof byte[]) == false) goto L13;
        byte[] r63 = (byte[]) r6;
        r02 = new ArrayList(r63.length);
        int r33 = r63.length;
    L10:
        if (r12 >= r33) goto L33;
        r02.add(Value.valueOf(r63[r12]));
        r12 = r12 + 1;
        goto L10
    L13:
        if ((r6 instanceof int[]) == false) goto L18;
        int[] r64 = (int[]) r6;
        r02 = new ArrayList(r64.length);
        int r34 = r64.length;
    L15:
        if (r12 >= r34) goto L33;
        r02.add(Value.valueOf(r64[r12]));
        r12 = r12 + 1;
        goto L15
    L18:
        if ((r6 instanceof long[]) == false) goto L23;
        long[] r65 = (long[]) r6;
        r02 = new ArrayList(r65.length);
        int r35 = r65.length;
    L20:
        if (r12 >= r35) goto L33;
        r02.add(Value.valueOf(r65[r12]));
        r12 = r12 + 1;
        goto L20
    L23:
        if ((r6 instanceof float[]) == false) goto L28;
        float[] r66 = (float[]) r6;
        r02 = new ArrayList(r66.length);
        int r36 = r66.length;
    L25:
        if (r12 >= r36) goto L33;
        r02.add(Value.valueOf(r66[r12]));
        r12 = r12 + 1;
        goto L25
    L28:
        if ((r6 instanceof double[]) == false) goto L32;
        double[] r67 = (double[]) r6;
        r02 = new ArrayList(r67.length);
        int r37 = r67.length;
    L30:
        if (r12 >= r37) goto L33;
        r02.add(Value.valueOf(r67[r12]));
        r12 = r12 + 1;
        goto L30
    L32:
        r02 = null;
        goto L33
    }

    public static final Value toValue(BaseBundle r6) {
        l.g(r6, "<this>");
        HashMap r02 = new HashMap();
        if (r6.isEmpty() == false) goto L6;
        Value r62 = Value.valueOf(r02);
        l.f(r62, "valueOf(map)");
        return r62;
    L6:
        Iterator<String> r12 = r6.keySet().iterator();
    L8:
        if (r12.hasNext() == false) goto L19;
        String r32 = r12.next();
        Object r42 = r6.get(r32);
        if (r42 == null) goto L8;
        if ((r42 instanceof Bundle) == false) goto L16;
        if (r42.equals(r6) == false) goto L16;
        Log.warning(TAG, "This bundle contains reference to itself");
    L16:
        Value r43 = toValue(r42);
        if (r43 == null) goto L8;
        Value r33 = (Value) r02.put(r32, r43);
        goto L8
    L19:
        Value r63 = Value.valueOf(r02);
        l.f(r63, "valueOf(map)");
        return r63;
    }

    public static /* synthetic */ Value toValue$default(Float r02, boolean r12, int r22, Object r32) {
        if ((r22 & 1) == 0) goto L6;
        r12 = true;
    L6:
        return toValue(r02, r12);
    }

    public static /* synthetic */ Value toValue$default(Double r02, boolean r12, int r22, Object r32) {
        if ((r22 & 1) == 0) goto L6;
        r12 = true;
    L6:
        return toValue(r02, r12);
    }

    public static final Value toValue(String r12) {
        if (r12 == null) goto L5;
        Value r13 = Value.valueOf(r12);
        l.f(r13, "valueOf(this)");
        return r13;
    L5:
        Value r14 = Value.nullValue();
        l.f(r14, "nullValue()");
        return r14;
    }

    public static final Value toValue(Boolean r12) {
        if (r12 == null) goto L5;
        Value r13 = Value.valueOf(r12.booleanValue());
        l.f(r13, "valueOf(it)");
        return r13;
    L5:
        Value r14 = Value.nullValue();
        l.f(r14, "nullValue()");
        return r14;
    }

    public static final Value toValue(Integer r22) {
        if (r22 == null) goto L5;
        Value r23 = Value.valueOf(r22.intValue());
        l.f(r23, "valueOf(it.toLong())");
        return r23;
    L5:
        Value r24 = Value.nullValue();
        l.f(r24, "nullValue()");
        return r24;
    }

    public static final Value toValue(Long r22) {
        if (r22 == null) goto L5;
        Value r23 = Value.valueOf(r22.longValue());
        l.f(r23, "valueOf(it)");
        return r23;
    L5:
        Value r24 = Value.nullValue();
        l.f(r24, "nullValue()");
        return r24;
    }

    public static final Value toValue(Float r12, boolean r22) {
        if (r12 == null) goto L14;
        float r02 = r12.floatValue();
        if (r22 == false) goto L12;
        float r13 = r12.floatValue();
        if (Float.isInfinite(r13) == true) goto L11;
        if (Float.isNaN(r13) == false) goto L12;
    L11:
        throw new IllegalArgumentException("Value can not be Double.NaN, Double.POSITIVE_INFINITY or Double.NEGATIVE_INFINITY");
    L12:
        Value r14 = Value.valueOf(r02);
        l.f(r14, "valueOf(it.toDouble())");
        return r14;
    L14:
        Value r15 = Value.nullValue();
        l.f(r15, "nullValue()");
        return r15;
    }

    public static final Value toValue(Double r32, boolean r42) {
        if (r32 == null) goto L14;
        double r02 = r32.doubleValue();
        if (r42 == false) goto L12;
        double r33 = r32.doubleValue();
        if (Double.isInfinite(r33) == true) goto L11;
        if (Double.isNaN(r33) == false) goto L12;
    L11:
        throw new IllegalArgumentException("Value can not be Float.NaN, Float.POSITIVE_INFINITY or Float.NEGATIVE_INFINITY");
    L12:
        Value r34 = Value.valueOf(r02);
        l.f(r34, "valueOf(it)");
        return r34;
    L14:
        Value r35 = Value.nullValue();
        l.f(r35, "nullValue()");
        return r35;
    }

    public static final Value toValue(List<? extends Value> r12) {
        if (r12 == null) goto L5;
        Value r13 = Value.valueOf(r12);
        l.f(r13, "valueOf(this)");
        return r13;
    L5:
        Value r14 = Value.nullValue();
        l.f(r14, "nullValue()");
        return r14;
    }

    public static final Value toValue(HashMap<String, Value> r12) {
        if (r12 == null) goto L5;
        Value r13 = Value.valueOf(r12);
        l.f(r13, "valueOf(this)");
        return r13;
    L5:
        Value r14 = Value.nullValue();
        l.f(r14, "nullValue()");
        return r14;
    }

    private static final Value toValue(Object r22) {
        if ((r22 instanceof Byte) == false) goto L6;
        return Value.valueOf(((Number) r22).byteValue());
    L6:
        if ((r22 instanceof Integer) == false) goto L9;
        return Value.valueOf(((Number) r22).intValue());
    L9:
        if ((r22 instanceof Long) == false) goto L12;
        return Value.valueOf(((Number) r22).longValue());
    L12:
        if ((r22 instanceof Float) == false) goto L15;
        return Value.valueOf(((Number) r22).floatValue());
    L15:
        if ((r22 instanceof Double) == false) goto L18;
        return Value.valueOf(((Number) r22).doubleValue());
    L18:
        if ((r22 instanceof Boolean) == false) goto L21;
        return Value.valueOf(((Boolean) r22).booleanValue());
    L21:
        if ((r22 instanceof String) == true) goto L52;
        boolean r12 = true;
        if ((r22 instanceof boolean[]) == false) goto L26;
        boolean r02 = true;
    L27:
        if (r02 == false) goto L29;
        boolean r03 = true;
    L30:
        if (r03 == false) goto L32;
        boolean r04 = true;
    L33:
        if (r04 == false) goto L35;
        boolean r05 = true;
    L36:
        if (r05 == true) goto L39;
        r12 = r22 instanceof double[];
    L39:
        if (r12 == false) goto L42;
        return arrayToValue(r22);
    L42:
        if ((r22 instanceof Bundle) == true) goto L54;
        Log.warning(TAG, "Type is not supported: " + r22.getClass().getCanonicalName());
        return null;
    L54:
        return toValue((BaseBundle) r22);
    L35:
        r05 = r22 instanceof float[];
        goto L36
    L32:
        r04 = r22 instanceof long[];
        goto L33
    L29:
        r03 = r22 instanceof int[];
        goto L30
    L26:
        r02 = r22 instanceof byte[];
        goto L27
    L52:
        return Value.valueOf((String) r22);
    }
}
