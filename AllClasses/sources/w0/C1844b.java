package w0;

import u5.AbstractC1783c;

/* renamed from: w0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1844b extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f16315a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f16316b;

    /* renamed from: c, reason: collision with root package name */
    public int f16317c;

    public C1844b(d r12, AbstractC1783c r22) {
        this.f16316b = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        this.f16315a = r7;
        this.f16317c |= Integer.MIN_VALUE;
        return this.f16316b.a(0, 0, this);
    }
}
