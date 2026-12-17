package com.google.protobuf;

import java.util.Map;

/* loaded from: classes.dex */
public final class y0 implements Map.Entry, Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final Comparable f10903a;

    /* renamed from: b, reason: collision with root package name */
    public Object f10904b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0931u0 f10905c;

    public y0(C0931u0 r12, Comparable r22, Object r32) {
        this.f10905c = r12;
        this.f10903a = r22;
        this.f10904b = r32;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object r22) {
        Comparable r23 = ((y0) r22).f10903a;
        return this.f10903a.compareTo(r23);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof Map.Entry) == true) goto L8;
        return false;
    L8:
        Map.Entry r53 = (Map.Entry) r52;
        Object r12 = r53.getKey();
        Comparable r32 = this.f10903a;
        if (r32 != null) goto L13;
        if (r12 != null) goto L12;
        boolean r13 = true;
    L14:
        if (r13 == false) goto L24;
        Object r14 = this.f10904b;
        Object r54 = r53.getValue();
        if (r14 != null) goto L20;
        if (r54 != null) goto L19;
        boolean r55 = true;
    L21:
        if (r55 == false) goto L24;
        return true;
    L19:
        r55 = false;
        goto L21
    L20:
        r55 = r14.equals(r54);
    L24:
        return false;
    L12:
        r13 = false;
        goto L14
    L13:
        r13 = r32.equals(r12);
        goto L14
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f10903a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f10904b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int r02 = 0;
        Comparable r12 = this.f10903a;
        if (r12 != null) goto L5;
        int r13 = 0;
    L6:
        Object r22 = this.f10904b;
        if (r22 == null) goto L11;
        r02 = r22.hashCode();
    L11:
        return r02 ^ r13;
    L5:
        r13 = r12.hashCode();
        goto L6
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object r22) {
        this.f10905c.c();
        Object r02 = this.f10904b;
        this.f10904b = r22;
        return r02;
    }

    public final String toString() {
        return this.f10903a + "=" + this.f10904b;
    }
}
