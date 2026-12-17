package x;

import o5.InterfaceC1503c;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class R0 extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public S0 f16483a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC1503c f16484b;

    /* renamed from: c, reason: collision with root package name */
    public B5.a f16485c;

    /* renamed from: d, reason: collision with root package name */
    public float f16486d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f16487e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S0 f16488f;

    /* renamed from: l, reason: collision with root package name */
    public int f16489l;

    public R0(S0 r12, AbstractC1783c r22) {
        this.f16488f = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f16487e = r22;
        this.f16489l |= Integer.MIN_VALUE;
        return this.f16488f.a(null, null, this);
    }
}
