package C;

import u5.AbstractC1783c;
import v.f0;

/* loaded from: classes.dex */
public final class K extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public N f734a;

    /* renamed from: b, reason: collision with root package name */
    public f0 f735b;

    /* renamed from: c, reason: collision with root package name */
    public B5.e f736c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f737d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ N f738e;

    /* renamed from: f, reason: collision with root package name */
    public int f739f;

    public K(N r12, AbstractC1783c r22) {
        this.f738e = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f737d = r22;
        this.f739f |= Integer.MIN_VALUE;
        return N.r(this.f738e, null, null, this);
    }
}
