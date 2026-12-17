package e5;

import c5.AbstractC0816d;
import c5.C0810D;
import c5.C0837z;
import c5.EnumC0836y;
import java.text.MessageFormat;
import java.util.logging.Level;
import u.AbstractC1756i;

/* renamed from: e5.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1056l extends AbstractC0816d {

    /* renamed from: d, reason: collision with root package name */
    public final C1062n f11725d;

    /* renamed from: e, reason: collision with root package name */
    public final e2 f11726e;

    public C1056l(C1062n r12, e2 r22) {
        this.f11725d = r12;
        v0.c.t(r22, "time");
        this.f11726e = r22;
    }

    public static Level v(int r12) {
        int r13 = AbstractC1756i.e(r12);
        if (r13 == 1) goto L13;
        if (r13 == 2) goto L11;
        if (r13 == 3) goto L11;
        return Level.FINEST;
    L11:
        return Level.FINE;
    L13:
        return Level.FINER;
    }

    @Override // c5.AbstractC0816d
    public final void m(int r8, String r9) {
        C1062n r02 = this.f11725d;
        C0810D r12 = r02.f11738b;
        Level r22 = v(r8);
        if (C1062n.f11736c.isLoggable(r22) == false) goto L6;
        C1062n.a(r12, r22, r9);
    L6:
        if (u(r8) == true) goto L8;
        return;
    L8:
        if (r8 == 1) goto L29;
        int r82 = AbstractC1756i.e(r8);
        if (r82 != 2) goto L13;
        EnumC0836y r83 = EnumC0836y.f10058b;
    L15:
        EnumC0836y r32 = r83;
        long r42 = this.f11726e.e();
        v0.c.t(r9, "description");
        new C0837z(r9, r32, r42, null);
        Object r84 = r02.f11737a;
        monitor-enter(r84);
        monitor-exit(r84);     // Catch: Throwable -> L22
        return;
    L22:
        th = move-exception;
        throw th;
    L13:
        if (r82 == 3) goto L16;
        r83 = EnumC0836y.f10057a;
        goto L15
    L16:
        r83 = EnumC0836y.f10059c;
        goto L15
    }

    @Override // c5.AbstractC0816d
    public final void n(int r32, String r42, Object... r52) {
        Level r02 = v(r32);
        if (u(r32) == false) goto L5;
    L8:
        String r43 = MessageFormat.format(r42, r52);
    L9:
        m(r32, r43);
        return;
    L5:
        if (C1062n.f11736c.isLoggable(r02) == true) goto L8;
        r43 = null;
        goto L9
    }

    public final boolean u(int r32) {
        if (r32 == 1) goto L11;
        Object r33 = this.f11725d.f11737a;
        monitor-enter(r33);
        monitor-exit(r33);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    L11:
        return false;
    }
}
