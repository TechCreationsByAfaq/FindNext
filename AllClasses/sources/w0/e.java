package w0;

import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class e extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public g f16324a;

    /* renamed from: b, reason: collision with root package name */
    public long f16325b;

    /* renamed from: c, reason: collision with root package name */
    public long f16326c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f16327d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f16328e;

    /* renamed from: f, reason: collision with root package name */
    public int f16329f;

    public e(g r12, AbstractC1783c r22) {
        this.f16328e = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        this.f16327d = r7;
        this.f16329f |= Integer.MIN_VALUE;
        return this.f16328e.e0(0, 0, this);
    }
}
