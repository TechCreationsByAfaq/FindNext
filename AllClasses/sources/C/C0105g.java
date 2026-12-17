package C;

import k0.C1243c;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1788h;
import x.Q0;
import x0.AbstractC1925n;
import x0.C1918g;
import x0.C1927p;
import x0.EnumC1919h;

/* renamed from: C.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0105g extends AbstractC1788h implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public C1927p f813b;

    /* renamed from: c, reason: collision with root package name */
    public C1927p f814c;

    /* renamed from: d, reason: collision with root package name */
    public int f815d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f816e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0102d f817f;

    public C0105g(C0102d r12, InterfaceC1690d r22) {
        this.f817f = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C0105g r02 = new C0105g(this.f817f, r42);
        r02.f816e = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0105g) create((x0.y) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r13v10, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0063 -> B:18:0x0066). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r13) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f815d;
        EnumC1919h r22 = EnumC1919h.f16738a;
        C0102d r42 = this.f817f;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        C1927p r14 = this.f814c;
        C1927p r32 = this.f813b;
        x0.y r7 = (x0.y) this.f816e;
        K2.h.R(r13);
    L18:
        C1918g r132 = (C1918g) r13;
        ?? r8 = r132.f16734a;
        int r9 = r8.size();
        int r10 = 0;
    L19:
        if (r10 >= r9) goto L24;
        if (AbstractC1925n.b((C1927p) r8.get(r10)) == false) goto L14;
        r10 = r10 + 1;
    L14:
        if (r14 != null) goto L25;
        this.f816e = r7;
        this.f813b = r32;
        this.f814c = r14;
        this.f815d = 2;
        r13 = r7.a(r22, this);
        if (r13 != r02) goto L18;
        return r02;
    L25:
        long r03 = C1243c.h(r14.f16750c, r32.f16750c);
        r42.getClass();
        r42.f752a.setValue(new C1243c(r03));
        return C1514n.f14137a;
    L24:
        r14 = (C1927p) r132.f16734a.get(0);
        goto L14
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        x0.y r15 = (x0.y) this.f816e;
        K2.h.R(r13);
    L13:
        r42.getClass();
        r42.f752a.setValue(new C1243c(0));
        r7 = r15;
        r14 = null;
        r32 = (C1927p) r13;
        goto L14
    L10:
        K2.h.R(r13);
        r15 = (x0.y) this.f816e;
        this.f816e = r15;
        this.f815d = 1;
        r13 = Q0.b(r15, false, r22, this);
        if (r13 != r02) goto L13;
        return r02;
    }
}
