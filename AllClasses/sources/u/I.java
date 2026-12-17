package u;

import E0.K0;
import S.C0464d;
import S.N0;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class I extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.u f15619a;

    /* renamed from: b, reason: collision with root package name */
    public int f15620b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f15621c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f15622d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ J f15623e;

    public I(S.X r12, J r22, InterfaceC1690d r32) {
        this.f15622d = r12;
        this.f15623e = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        I r02 = new I(this.f15622d, this.f15623e, r52);
        r02.f15621c = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        ((I) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
        return EnumC1740a.f15587a;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006d -> B:11:0x003a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x008f -> B:11:0x003a). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r12) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r13 = this.f15620b;
        if (r13 == 0) goto L10;
        if (r13 == 1) goto L9;
        if (r13 != 2) goto L8;
        kotlin.jvm.internal.u r14 = this.f15619a;
        L5.D r42 = (L5.D) this.f15621c;
        K2.h.R(r12);
        L5.D r122 = r42;
    L11:
        kotlin.jvm.internal.u r8 = r14;
        L5.D r9 = r122;
        B.r r43 = new B.r(this.f15622d, this.f15623e, r8, r9, 2);
        this.f15621c = r122;
        this.f15619a = r14;
        this.f15620b = 1;
        if (getContext().get(K0.f1861a) != null) goto L22;
        if (C0464d.H(getContext()).b(r43, this) != r02) goto L17;
        return r02;
    L17:
        if (r14.f12978a != 0.0f) goto L11;
        x2.i r44 = new x2.i(new N0(new S0.E(r122, 6), null));
        H r52 = new H(2, null);
        this.f15621c = r122;
        this.f15619a = r14;
        this.f15620b = 2;
        if (O5.H.j(r44, r52, this) != r02) goto L11;
        return r02;
    L22:
        throw new ClassCastException();
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        r14 = this.f15619a;
        L5.D r45 = (L5.D) this.f15621c;
        K2.h.R(r12);
        r122 = r45;
        goto L17
    L10:
        K2.h.R(r12);
        r122 = (L5.D) this.f15621c;
        r14 = new kotlin.jvm.internal.u();
        r14.f12978a = 1.0f;
        goto L11
    }
}
