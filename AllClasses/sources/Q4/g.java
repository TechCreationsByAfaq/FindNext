package Q4;

import D1.C0162t;
import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class g extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f5886a;

    /* renamed from: b, reason: collision with root package name */
    public int f5887b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0162t f5888c;

    public g(C0162t r12, InterfaceC1690d r22) {
        this.f5888c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f5886a = r22;
        this.f5887b |= Integer.MIN_VALUE;
        return this.f5888c.b(null, this);
    }
}
