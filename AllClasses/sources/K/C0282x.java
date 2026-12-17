package K;

import o5.C1514n;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1788h;
import x0.C1918g;
import x0.EnumC1919h;

/* renamed from: K.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0282x extends AbstractC1788h implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public int f3320b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f3321c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B5.c f3322d;

    public C0282x(B5.c r12, InterfaceC1690d r22) {
        this.f3322d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C0282x r02 = new C0282x(this.f3322d, r42);
        r02.f3321c = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        ((C0282x) create((x0.y) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
        return EnumC1740a.f15587a;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:12:0x002e). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f3320b;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        x0.y r13 = (x0.y) this.f3321c;
        K2.h.R(r52);
    L12:
        this.f3322d.invoke(Boolean.valueOf(!AbstractC1693g.I((C1918g) r52)));
    L9:
        EnumC1919h r53 = EnumC1919h.f16738a;
        this.f3321c = r13;
        this.f3320b = 1;
        r52 = r13.a(r53, this);
        if (r52 != r02) goto L12;
        return r02;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r52);
        r13 = (x0.y) this.f3321c;
        goto L9
    }
}
