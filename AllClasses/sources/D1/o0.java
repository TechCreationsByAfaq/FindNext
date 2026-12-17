package D1;

import d4.AbstractC0984a;
import s5.InterfaceC1694h;
import s5.InterfaceC1695i;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class o0 implements InterfaceC1694h {

    /* renamed from: a, reason: collision with root package name */
    public final o0 f1520a;

    /* renamed from: b, reason: collision with root package name */
    public final Q f1521b;

    public o0(o0 r22, Q r32) {
        kotlin.jvm.internal.l.g(r32, "instance");
        this.f1520a = r22;
        this.f1521b = r32;
    }

    public final void a(Q r22) {
        if (this.f1521b == r22) goto L9;
        o0 r02 = this.f1520a;
        if (r02 == null) goto L10;
        r02.a(r22);
        return;
    L10:
        return;
    L9:
        throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override // s5.InterfaceC1696j
    public final Object fold(Object r12, B5.e r22) {
        return r22.invoke(r12, this);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1694h get(InterfaceC1695i r12) {
        return AbstractC0984a.D(this, r12);
    }

    @Override // s5.InterfaceC1694h
    public final InterfaceC1695i getKey() {
        return n0.f1517a;
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j minusKey(InterfaceC1695i r12) {
        return AbstractC0984a.K(this, r12);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j plus(InterfaceC1696j r12) {
        return AbstractC0984a.M(this, r12);
    }
}
