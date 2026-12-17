package O5;

import u5.AbstractC1783c;

/* renamed from: O5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0376b extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public N5.s f4685a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f4686b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0377c f4687c;

    /* renamed from: d, reason: collision with root package name */
    public int f4688d;

    public C0376b(C0377c r12, AbstractC1783c r22) {
        this.f4687c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f4686b = r22;
        this.f4688d |= Integer.MIN_VALUE;
        return this.f4687c.a(null, this);
    }
}
