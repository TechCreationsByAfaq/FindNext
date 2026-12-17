package D1;

import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class B extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public Q f1329a;

    /* renamed from: b, reason: collision with root package name */
    public int f1330b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f1331c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q f1332d;

    /* renamed from: e, reason: collision with root package name */
    public int f1333e;

    public B(Q r12, AbstractC1783c r22) {
        this.f1332d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f1331c = r22;
        this.f1333e |= Integer.MIN_VALUE;
        return this.f1332d.i(this);
    }
}
