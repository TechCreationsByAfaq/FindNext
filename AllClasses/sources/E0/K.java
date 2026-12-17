package E0;

import r.C1610s;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class K extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public O f1855a;

    /* renamed from: b, reason: collision with root package name */
    public C1610s f1856b;

    /* renamed from: c, reason: collision with root package name */
    public N5.b f1857c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f1858d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ O f1859e;

    /* renamed from: f, reason: collision with root package name */
    public int f1860f;

    public K(O r12, AbstractC1783c r22) {
        this.f1859e = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f1858d = r22;
        this.f1860f |= Integer.MIN_VALUE;
        return this.f1859e.g(this);
    }
}
