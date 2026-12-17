package O5;

import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* renamed from: O5.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0386l extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f4710a;

    /* renamed from: b, reason: collision with root package name */
    public int f4711b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0387m f4712c;

    /* renamed from: d, reason: collision with root package name */
    public Object f4713d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC0383i f4714e;

    public C0386l(C0387m r12, InterfaceC1690d r22) {
        this.f4712c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f4710a = r22;
        this.f4711b |= Integer.MIN_VALUE;
        return this.f4712c.k(null, this);
    }
}
