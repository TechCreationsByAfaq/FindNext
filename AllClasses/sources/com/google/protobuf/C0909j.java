package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;

/* renamed from: com.google.protobuf.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0909j extends AbstractC0911k {

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f10819d;

    public C0909j(byte[] r12) {
        r12.getClass();
        this.f10819d = r12;
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final ByteBuffer a() {
        int r02 = y();
        int r12 = size();
        return ByteBuffer.wrap(this.f10819d, r02, r12).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.AbstractC0911k
    public byte d(int r22) {
        return this.f10819d[r22];
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof AbstractC0911k) == true) goto L9;
        return false;
    L9:
        if (size() == ((AbstractC0911k) r52).size()) goto L12;
        return false;
    L12:
        if (size() != 0) goto L15;
        return true;
    L15:
        if ((r52 instanceof C0909j) == false) goto L24;
        C0909j r53 = (C0909j) r52;
        int r02 = this.f10826a;
        int r12 = r53.f10826a;
        if (r02 == 0) goto L22;
        if (r12 == 0) goto L22;
        if (r02 == r12) goto L22;
        return false;
    L22:
        return x(r53, 0, size());
    L24:
        return r52.equals(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0901f(this);
    }

    @Override // com.google.protobuf.AbstractC0911k
    public void l(int r22, byte[] r32, int r42, int r52) {
        System.arraycopy(this.f10819d, r22, r32, r42, r52);
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final int m() {
        return 0;
    }

    @Override // com.google.protobuf.AbstractC0911k
    public byte n(int r22) {
        return this.f10819d[r22];
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final boolean o() {
        return true;
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final boolean p() {
        int r02 = y();
        int r12 = size() + r02;
        if (O0.f10757a.U(0, this.f10819d, r02, r12) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final AbstractC0919o q() {
        int r02 = y();
        int r12 = size();
        return AbstractC0919o.f(this.f10819d, r02, r12, true);
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final int r(int r32, int r42, int r52) {
        int r02 = y() + r42;
        Charset r43 = K.f10723a;
        int r44 = r02;
    L4:
        if (r44 >= (r02 + r52)) goto L6;
        r32 = (r32 * 31) + this.f10819d[r44];
        r44 = r44 + 1;
        goto L4
    L6:
        return r32;
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final int s(int r32, int r42, int r52) {
        int r02 = y() + r42;
        x0 r43 = O0.f10757a;
        byte[] r12 = this.f10819d;
        return r43.U(r32, r12, r02, r52 + r02);
    }

    @Override // com.google.protobuf.AbstractC0911k
    public int size() {
        return this.f10819d.length;
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final AbstractC0911k t(int r32, int r42) {
        int r43 = AbstractC0911k.i(r32, r42, size());
        if (r43 == 0) goto L5;
        int r12 = y() + r32;
        return new C0907i(this.f10819d, r12, r43);
    L5:
        return AbstractC0911k.f10824b;
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final String v(Charset r52) {
        int r12 = y();
        int r22 = size();
        return new String(this.f10819d, r12, r22, r52);
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final void w(r r42) {
        int r02 = y();
        int r12 = size();
        r42.W(this.f10819d, r02, r12);
    }

    public final boolean x(C0909j r52, int r6, int r7) {
        if (r7 > r52.size()) goto L21;
        int r02 = r6 + r7;
        if (r02 > r52.size()) goto L19;
        if ((r52 instanceof C0909j) == false) goto L17;
        int r03 = y() + r7;
        int r72 = y();
        int r12 = r52.y() + r6;
    L9:
        if (r72 >= r03) goto L14;
        if (this.f10819d[r72] != r52.f10819d[r12]) goto L12;
        r72 = r72 + 1;
        r12 = r12 + 1;
        goto L9
    L12:
        return false;
    L14:
        return true;
    L17:
        return r52.t(r6, r02).equals(t(0, r7));
    L19:
        throw new IllegalArgumentException("Ran off end of other: " + r6 + ", " + r7 + ", " + r52.size());
    L21:
        throw new IllegalArgumentException("Length too large: " + r7 + size());
    }

    public int y() {
        return 0;
    }
}
