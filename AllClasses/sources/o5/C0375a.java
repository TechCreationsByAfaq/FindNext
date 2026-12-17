package O5;

import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* renamed from: O5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0375a extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public P5.t f4681a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f4682b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x2.i f4683c;

    /* renamed from: d, reason: collision with root package name */
    public int f4684d;

    public C0375a(x2.i r12, InterfaceC1690d r22) {
        this.f4683c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f4682b = r22;
        this.f4684d |= Integer.MIN_VALUE;
        return this.f4683c.k(null, this);
    }
}
