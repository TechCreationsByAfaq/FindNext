package x;

import u5.AbstractC1783c;

/* renamed from: x.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1855F extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public C1888k0 f16405a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16406b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1888k0 f16407c;

    /* renamed from: d, reason: collision with root package name */
    public int f16408d;

    public C1855F(C1888k0 r12, AbstractC1783c r22) {
        this.f16407c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f16406b = r22;
        this.f16408d |= Integer.MIN_VALUE;
        return C1888k0.x0(this.f16407c, this);
    }
}
