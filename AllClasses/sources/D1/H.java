package D1;

import java.io.Serializable;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class H extends AbstractC1789i implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public Serializable f1362a;

    /* renamed from: b, reason: collision with root package name */
    public int f1363b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.x f1364c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q f1365d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.v f1366e;

    public H(kotlin.jvm.internal.x r12, Q r22, kotlin.jvm.internal.v r32, InterfaceC1690d r42) {
        this.f1364c = r12;
        this.f1365d = r22;
        this.f1366e = r32;
        super(1, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r52) {
        Q r12 = this.f1365d;
        kotlin.jvm.internal.v r22 = this.f1366e;
        return new H(this.f1364c, r12, r22, r52);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        return ((H) create((InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1363b;
        kotlin.jvm.internal.v r22 = this.f1366e;
        kotlin.jvm.internal.x r32 = this.f1364c;
        Q r6 = this.f1365d;
        if (r12 == 0) goto L16;
        if (r12 == 1) goto L13;
        if (r12 == 2) goto L10;
        if (r12 != 3) goto L9;
        r22 = (kotlin.jvm.internal.v) this.f1362a;
        K2.h.R(r9);
    L30:
        r22.f12979a = ((Number) r9).intValue();
    L32:
        return C1514n.f14137a;
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        kotlin.jvm.internal.v r13 = (kotlin.jvm.internal.v) this.f1362a;
        K2.h.R(r9);     // Catch: C0146c -> L27
    L25:
        r13.f12979a = ((Number) r9).intValue();     // Catch: C0146c -> L27
        goto L32
    L13:
        kotlin.jvm.internal.x r14 = (kotlin.jvm.internal.x) this.f1362a;
        K2.h.R(r9);     // Catch: C0146c -> L27
    L21:
        r14.f12981a = r9;     // Catch: C0146c -> L27
        j0 r92 = r6.h();     // Catch: C0146c -> L27
        this.f1362a = r22;     // Catch: C0146c -> L27
        this.f1363b = 2;     // Catch: C0146c -> L27
        r9 = r92.a();     // Catch: C0146c -> L27
        if (r9 != r02) goto L24;
        return r02;
    L24:
        r13 = r22;
        goto L25
    L16:
        K2.h.R(r9);
        this.f1362a = r32;     // Catch: C0146c -> L27
        this.f1363b = 1;     // Catch: C0146c -> L27
        r9 = r6.j(this);     // Catch: C0146c -> L27
        if (r9 != r02) goto L20;
        return r02;
    L20:
        r14 = r32;
    L27:
        Object r93 = r32.f12981a;
        this.f1362a = r22;
        this.f1363b = 3;
        r9 = r6.k(r93, true, this);
        if (r9 != r02) goto L30;
        return r02;
    }
}
