package y;

import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class c extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public B5.c f16993a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16994b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f16995c;

    /* renamed from: d, reason: collision with root package name */
    public int f16996d;

    public c(h r12, AbstractC1783c r22) {
        this.f16995c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r32) {
        this.f16994b = r32;
        this.f16996d |= Integer.MIN_VALUE;
        return this.f16995c.c(null, 0.0f, null, this);
    }
}
