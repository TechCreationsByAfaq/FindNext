package w0;

import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class f extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public g f16330a;

    /* renamed from: b, reason: collision with root package name */
    public long f16331b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f16332c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f16333d;

    /* renamed from: e, reason: collision with root package name */
    public int f16334e;

    public f(g r12, AbstractC1783c r22) {
        this.f16333d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r32) {
        this.f16332c = r32;
        this.f16334e |= Integer.MIN_VALUE;
        return this.f16333d.v(0, this);
    }
}
