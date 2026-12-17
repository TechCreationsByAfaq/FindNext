package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class N extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    public Iterator f10736a;

    /* renamed from: b, reason: collision with root package name */
    public ByteBuffer f10737b;

    /* renamed from: c, reason: collision with root package name */
    public int f10738c;

    /* renamed from: d, reason: collision with root package name */
    public int f10739d;

    /* renamed from: e, reason: collision with root package name */
    public int f10740e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f10741f;

    /* renamed from: l, reason: collision with root package name */
    public byte[] f10742l;

    /* renamed from: m, reason: collision with root package name */
    public int f10743m;

    /* renamed from: n, reason: collision with root package name */
    public long f10744n;

    public final boolean b() {
        this.f10739d++;
        Iterator r02 = this.f10736a;
        if (r02.hasNext() == true) goto L5;
        return false;
    L5:
        ByteBuffer r03 = (ByteBuffer) r02.next();
        this.f10737b = r03;
        this.f10740e = r03.position();
        if (this.f10737b.hasArray() == false) goto L8;
        this.f10741f = true;
        this.f10742l = this.f10737b.array();
        this.f10743m = this.f10737b.arrayOffset();
    L9:
        return true;
    L8:
        this.f10741f = false;
        this.f10744n = L0.f10729c.j(L0.g, this.f10737b);
        this.f10742l = null;
        goto L9
    }

    public final void c(int r22) {
        int r02 = this.f10740e + r22;
        this.f10740e = r02;
        if (r02 != this.f10737b.limit()) goto L6;
        b();
        return;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f10739d != this.f10738c) goto L7;
        return -1;
    L7:
        if (this.f10741f == false) goto L10;
        int r02 = this.f10742l[this.f10740e + this.f10743m] & 255;
        c(1);
        return r02;
    L10:
        int r03 = L0.f10729c.e(this.f10740e + this.f10744n) & 255;
        c(1);
        return r03;
    }

    @Override // java.io.InputStream
    public final int read(byte[] r42, int r52, int r6) {
        if (this.f10739d != this.f10738c) goto L6;
        return -1;
    L6:
        int r02 = this.f10737b.limit();
        int r12 = this.f10740e;
        int r03 = r02 - r12;
        if (r6 <= r03) goto L10;
        r6 = r03;
    L10:
        if (this.f10741f == false) goto L12;
        System.arraycopy(this.f10742l, r12 + this.f10743m, r42, r52, r6);
        c(r6);
    L13:
        return r6;
    L12:
        int r04 = this.f10737b.position();
        this.f10737b.position(this.f10740e);
        this.f10737b.get(r42, r52, r6);
        this.f10737b.position(r04);
        c(r6);
        goto L13
    }
}
