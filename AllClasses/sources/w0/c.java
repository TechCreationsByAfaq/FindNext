package w0;

import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class c extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f16318a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f16319b;

    /* renamed from: c, reason: collision with root package name */
    public int f16320c;

    public c(d r12, AbstractC1783c r22) {
        this.f16319b = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r32) {
        this.f16318a = r32;
        this.f16320c |= Integer.MIN_VALUE;
        return this.f16319b.b(0, this);
    }
}
