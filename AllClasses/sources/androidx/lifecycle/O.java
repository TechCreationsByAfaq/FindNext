package androidx.lifecycle;

import E0.E0;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import o5.C1507g;
import p5.AbstractC1557w;
import p5.C1554t;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: f, reason: collision with root package name */
    public static final Class[] f9353f = null;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f9354a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f9355b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f9356c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f9357d;

    /* renamed from: e, reason: collision with root package name */
    public final V1.c f9358e;

    static {
        f9353f = new Class[]{Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};
    }

    public O(HashMap r42) {
        LinkedHashMap r02 = new LinkedHashMap();
        this.f9354a = r02;
        this.f9355b = new LinkedHashMap();
        this.f9356c = new LinkedHashMap();
        this.f9357d = new LinkedHashMap();
        this.f9358e = new E0(this, 1);
        r02.putAll(r42);
    }

    public static Bundle a(O r11) {
        int r12 = 0;
        kotlin.jvm.internal.l.g(r11, "this$0");
        LinkedHashMap r32 = r11.f9355b;
        kotlin.jvm.internal.l.g(r32, "<this>");
        int r42 = r32.size();
        if (r42 == 0) goto L7;
        if (r42 == 1) goto L6;
        Map r33 = AbstractC1557w.d0(r32);
    L8:
        Iterator r34 = r33.entrySet().iterator();
    L9:
        boolean r43 = r34.hasNext();
        LinkedHashMap r52 = r11.f9354a;
        A r6 = null;
        if (r43 == false) goto L32;
        Map.Entry r44 = (Map.Entry) r34.next();
        String r7 = (String) r44.getKey();
        Bundle r45 = ((V1.c) r44.getValue()).a();
        kotlin.jvm.internal.l.g(r7, "key");
        if (r45 == null) goto L19;
        Class[] r8 = f9353f;
        int r9 = 0;
    L16:
        if (r9 >= 29) goto L31;
        Class r10 = r8[r9];
        kotlin.jvm.internal.l.d(r10);
        if (r10.isInstance(r45) == true) goto L19;
        r9 = r9 + 1;
        goto L16
    L31:
        throw new IllegalArgumentException("Can't put value with type " + r45.getClass() + " into saved state");
    L19:
        Object r82 = r11.f9356c.get(r7);
        if ((r82 instanceof A) == false) goto L22;
        r6 = (A) r82;
    L22:
        if (r6 == null) goto L24;
        r6.h(r45);
    L25:
        O5.A r53 = (O5.A) r11.f9357d.get(r7);
        if (r53 == null) goto L9;
        ((O5.S) r53).g(r45);
        goto L9
    L24:
        r52.put(r7, r45);
        goto L25
    L32:
        Set r112 = r52.keySet();
        ArrayList r35 = new ArrayList(r112.size());
        ArrayList r46 = new ArrayList(r35.size());
        Iterator r113 = r112.iterator();
    L34:
        if (r113.hasNext() == false) goto L36;
        String r72 = (String) r113.next();
        r35.add(r72);
        r46.add(r52.get(r72));
        goto L34
    L36:
        C1507g[] r47 = {new C1507g("keys", r35), new C1507g("values", r46)};
        Bundle r114 = new Bundle(2);
    L37:
        if (r12 >= 2) goto L129;
        C1507g r36 = r47[r12];
        String r54 = (String) r36.f14126a;
        Object r37 = r36.f14127b;
        if (r37 != null) goto L42;
        r114.putString(r54, null);
    L126:
        r12 = r12 + 1;
        goto L37
    L42:
        if ((r37 instanceof Boolean) == false) goto L45;
        r114.putBoolean(r54, ((Boolean) r37).booleanValue());
        goto L126
    L45:
        if ((r37 instanceof Byte) == false) goto L48;
        r114.putByte(r54, ((Number) r37).byteValue());
        goto L126
    L48:
        if ((r37 instanceof Character) == false) goto L51;
        r114.putChar(r54, ((Character) r37).charValue());
        goto L126
    L51:
        if ((r37 instanceof Double) == false) goto L54;
        r114.putDouble(r54, ((Number) r37).doubleValue());
        goto L126
    L54:
        if ((r37 instanceof Float) == false) goto L57;
        r114.putFloat(r54, ((Number) r37).floatValue());
        goto L126
    L57:
        if ((r37 instanceof Integer) == false) goto L60;
        r114.putInt(r54, ((Number) r37).intValue());
        goto L126
    L60:
        if ((r37 instanceof Long) == false) goto L63;
        r114.putLong(r54, ((Number) r37).longValue());
        goto L126
    L63:
        if ((r37 instanceof Short) == false) goto L66;
        r114.putShort(r54, ((Number) r37).shortValue());
        goto L126
    L66:
        if ((r37 instanceof Bundle) == false) goto L69;
        r114.putBundle(r54, (Bundle) r37);
        goto L126
    L69:
        if ((r37 instanceof CharSequence) == false) goto L72;
        r114.putCharSequence(r54, (CharSequence) r37);
        goto L126
    L72:
        if ((r37 instanceof Parcelable) == false) goto L75;
        r114.putParcelable(r54, (Parcelable) r37);
        goto L126
    L75:
        if ((r37 instanceof boolean[]) == false) goto L78;
        r114.putBooleanArray(r54, (boolean[]) r37);
        goto L126
    L78:
        if ((r37 instanceof byte[]) == false) goto L81;
        r114.putByteArray(r54, (byte[]) r37);
        goto L126
    L81:
        if ((r37 instanceof char[]) == false) goto L84;
        r114.putCharArray(r54, (char[]) r37);
        goto L126
    L84:
        if ((r37 instanceof double[]) == false) goto L87;
        r114.putDoubleArray(r54, (double[]) r37);
        goto L126
    L87:
        if ((r37 instanceof float[]) == false) goto L90;
        r114.putFloatArray(r54, (float[]) r37);
        goto L126
    L90:
        if ((r37 instanceof int[]) == false) goto L93;
        r114.putIntArray(r54, (int[]) r37);
        goto L126
    L93:
        if ((r37 instanceof long[]) == false) goto L96;
        r114.putLongArray(r54, (long[]) r37);
        goto L126
    L96:
        if ((r37 instanceof short[]) == false) goto L99;
        r114.putShortArray(r54, (short[]) r37);
        goto L126
    L99:
        if ((r37 instanceof Object[]) == false) goto L115;
        Class<?> r73 = r37.getClass().getComponentType();
        kotlin.jvm.internal.l.d(r73);
        if (Parcelable.class.isAssignableFrom(r73) == false) goto L104;
        r114.putParcelableArray(r54, (Parcelable[]) r37);
        goto L126
    L104:
        if (String.class.isAssignableFrom(r73) == false) goto L107;
        r114.putStringArray(r54, (String[]) r37);
        goto L126
    L107:
        if (CharSequence.class.isAssignableFrom(r73) == false) goto L110;
        r114.putCharSequenceArray(r54, (CharSequence[]) r37);
        goto L126
    L110:
        if (Serializable.class.isAssignableFrom(r73) == false) goto L113;
        r114.putSerializable(r54, (Serializable) r37);
        goto L126
    L113:
        throw new IllegalArgumentException("Illegal value array type " + r73.getCanonicalName() + " for key \"" + r54 + '\"');
    L115:
        if ((r37 instanceof Serializable) == false) goto L118;
        r114.putSerializable(r54, (Serializable) r37);
        goto L126
    L118:
        if ((r37 instanceof IBinder) == false) goto L121;
        r114.putBinder(r54, (IBinder) r37);
        goto L126
    L121:
        if ((r37 instanceof Size) == false) goto L124;
        n1.c.a(r114, r54, (Size) r37);
        goto L126
    L124:
        if ((r37 instanceof SizeF) == false) goto L128;
        n1.c.b(r114, r54, (SizeF) r37);
        goto L126
    L128:
        throw new IllegalArgumentException("Illegal value type " + r37.getClass().getCanonicalName() + " for key \"" + r54 + '\"');
    L129:
        return r114;
    L6:
        r33 = AbstractC1557w.e0(r32);
        goto L8
    L7:
        r33 = C1554t.f14915a;
        goto L8
    }

    public O() {
        this.f9354a = new LinkedHashMap();
        this.f9355b = new LinkedHashMap();
        this.f9356c = new LinkedHashMap();
        this.f9357d = new LinkedHashMap();
        this.f9358e = new E0(this, 1);
    }
}
