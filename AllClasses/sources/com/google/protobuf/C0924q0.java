package com.google.protobuf;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import m3.C1369d;
import t3.C1733u;
import t3.C1734v;
import y3.C1969h;
import y3.C1972k;

/* renamed from: com.google.protobuf.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0924q0 implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10866a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10867b;

    /* renamed from: c, reason: collision with root package name */
    public Iterable f10868c;

    public C0924q0(C1734v r22, C1369d r32) {
        this.f10866a = 1;
        this.f10868c = r22;
        this.f10867b = r32;
    }

    public C0909j a() {
        C0909j r02 = (C0909j) this.f10868c;
        if (r02 == null) goto L20;
    L4:
        ArrayDeque r12 = (ArrayDeque) this.f10867b;
        if (r12 == null) goto L16;
        if (r12.isEmpty() == true) goto L16;
        AbstractC0911k r22 = ((C0925r0) r12.pop()).f10875f;
    L11:
        if ((r22 instanceof C0925r0) == false) goto L13;
        C0925r0 r23 = (C0925r0) r22;
        r12.push(r23);
        r22 = r23.f10874e;
        goto L11
    L13:
        C0909j r24 = (C0909j) r22;
        if (r24.isEmpty() == true) goto L4;
    L17:
        this.f10868c = r24;
        return r02;
    L16:
        r24 = null;
        goto L17
    L20:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch(this.f10866a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return ((Iterator) ((C1369d) this.f10867b).f13415b).hasNext();
    L7:
        if (((C0909j) this.f10868c) == null) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch(this.f10866a) {
            case 0: goto L7;
            default: goto L4;
        };
    L4:
        C1972k r42 = (C1972k) ((C1369d) this.f10867b).next();
        C1734v r02 = (C1734v) this.f10868c;
        v3.F r12 = r02.f15580b;
        boolean r52 = r12.f16172e;
        C1969h r22 = r42.f17077a;
        boolean r6 = r12.f16173f.f13416a.a(r22);
        return new C1733u(r02.f15581c, r42.f17077a, r42, r52, r6);
    L7:
        return a();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch(this.f10866a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        throw new UnsupportedOperationException("QuerySnapshot does not support remove().");
    L7:
        throw new UnsupportedOperationException();
    }

    public C0924q0(AbstractC0911k r32) {
        this.f10866a = 0;
        if ((r32 instanceof C0925r0) == false) goto L9;
        C0925r0 r33 = (C0925r0) r32;
        ArrayDeque r02 = new ArrayDeque(r33.f10877m);
        this.f10867b = r02;
        r02.push(r33);
        AbstractC0911k r34 = r33.f10874e;
    L6:
        if ((r34 instanceof C0925r0) == false) goto L8;
        C0925r0 r35 = (C0925r0) r34;
        ((ArrayDeque) this.f10867b).push(r35);
        r34 = r35.f10874e;
        goto L6
    L8:
        this.f10868c = (C0909j) r34;
        return;
    L9:
        this.f10867b = null;
        this.f10868c = (C0909j) r32;
    }
}
