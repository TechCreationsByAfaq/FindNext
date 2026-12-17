package D;

import C.y;
import D0.d0;
import L5.C0309n;
import L5.D;
import java.util.concurrent.CancellationException;
import k0.C1244d;
import kotlin.jvm.internal.m;
import l0.C1286n;
import o5.C1514n;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import x.C1881h;
import x.C1887k;

/* loaded from: classes.dex */
public final class f extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f1027a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f1028b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f1029c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f1030d;

    /* JADX WARN: Multi-variable type inference failed */
    public f(i r12, d0 r22, B5.a r32, InterfaceC1690d r42) {
        this.f1028b = r12;
        this.f1029c = r22;
        this.f1030d = (m) r32;
        super(2, r42);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B5.a, kotlin.jvm.internal.m] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        d0 r02 = this.f1029c;
        ?? r12 = this.f1030d;
        return new f(this.f1028b, r02, r12, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((f) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [B5.a, kotlin.jvm.internal.m] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r13) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1027a;
        C1514n r22 = C1514n.f14137a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r13);
    L42:
        return r22;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r13);
        i r132 = this.f1028b;
        C1887k r14 = r132.f1040s;
        e r42 = new e(r132, this.f1029c, this.f1030d);
        this.f1027a = 1;
        r14.getClass();
        C1244d r133 = (C1244d) r42.invoke();
        if (r133 != null) goto L11;
    L39:
        Object r134 = r22;
    L40:
        if (r134 != r02) goto L42;
        return r02;
    L11:
        if (r14.w0(r133, r14.f16568A) == true) goto L39;
        C0309n r135 = new C0309n(1, AbstractC1693g.H(this));
        r135.s();
        C1881h r52 = new C1881h(r42, r135);
        y r6 = r14.f16574w;
        r6.getClass();
        C1244d r43 = (C1244d) r42.invoke();
        if (r43 != null) goto L15;
        r135.resumeWith(r22);
    L36:
        r134 = r135.r();
        if (r134 != EnumC1740a.f15587a) goto L39;
    L15:
        r135.u(new C1286n(8, r6, r52));
        U.d r62 = (U.d) r6.f877b;
        int r7 = new H5.g(0, r62.f6956c - 1, 1).f2832b;
        if (r7 < 0) goto L32;
    L17:
        C1244d r8 = (C1244d) ((C1881h) r62.f6954a[r7]).f16545a.invoke();
        if (r8 == null) goto L30;
        C1244d r10 = r43.d(r8);
        if (r10.equals(r43) == true) goto L22;
        if (r10.equals(r8) == true) goto L30;
        CancellationException r82 = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
        int r102 = r62.f6956c - 1;
        if (r102 > r7) goto L30;
    L27:
        ((C1881h) r62.f6954a[r7]).f16546b.f(r82);
        if (r102 == r7) goto L30;
        r102 = r102 + 1;
        goto L27
    L22:
        r62.a(r7 + 1, r52);
    L34:
        if (r14.f16569B == true) goto L36;
        r14.x0();
    L30:
        if (r7 == 0) goto L32;
        r7 = r7 - 1;
    L32:
        r62.a(0, r52);
        goto L34
    }
}
