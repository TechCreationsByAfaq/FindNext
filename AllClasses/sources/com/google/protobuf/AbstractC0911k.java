package com.google.protobuf;

import A.AbstractC0028w;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: com.google.protobuf.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0911k implements Iterable, Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final C0909j f10824b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0905h f10825c = null;

    /* renamed from: a, reason: collision with root package name */
    public int f10826a;

    static {
        f10824b = new C0909j(K.f10724b);
        if (AbstractC0895c.a() == false) goto L5;
        C0905h r02 = new C0905h(1);
    L6:
        f10825c = r02;
        return;
    L5:
        r02 = new C0905h(0);
        goto L6
    }

    public AbstractC0911k() {
        this.f10826a = 0;
    }

    public static AbstractC0911k c(Iterator r8, int r9) {
        if (r9 < 1) goto L51;
        if (r9 == 1) goto L47;
        int r12 = r9 >>> 1;
        AbstractC0911k r22 = c(r8, r12);
        AbstractC0911k r82 = c(r8, r9 - r12);
        if ((com.google.android.gms.common.api.f.API_PRIORITY_OTHER - r22.size()) < r82.size()) goto L49;
        if (r82.size() != 0) goto L12;
        return r22;
    L12:
        if (r22.size() == 0) goto L57;
        int r13 = r82.size() + r22.size();
        if (r13 >= 128) goto L24;
        int r02 = r22.size();
        int r14 = r82.size();
        int r32 = r02 + r14;
        byte[] r42 = new byte[r32];
        i(0, r02, r22.size());
        i(0, r02, r32);
        if (r02 <= 0) goto L19;
        r22.l(0, r42, 0, r02);
    L19:
        i(0, r14, r82.size());
        i(r02, r32, r32);
        if (r14 <= 0) goto L54;
        r82.l(0, r42, r02, r14);
    L54:
        return new C0909j(r42);
    L24:
        if ((r22 instanceof C0925r0) == false) goto L41;
        C0925r0 r43 = (C0925r0) r22;
        AbstractC0911k r52 = r43.f10875f;
        int r7 = r82.size() + r52.size();
        AbstractC0911k r6 = r43.f10874e;
        if (r7 >= 128) goto L36;
        int r03 = r52.size();
        int r15 = r82.size();
        int r23 = r03 + r15;
        byte[] r33 = new byte[r23];
        i(0, r03, r52.size());
        i(0, r03, r23);
        if (r03 <= 0) goto L30;
        r52.l(0, r33, 0, r03);
    L30:
        i(0, r15, r82.size());
        i(r03, r23, r23);
        if (r15 <= 0) goto L33;
        r82.l(0, r33, r03, r15);
    L33:
        AbstractC0911k r92 = new C0925r0(r6, new C0909j(r33));
    L55:
        return r92;
    L36:
        if (r6.m() <= r52.m()) goto L41;
        if (r43.f10877m <= r82.m()) goto L41;
        return new C0925r0(r6, new C0925r0(r52, r82));
    L41:
        if (r13 < C0925r0.x(Math.max(r22.m(), r82.m()) + 1)) goto L43;
        r92 = new C0925r0(r22, r82);
        goto L55
    L43:
        X r93 = new X(2);
        r93.a(r22);
        r93.a(r82);
        ArrayDeque r83 = (ArrayDeque) r93.f10781a;
        r92 = (AbstractC0911k) r83.pop();
    L45:
        if (r83.isEmpty() == true) goto L55;
        r92 = new C0925r0((AbstractC0911k) r83.pop(), r92);
        goto L45
    L57:
        return r82;
    L49:
        throw new IllegalArgumentException("ByteString would be too long: " + r22.size() + "+" + r82.size());
    L47:
        return (AbstractC0911k) r8.next();
    L51:
        throw new IllegalArgumentException(AbstractC0028w.o("length (", r9, ") must be >= 1"));
    }

    public static void e(int r32, int r42) {
        if (((r42 - (r32 + 1)) | r32) >= 0) goto L9;
        if (r32 >= 0) goto L8;
        throw new ArrayIndexOutOfBoundsException(f5.f.q(r32, "Index < 0: "));
    L8:
        throw new ArrayIndexOutOfBoundsException(AbstractC0028w.n("Index > length: ", r32, r42, ", "));
    }

    public static int i(int r32, int r42, int r52) {
        int r02 = r42 - r32;
        if ((((r32 | r42) | r02) | (r52 - r42)) >= 0) goto L12;
        if (r32 < 0) goto L11;
        if (r42 >= r32) goto L9;
        throw new IndexOutOfBoundsException(AbstractC0028w.n("Beginning index larger than ending index: ", r32, r42, ", "));
    L9:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("End index: ", r42, r52, " >= "));
    L11:
        throw new IndexOutOfBoundsException(AbstractC0028w.o("Beginning index: ", r32, " < 0"));
    L12:
        return r02;
    }

    public static C0909j k(byte[] r32, int r42, int r52) {
        i(r42, r42 + r52, r32.length);
        switch(f10825c.f10814a) {
            case 0: goto L5;
            default: goto L4;
        };
    L4:
        byte[] r12 = new byte[r52];
        System.arraycopy(r32, r42, r12, 0, r52);
    L7:
        return new C0909j(r12);
    L5:
        r12 = Arrays.copyOfRange(r32, r42, r52 + r42);
        goto L7
    }

    public abstract ByteBuffer a();

    public abstract byte d(int r12);

    public abstract boolean equals(Object r12);

    public final int hashCode() {
        int r02 = this.f10826a;
        if (r02 != 0) goto L8;
        int r03 = size();
        r02 = r(r03, 0, r03);
        if (r02 != 0) goto L7;
        r02 = 1;
    L7:
        this.f10826a = r02;
    L8:
        return r02;
    }

    public final boolean isEmpty() {
        if (size() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public abstract void l(int r12, byte[] r22, int r32, int r42);

    public abstract int m();

    public abstract byte n(int r12);

    public abstract boolean o();

    public abstract boolean p();

    public abstract AbstractC0919o q();

    public abstract int r(int r12, int r22, int r32);

    public abstract int s(int r12, int r22, int r32);

    public abstract int size();

    public abstract AbstractC0911k t(int r12, int r22);

    public final String toString() {
        Locale r02 = Locale.ROOT;
        String r03 = Integer.toHexString(System.identityHashCode(this));
        int r12 = size();
        if (size() > 50) goto L5;
        String r22 = x0.Q(this);
    L6:
        StringBuilder r32 = new StringBuilder("<ByteString@");
        r32.append(r03);
        r32.append(" size=");
        r32.append(r12);
        r32.append(" contents=\"");
        return S0.r.u(r32, r22, "\">");
    L5:
        r22 = x0.Q(t(0, 47)) + "...";
        goto L6
    }

    public final byte[] u() {
        int r02 = size();
        if (r02 == 0) goto L5;
        byte[] r12 = new byte[r02];
        l(0, r12, 0, r02);
        return r12;
    L5:
        return K.f10724b;
    }

    public abstract String v(Charset r12);

    public abstract void w(r r12);
}
