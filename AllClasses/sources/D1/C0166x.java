package D1;

import L5.C0316u;
import u5.AbstractC1783c;

/* renamed from: D1.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0166x extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public Object f1544a;

    /* renamed from: b, reason: collision with root package name */
    public Q f1545b;

    /* renamed from: c, reason: collision with root package name */
    public C0316u f1546c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f1547d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q f1548e;

    /* renamed from: f, reason: collision with root package name */
    public int f1549f;

    public C0166x(Q r12, AbstractC1783c r22) {
        this.f1548e = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f1547d = r22;
        this.f1549f |= Integer.MIN_VALUE;
        return Q.d(this.f1548e, null, this);
    }
}
