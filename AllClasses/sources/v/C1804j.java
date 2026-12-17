package v;

import u5.AbstractC1783c;

/* renamed from: v.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1804j extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public C1807m f16022a;

    /* renamed from: b, reason: collision with root package name */
    public long f16023b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f16024c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1807m f16025d;

    /* renamed from: e, reason: collision with root package name */
    public int f16026e;

    public C1804j(C1807m r12, AbstractC1783c r22) {
        this.f16025d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        this.f16024c = r42;
        this.f16026e |= Integer.MIN_VALUE;
        return this.f16025d.c(0, null, this);
    }
}
