package e5;

import c5.AbstractC0811E;
import java.nio.charset.Charset;
import java.util.Locale;

/* renamed from: e5.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1042g0 extends AbstractC1026b {

    /* renamed from: u, reason: collision with root package name */
    public static final c5.X f11670u = null;

    /* renamed from: q, reason: collision with root package name */
    public c5.j0 f11671q;

    /* renamed from: r, reason: collision with root package name */
    public c5.Z f11672r;

    /* renamed from: s, reason: collision with root package name */
    public Charset f11673s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11674t;

    static {
        f11670u = AbstractC0811E.a(":status", new e2(13));
    }

    public static Charset i(c5.Z r22) {
        String r23 = (String) r22.c(AbstractC1033d0.f11634i);
        if (r23 == null) goto L8;
        return Charset.forName(r23.split("charset=", 2)[r2.length - 1].trim());
    L8:
        return X2.b.f7293b;
    }

    public static c5.j0 j(c5.Z r42) {
        Integer r02 = (Integer) r42.c(f11670u);
        if (r02 == null) goto L5;
        String r43 = (String) r42.c(AbstractC1033d0.f11634i);
        if (r43 == null) goto L24;
        if (16 > r43.length()) goto L24;
        String r12 = r43.toLowerCase(Locale.US);
        if (r12.startsWith("application/grpc") == false) goto L24;
        if (r12.length() == 16) goto L27;
        char r13 = r12.charAt(16);
        if (r13 != '+') goto L21;
        return null;
    L21:
        if (r13 != ';') goto L24;
        return null;
    L27:
        return null;
    L24:
        return AbstractC1033d0.g(r02.intValue()).a("invalid content-type: " + r43);
    L5:
        return c5.j0.f9991m.g("Missing HTTP status code");
    }
}
