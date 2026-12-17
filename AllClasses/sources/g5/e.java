package g5;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* loaded from: classes.dex */
public final class e implements HostnameVerifier {

    /* renamed from: a, reason: collision with root package name */
    public static final e f12169a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f12170b = null;

    static {
        f12169a = new e();
        f12170b = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    public static List a(X509Certificate r42, int r52) {
        ArrayList r02 = new ArrayList();
        Collection<List<?>> r43 = r42.getSubjectAlternativeNames();     // Catch: CertificateParsingException -> L25
        if (r43 == null) goto L6;
        Iterator<List<?>> r44 = r43.iterator();     // Catch: CertificateParsingException -> L25
    L9:
        if (r44.hasNext() == false) goto L24;
        List<?> r12 = r44.next();     // Catch: CertificateParsingException -> L25
        if (r12 == null) goto L9;
        if (r12.size() < 2) goto L9;
        Integer r22 = (Integer) r12.get(0);     // Catch: CertificateParsingException -> L25
        if (r22 == null) goto L9;
        if (r22.intValue() != r52) goto L9;
        String r13 = (String) r12.get(1);     // Catch: CertificateParsingException -> L25
        if (r13 == null) goto L9;
        r02.add(r13);     // Catch: CertificateParsingException -> L25
        goto L9
    L24:
        return r02;
    L6:
        return Collections.emptyList();
    L26:
        return Collections.emptyList();
    }

    public static boolean b(String r17, X509Certificate r18) {
        if (f12170b.matcher(r17).matches() == false) goto L11;
        List r12 = a(r18, 7);
        int r22 = r12.size();
        int r52 = 0;
    L5:
        if (r52 >= r22) goto L178;
        if (r17.equalsIgnoreCase((String) r12.get(r52)) == true) goto L180;
        r52 = r52 + 1;
        goto L5
    L180:
        return true;
    L178:
        return false;
    L11:
        String r02 = r17.toLowerCase(Locale.US);
        int r23 = 2;
        List r53 = a(r18, 2);
        int r6 = r53.size();
        int r7 = 0;
        boolean r8 = false;
    L12:
        if (r7 >= r6) goto L17;
        if (c(r02, (String) r53.get(r7)) == true) goto L181;
        r7 = r7 + 1;
        r8 = true;
        goto L12
    L181:
        return true;
    L17:
        if (r8 == true) goto L134;
        d r54 = new d(r18.getSubjectX500Principal());
        r54.f12165c = 0;
        r54.f12166d = 0;
        r54.f12167e = 0;
        r54.f12168f = 0;
        String r13 = r54.f12163a;
        r54.g = r13.toCharArray();
        String r62 = r54.c();
        if (r62 != null) goto L21;
    L20:
        String r72 = null;
    L112:
        if (r72 == null) goto L134;
        return c(r02, r72);
    L21:
        int r82 = r54.f12165c;
        int r9 = r54.f12164b;
        if (r82 == r9) goto L20;
        char r10 = r54.g[r82];
        char r132 = '\\';
        if (r10 != '\"') goto L27;
        int r83 = r82 + 1;
        r54.f12165c = r83;
        r54.f12166d = r83;
        r54.f12167e = r83;
    L95:
        int r84 = r54.f12165c;
        if (r84 == r9) goto L133;
        char[] r102 = r54.g;
        char r133 = r102[r84];
        if (r133 == '\"') goto L99;
        if (r133 != '\\') goto L130;
        r102[r54.f12167e] = r54.b();
    L131:
        r54.f12165c++;
        r54.f12167e++;
        r23 = 2;
        goto L95
    L130:
        r102[r54.f12167e] = r133;
        goto L131
    L99:
        r54.f12165c = r84 + 1;
    L100:
        int r85 = r54.f12165c;
        if (r85 >= r9) goto L105;
        if (r54.g[r85] != ' ') goto L105;
        r54.f12165c = r85 + 1;
    L105:
        char[] r103 = r54.g;
        int r11 = r54.f12166d;
        String r86 = new String(r103, r11, r54.f12167e - r11);
    L107:
        if ("cn".equalsIgnoreCase(r62) == true) goto L108;
        int r63 = r54.f12165c;
        if (r63 >= r9) goto L20;
        char r87 = r54.g[r63];
        if (r87 == ',') goto L122;
        if (r87 == ';') goto L122;
        if (r87 == '+') goto L122;
        throw new IllegalStateException("Malformed DN: ".concat(r13));
    L122:
        r54.f12165c = r63 + 1;
        r62 = r54.c();
        if (r62 != null) goto L21;
        throw new IllegalStateException("Malformed DN: ".concat(r13));
    L108:
        r72 = r86;
        goto L112
    L133:
        throw new IllegalStateException("Unexpected end of DN: ".concat(r13));
    L27:
        if (r10 == '#') goto L59;
        if (r10 == '+') goto L57;
        if (r10 == ',') goto L57;
        if (r10 == ';') goto L57;
        r54.f12166d = r82;
        r54.f12167e = r82;
    L32:
        int r88 = r54.f12165c;
        if (r88 >= r9) goto L34;
        char[] r104 = r54.g;
        char r122 = r104[r88];
        if (r122 == ' ') goto L45;
        if (r122 == ';') goto L44;
        if (r122 == r132) goto L43;
        if (r122 == '+') goto L44;
        if (r122 == ',') goto L44;
        int r14 = r54.f12167e;
        r54.f12167e = r14 + 1;
        r104[r14] = r122;
        r54.f12165c = r88 + 1;
    L42:
        r132 = '\\';
        goto L32
    L43:
        int r89 = r54.f12167e;
        r54.f12167e = r89 + 1;
        r104[r89] = r54.b();
        r54.f12165c++;
    L44:
        int r112 = r54.f12166d;
        r86 = new String(r104, r112, r54.f12167e - r112);
        goto L107
    L45:
        int r123 = r54.f12167e;
        r54.f12168f = r123;
        r54.f12165c = r88 + 1;
        r54.f12167e = r123 + 1;
        r104[r123] = ' ';
    L46:
        int r810 = r54.f12165c;
        if (r810 >= r9) goto L51;
        char[] r105 = r54.g;
        if (r105[r810] != ' ') goto L51;
        int r124 = r54.f12167e;
        r54.f12167e = r124 + 1;
        r105[r124] = ' ';
        r54.f12165c = r810 + 1;
    L51:
        if (r810 == r9) goto L56;
        char r811 = r54.g[r810];
        if (r811 == ',') goto L56;
        if (r811 == '+') goto L56;
        if (r811 != ';') goto L42;
    L56:
        char[] r106 = r54.g;
        int r113 = r54.f12166d;
        r86 = new String(r106, r113, r54.f12168f - r113);
        goto L107
    L34:
        char[] r107 = r54.g;
        int r114 = r54.f12166d;
        r86 = new String(r107, r114, r54.f12167e - r114);
    L57:
        r86 = "";
        goto L107
    L59:
        if ((r82 + 4) >= r9) goto L93;
        r54.f12166d = r82;
        r54.f12165c = r82 + 1;
    L61:
        int r812 = r54.f12165c;
        if (r812 == r9) goto L81;
        char[] r108 = r54.g;
        char r134 = r108[r812];
        if (r134 == '+') goto L81;
        if (r134 == ',') goto L81;
        if (r134 == ';') goto L81;
        if (r134 == ' ') goto L69;
        if (r134 < 'A') goto L80;
        if (r134 > 'F') goto L80;
        r108[r812] = (char) (r134 + ' ');
    L80:
        r54.f12165c = r812 + 1;
        goto L61
    L69:
        r54.f12167e = r812;
        r54.f12165c = r812 + 1;
    L70:
        int r813 = r54.f12165c;
        if (r813 >= r9) goto L82;
        if (r54.g[r813] != ' ') goto L82;
        r54.f12165c = r813 + 1;
    L82:
        int r814 = r54.f12167e;
        int r109 = r54.f12166d;
        int r815 = r814 - r109;
        if (r815 < 5) goto L91;
        if ((r815 & 1) == 0) goto L91;
        int r115 = r815 / 2;
        byte[] r125 = new byte[r115];
        int r1010 = r109 + 1;
        int r135 = 0;
    L87:
        if (r135 >= r115) goto L89;
        r125[r135] = (byte) r54.a(r1010);
        r1010 = r1010 + r23;
        r135 = r135 + 1;
        goto L87
    L89:
        r86 = new String(r54.g, r54.f12166d, r815);
    L91:
        throw new IllegalStateException("Unexpected end of DN: ".concat(r13));
    L81:
        r54.f12167e = r812;
        goto L82
    L93:
        throw new IllegalStateException("Unexpected end of DN: ".concat(r13));
    L134:
        return false;
    }

    public static boolean c(String r6, String r7) {
        if (r6 != null) goto L5;
    L49:
        return false;
    L5:
        if (r6.length() == 0) goto L49;
        if (r6.startsWith(".") == true) goto L49;
        if (r6.endsWith("..") == true) goto L49;
        if (r7 == null) goto L49;
        if (r7.length() == 0) goto L49;
        if (r7.startsWith(".") == true) goto L49;
        if (r7.endsWith("..") == true) goto L49;
        if (r6.endsWith(".") == true) goto L23;
        r6 = r6.concat(".");
    L23:
        if (r7.endsWith(".") == true) goto L25;
        r7 = r7.concat(".");
    L25:
        String r72 = r7.toLowerCase(Locale.US);
        if (r72.contains("*") == true) goto L30;
        return r6.equals(r72);
    L30:
        if (r72.startsWith("*.") == false) goto L49;
        if (r72.indexOf(42, 1) != (-1)) goto L49;
        if (r6.length() >= r72.length()) goto L38;
        return false;
    L38:
        if ("*.".equals(r72) == false) goto L40;
        return false;
    L40:
        String r73 = r72.substring(1);
        if (r6.endsWith(r73) == true) goto L43;
        return false;
    L43:
        int r12 = r6.length() - r73.length();
        if (r12 > 0) goto L46;
    L48:
        return true;
    L46:
        if (r6.lastIndexOf(46, r12 - 1) == (-1)) goto L48;
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String r22, SSLSession r32) {
        return b(r22, (X509Certificate) r32.getPeerCertificates()[0]);
    L5:
        return false;
    }
}
