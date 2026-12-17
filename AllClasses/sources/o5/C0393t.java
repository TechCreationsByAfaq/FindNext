package O5;

import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* renamed from: O5.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0393t extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public K.E f4742a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f4743b;

    /* renamed from: c, reason: collision with root package name */
    public int f4744c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K.E f4745d;

    /* renamed from: e, reason: collision with root package name */
    public Object f4746e;

    public C0393t(K.E r12, InterfaceC1690d r22) {
        this.f4745d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f4743b = r22;
        this.f4744c |= Integer.MIN_VALUE;
        return this.f4745d.b(null, this);
    }
}
