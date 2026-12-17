package D1;

import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class h0 extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public U5.d f1478a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1479b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f1480c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f1481d;

    /* renamed from: e, reason: collision with root package name */
    public int f1482e;

    public h0(j0 r12, AbstractC1783c r22) {
        this.f1481d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f1480c = r22;
        this.f1482e |= Integer.MIN_VALUE;
        return this.f1481d.c(null, this);
    }
}
