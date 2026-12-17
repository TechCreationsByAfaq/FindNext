package androidx.lifecycle;

/* renamed from: androidx.lifecycle.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0708y extends AbstractC0709z implements r {

    /* renamed from: e, reason: collision with root package name */
    public final Object f9420e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ A f9421f;

    public C0708y(A r12, InterfaceC0703t r22, B r32) {
        this.f9421f = r12;
        super(r12, r32);
        this.f9420e = r22;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.lifecycle.t, java.lang.Object] */
    @Override // androidx.lifecycle.r
    public final void e(InterfaceC0703t r32, EnumC0698n r42) {
        ?? r33 = this.f9420e;
        EnumC0699o r43 = r33.h().f9412c;
        if (r43 != EnumC0699o.f9401a) goto L6;
        this.f9421f.g(this.f9422a);
        return;
    L6:
        EnumC0699o r02 = null;
    L7:
        if (r02 == r43) goto L9;
        a(j());
        EnumC0699o r03 = r33.h().f9412c;
        r02 = r43;
        r43 = r03;
        goto L7
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.t, java.lang.Object] */
    @Override // androidx.lifecycle.AbstractC0709z
    public final void g() {
        this.f9420e.h().f(this);
    }

    @Override // androidx.lifecycle.AbstractC0709z
    public final boolean i(InterfaceC0703t r22) {
        if (this.f9420e != r22) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.t, java.lang.Object] */
    @Override // androidx.lifecycle.AbstractC0709z
    public final boolean j() {
        if (this.f9420e.h().f9412c.compareTo(EnumC0699o.f9404d) < 0) goto L5;
        return true;
    L5:
        return false;
    }
}
