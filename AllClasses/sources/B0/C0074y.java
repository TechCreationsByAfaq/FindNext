package B0;

import java.util.List;

/* renamed from: B0.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0074y extends D0.D {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f499b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B5.e f500c;

    public C0074y(B r12, B5.e r22, String r32) {
        this.f499b = r12;
        this.f500c = r22;
        super(r32);
    }

    @Override // B0.F
    public final G i(H r7, List r8, long r9) {
        B r22 = this.f499b;
        Y0.k r82 = r7.getLayoutDirection();
        C0072w r02 = r22.f403m;
        r02.f490a = r82;
        r02.f491b = r7.b();
        r02.f492c = r7.n();
        boolean r72 = r7.q();
        B5.e r83 = this.f500c;
        if (r72 == false) goto L5;
    L8:
        r22.f399d = 0;
        G r42 = (G) r83.invoke(r02, new Y0.a(r9));
        return new C0073x(r42, r22, r22.f399d, r42, 1);
    L5:
        if (r22.f396a.f1064c == null) goto L8;
        r22.f400e = 0;
        Y0.a r73 = new Y0.a(r9);
        G r43 = (G) r83.invoke(r22.f404n, r73);
        return new C0073x(r43, r22, r22.f400e, r43, 0);
    }
}
