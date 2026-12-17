package D1;

import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class O extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.v f1385a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f1386b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q f1387c;

    /* renamed from: d, reason: collision with root package name */
    public int f1388d;

    public O(Q r12, AbstractC1783c r22) {
        this.f1387c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r32) {
        this.f1386b = r32;
        this.f1388d |= Integer.MIN_VALUE;
        return this.f1387c.k(null, false, this);
    }
}
