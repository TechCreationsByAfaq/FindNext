package x0;

import L5.D0;
import u5.AbstractC1781a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class w extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public D0 f16779a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16780b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f16781c;

    /* renamed from: d, reason: collision with root package name */
    public int f16782d;

    public w(y r12, AbstractC1781a r22) {
        this.f16781c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        this.f16780b = r42;
        this.f16782d |= Integer.MIN_VALUE;
        return this.f16781c.g(0, null, this);
    }
}
