package P;

import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class V0 extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public W0 f4973a;

    /* renamed from: b, reason: collision with root package name */
    public U0 f4974b;

    /* renamed from: c, reason: collision with root package name */
    public U5.a f4975c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f4976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W0 f4977e;

    /* renamed from: f, reason: collision with root package name */
    public int f4978f;

    public V0(W0 r12, AbstractC1783c r22) {
        this.f4977e = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f4976d = r22;
        this.f4978f |= Integer.MIN_VALUE;
        return this.f4977e.a(null, this);
    }
}
