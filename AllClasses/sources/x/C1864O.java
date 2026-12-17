package x;

import java.util.concurrent.CancellationException;
import o5.C1514n;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1788h;
import v.AbstractC1816w;

/* renamed from: x.O, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1864O extends AbstractC1788h implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public int f16462b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f16463c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1696j f16464d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC1788h f16465e;

    /* JADX WARN: Multi-variable type inference failed */
    public C1864O(InterfaceC1696j r12, B5.e r22, InterfaceC1690d r32) {
        this.f16464d = r12;
        this.f16465e = (AbstractC1788h) r22;
        super(r32);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B5.e, u5.h] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        ?? r12 = this.f16465e;
        C1864O r02 = new C1864O(this.f16464d, r12, r52);
        r02.f16463c = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1864O) create((x0.y) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, x0.y] */
    /* JADX WARN: Type inference failed for: r1v7, types: [B5.e, u5.h] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0057 -> B:12:0x0028). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x006c -> B:12:0x0028). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        x0.y r12 = this.f16462b;
        InterfaceC1696j r22 = this.f16464d;
        if (r12 == 0) goto L18;
        if (r12 == 1) goto L15;
        if (r12 == 2) goto L10;
        if (r12 != 3) goto L9;
        x0.y r13 = (x0.y) this.f16463c;
        K2.h.R(r9);
        x0.y r14 = r13;
    L12:
        x0.y r92 = r14;
    L20:
        if (L5.F.t(r22) == false) goto L37;
        ?? r15 = this.f16465e;     // Catch: CancellationException -> L28
        this.f16463c = r92;     // Catch: CancellationException -> L28
        this.f16462b = 1;     // Catch: CancellationException -> L28
        if (r15.invoke(r92, this) != r02) goto L24;
        return r02;
    L24:
        r12 = r92;
    L25:
        this.f16463c = r12;     // Catch: CancellationException -> L13
        this.f16462b = 2;     // Catch: CancellationException -> L13
        Object r93 = AbstractC1816w.b(r12, this);     // Catch: CancellationException -> L13
        r14 = r12;
        if (r93 != r02) goto L12;
        return r02;
    L28:
        e = move-exception;
        r12 = r92;
        e = e;
    L31:
        if (L5.F.t(r22) == false) goto L35;
        this.f16463c = r12;
        this.f16462b = 3;
        Object r94 = AbstractC1816w.b(r12, this);
        r14 = r12;
        if (r94 != r02) goto L12;
        return r02;
    L35:
        throw e;
    L37:
        return C1514n.f14137a;
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        x0.y r16 = (x0.y) this.f16463c;
        K2.h.R(r9);     // Catch: CancellationException -> L13
        r14 = r16;
        goto L12
    L15:
        x0.y r17 = (x0.y) this.f16463c;
        K2.h.R(r9);     // Catch: CancellationException -> L13
        r12 = r17;
        goto L25
    L18:
        K2.h.R(r9);
        r92 = (x0.y) this.f16463c;
    L13:
        e = e;
        goto L31
    }
}
