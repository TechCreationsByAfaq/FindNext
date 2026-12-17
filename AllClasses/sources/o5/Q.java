package O5;

import L5.InterfaceC0302j0;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class Q extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public S f4669a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC0383i f4670b;

    /* renamed from: c, reason: collision with root package name */
    public T f4671c;

    /* renamed from: d, reason: collision with root package name */
    public InterfaceC0302j0 f4672d;

    /* renamed from: e, reason: collision with root package name */
    public Object f4673e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f4674f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ S f4675l;

    /* renamed from: m, reason: collision with root package name */
    public int f4676m;

    public Q(S r12, InterfaceC1690d r22) {
        this.f4675l = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f4674f = r22;
        this.f4676m |= Integer.MIN_VALUE;
        this.f4675l.k(null, this);
        return EnumC1740a.f15587a;
    }
}
