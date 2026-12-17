package D1;

import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class C extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public Q f1334a;

    /* renamed from: b, reason: collision with root package name */
    public k0 f1335b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1336c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f1337d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q f1338e;

    /* renamed from: f, reason: collision with root package name */
    public int f1339f;

    public C(Q r12, InterfaceC1690d r22) {
        this.f1338e = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f1337d = r22;
        this.f1339f |= Integer.MIN_VALUE;
        return Q.f(this.f1338e, false, this);
    }
}
