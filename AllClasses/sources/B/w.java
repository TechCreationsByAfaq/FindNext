package B;

import S.C0461b0;
import S.C0464d;
import S.C0467e0;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final Object f385a;

    /* renamed from: b, reason: collision with root package name */
    public final x f386b;

    /* renamed from: c, reason: collision with root package name */
    public final C0461b0 f387c;

    /* renamed from: d, reason: collision with root package name */
    public final C0461b0 f388d;

    /* renamed from: e, reason: collision with root package name */
    public final C0467e0 f389e;

    /* renamed from: f, reason: collision with root package name */
    public final C0467e0 f390f;

    public w(Object r22, x r32) {
        this.f385a = r22;
        this.f386b = r32;
        this.f387c = C0464d.L(-1);
        this.f388d = C0464d.L(0);
        S.Q r23 = S.Q.f6396f;
        this.f389e = C0464d.M(null, r23);
        this.f390f = C0464d.M(null, r23);
    }

    public final w a() {
        C0461b0 r02 = this.f388d;
        if (r02.f() != 0) goto L9;
        this.f386b.f391a.add(this);
        w r12 = (w) this.f390f.getValue();
        if (r12 == null) goto L7;
        r12.a();
    L8:
        this.f389e.setValue(r12);
        goto L9
    L7:
        r12 = null;
    L9:
        r02.g(r02.f() + 1);
        return this;
    }

    public final void b() {
        C0461b0 r02 = this.f388d;
        if (r02.f() <= 0) goto L12;
        r02.g(r02.f() - 1);
        if (r02.f() != 0) goto L13;
        this.f386b.f391a.remove(this);
        C0467e0 r03 = this.f389e;
        w r12 = (w) r03.getValue();
        if (r12 == null) goto L9;
        r12.b();
    L9:
        r03.setValue(null);
        return;
    L13:
        return;
    L12:
        throw new IllegalStateException("Release should only be called once");
    }
}
