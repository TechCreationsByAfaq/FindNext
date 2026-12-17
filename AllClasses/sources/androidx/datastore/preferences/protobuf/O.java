package androidx.datastore.preferences.protobuf;

import A.AbstractC0028w;
import K.C0272m;

/* loaded from: classes.dex */
public final class O implements X {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0680v f9190a;

    /* renamed from: b, reason: collision with root package name */
    public final f0 f9191b;

    /* renamed from: c, reason: collision with root package name */
    public final C0674o f9192c;

    public O(f0 r12, C0674o r22, AbstractC0680v r32) {
        this.f9191b = r12;
        r22.getClass();
        this.f9192c = r22;
        this.f9190a = r32;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void a(Object r22, Object r32) {
        Y.A(this.f9191b, r22, r32);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void b(Object r22) {
        this.f9191b.getClass();
        f0.b(r22);
        this.f9192c.getClass();
        AbstractC0028w.s(r22);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final boolean c(Object r22) {
        this.f9192c.getClass();
        AbstractC0028w.s(r22);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final AbstractC0680v d() {
        AbstractC0680v r02 = this.f9190a;
        if ((r02 instanceof AbstractC0680v) == false) goto L7;
        return r02.k();
    L7:
        return ((AbstractC0678t) r02.e(5)).b();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void e(Object r12, F r22) {
        this.f9192c.getClass();
        AbstractC0028w.s(r12);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final int f(AbstractC0680v r22) {
        this.f9191b.getClass();
        return r22.unknownFields.hashCode();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final boolean g(AbstractC0680v r22, AbstractC0680v r32) {
        this.f9191b.getClass();
        if (r22.unknownFields.equals(r32.unknownFields) == true) goto L6;
        return false;
    L6:
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void h(Object r12, C0272m r22, C0673n r32) {
        this.f9191b.getClass();
        f0.a(r12);
        this.f9192c.getClass();
        r12.getClass();
        throw new ClassCastException();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final int i(AbstractC0680v r8) {
        this.f9191b.getClass();
        e0 r82 = r8.unknownFields;
        int r02 = r82.f9235d;
        if (r02 != (-1)) goto L12;
        int r03 = 0;
        int r12 = 0;
    L7:
        if (r03 >= r82.f9232a) goto L9;
        int r22 = r82.f9233b[r03] >>> 3;
        C0666g r42 = (C0666g) r82.f9234c[r03];
        r12 = r12 + (C0671l.h0(3, r42) + (C0671l.x0(2, r22) + (C0671l.w0(1) * 2)));
        r03 = r03 + 1;
        goto L7
    L9:
        r82.f9235d = r12;
        return r12;
    L12:
        return r02;
    }
}
