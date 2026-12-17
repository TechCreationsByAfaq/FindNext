package y;

import d4.AbstractC0984a;
import kotlin.jvm.internal.u;
import o5.C1514n;
import t5.EnumC1740a;
import u.AbstractC1751d;
import u.C1760m;
import u.C1770x;
import u.U;
import u.a0;
import u5.AbstractC1783c;
import x.C1894n0;

/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final float f17032a = 0.0f;

    static {
        f17032a = 400;
    }

    public static final Object a(C1894n0 r52, float r6, C1760m r7, C1770x r8, d r9, AbstractC1783c r10) {
        if ((r10 instanceof i) == false) goto L7;
        i r02 = (i) r10;
        int r12 = r02.f17020e;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f17020e = r12 - Integer.MIN_VALUE;
    L8:
        Object r102 = r02.f17019d;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f17020e;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        r6 = r02.f17016a;
        u r53 = r02.f17018c;
        r7 = r02.f17017b;
        K2.h.R(r102);
    L23:
        return new C1951a(new Float(r6 - r53.f12978a), r7);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r102);
        u r103 = new u();
        if (((Number) r7.b()).floatValue() != 0.0f) goto L17;
        boolean r23 = true;
    L18:
        j r42 = new j(r6, r103, r52, r9);
        r02.f17017b = r7;
        r02.f17018c = r103;
        r02.f17016a = r6;
        r02.f17020e = 1;
        if (AbstractC1751d.e(r7, r8, !r23, r42, r02) == r13) goto L24;
        r53 = r103;
        goto L23
    L24:
        return r13;
    L17:
        r23 = false;
    L7:
        r02 = new i(r10);
        goto L8
    }

    public static final Object b(C1894n0 r17, float r18, float r19, C1760m r20, U r21, B5.c r22, AbstractC1783c r23) {
        float r02 = r18;
        if ((r23 instanceof k) == false) goto L8;
        k r24 = (k) r23;
        int r32 = r24.f17031f;
        if ((r32 & Integer.MIN_VALUE) == 0) goto L8;
        r24.f17031f = r32 - Integer.MIN_VALUE;
    L7:
        k r6 = r24;
        Object r12 = r6.f17030e;
        Object r8 = EnumC1740a.f15587a;
        int r25 = r6.f17031f;
        if (r25 == 0) goto L15;
        if (r25 != 1) goto L14;
        float r03 = r6.f17027b;
        float r26 = r6.f17026a;
        u r33 = r6.f17029d;
        C1760m r42 = r6.f17028c;
        K2.h.R(r12);
        float r10 = r03;
        r02 = r26;
    L32:
        return new C1951a(new Float(r02 - r33.f12978a), AbstractC1751d.i(r42, c(((Number) r42.b()).floatValue(), r10), 29));
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        K2.h.R(r12);
        u r9 = new u();
        r10 = ((Number) r20.b()).floatValue();
        Float r15 = new Float(r02);
        if (((Number) r20.b()).floatValue() != 0.0f) goto L18;
        boolean r13 = true;
    L19:
        j r52 = new j(r19, r9, r17, r22);
        r6.f17028c = r20;
        r6.f17029d = r9;
        r6.f17026a = r02;
        r6.f17027b = r10;
        r6.f17031f = 1;
        a0 r34 = new a0(r21, r20.f15789a, r20.f15790b.getValue(), r15, r20.f15791c);
        if (r13 == true) goto L23;
        long r14 = r20.f15792d;
    L24:
        Object r16 = AbstractC1751d.c(r20, r34, r14, r52, r6);
        if (r16 == r8) goto L28;
        r16 = C1514n.f14137a;
    L28:
        if (r16 == r8) goto L33;
        r42 = r20;
        r33 = r9;
        goto L32
    L33:
        return r8;
    L23:
        r14 = Long.MIN_VALUE;
        goto L24
    L18:
        r13 = false;
    L8:
        r24 = new k(r23);
        goto L7
    }

    public static final float c(float r22, float r32) {
        if (r32 != 0.0f) goto L6;
        return 0.0f;
    L6:
        if (r32 <= 0.0f) goto L9;
        return AbstractC0984a.s(r22, r32);
    L9:
        return AbstractC0984a.p(r22, r32);
    }
}
