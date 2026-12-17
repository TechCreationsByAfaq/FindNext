package O5;

import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* renamed from: O5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0378d extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f4691a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0379e f4692b;

    /* renamed from: c, reason: collision with root package name */
    public int f4693c;

    public C0378d(C0379e r12, InterfaceC1690d r22) {
        this.f4692b = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f4691a = r22;
        this.f4693c |= Integer.MIN_VALUE;
        return this.f4692b.b(null, this);
    }
}
