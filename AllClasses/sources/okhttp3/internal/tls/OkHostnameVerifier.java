package okhttp3.internal.tls;

import A.AbstractC0028w;
import K5.m;
import f5.f;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.jvm.internal.l;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import p5.C1553s;

/* loaded from: classes.dex */
public final class OkHostnameVerifier implements HostnameVerifier {

    /* renamed from: a, reason: collision with root package name */
    public static final OkHostnameVerifier f14780a = null;

    static {
        f14780a = new OkHostnameVerifier();
    }

    private OkHostnameVerifier() {
    }

    public static List a(X509Certificate r52, int r6) {
        C1553s r02 = C1553s.f14914a;
        Collection<List<?>> r53 = r52.getSubjectAlternativeNames();     // Catch: CertificateParsingException -> L23
        if (r53 != null) goto L6;
        return r02;
    L6:
        ArrayList r12 = new ArrayList();     // Catch: CertificateParsingException -> L23
        Iterator<List<?>> r54 = r53.iterator();     // Catch: CertificateParsingException -> L23
    L7:
        if (r54.hasNext() == false) goto L22;
        List<?> r22 = r54.next();     // Catch: CertificateParsingException -> L23
        if (r22 == null) goto L7;
        if (r22.size() < 2) goto L7;
        if (l.c(r22.get(0), Integer.valueOf(r6)) == false) goto L7;
        Object r23 = r22.get(1);     // Catch: CertificateParsingException -> L23
        if (r23 == null) goto L7;
        r12.add((String) r23);     // Catch: CertificateParsingException -> L23
        goto L7
    L22:
        return r12;
    L23:
        return r02;
    }

    public static boolean b(String r13) {
        int r02 = r13.length();
        int r12 = r13.length();
        if (r12 < 0) goto L41;
        if (r12 > r13.length()) goto L38;
        long r32 = 0;
        int r52 = 0;
    L7:
        if (r52 >= r12) goto L35;
        char r6 = r13.charAt(r52);
        if (r6 < 128) goto L10;
        if (r6 < 2048) goto L14;
        if (r6 < 55296) goto L33;
        if (r6 > 57343) goto L33;
        int r10 = r52 + 1;
        if (r10 >= r12) goto L24;
        char r11 = r13.charAt(r10);
    L26:
        if (r6 > 56319) goto L32;
        if (r11 < 56320) goto L32;
        if (r11 > 57343) goto L32;
        r32 = r32 + 4;
        r52 = r52 + 2;
    L32:
        r32 = r32 + 1;
        r52 = r10;
        goto L7
    L24:
        r11 = 0;
    L33:
        int r62 = 3;
    L15:
        r32 = r32 + r62;
    L11:
        r52 = r52 + 1;
        goto L7
    L14:
        r62 = 2;
        goto L15
    L10:
        r32 = r32 + 1;
        goto L11
    L35:
        if (r02 != ((int) r32)) goto L56;
        return true;
    L56:
        return false;
    L38:
        StringBuilder r03 = f.u("endIndex > string.length: ", r12, " > ");
        r03.append(r13.length());
        throw new IllegalArgumentException(r03.toString().toString());
    L41:
        throw new IllegalArgumentException(AbstractC0028w.o("endIndex < beginIndex: ", r12, " < 0").toString());
    }

    public static boolean c(String r11, X509Certificate r12) {
        l.g(r11, "host");
        l.g(r12, "certificate");
        byte[] r13 = Util.f14379a;
        if (Util.f14383e.a(r11) == false) goto L14;
        String r112 = HostnamesKt.b(r11);
        List r122 = a(r12, 7);
        if (r122.isEmpty() == true) goto L73;
        Iterator r123 = r122.iterator();
    L9:
        if (r123.hasNext() == false) goto L73;
        if (l.c(r112, HostnamesKt.b((String) r123.next())) == false) goto L9;
        return true;
    L73:
        return false;
    L14:
        if (b(r11) == false) goto L16;
        Locale r14 = Locale.US;
        l.f(r14, "US");
        r11 = r11.toLowerCase(r14);
        l.f(r11, "this as java.lang.String).toLowerCase(locale)");
    L16:
        List r124 = a(r12, 2);
        if (r124.isEmpty() == true) goto L73;
        Iterator r125 = r124.iterator();
    L21:
        if (r125.hasNext() == false) goto L73;
        String r15 = (String) r125.next();
        f14780a.getClass();
        if (r11.length() != 0) goto L26;
    L59:
        boolean r16 = false;
    L72:
        if (r16 == false) goto L21;
        return true;
    L26:
        if (m.i0(r11, ".", false) == true) goto L59;
        if (r11.endsWith("..") == true) goto L59;
        if (r15 == null) goto L59;
        if (r15.length() == 0) goto L59;
        if (m.i0(r15, ".", false) == true) goto L59;
        if (r15.endsWith("..") == true) goto L59;
        if (r11.endsWith(".") == true) goto L42;
        String r6 = l.k(".", r11);
    L44:
        if (r15.endsWith(".") == true) goto L47;
        r15 = l.k(".", r15);
    L47:
        if (b(r15) == false) goto L50;
        Locale r52 = Locale.US;
        l.f(r52, "US");
        r15 = r15.toLowerCase(r52);
        l.f(r15, "this as java.lang.String).toLowerCase(locale)");
    L50:
        if (K5.f.l0(r15, "*", false) == true) goto L53;
        r16 = l.c(r6, r15);
        goto L72
    L53:
        if (m.i0(r15, "*.", false) == false) goto L59;
        if (K5.f.r0(r15, '*', 1, 4) != (-1)) goto L59;
        if (r6.length() < r15.length()) goto L59;
        if ("*.".equals(r15) == true) goto L59;
        String r17 = r15.substring(1);
        l.f(r17, "this as java.lang.String).substring(startIndex)");
        if (r6.endsWith(r17) == false) goto L59;
        int r53 = r6.length() - r17.length();
        if (r53 > 0) goto L69;
    L71:
        r16 = true;
        goto L72
    L69:
        if (K5.f.u0(r6, '.', r53 - 1, 4) == (-1)) goto L71;
    L42:
        r6 = r11;
        goto L44
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String r32, SSLSession r42) {
        l.g(r32, "host");
        l.g(r42, "session");
        if (b(r32) == false) goto L13;
        Certificate r43 = r42.getPeerCertificates()[0];     // Catch: SSLException -> L11
        if (r43 == null) goto L9;
        return c(r32, (X509Certificate) r43);
    L9:
        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");     // Catch: SSLException -> L11
    L14:
        return false;
    L13:
        return false;
    }
}
