package x;

import A.C0023q;
import java.util.concurrent.CancellationException;
import l0.C1286n;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import v.AbstractC1816w;
import x0.C1911A;

/* renamed from: x.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1852C extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16383a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16384b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1888k0 f16385c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1911A f16386d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C.r f16387e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1286n f16388f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1853D f16389l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C1853D f16390m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0023q f16391n;

    public C1852C(C1888k0 r12, C1911A r22, C.r r32, C1286n r42, C1853D r52, C1853D r6, C0023q r7, InterfaceC1690d r8) {
        this.f16385c = r12;
        this.f16386d = r22;
        this.f16387e = r32;
        this.f16388f = r42;
        this.f16389l = r52;
        this.f16390m = r6;
        this.f16391n = r7;
        super(2, r8);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r11, InterfaceC1690d r12) {
        C1853D r6 = this.f16390m;
        C0023q r7 = this.f16391n;
        C.r r32 = this.f16387e;
        C1286n r42 = this.f16388f;
        C1853D r52 = this.f16389l;
        C1852C r9 = new C1852C(this.f16385c, this.f16386d, r32, r42, r52, r6, r7, r12);
        r9.f16384b = r11;
        return r9;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1852C) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [L5.D] */
    /* JADX WARN: Type inference failed for: r2v11, types: [L5.D] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r17) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        ?? r22 = this.f16383a;
        C1514n r32 = C1514n.f14137a;
        C1888k0 r42 = this.f16385c;
        if (r22 == 0) goto L12;
        if (r22 != 1) goto L11;
        r22 = (L5.D) this.f16384b;
        K2.h.R(r17);     // Catch: CancellationException -> L8
    L26:
    L24:
        return r32;
    L11:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        K2.h.R(r17);
        L5.D r23 = (L5.D) this.f16384b;
        EnumC1865P r9 = r42.f16589u;     // Catch: CancellationException -> L8
        C1911A r15 = this.f16386d;     // Catch: CancellationException -> L8
        C.r r10 = this.f16387e;     // Catch: CancellationException -> L8
        C1286n r13 = this.f16388f;     // Catch: CancellationException -> L8
        C1853D r12 = this.f16389l;     // Catch: CancellationException -> L8
        C1853D r7 = this.f16390m;     // Catch: CancellationException -> L8
        C0023q r11 = this.f16391n;     // Catch: CancellationException -> L8
        this.f16384b = r23;     // Catch: CancellationException -> L8
        this.f16383a = 1;     // Catch: CancellationException -> L8
        float r52 = AbstractC1851B.f16381a;     // Catch: CancellationException -> L8
        Object r24 = AbstractC1816w.c(r15, new C1910z(r7, new kotlin.jvm.internal.w(), r9, r10, r11, r12, r13, null), this);     // Catch: CancellationException -> L8
        r22 = r24;
        if (r24 == r02) goto L17;
        r22 = r32;
    L17:
        if (r22 != r02) goto L26;
        return r02;
    L8:
        e = move-exception;
        N5.c r43 = r42.f16593y;
        if (r43 == null) goto L23;
        r43.g(C1899q.f16631a);
    L23:
        if (L5.F.s(r22) == true) goto L24;
        throw e;
    }
}
