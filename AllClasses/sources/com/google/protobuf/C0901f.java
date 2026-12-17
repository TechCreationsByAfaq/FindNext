package com.google.protobuf;

import java.util.NoSuchElementException;

/* renamed from: com.google.protobuf.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0901f extends AbstractC0903g {

    /* renamed from: a, reason: collision with root package name */
    public int f10795a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10796b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC0911k f10797c;

    public C0901f(AbstractC0911k r22) {
        this.f10797c = r22;
        this.f10795a = 0;
        this.f10796b = r22.size();
    }

    @Override // com.google.protobuf.AbstractC0903g
    public final byte a() {
        int r02 = this.f10795a;
        if (r02 >= this.f10796b) goto L7;
        this.f10795a = r02 + 1;
        return this.f10797c.n(r02);
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f10795a >= this.f10796b) goto L5;
        return true;
    L5:
        return false;
    }
}
