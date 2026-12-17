package androidx.lifecycle;

import L5.C0309n;
import L5.InterfaceC0302j0;
import a2.C0596k1;
import o5.C1514n;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class J extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.x f9341a;

    /* renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.x f9342b;

    /* renamed from: c, reason: collision with root package name */
    public int f9343c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0705v f9344d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ L5.D f9345e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0596k1 f9346f;

    public J(C0705v r12, L5.D r22, C0596k1 r32, InterfaceC1690d r42) {
        this.f9344d = r12;
        this.f9345e = r22;
        this.f9346f = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        C0596k1 r02 = this.f9346f;
        return new J(this.f9344d, this.f9345e, r02, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((J) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r18) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r22 = this.f9343c;
        C1514n r32 = C1514n.f14137a;
        C0705v r52 = this.f9344d;
        if (r22 == 0) goto L12;
        if (r22 != 1) goto L11;
        kotlin.jvm.internal.x r23 = this.f9342b;
        kotlin.jvm.internal.x r6 = this.f9341a;
        K2.h.R(r18);     // Catch: Throwable -> L8
    L20:
        InterfaceC0302j0 r03 = (InterfaceC0302j0) r6.f12981a;
        if (r03 == null) goto L23;
        r03.cancel(null);
    L23:
        r r04 = (r) r23.f12981a;
        if (r04 == null) goto L26;
        r52.f(r04);
    L26:
        return r32;
    L8:
        th = th;
    L29:
        InterfaceC0302j0 r33 = (InterfaceC0302j0) r6.f12981a;
        if (r33 == null) goto L32;
        r33.cancel(null);
    L32:
        r r24 = (r) r23.f12981a;
        if (r24 == null) goto L35;
        r52.f(r24);
    L35:
        throw th;
    L11:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        K2.h.R(r18);
        if (r52.f9412c != EnumC0699o.f9401a) goto L15;
        return r32;
    L15:
        kotlin.jvm.internal.x r25 = new kotlin.jvm.internal.x();
        kotlin.jvm.internal.x r7 = new kotlin.jvm.internal.x();
        EnumC0699o r8 = EnumC0699o.f9405e;     // Catch: Throwable -> L27
        L5.D r11 = this.f9345e;     // Catch: Throwable -> L27
        C0596k1 r15 = this.f9346f;     // Catch: Throwable -> L27
        this.f9341a = r25;     // Catch: Throwable -> L27
        this.f9342b = r7;     // Catch: Throwable -> L27
        this.f9343c = 1;     // Catch: Throwable -> L27
        C0309n r14 = new C0309n(1, AbstractC1693g.H(this));     // Catch: Throwable -> L27
        r14.s();     // Catch: Throwable -> L27
        EnumC0698n.Companion.getClass();     // Catch: Throwable -> L27
        I r13 = new I(EnumC0698n.ON_RESUME, r25, r11, C0696l.a(r8), r14, new U5.d(), r15);     // Catch: Throwable -> L27
        r7.f12981a = r13;     // Catch: Throwable -> L27
        r52.a(r13);     // Catch: Throwable -> L27
        if (r14.r() != r02) goto L19;
        return r02;
    L19:
        r6 = r25;
        r23 = r7;
    L27:
        th = th;
        r6 = r25;
        r23 = r7;
        goto L29
    }
}
