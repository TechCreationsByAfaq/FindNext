package g5;

import S0.r;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: e, reason: collision with root package name */
    public static final c f12158e = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12159a;

    /* renamed from: b, reason: collision with root package name */
    public final String[] f12160b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f12161c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f12162d;

    static {
        EnumC1132a[] r02 = {EnumC1132a.f12149t, EnumC1132a.f12150u, EnumC1132a.f12151v, EnumC1132a.f12143n, EnumC1132a.f12145p, EnumC1132a.f12144o, EnumC1132a.f12146q, EnumC1132a.f12148s, EnumC1132a.f12147r, EnumC1132a.f12141l, EnumC1132a.f12142m, EnumC1132a.f12139e, EnumC1132a.f12140f, EnumC1132a.f12137c, EnumC1132a.f12138d, EnumC1132a.f12136b};
        b r12 = new b(true);
        r12.a(r02);
        m r03 = m.f12195b;
        m r7 = m.f12196c;
        r12.b(new m[]{r03, r7});
        if (r12.f12154a == false) goto L11;
        r12.f12155b = true;
        c r8 = new c(r12);
        f12158e = r8;
        b r13 = new b(r8);
        r13.b(new m[]{r03, r7, m.f12197d, m.f12198e});
        if (r13.f12154a == false) goto L9;
        r13.f12155b = true;
        new c(r13);
        new c(new b(false));
        return;
    L9:
        throw new IllegalStateException("no TLS extensions for cleartext connections");
    L11:
        throw new IllegalStateException("no TLS extensions for cleartext connections");
    }

    public c(b r22) {
        this.f12159a = r22.f12154a;
        this.f12160b = (String[]) r22.f12156c;
        this.f12161c = (String[]) r22.f12157d;
        this.f12162d = r22.f12155b;
    }

    public final boolean equals(Object r52) {
        if ((r52 instanceof c) == true) goto L6;
        return false;
    L6:
        if (r52 != this) goto L8;
        return true;
    L8:
        c r53 = (c) r52;
        boolean r22 = r53.f12159a;
        boolean r32 = this.f12159a;
        if (r32 == r22) goto L11;
        return false;
    L11:
        if (r32 == true) goto L13;
    L21:
        return true;
    L13:
        if (Arrays.equals(this.f12160b, r53.f12160b) == true) goto L16;
        return false;
    L16:
        if (Arrays.equals(this.f12161c, r53.f12161c) == true) goto L19;
        return false;
    L19:
        if (this.f12162d == r53.f12162d) goto L21;
        return false;
    }

    public final int hashCode() {
        if (this.f12159a == true) goto L7;
        return 17;
    L7:
        return ((((527 + Arrays.hashCode(this.f12160b)) * 31) + Arrays.hashCode(this.f12161c)) * 31) + (!this.f12162d ? 1 : 0);
    }

    public final String toString() {
        if (this.f12159a == false) goto L42;
        int r02 = 0;
        String[] r12 = this.f12160b;
        if (r12 != null) goto L7;
        List r13 = null;
    L16:
        if (r13 != null) goto L18;
        String r14 = "[use default]";
    L19:
        StringBuilder r15 = r.v("ConnectionSpec(cipherSuites=", r14, ", tlsVersions=");
        String[] r22 = this.f12161c;
        m[] r32 = new m[r22.length];
    L21:
        if (r02 >= r22.length) goto L40;
        String r42 = r22[r02];
        if ("TLSv1.3".equals(r42) == false) goto L26;
        m r43 = m.f12195b;
    L37:
        r32[r02] = r43;
        r02 = r02 + 1;
        goto L21
    L26:
        if ("TLSv1.2".equals(r42) == false) goto L29;
        r43 = m.f12196c;
        goto L37
    L29:
        if ("TLSv1.1".equals(r42) == false) goto L32;
        r43 = m.f12197d;
        goto L37
    L32:
        if ("TLSv1".equals(r42) == false) goto L35;
        r43 = m.f12198e;
        goto L37
    L35:
        if ("SSLv3".equals(r42) == false) goto L39;
        r43 = m.f12199f;
        goto L37
    L39:
        throw new IllegalArgumentException(f5.f.r("Unexpected TLS version: ", r42));
    L40:
        String[] r03 = n.f12202a;
        r15.append(Collections.unmodifiableList(Arrays.asList((Object[]) r32.clone())));
        r15.append(", supportsTlsExtensions=");
        r15.append(this.f12162d);
        r15.append(")");
        return r15.toString();
    L18:
        r14 = r13.toString();
        goto L19
    L7:
        EnumC1132a[] r23 = new EnumC1132a[r12.length];
        int r33 = 0;
    L9:
        if (r33 >= r12.length) goto L15;
        String r44 = r12[r33];
        if (r44.startsWith("SSL_") == false) goto L13;
        EnumC1132a r45 = EnumC1132a.valueOf("TLS_" + r44.substring(4));
    L14:
        r23[r33] = r45;
        r33 = r33 + 1;
        goto L9
    L13:
        r45 = EnumC1132a.valueOf(r44);
        goto L14
    L15:
        String[] r16 = n.f12202a;
        r13 = Collections.unmodifiableList(Arrays.asList((Object[]) r23.clone()));
        goto L16
    L42:
        return "ConnectionSpec()";
    }
}
