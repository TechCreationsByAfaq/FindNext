package Q4;

import D1.C0162t;
import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class b extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f5871a;

    /* renamed from: b, reason: collision with root package name */
    public int f5872b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0162t f5873c;

    public b(C0162t r12, InterfaceC1690d r22) {
        this.f5873c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f5871a = r22;
        this.f5872b |= Integer.MIN_VALUE;
        return this.f5873c.b(null, this);
    }
}
