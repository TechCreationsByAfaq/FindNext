package l5;

import c5.EnumC0823k;
import c5.K;
import e5.C1070p1;
import e5.E0;

/* renamed from: l5.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1317i {

    /* renamed from: a, reason: collision with root package name */
    public final C1318j f13203a;

    /* renamed from: b, reason: collision with root package name */
    public final C1313e f13204b;

    /* renamed from: c, reason: collision with root package name */
    public final C1070p1 f13205c;

    /* renamed from: d, reason: collision with root package name */
    public EnumC0823k f13206d;

    /* renamed from: e, reason: collision with root package name */
    public K f13207e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f13208f;
    public final /* synthetic */ C1332x g;

    public C1317i(C1332x r12, C1318j r22, C1070p1 r32, E0 r42) {
        this.g = r12;
        this.f13203a = r22;
        this.f13205c = r32;
        this.f13208f = false;
        this.f13207e = r42;
        C1313e r13 = new C1313e(new C1316h(this, 1));
        this.f13204b = r13;
        this.f13206d = EnumC0823k.f9998a;
        r13.i(r32);
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Address = ");
        r02.append(this.f13203a);
        r02.append(", state = ");
        r02.append(this.f13206d);
        r02.append(", picker type: ");
        r02.append(this.f13207e.getClass());
        r02.append(", lb: ");
        r02.append(this.f13204b.g().getClass());
        if (this.f13208f == false) goto L5;
        String r12 = ", deactivated";
    L6:
        r02.append(r12);
        return r02.toString();
    L5:
        r12 = "";
        goto L6
    }
}
