package D1;

import B3.C0092q;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class e0 extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public C0092q f1452a;

    /* renamed from: b, reason: collision with root package name */
    public U5.a f1453b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f1454c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0092q f1455d;

    /* renamed from: e, reason: collision with root package name */
    public int f1456e;

    public e0(C0092q r12, AbstractC1783c r22) {
        this.f1455d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f1454c = r22;
        this.f1456e |= Integer.MIN_VALUE;
        return this.f1455d.K(this);
    }
}
