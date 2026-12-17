package O5;

import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* renamed from: O5.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0390p extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f4728a;

    /* renamed from: b, reason: collision with root package name */
    public int f4729b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I.v f4730c;

    /* renamed from: d, reason: collision with root package name */
    public K.E f4731d;

    public C0390p(I.v r12, InterfaceC1690d r22) {
        this.f4730c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f4728a = r22;
        this.f4729b |= Integer.MIN_VALUE;
        return this.f4730c.k(null, this);
    }
}
