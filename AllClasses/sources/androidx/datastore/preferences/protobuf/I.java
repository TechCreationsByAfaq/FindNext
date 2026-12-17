package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class I extends LinkedHashMap {

    /* renamed from: b, reason: collision with root package name */
    public static final I f9172b = null;

    /* renamed from: a, reason: collision with root package name */
    public boolean f9173a;

    static {
        I r02 = new I();
        f9172b = r02;
        r02.f9173a = false;
    }

    public I() {
        this.f9173a = true;
    }

    public final void b() {
        if (this.f9173a == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (isEmpty() == false) goto L6;
        return Collections.emptySet();
    L6:
        return super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object r7) {
        if ((r7 instanceof Map) == false) goto L33;
        Map r72 = (Map) r7;
        if (this != r72) goto L8;
    L6:
        boolean r73 = true;
    L24:
        if (r73 == true) goto L26;
        return false;
    L26:
        return true;
    L8:
        if (size() == r72.size()) goto L10;
    L9:
        r73 = false;
        goto L24
    L10:
        Iterator r22 = entrySet().iterator();
    L12:
        if (r22.hasNext() == false) goto L6;
        Map.Entry r32 = (Map.Entry) r22.next();
        if (r72.containsKey(r32.getKey()) == false) goto L9;
        Object r42 = r32.getValue();
        Object r33 = r72.get(r32.getKey());
        if ((r42 instanceof byte[]) == true) goto L19;
    L21:
        boolean r34 = r42.equals(r33);
    L22:
        if (r34 == true) goto L12;
    L19:
        if ((r33 instanceof byte[]) == false) goto L21;
        r34 = Arrays.equals((byte[]) r42, (byte[]) r33);
        goto L22
    L33:
        return false;
    }

    public final I f() {
        if (isEmpty() == true) goto L7;
        I r02 = new I(this);
        r02.f9173a = true;
        return r02;
    L7:
        return new I();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator r12 = entrySet().iterator();
        int r32 = 0;
    L4:
        if (r12.hasNext() == false) goto L22;
        Map.Entry r42 = (Map.Entry) r12.next();
        Object r52 = r42.getKey();
        if ((r52 instanceof byte[]) == false) goto L12;
        byte[] r53 = (byte[]) r52;
        Charset r6 = AbstractC0682x.f9305a;
        int r62 = r53.length;
        int r7 = 0;
        int r8 = r62;
    L8:
        if (r7 >= r62) goto L10;
        r8 = (r8 * 31) + r53[r7];
        r7 = r7 + 1;
        goto L8
    L10:
        if (r8 != 0) goto L13;
        r8 = 1;
    L13:
        Object r43 = r42.getValue();
        if ((r43 instanceof byte[]) == false) goto L20;
        byte[] r44 = (byte[]) r43;
        Charset r54 = AbstractC0682x.f9305a;
        int r55 = r44.length;
        int r63 = 0;
        int r72 = r55;
    L16:
        if (r63 >= r55) goto L18;
        r72 = (r72 * 31) + r44[r63];
        r63 = r63 + 1;
        goto L16
    L18:
        if (r72 != 0) goto L21;
        r72 = 1;
    L21:
        r32 = r32 + (r8 ^ r72);
        goto L4
    L20:
        r72 = r43.hashCode();
        goto L21
    L12:
        r8 = r52.hashCode();
        goto L13
    L22:
        return r32;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object r22, Object r32) {
        b();
        Charset r02 = AbstractC0682x.f9305a;
        r22.getClass();
        r32.getClass();
        return super.put(r22, r32);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map r42) {
        b();
        Iterator r02 = r42.keySet().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        Object r12 = r02.next();
        Charset r22 = AbstractC0682x.f9305a;
        r12.getClass();
        r42.get(r12).getClass();
        goto L4
    L6:
        super.putAll(r42);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object r12) {
        b();
        return super.remove(r12);
    }
}
