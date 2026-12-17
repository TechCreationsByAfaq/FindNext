package D1;

import u5.AbstractC1783c;

/* renamed from: D1.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0167y extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public Q f1550a;

    /* renamed from: b, reason: collision with root package name */
    public U5.d f1551b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f1552c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q f1553d;

    /* renamed from: e, reason: collision with root package name */
    public int f1554e;

    public C0167y(Q r12, AbstractC1783c r22) {
        this.f1553d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f1552c = r22;
        this.f1554e |= Integer.MIN_VALUE;
        return Q.e(this.f1553d, this);
    }
}
