package D1;

import B3.C0092q;
import u5.AbstractC1783c;

/* renamed from: D1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0153j extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public C0092q f1483a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f1484b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0092q f1485c;

    /* renamed from: d, reason: collision with root package name */
    public int f1486d;

    public C0153j(C0092q r12, AbstractC1783c r22) {
        this.f1485c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f1484b = r22;
        this.f1486d |= Integer.MIN_VALUE;
        return this.f1485c.y(this);
    }
}
