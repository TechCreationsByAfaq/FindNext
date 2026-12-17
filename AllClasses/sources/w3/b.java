package w3;

import C.N;
import I.v;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.Q;
import S.X;
import T3.A;
import e0.AbstractC0990a;
import e0.InterfaceC1006q;
import java.math.RoundingMode;
import k0.C1243c;
import v.w0;
import x.EnumC1865P;
import z.f;
import z.j;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16358a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f16359b;

    public /* synthetic */ b(c r12, int r22) {
        this.f16358a = r22;
        this.f16359b = r12;
    }

    public static final X a(j r42, C0488p r52, int r6) {
        Object r02 = r52.I();
        Q r12 = C0480l.f6456a;
        if (r02 != r12) goto L5;
        r02 = C0464d.M(Boolean.FALSE, Q.f6396f);
        r52.c0(r02);
    L5:
        X r03 = (X) r02;
        if (((r6 & 14) ^ 6) <= 4) goto L10;
        if (r52.f(r42) == false) goto L10;
    L11:
        boolean r62 = true;
    L13:
        Object r22 = r52.I();
        if (r62 == true) goto L16;
        if (r22 == r12) goto L16;
    L17:
        C0464d.f((B5.e) r22, r52, r42);
        return r03;
    L16:
        r22 = new f(r42, r03, null);
        r52.c0(r22);
    L10:
        if ((r6 & 6) == 4) goto L11;
        r62 = false;
        goto L13
    }

    public static final float b(N r22) {
        if (r22.k().f709e != EnumC1865P.f16472b) goto L6;
        return C1243c.d(r22.o());
    L6:
        return C1243c.e(r22.o());
    }

    public static final boolean c(N r12) {
        r12.k().getClass();
        b(r12);
        if (b(r12) <= 0.0f) goto L5;
        return false;
    L5:
        return true;
    }

    public static final w0 d(C0488p r7) {
        Object[] r12 = new Object[0];
        v r22 = w0.f16096i;
        boolean r32 = r7.d(0);
        Object r42 = r7.I();
        if (r32 == false) goto L5;
    L6:
        r42 = new v.X(0, 2);
        r7.c0(r42);
    L8:
        return (w0) A.H(r12, r22, (B5.a) r42, r7, 0, 4);
    L5:
        if (r42 != C0480l.f6456a) goto L8;
        goto L6
    }

    public static InterfaceC1006q e(InterfaceC1006q r12, w0 r22) {
        return AbstractC0990a.b(r12, new androidx.compose.foundation.f(r22));
    }

    public final void f(double r9) {
        switch(this.f16358a) {
            case 0: goto L14;
            default: goto L4;
        };
    L4:
        e r02 = this.f16359b.f16360a;
        long r92 = Double.doubleToLongBits(r9);
        if (r92 >= 0) goto L7;
        long r12 = -1;
    L8:
        long r93 = r92 ^ r12;
        int r13 = u4.c.m(64 - Long.numberOfLeadingZeros(r93), 8, RoundingMode.UP);
        r02.a(r13 + 1);
        byte[] r22 = r02.f16365a;
        int r42 = r02.f16366b;
        int r52 = r42 + 1;
        r02.f16366b = r52;
        r22[r42] = (byte) (~r13);
        int r53 = r52 + r13;
    L9:
        r53 = r53 - 1;
        int r23 = r02.f16366b;
        if (r53 < r23) goto L12;
        r02.f16365a[r53] = (byte) (~(255 & r93));
        r93 = r93 >>> 8;
        goto L9
    L12:
        r02.f16366b = r23 + r13;
        return;
    L7:
        r12 = Long.MIN_VALUE;
        goto L8
    L14:
        e r03 = this.f16359b.f16360a;
        long r94 = Double.doubleToLongBits(r9);
        if (r94 >= 0) goto L17;
        long r14 = -1;
    L18:
        long r95 = r94 ^ r14;
        int r15 = u4.c.m(64 - Long.numberOfLeadingZeros(r95), 8, RoundingMode.UP);
        r03.a(r15 + 1);
        byte[] r24 = r03.f16365a;
        int r43 = r03.f16366b;
        int r54 = r43 + 1;
        r03.f16366b = r54;
        r24[r43] = (byte) r15;
        int r55 = r54 + r15;
    L19:
        r55 = r55 - 1;
        int r25 = r03.f16366b;
        if (r55 < r25) goto L22;
        r03.f16365a[r55] = (byte) (255 & r95);
        r95 = r95 >>> 8;
        goto L19
    L22:
        r03.f16366b = r25 + r15;
        return;
    L17:
        r14 = Long.MIN_VALUE;
        goto L18
    }

    public final void g() {
        switch(this.f16358a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        e r02 = this.f16359b.f16360a;
        r02.e((byte) -1);
        r02.e((byte) -1);
        return;
    L6:
        e r03 = this.f16359b.f16360a;
        r03.d((byte) -1);
        r03.d((byte) -1);
    }

    public final void h(long r22) {
        switch(this.f16358a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        this.f16359b.f16360a.f(~r22);
        return;
    L6:
        this.f16359b.f16360a.f(r22);
    }

    public final void i(String r9) {
        switch(this.f16358a) {
            case 0: goto L23;
            default: goto L4;
        };
    L4:
        e r02 = this.f16359b.f16360a;
        int r12 = r9.length();
        int r32 = 0;
    L6:
        if (r32 >= r12) goto L21;
        char r52 = r9.charAt(r32);
        if (r52 >= 128) goto L11;
        r02.c((byte) r52);
    L20:
        r32 = r32 + 1;
        goto L6
    L11:
        if (r52 >= 2048) goto L14;
        r02.c((byte) ((r52 >>> 6) | 960));
        r02.c((byte) ((r52 & '?') | 128));
        goto L20
    L14:
        if (r52 >= 55296) goto L16;
    L19:
        r02.c((byte) ((r52 >>> '\f') | 480));
        r02.c((byte) (((r52 >>> 6) & 63) | 128));
        r02.c((byte) ((r52 & '?') | 128));
        goto L20
    L16:
        if (57343 < r52) goto L19;
        int r53 = Character.codePointAt(r9, r32);
        r32 = r32 + 1;
        r02.c((byte) ((r53 >>> 18) | 240));
        r02.c((byte) (((r53 >>> 12) & 63) | 128));
        r02.c((byte) (((r53 >>> 6) & 63) | 128));
        r02.c((byte) ((r53 & 63) | 128));
        goto L20
    L21:
        r02.e((byte) 0);
        r02.e((byte) 1);
        return;
    L23:
        e r03 = this.f16359b.f16360a;
        int r13 = r9.length();
        int r33 = 0;
    L25:
        if (r33 >= r13) goto L40;
        char r54 = r9.charAt(r33);
        if (r54 >= 128) goto L30;
        r03.b((byte) r54);
    L39:
        r33 = r33 + 1;
        goto L25
    L30:
        if (r54 >= 2048) goto L33;
        r03.b((byte) ((r54 >>> 6) | 960));
        r03.b((byte) ((r54 & '?') | 128));
        goto L39
    L33:
        if (r54 >= 55296) goto L35;
    L38:
        r03.b((byte) ((r54 >>> '\f') | 480));
        r03.b((byte) (((r54 >>> 6) & 63) | 128));
        r03.b((byte) ((r54 & '?') | 128));
        goto L39
    L35:
        if (57343 < r54) goto L38;
        int r55 = Character.codePointAt(r9, r33);
        r33 = r33 + 1;
        r03.b((byte) ((r55 >>> 18) | 240));
        r03.b((byte) (((r55 >>> 12) & 63) | 128));
        r03.b((byte) (((r55 >>> 6) & 63) | 128));
        r03.b((byte) ((r55 & 63) | 128));
        goto L39
    L40:
        r03.d((byte) 0);
        r03.d((byte) 1);
    }
}
