package g0;

import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class b extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public c f12111a;

    /* renamed from: b, reason: collision with root package name */
    public N5.b f12112b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f12113c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f12114d;

    /* renamed from: e, reason: collision with root package name */
    public int f12115e;

    public b(c r12, AbstractC1783c r22) {
        this.f12114d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f12113c = r22;
        this.f12115e |= Integer.MIN_VALUE;
        return this.f12114d.a(this);
    }
}
