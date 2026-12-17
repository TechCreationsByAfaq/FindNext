package D;

import k0.C1244d;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class b extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public C1244d f1015a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f1016b;

    /* renamed from: c, reason: collision with root package name */
    public int f1017c;

    /* renamed from: d, reason: collision with root package name */
    public int f1018d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f1019e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f1020f;

    /* renamed from: l, reason: collision with root package name */
    public int f1021l;

    public b(c r12, AbstractC1783c r22) {
        this.f1020f = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f1019e = r22;
        this.f1021l |= Integer.MIN_VALUE;
        return this.f1020f.a(null, this);
    }
}
