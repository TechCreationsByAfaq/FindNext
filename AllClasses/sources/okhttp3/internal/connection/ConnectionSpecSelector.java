package okhttp3.internal.connection;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.l;
import okhttp3.CipherSuite;
import okhttp3.CipherSuite$Companion$ORDER_BY_NAME$1;
import okhttp3.ConnectionSpec;
import okhttp3.internal.Util;
import r5.a;

/* loaded from: classes.dex */
public final class ConnectionSpecSelector {

    /* renamed from: a, reason: collision with root package name */
    public final List f14416a;

    /* renamed from: b, reason: collision with root package name */
    public int f14417b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f14418c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f14419d;

    public ConnectionSpecSelector(List r22) {
        l.g(r22, "connectionSpecs");
        this.f14416a = r22;
    }

    public final ConnectionSpec a(SSLSocket r15) {
        int r12 = this.f14417b;
        List r22 = this.f14416a;
        int r32 = r22.size();
    L3:
        if (r12 >= r32) goto L8;
        int r42 = r12 + 1;
        ConnectionSpec r13 = (ConnectionSpec) r22.get(r12);
        if (r13.b(r15) == true) goto L6;
        r12 = r42;
        goto L3
    L6:
        this.f14417b = r42;
    L9:
        if (r13 == null) goto L45;
        int r33 = this.f14417b;
        int r43 = r22.size();
    L11:
        int r52 = 0;
        if (r33 >= r43) goto L17;
        int r6 = r33 + 1;
        if (((ConnectionSpec) r22.get(r33)).b(r15) == true) goto L15;
        r33 = r6;
        goto L11
    L15:
        boolean r23 = true;
    L18:
        this.f14418c = r23;
        boolean r24 = this.f14419d;
        String[] r34 = r13.f14196c;
        if (r34 == null) goto L21;
        String[] r44 = r15.getEnabledCipherSuites();
        l.f(r44, "sslSocket.enabledCipherSuites");
        CipherSuite.f14173b.getClass();
        String[] r45 = Util.p(r44, r34, CipherSuite.f14174c);
    L22:
        String[] r62 = r13.f14197d;
        if (r62 == null) goto L25;
        String[] r7 = r15.getEnabledProtocols();
        l.f(r7, "sslSocket.enabledProtocols");
        String[] r72 = Util.p(r7, r62, a.f15417b);
    L26:
        String[] r8 = r15.getSupportedCipherSuites();
        l.f(r8, "supportedCipherSuites");
        CipherSuite.f14173b.getClass();
        CipherSuite$Companion$ORDER_BY_NAME$1 r9 = CipherSuite.f14174c;
        byte[] r10 = Util.f14379a;
        l.g(r9, "comparator");
        int r102 = r8.length;
    L28:
        if (r52 >= r102) goto L33;
        if (r9.compare(r8[r52], "TLS_FALLBACK_SCSV") == 0) goto L35;
        r52 = r52 + 1;
    L35:
        if (r24 == false) goto L38;
        if (r52 == (-1)) goto L38;
        l.f(r45, "cipherSuitesIntersection");
        String r25 = r8[r52];
        l.f(r25, "supportedCipherSuites[indexOfFallbackScsv]");
        Object[] r46 = Arrays.copyOf(r45, r45.length + 1);
        l.f(r46, "copyOf(this, newSize)");
        r45 = (String[]) r46;
        r45[r45.length - 1] = r25;
    L38:
        ConnectionSpec.Builder r02 = new ConnectionSpec.Builder();
        r02.f14198a = r13.f14194a;
        r02.f14199b = r34;
        r02.f14200c = r62;
        r02.f14201d = r13.f14195b;
        l.f(r45, "cipherSuitesIntersection");
        r02.b((String[]) Arrays.copyOf(r45, r45.length));
        l.f(r72, "tlsVersionsIntersection");
        r02.d((String[]) Arrays.copyOf(r72, r72.length));
        ConnectionSpec r03 = r02.a();
        if (r03.c() == null) goto L42;
        r15.setEnabledProtocols(r03.f14197d);
    L42:
        if (r03.a() == null) goto L44;
        r15.setEnabledCipherSuites(r03.f14196c);
    L44:
        return r13;
    L33:
        r52 = -1;
        goto L35
    L25:
        r72 = r15.getEnabledProtocols();
        goto L26
    L21:
        r45 = r15.getEnabledCipherSuites();
        goto L22
    L17:
        r23 = false;
        goto L18
    L45:
        StringBuilder r14 = new StringBuilder("Unable to find acceptable protocols. isFallback=");
        r14.append(this.f14419d);
        r14.append(", modes=");
        r14.append(r22);
        r14.append(", supported protocols=");
        String[] r152 = r15.getEnabledProtocols();
        l.d(r152);
        String r153 = Arrays.toString(r152);
        l.f(r153, "toString(this)");
        r14.append(r153);
        throw new UnknownServiceException(r14.toString());
    L8:
        r13 = null;
        goto L9
    }
}
