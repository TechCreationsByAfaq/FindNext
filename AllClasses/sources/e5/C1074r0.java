package e5;

import c5.AbstractC0816d;
import c5.C0810D;
import java.text.MessageFormat;
import java.util.logging.Level;

/* renamed from: e5.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1074r0 extends AbstractC0816d {

    /* renamed from: d, reason: collision with root package name */
    public C0810D f11766d;

    @Override // c5.AbstractC0816d
    public final void m(int r32, String r42) {
        C0810D r02 = this.f11766d;
        Level r33 = C1056l.v(r32);
        if (C1062n.f11736c.isLoggable(r33) == false) goto L6;
        C1062n.a(r02, r33, r42);
        return;
    }

    @Override // c5.AbstractC0816d
    public final void n(int r32, String r42, Object... r52) {
        C0810D r02 = this.f11766d;
        Level r33 = C1056l.v(r32);
        if (C1062n.f11736c.isLoggable(r33) == false) goto L6;
        C1062n.a(r02, r33, MessageFormat.format(r42, r52));
        return;
    }
}
