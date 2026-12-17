package g5;

import B.O;
import java.security.Provider;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class g extends k {

    /* renamed from: e, reason: collision with root package name */
    public final O f12172e;

    /* renamed from: f, reason: collision with root package name */
    public final O f12173f;
    public final O g;

    /* renamed from: h, reason: collision with root package name */
    public final O f12174h;

    /* renamed from: i, reason: collision with root package name */
    public final int f12175i;

    public g(O r12, O r22, O r32, O r42, Provider r52, int r6) {
        super(r52);
        this.f12172e = r12;
        this.f12173f = r22;
        this.g = r32;
        this.f12174h = r42;
        this.f12175i = r6;
    }

    @Override // g5.k
    public final void c(SSLSocket r52, String r6, List r7) {
        if (r6 == null) goto L5;
        this.f12172e.B(r52, new Object[]{Boolean.TRUE});
        this.f12173f.B(r52, new Object[]{r6});
    L5:
        O r62 = this.f12174h;
        if (r62.v(r52.getClass()) == null) goto L9;
        r62.C(r52, new Object[]{k.b(r7)});
        return;
    }

    @Override // g5.k
    public final String d(SSLSocket r52) {
        O r02 = this.g;
        if (r02.v(r52.getClass()) == null) goto L5;
        boolean r12 = true;
    L7:
        if (r12 == true) goto L9;
        return null;
    L9:
        byte[] r53 = (byte[]) r02.C(r52, new Object[0]);
        if (r53 != null) goto L12;
        return null;
    L12:
        return new String(r53, n.f12203b);
    L5:
        r12 = false;
        goto L7
    }

    @Override // g5.k
    public final int e() {
        return this.f12175i;
    }
}
