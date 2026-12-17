package okhttp3.internal.cache;

import K5.f;
import K5.m;
import kotlin.jvm.internal.l;
import okhttp3.CacheControl;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http.RealInterceptorChain;

/* loaded from: classes.dex */
public final class CacheInterceptor implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    public static final Companion f14387a = null;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        public static final Response a(Companion r12, Response r22) {
            r12.getClass();
            if (r22 != null) goto L5;
            ResponseBody r02 = null;
        L6:
            if (r02 == null) goto L9;
            Response.Builder r23 = r22.c();
            r23.g = null;
            return r23.a();
        L9:
            return r22;
        L5:
            r02 = r22.f14347l;
            goto L6
        }

        public static boolean b(String r12) {
            if ("Connection".equalsIgnoreCase(r12) == false) goto L5;
        L19:
            return false;
        L5:
            if ("Keep-Alive".equalsIgnoreCase(r12) == true) goto L19;
            if ("Proxy-Authenticate".equalsIgnoreCase(r12) == true) goto L19;
            if ("Proxy-Authorization".equalsIgnoreCase(r12) == true) goto L19;
            if ("TE".equalsIgnoreCase(r12) == true) goto L19;
            if ("Trailers".equalsIgnoreCase(r12) == true) goto L19;
            if ("Transfer-Encoding".equalsIgnoreCase(r12) == true) goto L19;
            if ("Upgrade".equalsIgnoreCase(r12) == true) goto L19;
            return true;
        }

        private Companion() {
        }
    }

    static {
        f14387a = new Companion(0);
    }

    @Override // okhttp3.Interceptor
    public final Response a(RealInterceptorChain r38) {
        Companion r8 = f14387a;
        RealCall r10 = r38.f14512a;
        System.currentTimeMillis();
        Request r11 = r38.f14516e;
        CacheStrategy r12 = new CacheStrategy(r11, null);
        CacheControl r13 = r11.f14327f;
        if (r13 != null) goto L98;
        CacheControl.Companion r132 = CacheControl.f14151n;
        Headers r14 = r11.f14324c;
        r132.getClass();
        int r133 = r14.size();
        String r18 = null;
        boolean r17 = true;
        int r52 = 0;
        boolean r19 = false;
        boolean r20 = false;
        int r21 = -1;
        int r22 = -1;
        boolean r23 = false;
        boolean r24 = false;
        boolean r25 = false;
        int r26 = -1;
        int r27 = -1;
        boolean r28 = false;
        boolean r29 = false;
        boolean r30 = false;
    L5:
        if (r52 >= r133) goto L93;
        int r31 = r52 + 1;
        String r6 = r14.e(r52);
        String r53 = r14.l(r52);
        if (m.d0(r6, "Cache-Control") == false) goto L12;
        if (r18 == null) goto L10;
    L9:
        r17 = false;
    L14:
        int r62 = 0;
    L16:
        if (r62 >= r53.length()) goto L92;
        int r15 = r53.length();
        CacheStrategy r32 = r12;
        int r122 = r62;
    L18:
        if (r122 >= r15) goto L23;
        int r33 = r122 + 1;
        int r34 = r122;
        if (f.m0("=,;", r53.charAt(r122)) == true) goto L21;
        r122 = r33;
        goto L18
    L21:
        int r123 = r34;
    L24:
        String r63 = r53.substring(r62, r123);
        l.f(r63, "this as java.lang.String…ing(startIndex, endIndex)");
        String r64 = f.C0(r63).toString();
        if (r123 == r53.length()) goto L53;
        int r332 = r133;
        if (r53.charAt(r123) != ',') goto L29;
    L30:
        Headers r342 = r14;
        int r142 = r123 + 1;
        String r9 = null;
    L56:
        if ("no-cache".equalsIgnoreCase(r64) == true) goto L57;
        if ("no-store".equalsIgnoreCase(r64) == true) goto L60;
        if ("max-age".equalsIgnoreCase(r64) == true) goto L63;
        if ("s-maxage".equalsIgnoreCase(r64) == true) goto L67;
        if ("private".equalsIgnoreCase(r64) == false) goto L72;
        r62 = r142;
        r12 = r32;
        r133 = r332;
        r14 = r342;
        r23 = true;
        goto L16
    L72:
        if ("public".equalsIgnoreCase(r64) == false) goto L75;
        r62 = r142;
        r12 = r32;
        r133 = r332;
        r14 = r342;
        r24 = true;
        goto L16
    L75:
        if ("must-revalidate".equalsIgnoreCase(r64) == false) goto L78;
        r62 = r142;
        r12 = r32;
        r133 = r332;
        r14 = r342;
        r25 = true;
        goto L16
    L78:
        if ("max-stale".equalsIgnoreCase(r64) == true) goto L79;
        if ("min-fresh".equalsIgnoreCase(r64) == true) goto L82;
        if ("only-if-cached".equalsIgnoreCase(r64) == false) goto L87;
        r62 = r142;
        r12 = r32;
        r133 = r332;
        r14 = r342;
        r28 = true;
        goto L16
    L87:
        if ("no-transform".equalsIgnoreCase(r64) == false) goto L90;
        r62 = r142;
        r12 = r32;
        r133 = r332;
        r14 = r342;
        r29 = true;
        goto L16
    L90:
        if ("immutable".equalsIgnoreCase(r64) == false) goto L64;
        r62 = r142;
        r12 = r32;
        r133 = r332;
        r14 = r342;
        r30 = true;
    L64:
        r62 = r142;
        r12 = r32;
        r133 = r332;
        r14 = r342;
        goto L16
    L82:
        r27 = Util.y(-1, r9);
        goto L64
    L79:
        r26 = Util.y(com.google.android.gms.common.api.f.API_PRIORITY_OTHER, r9);
        goto L64
    L67:
        r22 = Util.y(-1, r9);
        goto L64
    L63:
        r21 = Util.y(-1, r9);
        goto L64
    L60:
        r62 = r142;
        r12 = r32;
        r133 = r332;
        r14 = r342;
        r20 = true;
        goto L16
    L57:
        r62 = r142;
        r12 = r32;
        r133 = r332;
        r14 = r342;
        r19 = true;
        goto L16
    L29:
        if (r53.charAt(r123) == ';') goto L30;
        int r124 = r123 + 1;
        byte[] r152 = Util.f14379a;
        int r153 = r53.length();
    L32:
        if (r124 >= r153) goto L39;
        int r343 = r124 + 1;
        char r134 = r53.charAt(r124);
        int r35 = r124;
        if (r134 == ' ') goto L38;
        if (r134 == '\t') goto L38;
        int r125 = r35;
    L41:
        if (r125 < r53.length()) goto L43;
    L45:
        int r135 = r53.length();
        r342 = r14;
        r142 = r125;
    L46:
        if (r142 >= r135) goto L51;
        int r352 = r142 + 1;
        int r36 = r135;
        if (f.m0(",;", r53.charAt(r142)) == true) goto L52;
        r142 = r352;
        r135 = r36;
    L52:
        String r126 = r53.substring(r125, r142);
        l.f(r126, "this as java.lang.String…ing(startIndex, endIndex)");
        r9 = f.C0(r126).toString();
        goto L56
    L51:
        r142 = r53.length();
        goto L52
    L43:
        if (r53.charAt(r125) != '\"') goto L45;
        int r127 = r125 + 1;
        int r136 = f.r0(r53, '\"', r127, 4);
        String r128 = r53.substring(r127, r136);
        l.f(r128, "this as java.lang.String…ing(startIndex, endIndex)");
        r9 = r128;
        r342 = r14;
        r142 = r136 + 1;
    L38:
        r124 = r343;
        goto L32
    L39:
        r125 = r53.length();
        goto L41
    L53:
        r332 = r133;
        goto L30
    L23:
        r123 = r53.length();
    L92:
        r52 = r31;
        goto L5
    L10:
        r18 = r53;
        goto L14
    L12:
        if (m.d0(r6, "Pragma") == false) goto L92;
    L93:
        CacheStrategy r322 = r12;
        if (r17 == true) goto L96;
        String r312 = null;
    L97:
        r13 = new CacheControl(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r312);
        r11.f14327f = r13;
    L100:
        if (r13.j == false) goto L102;
        CacheStrategy r129 = new CacheStrategy(null, null);
    L103:
        Request r54 = r129.f14389a;
        Response r65 = r129.f14390b;
        if ((r10 instanceof RealCall) == false) goto L106;
        RealCall r92 = r10;
    L107:
        if (r92 != null) goto L109;
        EventListener r93 = null;
    L110:
        if (r93 != null) goto L112;
        r93 = EventListener.NONE;
    L112:
        if (r54 != null) goto L116;
        if (r65 != null) goto L116;
        Response.Builder r16 = new Response.Builder();
        r16.f14354a = r38.f14516e;
        r16.f14355b = Protocol.f14315d;
        r16.f14356c = 504;
        r16.f14357d = "Unsatisfiable Request (only-if-cached)";
        r16.g = Util.f14381c;
        r16.f14362k = -1;
        r16.f14363l = System.currentTimeMillis();
        Response r02 = r16.a();
        r93.satisfactionFailure(r10, r02);
        return r02;
    L116:
        if (r54 != null) goto L119;
        l.d(r65);
        Response.Builder r03 = r65.c();
        Response r110 = Companion.a(r8, r65);
        Response.Builder.b("cacheResponse", r110);
        r03.f14361i = r110;
        Response r04 = r03.a();
        r93.cacheHit(r10, r04);
        return r04;
    L119:
        if (r65 == null) goto L121;
        r93.cacheConditionalHit(r10, r65);
    L121:
        Response r05 = r38.b(r54);
        if (r65 != null) goto L124;
    L165:
        Response.Builder r210 = r05.c();
        Response r37 = Companion.a(r8, r65);
        Response.Builder.b("cacheResponse", r37);
        r210.f14361i = r37;
        Response r06 = Companion.a(r8, r05);
        Response.Builder.b("networkResponse", r06);
        r210.f14360h = r06;
        return r210.a();
    L124:
        if (r05.f14344d != 304) goto L161;
        Response.Builder r55 = r65.c();
        Headers r94 = r65.f14346f;
        Headers r102 = r05.f14346f;
        r8.getClass();
        Headers.Builder r112 = new Headers.Builder();
        int r1210 = r94.size();
        int r137 = 0;
    L126:
        if (r137 >= r1210) goto L146;
        int r154 = r137 + 1;
        String r143 = r94.e(r137);
        String r138 = r94.l(r137);
        Headers r172 = r94;
        if ("Warning".equalsIgnoreCase(r143) == false) goto L132;
        int r382 = r1210;
        if (m.i0(r138, "1", false) == true) goto L145;
    L134:
        if ("Content-Length".equalsIgnoreCase(r143) == false) goto L136;
    L144:
        r112.b(r143, r138);
        goto L145
    L136:
        if ("Content-Encoding".equalsIgnoreCase(r143) == true) goto L144;
        if ("Content-Type".equalsIgnoreCase(r143) == true) goto L144;
        if (Companion.b(r143) == false) goto L144;
        if (r102.c(r143) == null) goto L144;
    L145:
        r1210 = r382;
        r137 = r154;
        r94 = r172;
        goto L126
    L132:
        r382 = r1210;
        goto L134
    L146:
        int r1211 = 0;
        int r95 = r102.size();
    L147:
        if (r1211 >= r95) goto L159;
        int r144 = r1211 + 1;
        String r155 = r102.e(r1211);
        if ("Content-Length".equalsIgnoreCase(r155) == true) goto L158;
        if ("Content-Encoding".equalsIgnoreCase(r155) == true) goto L158;
        if ("Content-Type".equalsIgnoreCase(r155) == true) goto L158;
        if (Companion.b(r155) == false) goto L158;
        r112.b(r155, r102.l(r1211));
    L158:
        r1211 = r144;
        goto L147
    L159:
        r55.f14359f = r112.c().k();
        r55.f14362k = r05.f14351p;
        r55.f14363l = r05.f14352q;
        Response r211 = Companion.a(r8, r65);
        Response.Builder.b("cacheResponse", r211);
        r55.f14361i = r211;
        Response r212 = Companion.a(r8, r05);
        Response.Builder.b("networkResponse", r212);
        r55.f14360h = r212;
        r55.a();
        ResponseBody r07 = r05.f14347l;
        l.d(r07);
        r07.close();
        l.d(null);
        throw null;
    L161:
        ResponseBody r213 = r65.f14347l;
        if (r213 == null) goto L165;
        Util.c(r213);
        goto L165
    L109:
        r93 = r92.f14449e;
        goto L110
    L106:
        r92 = null;
        goto L107
    L102:
        r129 = r322;
        goto L103
    L96:
        r312 = r18;
        goto L97
    L98:
        r322 = r12;
        goto L100
    }
}
