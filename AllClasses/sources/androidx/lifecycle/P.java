package androidx.lifecycle;

import java.io.Closeable;

/* loaded from: classes.dex */
public final class P implements r, Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final String f9359a;

    /* renamed from: b, reason: collision with root package name */
    public final O f9360b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9361c;

    public P(String r12, O r22) {
        this.f9359a = r12;
        this.f9360b = r22;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC0703t r22, EnumC0698n r32) {
        if (r32 != EnumC0698n.ON_DESTROY) goto L6;
        this.f9361c = false;
        r22.h().f(this);
        return;
    }

    public final void m(V1.d r22, C0705v r32) {
        kotlin.jvm.internal.l.g(r22, "registry");
        kotlin.jvm.internal.l.g(r32, "lifecycle");
        if (this.f9361c == true) goto L7;
        this.f9361c = true;
        r32.a(this);
        O r33 = this.f9360b;
        r22.f(this.f9359a, r33.f9358e);
        return;
    L7:
        throw new IllegalStateException("Already attached to lifecycleOwner");
    }
}
