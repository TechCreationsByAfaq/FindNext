package com.google.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* renamed from: com.google.protobuf.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0931u0 extends AbstractMap {

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f10884l = 0;

    /* renamed from: a, reason: collision with root package name */
    public final int f10885a;

    /* renamed from: b, reason: collision with root package name */
    public List f10886b;

    /* renamed from: c, reason: collision with root package name */
    public Map f10887c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f10888d;

    /* renamed from: e, reason: collision with root package name */
    public volatile androidx.datastore.preferences.protobuf.c0 f10889e;

    /* renamed from: f, reason: collision with root package name */
    public Map f10890f;

    public C0931u0(int r12) {
        this.f10885a = r12;
        this.f10886b = Collections.emptyList();
        this.f10887c = Collections.emptyMap();
        this.f10890f = Collections.emptyMap();
    }

    public final int b(Comparable r52) {
        int r02 = this.f10886b.size();
        int r12 = r02 - 1;
        if (r12 < 0) goto L11;
        int r22 = r52.compareTo(((y0) this.f10886b.get(r12)).f10903a);
        if (r22 <= 0) goto L9;
        int r03 = r02 + 1;
    L8:
        return -r03;
    L9:
        if (r22 != 0) goto L11;
        return r12;
    L11:
        int r04 = 0;
    L12:
        if (r04 > r12) goto L19;
        int r23 = (r04 + r12) / 2;
        int r32 = r52.compareTo(((y0) this.f10886b.get(r23)).f10903a);
        if (r32 < 0) goto L15;
        if (r32 <= 0) goto L18;
        r04 = r23 + 1;
        goto L12
    L18:
        return r23;
    L15:
        r12 = r23 - 1;
        goto L12
    L19:
        r03 = r04 + 1;
        goto L8
    }

    public final void c() {
        if (this.f10888d == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        c();
        if (this.f10886b.isEmpty() == true) goto L6;
        this.f10886b.clear();
    L6:
        if (this.f10887c.isEmpty() == true) goto L9;
        this.f10887c.clear();
        return;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object r22) {
        Comparable r23 = (Comparable) r22;
        if (b(r23) < 0) goto L5;
    L8:
        return true;
    L5:
        if (this.f10887c.containsKey(r23) == true) goto L8;
        return false;
    }

    public final Map.Entry e(int r22) {
        return (Map.Entry) this.f10886b.get(r22);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f10889e != null) goto L6;
        this.f10889e = new androidx.datastore.preferences.protobuf.c0(this, 1);
    L6:
        return this.f10889e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C0931u0) == false) goto L8;
        C0931u0 r82 = (C0931u0) r8;
        int r12 = size();
        if (r12 == r82.size()) goto L12;
        return false;
    L12:
        int r22 = this.f10886b.size();
        if (r22 != r82.f10886b.size()) goto L15;
        int r42 = 0;
    L17:
        if (r42 >= r22) goto L22;
        if (e(r42).equals(r82.e(r42)) == false) goto L20;
        r42 = r42 + 1;
        goto L17
    L20:
        return false;
    L22:
        if (r22 != r12) goto L24;
        return true;
    L24:
        return this.f10887c.equals(r82.f10887c);
    L15:
        return ((AbstractSet) entrySet()).equals(r82.entrySet());
    L8:
        return super.equals(r8);
    }

    public final Iterable f() {
        if (this.f10887c.isEmpty() == false) goto L6;
        return x0.f10897b;
    L6:
        return this.f10887c.entrySet();
    }

    public final SortedMap g() {
        c();
        if (this.f10887c.isEmpty() == false) goto L8;
        if ((this.f10887c instanceof TreeMap) == true) goto L8;
        TreeMap r02 = new TreeMap();
        this.f10887c = r02;
        this.f10890f = r02.descendingMap();
    L8:
        return (SortedMap) this.f10887c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object r22) {
        Comparable r23 = (Comparable) r22;
        int r02 = b(r23);
        if (r02 < 0) goto L7;
        return ((y0) this.f10886b.get(r02)).f10904b;
    L7:
        return this.f10887c.get(r23);
    }

    public final Object h(Comparable r52, Object r6) {
        c();
        int r02 = b(r52);
        if (r02 >= 0) goto L5;
        c();
        boolean r12 = this.f10886b.isEmpty();
        int r22 = this.f10885a;
        if (r12 == true) goto L9;
    L11:
        int r03 = -(r02 + 1);
        if (r03 < r22) goto L16;
        return g().put(r52, r6);
    L16:
        if (this.f10886b.size() != r22) goto L18;
        y0 r13 = (y0) this.f10886b.remove(r22 - 1);
        g().put(r13.f10903a, r13.f10904b);
    L18:
        this.f10886b.add(r03, new y0(this, r52, r6));
        return null;
    L9:
        if ((this.f10886b instanceof ArrayList) == true) goto L11;
        this.f10886b = new ArrayList(r22);
        goto L11
    L5:
        return ((y0) this.f10886b.get(r02)).setValue(r6);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int r02 = this.f10886b.size();
        int r12 = 0;
        int r22 = 0;
    L3:
        if (r12 >= r02) goto L6;
        r22 = r22 + ((y0) this.f10886b.get(r12)).hashCode();
        r12 = r12 + 1;
        goto L3
    L6:
        if (this.f10887c.size() > 0) goto L8;
        return r22;
    L8:
        return r22 + this.f10887c.hashCode();
    }

    public final Object j(int r6) {
        c();
        Object r62 = ((y0) this.f10886b.remove(r6)).f10904b;
        if (this.f10887c.isEmpty() == true) goto L5;
        Iterator r02 = g().entrySet().iterator();
        List r12 = this.f10886b;
        Map.Entry r32 = (Map.Entry) r02.next();
        r12.add(new y0(this, (Comparable) r32.getKey(), r32.getValue()));
        r02.remove();
    L5:
        return r62;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object r12, Object r22) {
        return h((Comparable) r12, r22);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object r22) {
        c();
        Comparable r23 = (Comparable) r22;
        int r02 = b(r23);
        if (r02 < 0) goto L7;
        return j(r02);
    L7:
        if (this.f10887c.isEmpty() == false) goto L11;
        return null;
    L11:
        return this.f10887c.remove(r23);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        int r02 = this.f10886b.size();
        return this.f10887c.size() + r02;
    }
}
