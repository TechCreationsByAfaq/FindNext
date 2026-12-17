package x;

import u5.AbstractC1783c;

/* renamed from: x.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1870b0 extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public long f16516a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16517b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ R1.b f16518c;

    /* renamed from: d, reason: collision with root package name */
    public int f16519d;

    public C1870b0(R1.b r12, AbstractC1783c r22) {
        this.f16518c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        this.f16517b = r7;
        this.f16519d |= Integer.MIN_VALUE;
        return this.f16518c.e0(0, 0, this);
    }
}
