package D1;

import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class W extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public Y f1418a;

    /* renamed from: b, reason: collision with root package name */
    public T f1419b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1420c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f1421d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Y f1422e;

    /* renamed from: f, reason: collision with root package name */
    public int f1423f;

    public W(Y r12, AbstractC1783c r22) {
        this.f1422e = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f1421d = r22;
        this.f1423f |= Integer.MIN_VALUE;
        return this.f1422e.a(null, this);
    }
}
