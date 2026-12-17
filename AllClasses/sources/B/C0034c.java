package B;

import s5.C1698l;
import u5.AbstractC1783c;

/* renamed from: B.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0034c extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public C1698l f333a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f334b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0035d f335c;

    /* renamed from: d, reason: collision with root package name */
    public int f336d;

    public C0034c(C0035d r12, AbstractC1783c r22) {
        this.f335c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f334b = r22;
        this.f336d |= Integer.MIN_VALUE;
        return this.f335c.j(this);
    }
}
