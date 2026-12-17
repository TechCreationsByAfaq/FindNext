package C;

import u.InterfaceC1759l;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class I extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public N f727a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC1759l f728b;

    /* renamed from: c, reason: collision with root package name */
    public int f729c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f730d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ N f731e;

    /* renamed from: f, reason: collision with root package name */
    public int f732f;

    public I(N r12, AbstractC1783c r22) {
        this.f731e = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r32) {
        this.f730d = r32;
        this.f732f |= Integer.MIN_VALUE;
        return this.f731e.f(0, null, this);
    }
}
