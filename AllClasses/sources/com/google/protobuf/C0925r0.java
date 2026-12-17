package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.protobuf.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0925r0 extends AbstractC0911k {

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f10872n = null;

    /* renamed from: d, reason: collision with root package name */
    public final int f10873d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0911k f10874e;

    /* renamed from: f, reason: collision with root package name */
    public final AbstractC0911k f10875f;

    /* renamed from: l, reason: collision with root package name */
    public final int f10876l;

    /* renamed from: m, reason: collision with root package name */
    public final int f10877m;

    static {
        f10872n = new int[]{1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, com.google.android.gms.common.api.f.API_PRIORITY_OTHER};
    }

    public C0925r0(AbstractC0911k r32, AbstractC0911k r42) {
        this.f10874e = r32;
        this.f10875f = r42;
        int r02 = r32.size();
        this.f10876l = r02;
        this.f10873d = r42.size() + r02;
        this.f10877m = Math.max(r32.m(), r42.m()) + 1;
    }

    public static int x(int r12) {
        if (r12 < 47) goto L7;
        return com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L7:
        return f10872n[r12];
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final ByteBuffer a() {
        return ByteBuffer.wrap(u()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final byte d(int r22) {
        AbstractC0911k.e(r22, this.f10873d);
        return n(r22);
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final boolean equals(Object r14) {
        if (r14 != this) goto L6;
        return true;
    L6:
        if ((r14 instanceof AbstractC0911k) == true) goto L8;
        return false;
    L8:
        AbstractC0911k r142 = (AbstractC0911k) r14;
        int r12 = r142.size();
        int r32 = this.f10873d;
        if (r32 == r12) goto L11;
        return false;
    L11:
        if (r32 != 0) goto L13;
        return true;
    L13:
        int r13 = this.f10826a;
        int r42 = r142.f10826a;
        if (r13 == 0) goto L18;
        if (r42 == 0) goto L18;
        if (r13 == r42) goto L18;
        return false;
    L18:
        C0924q0 r15 = new C0924q0(this);
        C0909j r43 = r15.a();
        C0924q0 r52 = new C0924q0(r142);
        C0909j r143 = r52.a();
        int r6 = 0;
        int r7 = 0;
        int r8 = 0;
    L19:
        int r9 = r43.size() - r6;
        int r10 = r143.size() - r7;
        int r11 = Math.min(r9, r10);
        if (r6 != 0) goto L22;
        boolean r122 = r43.x(r143, r7, r11);
    L23:
        if (r122 == false) goto L28;
        r8 = r8 + r11;
        if (r8 >= r32) goto L27;
        if (r11 != r9) goto L33;
        r43 = r15.a();
        r6 = 0;
    L34:
        if (r11 == r10) goto L35;
        r7 = r7 + r11;
        goto L19
    L35:
        r143 = r52.a();
        r7 = 0;
        goto L19
    L33:
        r6 = r6 + r11;
        goto L34
    L27:
        if (r8 != r32) goto L30;
        return true;
    L30:
        throw new IllegalStateException();
    L28:
        return false;
    L22:
        r122 = r143.x(r43, r6, r11);
        goto L23
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0922p0(this);
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final void l(int r42, byte[] r52, int r6, int r7) {
        int r02 = r42 + r7;
        AbstractC0911k r12 = this.f10874e;
        int r22 = this.f10876l;
        if (r02 > r22) goto L5;
        r12.l(r42, r52, r6, r7);
        return;
    L5:
        AbstractC0911k r03 = this.f10875f;
        if (r42 < r22) goto L8;
        r03.l(r42 - r22, r52, r6, r7);
        return;
    L8:
        int r23 = r22 - r42;
        r12.l(r42, r52, r6, r23);
        r03.l(0, r52, r6 + r23, r7 - r23);
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final int m() {
        return this.f10877m;
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final byte n(int r32) {
        int r02 = this.f10876l;
        if (r32 >= r02) goto L7;
        return this.f10874e.n(r32);
    L7:
        return this.f10875f.n(r32 - r02);
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final boolean o() {
        int r02 = x(this.f10877m);
        if (this.f10873d < r02) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final boolean p() {
        int r02 = this.f10876l;
        int r03 = this.f10874e.s(0, 0, r02);
        AbstractC0911k r12 = this.f10875f;
        if (r12.s(r03, 0, r12.size()) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final AbstractC0919o q() {
        ArrayList r02 = new ArrayList();
        ArrayDeque r12 = new ArrayDeque(this.f10877m);
        r12.push(this);
        AbstractC0911k r22 = this.f10874e;
    L4:
        if ((r22 instanceof C0925r0) == false) goto L6;
        C0925r0 r23 = (C0925r0) r22;
        r12.push(r23);
        r22 = r23.f10874e;
        goto L4
    L6:
        C0909j r24 = (C0909j) r22;
    L8:
        if (r24 == null) goto L10;
        boolean r52 = true;
    L11:
        if (r52 == false) goto L25;
        if (r24 == null) goto L24;
    L14:
        if (r12.isEmpty() == true) goto L15;
        AbstractC0911k r32 = ((C0925r0) r12.pop()).f10875f;
    L18:
        if ((r32 instanceof C0925r0) == false) goto L20;
        C0925r0 r33 = (C0925r0) r32;
        r12.push(r33);
        r32 = r33.f10874e;
        goto L18
    L20:
        C0909j r34 = (C0909j) r32;
        if (r34.isEmpty() == true) goto L14;
    L22:
        r02.add(r24.a());
        r24 = r34;
        goto L8
    L15:
        r34 = null;
        goto L22
    L24:
        throw new NoSuchElementException();
    L25:
        Iterator r13 = r02.iterator();
        int r25 = 0;
        int r53 = 0;
    L27:
        if (r13.hasNext() == false) goto L36;
        ByteBuffer r6 = (ByteBuffer) r13.next();
        r53 = r53 + r6.remaining();
        if (r6.hasArray() == true) goto L30;
        if (r6.isDirect() == true) goto L33;
        r25 = r25 | 4;
        goto L27
    L33:
        r25 = r25 | 2;
        goto L27
    L30:
        r25 = r25 | 1;
        goto L27
    L36:
        if (r25 == 2) goto L65;
        N r14 = new N();
        r14.f10736a = r02.iterator();
        r14.f10738c = 0;
        Iterator r03 = r02.iterator();
    L40:
        if (r03.hasNext() == false) goto L42;
        ByteBuffer r26 = (ByteBuffer) r03.next();
        r14.f10738c++;
        goto L40
    L42:
        r14.f10739d = -1;
        if (r14.b() == true) goto L46;
        r14.f10737b = K.f10725c;
        r14.f10739d = 0;
        r14.f10740e = 0;
        r14.f10744n = 0;
    L46:
        return new C0917n(r14);
    L65:
        return new C0915m(r53, r02);
    L10:
        r52 = false;
        goto L11
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final int r(int r42, int r52, int r6) {
        int r02 = r52 + r6;
        AbstractC0911k r12 = this.f10874e;
        int r22 = this.f10876l;
        if (r02 <= r22) goto L5;
        AbstractC0911k r03 = this.f10875f;
        if (r52 >= r22) goto L9;
        int r23 = r22 - r52;
        return r03.r(r12.r(r42, r52, r23), 0, r6 - r23);
    L9:
        return r03.r(r42, r52 - r22, r6);
    L5:
        return r12.r(r42, r52, r6);
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final int s(int r42, int r52, int r6) {
        int r02 = r52 + r6;
        AbstractC0911k r12 = this.f10874e;
        int r22 = this.f10876l;
        if (r02 <= r22) goto L5;
        AbstractC0911k r03 = this.f10875f;
        if (r52 >= r22) goto L9;
        int r23 = r22 - r52;
        return r03.s(r12.s(r42, r52, r23), 0, r6 - r23);
    L9:
        return r03.s(r42, r52 - r22, r6);
    L5:
        return r12.s(r42, r52, r6);
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final int size() {
        return this.f10873d;
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final AbstractC0911k t(int r52, int r6) {
        int r02 = this.f10873d;
        int r12 = AbstractC0911k.i(r52, r6, r02);
        if (r12 == 0) goto L5;
        if (r12 != r02) goto L8;
        return this;
    L8:
        AbstractC0911k r03 = this.f10874e;
        int r13 = this.f10876l;
        if (r6 <= r13) goto L11;
        AbstractC0911k r22 = this.f10875f;
        if (r52 < r13) goto L17;
        return r22.t(r52 - r13, r6 - r13);
    L17:
        return new C0925r0(r03.t(r52, r03.size()), r22.t(0, r6 - r13));
    L11:
        return r03.t(r52, r6);
    L5:
        return AbstractC0911k.f10824b;
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final String v(Charset r32) {
        return new String(u(), r32);
    }

    @Override // com.google.protobuf.AbstractC0911k
    public final void w(r r22) {
        this.f10874e.w(r22);
        this.f10875f.w(r22);
    }
}
