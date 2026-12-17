package P5;

import G.C0241m;
import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class l extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public C0241m f5627a;

    /* renamed from: b, reason: collision with root package name */
    public Object f5628b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f5629c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0241m f5630d;

    /* renamed from: e, reason: collision with root package name */
    public int f5631e;

    public l(C0241m r12, InterfaceC1690d r22) {
        this.f5630d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f5629c = r22;
        this.f5631e |= Integer.MIN_VALUE;
        return this.f5630d.b(null, this);
    }
}
