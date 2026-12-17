package x;

import u5.AbstractC1783c;

/* renamed from: x.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1892m0 extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.w f16605a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16606b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1903s0 f16607c;

    /* renamed from: d, reason: collision with root package name */
    public int f16608d;

    public C1892m0(C1903s0 r12, AbstractC1783c r22) {
        this.f16607c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r32) {
        this.f16606b = r32;
        this.f16608d |= Integer.MIN_VALUE;
        return this.f16607c.b(0, this);
    }
}
