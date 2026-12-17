package O5;

import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* renamed from: O5.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0391q extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public K.E f4732a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f4733b;

    /* renamed from: c, reason: collision with root package name */
    public int f4734c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K.E f4735d;

    /* renamed from: e, reason: collision with root package name */
    public Object f4736e;

    public C0391q(K.E r12, InterfaceC1690d r22) {
        this.f4735d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f4733b = r22;
        this.f4734c |= Integer.MIN_VALUE;
        return this.f4735d.b(null, this);
    }
}
