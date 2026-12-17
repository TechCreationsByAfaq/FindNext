package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.l;
import okhttp3.TlsVersion;
import okhttp3.internal.Util;
import p5.AbstractC1545k;
import r5.a;

/* loaded from: classes.dex */
public final class ConnectionSpec {

    /* renamed from: e, reason: collision with root package name */
    public static final ConnectionSpec f14192e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final ConnectionSpec f14193f = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14194a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f14195b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f14196c;

    /* renamed from: d, reason: collision with root package name */
    public final String[] f14197d;

    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        public boolean f14198a;

        /* renamed from: b, reason: collision with root package name */
        public String[] f14199b;

        /* renamed from: c, reason: collision with root package name */
        public String[] f14200c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f14201d;

        public Builder(boolean r12) {
            this.f14198a = r12;
        }

        public final ConnectionSpec a() {
            boolean r12 = this.f14201d;
            String[] r22 = this.f14199b;
            String[] r32 = this.f14200c;
            return new ConnectionSpec(this.f14198a, r12, r22, r32);
        }

        public final void b(String... r22) {
            l.g(r22, "cipherSuites");
            if (this.f14198a == false) goto L11;
            if (r22.length == 0) goto L9;
            this.f14199b = (String[]) r22.clone();
            return;
        L9:
            throw new IllegalArgumentException("At least one cipher suite is required");
        L11:
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }

        public final void c(CipherSuite... r6) {
            l.g(r6, "cipherSuites");
            if (this.f14198a == false) goto L14;
            ArrayList r02 = new ArrayList(r6.length);
            int r12 = r6.length;
            int r32 = 0;
        L5:
            if (r32 >= r12) goto L7;
            r02.add(r6[r32].f14190a);
            r32 = r32 + 1;
            goto L5
        L7:
            Object[] r62 = r02.toArray(new String[0]);
            if (r62 == null) goto L12;
            String[] r63 = (String[]) r62;
            b((String[]) Arrays.copyOf(r63, r63.length));
            return;
        L12:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        L14:
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }

        public final void d(String... r22) {
            l.g(r22, "tlsVersions");
            if (this.f14198a == false) goto L11;
            if (r22.length == 0) goto L9;
            this.f14200c = (String[]) r22.clone();
            return;
        L9:
            throw new IllegalArgumentException("At least one TLS version is required");
        L11:
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }

        public final void e(TlsVersion... r6) {
            if (this.f14198a == false) goto L14;
            ArrayList r02 = new ArrayList(r6.length);
            int r12 = r6.length;
            int r32 = 0;
        L5:
            if (r32 >= r12) goto L7;
            r02.add(r6[r32].f14378a);
            r32 = r32 + 1;
            goto L5
        L7:
            Object[] r62 = r02.toArray(new String[0]);
            if (r62 == null) goto L12;
            String[] r63 = (String[]) r62;
            d((String[]) Arrays.copyOf(r63, r63.length));
            return;
        L12:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        L14:
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        CipherSuite r02 = CipherSuite.f14187r;
        CipherSuite r22 = CipherSuite.f14188s;
        CipherSuite r32 = CipherSuite.f14189t;
        CipherSuite r42 = CipherSuite.f14181l;
        CipherSuite r52 = CipherSuite.f14183n;
        CipherSuite r6 = CipherSuite.f14182m;
        CipherSuite r7 = CipherSuite.f14184o;
        CipherSuite r8 = CipherSuite.f14186q;
        CipherSuite r9 = CipherSuite.f14185p;
        CipherSuite[] r11 = {r02, r22, r32, r42, r52, r6, r7, r8, r9};
        CipherSuite[] r15 = {r02, r22, r32, r42, r52, r6, r7, r8, r9, CipherSuite.j, CipherSuite.f14180k, CipherSuite.f14178h, CipherSuite.f14179i, CipherSuite.f14177f, CipherSuite.g, CipherSuite.f14176e};
        Builder r03 = new Builder(true);
        r03.c((CipherSuite[]) Arrays.copyOf(r11, 9));
        TlsVersion r23 = TlsVersion.f14372c;
        TlsVersion r33 = TlsVersion.f14373d;
        r03.e(new TlsVersion[]{r23, r33});
        if (r03.f14198a == false) goto L15;
        r03.f14201d = true;
        r03.a();
        Builder r04 = new Builder(true);
        r04.c((CipherSuite[]) Arrays.copyOf(r15, 16));
        r04.e(new TlsVersion[]{r23, r33});
        if (r04.f14198a == false) goto L13;
        r04.f14201d = true;
        f14192e = r04.a();
        Builder r05 = new Builder(true);
        r05.c((CipherSuite[]) Arrays.copyOf(r15, 16));
        r05.e(new TlsVersion[]{r23, r33, TlsVersion.f14374e, TlsVersion.f14375f});
        if (r05.f14198a == false) goto L11;
        r05.f14201d = true;
        r05.a();
        f14193f = new Builder(false).a();
        return;
    L11:
        throw new IllegalArgumentException("no TLS extensions for cleartext connections");
    L13:
        throw new IllegalArgumentException("no TLS extensions for cleartext connections");
    L15:
        throw new IllegalArgumentException("no TLS extensions for cleartext connections");
    }

    public ConnectionSpec(boolean r12, boolean r22, String[] r32, String[] r42) {
        this.f14194a = r12;
        this.f14195b = r22;
        this.f14196c = r32;
        this.f14197d = r42;
    }

    public final List a() {
        String[] r02 = this.f14196c;
        if (r02 != null) goto L5;
        return null;
    L5:
        ArrayList r12 = new ArrayList(r02.length);
        int r22 = r02.length;
        int r32 = 0;
    L6:
        if (r32 >= r22) goto L9;
        String r42 = r02[r32];
        r12.add(CipherSuite.f14173b.b(r42));
        r32 = r32 + 1;
        goto L6
    L9:
        return AbstractC1545k.J0(r12);
    }

    public final boolean b(SSLSocket r52) {
        if (this.f14194a == true) goto L5;
        return false;
    L5:
        String[] r02 = this.f14197d;
        if (r02 != null) goto L8;
    L10:
        String[] r03 = this.f14196c;
        if (r03 == null) goto L15;
        String[] r53 = r52.getEnabledCipherSuites();
        CipherSuite.f14173b.getClass();
        if (Util.j(r03, r53, CipherSuite.f14174c) == true) goto L17;
        return false;
    L17:
        return true;
    L15:
        return true;
    L8:
        if (Util.j(r02, r52.getEnabledProtocols(), a.f15417b) == true) goto L10;
        return false;
    }

    public final List c() {
        String[] r02 = this.f14197d;
        if (r02 != null) goto L5;
        return null;
    L5:
        ArrayList r12 = new ArrayList(r02.length);
        int r22 = r02.length;
        int r32 = 0;
    L6:
        if (r32 >= r22) goto L9;
        String r42 = r02[r32];
        TlsVersion.f14371b.getClass();
        r12.add(TlsVersion.Companion.a(r42));
        r32 = r32 + 1;
        goto L6
    L9:
        return AbstractC1545k.J0(r12);
    }

    public final boolean equals(Object r52) {
        if ((r52 instanceof ConnectionSpec) == true) goto L6;
        return false;
    L6:
        if (r52 != this) goto L8;
        return true;
    L8:
        ConnectionSpec r53 = (ConnectionSpec) r52;
        boolean r22 = r53.f14194a;
        boolean r32 = this.f14194a;
        if (r32 == r22) goto L11;
        return false;
    L11:
        if (r32 == true) goto L13;
    L21:
        return true;
    L13:
        if (Arrays.equals(this.f14196c, r53.f14196c) == true) goto L16;
        return false;
    L16:
        if (Arrays.equals(this.f14197d, r53.f14197d) == true) goto L19;
        return false;
    L19:
        if (this.f14195b == r53.f14195b) goto L21;
        return false;
    }

    public final int hashCode() {
        if (this.f14194a == false) goto L13;
        int r02 = 0;
        String[] r12 = this.f14196c;
        if (r12 != null) goto L7;
        int r13 = 0;
    L8:
        int r22 = (527 + r13) * 31;
        String[] r14 = this.f14197d;
        if (r14 == null) goto L15;
        r02 = Arrays.hashCode(r14);
    L15:
        return ((r22 + r02) * 31) + (!this.f14195b ? 1 : 0);
    L7:
        r13 = Arrays.hashCode(r12);
        goto L8
    L13:
        return 17;
    }

    public final String toString() {
        if (this.f14194a == true) goto L7;
        return "ConnectionSpec()";
    L7:
        return "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.f14195b + ')';
    }
}
