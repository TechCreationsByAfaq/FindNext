package com.google.protobuf;

import java.util.NoSuchElementException;

/* renamed from: com.google.protobuf.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0922p0 extends AbstractC0903g {

    /* renamed from: a, reason: collision with root package name */
    public final C0924q0 f10861a;

    /* renamed from: b, reason: collision with root package name */
    public AbstractC0903g f10862b;

    public C0922p0(C0925r0 r22) {
        this.f10861a = new C0924q0(r22);
        this.f10862b = b();
    }

    @Override // com.google.protobuf.AbstractC0903g
    public final byte a() {
        AbstractC0903g r02 = this.f10862b;
        if (r02 == null) goto L9;
        byte r03 = r02.a();
        if (this.f10862b.hasNext() == true) goto L7;
        this.f10862b = b();
    L7:
        return r03;
    L9:
        throw new NoSuchElementException();
    }

    public final C0901f b() {
        C0924q0 r02 = this.f10861a;
        if (r02.hasNext() == true) goto L7;
        return null;
    L7:
        return new C0901f(r02.a());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f10862b == null) goto L5;
        return true;
    L5:
        return false;
    }
}
