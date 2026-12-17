package D1;

import u5.AbstractC1783c;

/* renamed from: D1.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0164v extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public Q f1537a;

    /* renamed from: b, reason: collision with root package name */
    public U5.d f1538b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f1539c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q f1540d;

    /* renamed from: e, reason: collision with root package name */
    public int f1541e;

    public C0164v(Q r12, AbstractC1783c r22) {
        this.f1540d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f1539c = r22;
        this.f1541e |= Integer.MIN_VALUE;
        return Q.c(this.f1540d, this);
    }
}
