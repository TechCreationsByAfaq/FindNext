package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0678t implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0680v f9292a;

    /* renamed from: b, reason: collision with root package name */
    public AbstractC0680v f9293b;

    public AbstractC0678t(AbstractC0680v r22) {
        this.f9292a = r22;
        if (r22.i() == true) goto L7;
        this.f9293b = r22.k();
        return;
    L7:
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public final AbstractC0680v a() {
        AbstractC0680v r02 = b();
        r02.getClass();
        if (AbstractC0680v.h(r02, true) == false) goto L6;
        return r02;
    L6:
        throw new d0();
    }

    public final AbstractC0680v b() {
        if (this.f9293b.i() == false) goto L5;
        AbstractC0680v r02 = this.f9293b;
        r02.getClass();
        U r12 = U.f9195c;
        r12.getClass();
        r12.a(r02.getClass()).b(r02);
        r02.j();
        return this.f9293b;
    L5:
        return this.f9293b;
    }

    public final Object clone() {
        AbstractC0678t r02 = (AbstractC0678t) this.f9292a.e(5);
        r02.f9293b = b();
        return r02;
    }

    public final void d() {
        if (this.f9293b.i() == true) goto L6;
        AbstractC0680v r02 = this.f9292a.k();
        AbstractC0680v r12 = this.f9293b;
        U r22 = U.f9195c;
        r22.getClass();
        r22.a(r02.getClass()).a(r02, r12);
        this.f9293b = r02;
        return;
    }
}
