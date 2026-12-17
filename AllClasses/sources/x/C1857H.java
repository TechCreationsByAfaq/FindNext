package x;

import u5.AbstractC1783c;

/* renamed from: x.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1857H extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public C1888k0 f16417a;

    /* renamed from: b, reason: collision with root package name */
    public C1904t f16418b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f16419c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1888k0 f16420d;

    /* renamed from: e, reason: collision with root package name */
    public int f16421e;

    public C1857H(C1888k0 r12, AbstractC1783c r22) {
        this.f16420d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f16419c = r22;
        this.f16421e |= Integer.MIN_VALUE;
        return C1888k0.z0(this.f16420d, null, this);
    }
}
