package S;

import E0.C0203n0;
import u5.AbstractC1783c;

/* renamed from: S.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0469f0 extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public C0203n0 f6424a;

    /* renamed from: b, reason: collision with root package name */
    public B5.c f6425b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f6426c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0203n0 f6427d;

    /* renamed from: e, reason: collision with root package name */
    public int f6428e;

    public C0469f0(C0203n0 r12, AbstractC1783c r22) {
        this.f6427d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f6426c = r22;
        this.f6428e |= Integer.MIN_VALUE;
        return this.f6427d.b(null, this);
    }
}
