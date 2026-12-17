package I;

import E0.C0188g0;
import G.h0;
import android.view.View;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: I.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0257d extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2869a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2870b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0188g0 f2871c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f2872d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0259f f2873e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f2874f;

    public C0257d(C0188g0 r12, h0 r22, C0259f r32, x r42, InterfaceC1690d r52) {
        this.f2871c = r12;
        this.f2872d = r22;
        this.f2873e = r32;
        this.f2874f = r42;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        C0257d r6 = new C0257d(this.f2871c, this.f2872d, this.f2873e, this.f2874f, r9);
        r6.f2870b = r8;
        return r6;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        ((C0257d) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
        return EnumC1740a.f15587a;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r11) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2869a;
        C0259f r42 = this.f2873e;
        if (r12 == 0) goto L11;
        if (r12 != 1) goto L6;
        K2.h.R(r11);     // Catch: Throwable -> L9
        throw new I0.f();     // Catch: Throwable -> L9
    L6:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L11:
        K2.h.R(r11);
        L5.D r112 = (L5.D) this.f2870b;
        z r13 = A.f2839a;
        C0188g0 r52 = this.f2871c;
        View r6 = r52.f2042a;
        r13.getClass();
        v r14 = new v(r6);
        B r62 = new B(r52.f2042a, new C0256c(this.f2874f), r14);
        if (H.d.f2759a == false) goto L14;
        L5.F.x(r112, null, new C0255b(r42, r14, null), 3);
    L14:
        h0 r113 = this.f2872d;
        if (r113 == null) goto L17;
        r113.invoke(r62);
    L17:
        r42.f2882c = r62;
        this.f2869a = 1;     // Catch: Throwable -> L9
        r52.a(r62, this);     // Catch: Throwable -> L9
        return r02;
    L9:
        th = move-exception;
        r42.f2882c = null;
        throw th;
    }
}
