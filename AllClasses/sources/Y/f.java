package y;

import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class f extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f17006a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f17007b;

    /* renamed from: c, reason: collision with root package name */
    public int f17008c;

    public f(h r12, AbstractC1783c r22) {
        this.f17007b = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r32) {
        this.f17006a = r32;
        this.f17008c |= Integer.MIN_VALUE;
        return this.f17007b.d(null, 0.0f, null, this);
    }
}
