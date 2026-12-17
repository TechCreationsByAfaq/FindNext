package O5;

import D1.C0168z;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import o5.C1514n;
import s5.C1697k;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public abstract class H {

    /* renamed from: a, reason: collision with root package name */
    public static final C.y f4648a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final C.y f4649b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C.y f4650c = null;

    static {
        f4648a = new C.y("NO_VALUE", 7);
        int r22 = 7;
        f4649b = new C.y("NONE", r22);
        f4650c = new C.y("PENDING", r22);
    }

    public static final G a(int r12, int r22, N5.a r32) {
        if (r12 < 0) goto L19;
        if (r22 < 0) goto L17;
        if (r12 > 0) goto L11;
        if (r22 > 0) goto L11;
        if (r32 == N5.a.f4295a) goto L11;
        throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + r32).toString());
    L11:
        int r23 = r22 + r12;
        if (r23 >= 0) goto L15;
        r23 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L15:
        return new G(r12, r23, r32);
    L17:
        throw new IllegalArgumentException(f5.f.q(r22, "extraBufferCapacity cannot be negative, but was ").toString());
    L19:
        throw new IllegalArgumentException(f5.f.q(r12, "replay cannot be negative, but was ").toString());
    }

    public static final S b(Object r12) {
        if (r12 != null) goto L6;
        r12 = P5.c.f5608b;
    L6:
        return new S(r12);
    }

    public static final Object c(U r42, D1.r r52, Throwable r6, AbstractC1783c r7) {
        if ((r7 instanceof C0385k) == false) goto L7;
        C0385k r02 = (C0385k) r7;
        int r12 = r02.f4709c;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f4709c = r12 - Integer.MIN_VALUE;
    L8:
        Object r72 = r02.f4708b;
        Object r13 = EnumC1740a.f15587a;
        int r22 = r02.f4709c;
        if (r22 == 0) goto L18;
        if (r22 != 1) goto L17;
        r6 = r02.f4707a;
        K2.h.R(r72);     // Catch: Throwable -> L14
    L22:
        return C1514n.f14137a;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        K2.h.R(r72);
        r02.f4707a = r6;     // Catch: Throwable -> L14
        r02.f4709c = 1;     // Catch: Throwable -> L14
        if (r52.invoke(r42, r6, r02) != r13) goto L22;
        return r13;
    L14:
        th = move-exception;
        if (r6 == null) goto L27;
        if (r6 == th) goto L27;
        D5.b.i(th, r6);
    L27:
        throw th;
    L7:
        r02 = new C0385k(r7);
        goto L8
    }

    public static final void d(Object[] r02, long r12, Object r32) {
        r02[((int) r12) & (r02.length - 1)] = r32;
    }

    public static InterfaceC0382h e(InterfaceC0382h r52, int r6) {
        N5.a r02 = N5.a.f4295a;
        if (r6 < 0) goto L5;
    L10:
        if (r6 != (-1)) goto L13;
        r02 = N5.a.f4296b;
        r6 = 0;
    L13:
        if ((r52 instanceof P5.q) == true) goto L26;
        C1697k r32 = null;
        if ((2 & 2) == 0) goto L19;
        r32 = C1697k.f15469a;
    L19:
        if ((2 & 4) == 0) goto L22;
        r6 = -3;
    L22:
        if ((2 & 8) == 0) goto L25;
        r02 = N5.a.f4295a;
    L25:
        return new P5.j(r6, r02, r52, r32);
    L26:
        return P5.c.a((P5.q) r52, null, r6, r02, 1);
    L5:
        if (r6 == (-2)) goto L10;
        if (r6 == (-1)) goto L10;
        throw new IllegalArgumentException(f5.f.q(r6, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ").toString());
    }

    public static final C0377c f(B5.e r42) {
        return new C0377c(r42, C1697k.f15469a, -2, N5.a.f4295a);
    }

    public static final K g(InterfaceC0382h r7) {
        N5.g.f4332h.getClass();
        int r02 = N5.f.f4331b;
        if (1 < r02) goto L6;
        r02 = 1;
    L6:
        int r03 = r02 - 1;
        if ((r7 instanceof P5.g) == false) goto L23;
        P5.g r12 = (P5.g) r7;
        InterfaceC0382h r22 = r12.c();
        if (r22 == null) goto L23;
        N5.a r42 = r12.f5618c;
        int r52 = r12.f5617b;
        if (r52 == (-3)) goto L17;
        if (r52 == (-2)) goto L17;
        if (r52 == 0) goto L17;
        r03 = r52;
    L21:
        return new K(r03, r42, r22, r12.f5616a);
    L17:
        if (r42 != N5.a.f4295a) goto L19;
        if (r52 != 0) goto L21;
    L19:
        r03 = 0;
    L23:
        return new K(r03, N5.a.f4295a, r7, C1697k.f15469a);
    }

    public static final InterfaceC0382h h(InterfaceC0382h r12) {
        if ((r12 instanceof P) == false) goto L6;
        return r12;
    L6:
        if ((r12 instanceof C0380f) == false) goto L9;
        ((C0380f) r12).getClass();
        return r12;
    L9:
        return new C0380f(r12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v5, types: [N5.t] */
    /* JADX WARN: Type inference failed for: r8v7, types: [N5.t] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0085 -> B:14:0x0032). Please report as a decompilation issue!!! */
    public static final Object i(InterfaceC0383i r7, N5.r r8, boolean r9, AbstractC1783c r10) {
        if ((r10 instanceof C0384j) == false) goto L7;
        C0384j r02 = (C0384j) r10;
        int r12 = r02.f4706f;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f4706f = r12 - Integer.MIN_VALUE;
    L8:
        Object r102 = r02.f4705e;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f4706f;
        CancellationException r32 = null;
        if (r22 == 0) goto L22;
        if (r22 == 1) goto L19;
        if (r22 != 2) goto L18;
        r9 = r02.f4704d;
        N5.b r72 = r02.f4703c;
        ?? r82 = r02.f4702b;
        InterfaceC0383i r23 = r02.f4701a;
        K2.h.R(r102);     // Catch: Throwable -> L15
        N5.r r83 = r82;
    L14:
        N5.b r103 = r72;
        r7 = r23;
        r8 = r83;
    L25:
        r02.f4701a = r7;     // Catch: Throwable -> L15
        r02.f4702b = r8;     // Catch: Throwable -> L15
        r02.f4703c = r103;     // Catch: Throwable -> L15
        r02.f4704d = r9;     // Catch: Throwable -> L15
        r02.f4706f = 1;     // Catch: Throwable -> L15
        Object r24 = r103.b(r02);     // Catch: Throwable -> L15
        if (r24 != r13) goto L28;
        return r13;
    L28:
        r23 = r7;
        r72 = r103;
        r102 = r24;
        N5.r r84 = r8;
    L30:
        if (((Boolean) r102).booleanValue() == false) goto L34;
        Object r104 = r72.c();     // Catch: Throwable -> L15
        r02.f4701a = r23;     // Catch: Throwable -> L15
        r02.f4702b = r84;     // Catch: Throwable -> L15
        r02.f4703c = r72;     // Catch: Throwable -> L15
        r02.f4704d = r9;     // Catch: Throwable -> L15
        r02.f4706f = 2;     // Catch: Throwable -> L15
        r83 = r84;
        if (r23.b(r104, r02) != r13) goto L14;
        return r13;
    L34:
        if (r9 == false) goto L37;
        r84.cancel(null);
    L37:
        return C1514n.f14137a;
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        r9 = r02.f4704d;
        r72 = r02.f4703c;
        ?? r85 = r02.f4702b;
        r23 = r02.f4701a;
        K2.h.R(r102);     // Catch: Throwable -> L15
        r84 = r85;
        goto L30
    L22:
        K2.h.R(r102);
        if ((r7 instanceof U) == true) goto L49;
        r103 = r8.iterator();     // Catch: Throwable -> L15
        r8 = r8;
        goto L25
    L49:
        throw ((U) r7).f4680a;
    L15:
        th = move-exception;
        throw th;     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        if (r9 == true) goto L42;
    L47:
        throw th;
    L42:
        if ((th instanceof CancellationException) == false) goto L44;
        r32 = th;
    L44:
        if (r32 != null) goto L46;
        r32 = new CancellationException("Channel was consumed, consumer had failed");
        r32.initCause(th);
    L46:
        r8.cancel(r32);
    L7:
        r02 = new C0384j(r10);
        goto L8
    }

    public static final Object j(InterfaceC0382h r52, B5.e r6, AbstractC1783c r7) {
        if ((r7 instanceof C0394u) == false) goto L7;
        C0394u r02 = (C0394u) r7;
        int r12 = r02.f4750d;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f4750d = r12 - Integer.MIN_VALUE;
    L8:
        Object r72 = r02.f4749c;
        Object r13 = EnumC1740a.f15587a;
        int r22 = r02.f4750d;
        Object r32 = P5.c.f5608b;
        if (r22 == 0) goto L18;
        if (r22 != 1) goto L17;
        K.E r53 = r02.f4748b;
        kotlin.jvm.internal.x r62 = r02.f4747a;
        K2.h.R(r72);     // Catch: P5.a -> L14
    L28:
        r13 = r62.f12981a;
        if (r13 == r32) goto L32;
    L30:
        return r13;
    L32:
        throw new NoSuchElementException("Expected at least one element matching the predicate");
    L14:
        P5.a e6 = e;
    L26:
        if (e6.f5602a != r53) goto L33;
        L5.F.j(r02.getContext());
        goto L28
    L33:
        throw e6;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        K2.h.R(r72);
        kotlin.jvm.internal.x r73 = new kotlin.jvm.internal.x();
        r73.f12981a = r32;
        K.E r23 = new K.E(r6, r73);
        r02.f4747a = r73;     // Catch: P5.a -> L23
        r02.f4748b = r23;     // Catch: P5.a -> L23
        r02.f4750d = 1;     // Catch: P5.a -> L23
        if (r52.k(r23, r02) == r13) goto L30;
        r62 = r73;
    L23:
        e = move-exception;
        r62 = r73;
        e6 = e;
        r53 = r23;
    L7:
        r02 = new C0394u(r7);
        goto L8
    }

    public static final Object k(InterfaceC0382h r52, AbstractC1783c r6) {
        if ((r6 instanceof v) == false) goto L7;
        v r02 = (v) r6;
        int r12 = r02.f4754d;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f4754d = r12 - Integer.MIN_VALUE;
    L8:
        Object r62 = r02.f4753c;
        Object r13 = EnumC1740a.f15587a;
        int r22 = r02.f4754d;
        if (r22 == 0) goto L18;
        if (r22 != 1) goto L17;
        C0168z r53 = r02.f4752b;
        kotlin.jvm.internal.x r14 = r02.f4751a;
        K2.h.R(r62);     // Catch: P5.a -> L14
    L29:
        return r14.f12981a;
    L14:
        P5.a e6 = e;
    L26:
        if (e6.f5602a != r53) goto L30;
        L5.F.j(r02.getContext());
        goto L29
    L30:
        throw e6;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        K2.h.R(r62);
        kotlin.jvm.internal.x r63 = new kotlin.jvm.internal.x();
        C0168z r23 = new C0168z(r63, 3);
        r02.f4751a = r63;     // Catch: P5.a -> L23
        r02.f4752b = r23;     // Catch: P5.a -> L23
        r02.f4754d = 1;     // Catch: P5.a -> L23
        if (r52.k(r23, r02) == r13) goto L35;
        r14 = r63;
        goto L29
    L35:
        return r13;
    L23:
        e = move-exception;
        r14 = r63;
        e6 = e;
        r53 = r23;
    L7:
        r02 = new v(r6);
        goto L8
    }

    public static final InterfaceC0382h l(C0377c r32, M5.d r42) {
        if (r42.get(L5.A.f3530b) != null) goto L10;
        if (r42.equals(C1697k.f15469a) == false) goto L8;
        return r32;
    L8:
        return P5.c.a(r32, r42, 0, null, 6);
    L10:
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + r42).toString());
    }

    public static final InterfaceC0382h m(D r12, InterfaceC1696j r22, int r32, N5.a r42) {
        if (r32 == 0) goto L6;
        if (r32 == (-3)) goto L6;
    L9:
        return new P5.j(r32, r42, r12, r22);
    L6:
        if (r42 != N5.a.f4295a) goto L9;
        return r12;
    }
}
