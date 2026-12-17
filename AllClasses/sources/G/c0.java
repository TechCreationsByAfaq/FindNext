package G;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1788h;
import x.Q0;
import x0.C1918g;
import x0.C1926o;
import x0.C1927p;

/* loaded from: classes.dex */
public final class c0 extends AbstractC1788h implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public C1927p f2427b;

    /* renamed from: c, reason: collision with root package name */
    public int f2428c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f2429d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f2430e;

    public c0(f0 r12, InterfaceC1690d r22) {
        this.f2430e = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        c0 r02 = new c0(this.f2430e, r42);
        r02.f2429d = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((c0) create((x0.y) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r13v8, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x004e -> B:17:0x0051). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r13) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2428c;
        f0 r42 = this.f2430e;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        C1927p r14 = this.f2427b;
        x0.y r22 = (x0.y) this.f2429d;
        K2.h.R(r13);
    L17:
        ?? r132 = ((C1918g) r13).f16734a;
        int r52 = r132.size();
        int r6 = 0;
    L18:
        if (r6 >= r52) goto L25;
        C1927p r7 = (C1927p) r132.get(r6);
        if (C1926o.a(r7.f16748a, r14.f16748a) == false) goto L24;
        if (r7.f16751d == false) goto L24;
    L14:
        this.f2429d = r22;
        this.f2427b = r14;
        this.f2428c = 2;
        r13 = f5.f.d(r22, this);
        if (r13 != r02) goto L17;
        return r02;
    L24:
        r6 = r6 + 1;
        goto L18
    L25:
        r42.a();
        return C1514n.f14137a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        x0.y r15 = (x0.y) this.f2429d;
        K2.h.R(r13);
    L13:
        C1927p r133 = (C1927p) r13;
        long r53 = r133.f16750c;
        r42.c();
        r22 = r15;
        r14 = r133;
        goto L14
    L10:
        K2.h.R(r13);
        r15 = (x0.y) this.f2429d;
        this.f2429d = r15;
        this.f2428c = 1;
        r13 = Q0.c(r15, this, 2);
        if (r13 != r02) goto L13;
        return r02;
    }
}
