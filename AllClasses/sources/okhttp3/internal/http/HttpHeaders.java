package okhttp3.internal.http;

import K5.f;
import K5.m;
import W3.a;
import Y5.g;
import Y5.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import p5.C1553s;
import p5.C1554t;

/* loaded from: classes.dex */
public final class HttpHeaders {

    /* renamed from: a, reason: collision with root package name */
    public static final j f14509a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final j f14510b = null;

    static {
        j r02 = j.f7556d;
        f14509a = a.g("\"\\");
        f14510b = a.g("\t ,=");
    }

    public static final boolean a(Response r7) {
        if (l.c(r7.f14341a.f14323b, "HEAD") == false) goto L5;
        return false;
    L5:
        int r32 = r7.f14344d;
        if (r32 < 100) goto L10;
        if (r32 >= 200) goto L10;
    L15:
        if (Util.k(r7) == (-1)) goto L17;
    L20:
        return true;
    L17:
        if ("chunked".equalsIgnoreCase(Response.b("Transfer-Encoding", r7)) == true) goto L20;
        return false;
    L10:
        if (r32 == 204) goto L15;
        if (r32 == 304) goto L15;
        return true;
    }

    public static final void b(g r17, ArrayList r18) {
    L3:
        String r32 = null;
    L4:
        if (r32 != null) goto L8;
        e(r17);
        r32 = c(r17);
        if (r32 != null) goto L8;
        return;
    L8:
        boolean r42 = e(r17);
        String r52 = c(r17);
        if (r52 == null) goto L11;
        int r6 = Util.t(r17);
        boolean r7 = e(r17);
        if (r42 == true) goto L21;
        if (r7 == true) goto L20;
        if (r17.m() == false) goto L21;
    L20:
        Map r53 = Collections.singletonMap(null, l.k(m.f0(r6, "="), r52));
        l.f(r53, "singletonMap<String, Str…ek + \"=\".repeat(eqCount))");
        r18.add(new Challenge(r53, r32));
    L21:
        LinkedHashMap r43 = new LinkedHashMap();
        int r72 = Util.t(r17) + r6;
    L22:
        if (r52 != null) goto L27;
        r52 = c(r17);
        if (e(r17) == true) goto L28;
        r72 = Util.t(r17);
    L28:
        r18.add(new Challenge(r43, r32));
        r32 = r52;
    L27:
        if (r72 == 0) goto L28;
        if (r72 > 1) goto L31;
        if (e(r17) == true) goto L34;
        if (r17.m() == false) goto L38;
    L54:
        String r62 = c(r17);
    L55:
        if (r62 == null) goto L56;
        if (((String) r43.put(r52, r62)) != null) goto L59;
        if (e(r17) == true) goto L65;
        if (r17.m() == true) goto L65;
        return;
    L65:
        r52 = null;
        goto L22
    L59:
        return;
    L56:
        return;
    L38:
        if (r17.n(0) != 34) goto L54;
        if (r17.s() != 34) goto L53;
        g r63 = new g();
    L42:
        long r9 = r17.p(f14509a);
        if (r9 == (-1)) goto L44;
        if (r17.n(r9) == 34) goto L47;
        if (r17.f7555b == (r9 + 1)) goto L44;
        r63.i(r9, r17);
        r17.s();
        r63.i(1, r17);
        goto L42
    L47:
        r63.i(r9, r17);
        r17.s();
        r62 = r63.z();
    L44:
        r62 = null;
        goto L55
    L53:
        throw new IllegalArgumentException("Failed requirement.");
    L34:
        return;
    L31:
        return;
    L11:
        if (r17.m() == true) goto L13;
        return;
    L13:
        r18.add(new Challenge(C1554t.f14915a, r32));
    }

    public static final String c(g r42) {
        long r02 = r42.p(f14510b);
        if (r02 != (-1)) goto L6;
        r02 = r42.f7555b;
    L6:
        if (r02 != 0) goto L10;
        return null;
    L10:
        return r42.y(r02, K5.a.f3495a);
    }

    public static final void d(CookieJar r37, HttpUrl r38, Headers r39) {
        l.g(r37, "<this>");
        l.g(r38, "url");
        l.g(r39, "headers");
        if (r37 != CookieJar.f14214a) goto L5;
        return;
    L5:
        Cookie.j.getClass();
        int r32 = r39.size();
        int r52 = 0;
        int r6 = 0;
        ArrayList r7 = null;
    L6:
        int r8 = 2;
        if (r6 >= r32) goto L14;
        int r9 = r6 + 1;
        if ("Set-Cookie".equalsIgnoreCase(r39.e(r6)) == false) goto L13;
        if (r7 != null) goto L12;
        r7 = new ArrayList(2);
    L12:
        r7.add(r39.l(r6));
    L13:
        r6 = r9;
        goto L6
    L14:
        C1553s r33 = C1553s.f14914a;
        if (r7 == null) goto L17;
        List r02 = Collections.unmodifiableList(r7);
        l.f(r02, "{\n      Collections.unmodifiableList(result)\n    }");
        List r62 = r02;
    L18:
        int r72 = r62.size();
        int r03 = 0;
        ArrayList r92 = null;
    L19:
        if (r03 >= r72) goto L135;
        int r10 = r03 + 1;
        String r11 = (String) r62.get(r03);
        l.g(r11, "setCookie");
        long r12 = System.currentTimeMillis();
        char r14 = ';';
        int r04 = Util.g(r11, ';', r52, r52, 6);
        char r42 = '=';
        int r15 = Util.g(r11, '=', r52, r04, r8);
        if (r15 != r04) goto L24;
        C1553s r36 = r33;
        int r43 = r52;
    L23:
        Cookie r05 = null;
    L130:
        if (r05 == null) goto L131;
        if (r92 != null) goto L134;
        r92 = new ArrayList();
    L134:
        r92.add(r05);
    L131:
        r52 = r43;
        r03 = r10;
        r33 = r36;
        r8 = 2;
        goto L19
    L24:
        String r17 = Util.z(r52, r15, r11);
        if (r17.length() != 0) goto L28;
    L29:
        r36 = r33;
    L30:
        r05 = null;
        r43 = 0;
        goto L130
    L28:
        if (Util.m(r17) != (-1)) goto L29;
        String r18 = Util.z(r15 + 1, r04, r11);
        if (Util.m(r18) != (-1)) goto L29;
        int r06 = r04 + 1;
        int r53 = r11.length();
        long r27 = -1;
        long r30 = 253402300799999L;
        String r152 = null;
        boolean r23 = false;
        boolean r24 = false;
        boolean r25 = false;
        boolean r26 = true;
        String r29 = null;
    L35:
        long r322 = Long.MAX_VALUE;
        long r34 = Long.MIN_VALUE;
        if (r06 >= r53) goto L85;
        int r82 = Util.e(r11, r14, r06, r53);
        int r142 = Util.e(r11, r42, r06, r82);
        String r07 = Util.z(r06, r142, r11);
        if (r142 >= r82) goto L40;
        String r143 = Util.z(r142 + 1, r82, r11);
    L42:
        if (r07.equalsIgnoreCase("expires") == false) goto L47;
        r30 = Cookie.Companion.b(r143.length(), r143);     // Catch: Throwable -> L63
        C1553s r362 = r33;
    L45:
        r25 = true;
    L84:
        r06 = r82 + 1;
        r33 = r362;
        r42 = '=';
        r14 = ';';
    L63:
        r362 = r33;
        goto L84
    L47:
        if (r07.equalsIgnoreCase("max-age") == true) goto L145;
        r362 = r33;
        if (r07.equalsIgnoreCase("domain") == false) goto L76;
        if (r143.endsWith(".") == true) goto L74;
        String r08 = HostnamesKt.b(f.x0(r143, "."));
        if (r08 == null) goto L72;
        r152 = r08;
        r26 = false;
        goto L84
    L72:
        throw new IllegalArgumentException();
    L74:
        throw new IllegalArgumentException("Failed requirement.");
    L76:
        if (r07.equalsIgnoreCase("path") == false) goto L79;
        r29 = r143;
        goto L84
    L79:
        if (r07.equalsIgnoreCase("secure") == false) goto L82;
        r23 = true;
        goto L84
    L82:
        if (r07.equalsIgnoreCase("httponly") == false) goto L84;
        r24 = true;
        goto L84
    L145:
        long r272 = Long.parseLong(r143);     // Catch: NumberFormatException -> L54
        if (r272 <= 0) goto L53;
        r34 = r272;
    L53:
        r362 = r33;
        r27 = r34;
    L54:
        e = move-exception;
        Pattern r09 = Pattern.compile("-?\\d+");
        r362 = r33;
        l.f(r09, "compile(...)");     // Catch: Throwable -> L144
        if (r09.matcher(r143).matches() == true) goto L59;
        throw e;     // Catch: Throwable -> L144
    L59:
        if (m.i0(r143, "-", false) == false) goto L61;
        r322 = Long.MIN_VALUE;
    L61:
        r27 = r322;
        goto L45
    L40:
        r143 = "";
        goto L42
    L85:
        r36 = r33;
        if (r27 != Long.MIN_VALUE) goto L89;
        long r19 = Long.MIN_VALUE;
    L101:
        String r010 = r38.f14239d;
        if (r152 != null) goto L105;
        r152 = r010;
    L114:
        if (r010.length() == r152.length()) goto L118;
        PublicSuffixDatabase.f14770e.getClass();
        if (PublicSuffixDatabase.f14772h.a(r152) == null) goto L30;
    L118:
        String r011 = "/";
        String r35 = r29;
        r43 = 0;
        if (r35 != null) goto L121;
    L124:
        String r310 = r38.b();
        int r54 = f.u0(r310, '/', 0, 6);
        if (r54 == 0) goto L127;
        r011 = r310.substring(0, r54);
        l.f(r011, "this as java.lang.String…ing(startIndex, endIndex)");
    L127:
        String r22 = r011;
    L128:
        r05 = new Cookie(r17, r18, r19, r152, r22, r23, r24, r25, r26);
        goto L130
    L121:
        if (m.i0(r35, "/", false) == false) goto L124;
        r22 = r35;
        goto L128
    L105:
        if (l.c(r010, r152) == true) goto L114;
        l.g(r010, "<this>");
        if (r010.endsWith(r152) == true) goto L110;
    L129:
        r43 = 0;
        goto L23
    L110:
        if (r010.charAt((r010.length() - r152.length()) - 1) != '.') goto L129;
        if (Util.f14383e.a(r010) == true) goto L129;
    L89:
        if (r27 != (-1)) goto L91;
        r19 = r30;
        goto L101
    L91:
        if (r27 > 9223372036854775L) goto L93;
        r322 = r27 * 1000;
    L93:
        long r323 = r12 + r322;
        if (r323 >= r12) goto L96;
    L99:
        r19 = 253402300799999L;
        goto L101
    L96:
        if (r323 > 253402300799999L) goto L99;
        r19 = r323;
        goto L101
    L135:
        C1553s r363 = r33;
        if (r92 == null) goto L138;
        List r311 = Collections.unmodifiableList(r92);
        l.f(r311, "{\n        Collections.un…ableList(cookies)\n      }");
    L140:
        if (r311.isEmpty() == false) goto L142;
        return;
    L142:
        r37.b(r38, r311);
        return;
    L138:
        r311 = r363;
        goto L140
    L17:
        r62 = r33;
        goto L18
    }

    public static final boolean e(g r32) {
        boolean r02 = false;
    L4:
        if (r32.m() == true) goto L14;
        byte r12 = r32.n(0);
        if (r12 == 44) goto L7;
        if (r12 != 32) goto L12;
    L13:
        r32.s();
        goto L4
    L12:
        if (r12 != 9) goto L14;
    L7:
        r32.s();
        r02 = true;
    L14:
        return r02;
    }
}
