package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.protobuf.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0892a0 extends LinkedHashMap {

    /* renamed from: b, reason: collision with root package name */
    public static final C0892a0 f10787b = null;

    /* renamed from: a, reason: collision with root package name */
    public boolean f10788a;

    static {
        C0892a0 r02 = new C0892a0();
        f10787b = r02;
        r02.f10788a = false;
    }

    public C0892a0() {
        this.f10788a = true;
    }

    public static int b(Object r52) {
        if ((r52 instanceof byte[]) == false) goto L12;
        byte[] r53 = (byte[]) r52;
        Charset r12 = K.f10723a;
        int r13 = r53.length;
        int r22 = 0;
        int r32 = r13;
    L5:
        if (r22 >= r13) goto L7;
        r32 = (r32 * 31) + r53[r22];
        r22 = r22 + 1;
        goto L5
    L7:
        if (r32 != 0) goto L10;
        return 1;
    L10:
        return r32;
    L12:
        if ((r52 instanceof H) == true) goto L16;
        return r52.hashCode();
    L16:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        f();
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

    public final void f() {
        if (this.f10788a == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    public final C0892a0 g() {
        if (isEmpty() == true) goto L7;
        C0892a0 r02 = new C0892a0(this);
        r02.f10788a = true;
        return r02;
    L7:
        return new C0892a0();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator r02 = entrySet().iterator();
        int r12 = 0;
    L4:
        if (r02.hasNext() == false) goto L6;
        Map.Entry r22 = (Map.Entry) r02.next();
        int r32 = b(r22.getKey());
        r12 = r12 + (b(r22.getValue()) ^ r32);
        goto L4
    L6:
        return r12;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object r22, Object r32) {
        f();
        Charset r02 = K.f10723a;
        r22.getClass();
        r32.getClass();
        return super.put(r22, r32);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map r42) {
        f();
        Iterator r02 = r42.keySet().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        Object r12 = r02.next();
        Charset r22 = K.f10723a;
        r12.getClass();
        r42.get(r12).getClass();
        goto L4
    L6:
        super.putAll(r42);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object r12) {
        f();
        return super.remove(r12);
    }
}
