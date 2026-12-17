package C;

import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class T extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f786a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U f787b;

    /* renamed from: c, reason: collision with root package name */
    public int f788c;

    public T(U r12, AbstractC1783c r22) {
        this.f787b = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r32) {
        this.f786a = r32;
        this.f788c |= Integer.MIN_VALUE;
        return this.f787b.a(null, 0.0f, this);
    }
}
