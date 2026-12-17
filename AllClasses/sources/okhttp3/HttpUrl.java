package okhttp3;

import H5.e;
import K5.f;
import K5.m;
import Y5.g;
import d4.AbstractC0984a;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import p5.AbstractC1547m;

/* loaded from: classes.dex */
public final class HttpUrl {
    public static final Companion j = null;

    /* renamed from: k, reason: collision with root package name */
    public static final char[] f14235k = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f14236a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14237b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14238c;

    /* renamed from: d, reason: collision with root package name */
    public final String f14239d;

    /* renamed from: e, reason: collision with root package name */
    public final int f14240e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f14241f;
    public final String g;

    /* renamed from: h, reason: collision with root package name */
    public final String f14242h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f14243i;

    public static final class Builder {

        /* renamed from: i, reason: collision with root package name */
        public static final Companion f14244i = null;

        /* renamed from: a, reason: collision with root package name */
        public String f14245a;

        /* renamed from: b, reason: collision with root package name */
        public String f14246b;

        /* renamed from: c, reason: collision with root package name */
        public String f14247c;

        /* renamed from: d, reason: collision with root package name */
        public String f14248d;

        /* renamed from: e, reason: collision with root package name */
        public int f14249e;

        /* renamed from: f, reason: collision with root package name */
        public final ArrayList f14250f;
        public ArrayList g;

        /* renamed from: h, reason: collision with root package name */
        public String f14251h;

        public static final class Companion {
            public /* synthetic */ Companion(int r12) {
                this();
            }

            private Companion() {
            }
        }

        static {
            f14244i = new Companion(0);
        }

        public Builder() {
            this.f14246b = "";
            this.f14247c = "";
            this.f14249e = -1;
            ArrayList r12 = new ArrayList();
            this.f14250f = r12;
            r12.add("");
        }

        public final HttpUrl a() {
            String r12 = this.f14245a;
            if (r12 == null) goto L34;
            Companion r02 = HttpUrl.j;
            String r22 = Companion.d(r02, this.f14246b, 0, 0, 7);
            String r52 = Companion.d(r02, this.f14247c, 0, 0, 7);
            String r6 = this.f14248d;
            if (r6 == null) goto L32;
            int r7 = this.f14249e;
            if (r7 != (-1)) goto L10;
            String r72 = this.f14245a;
            l.d(r72);
            r02.getClass();
            r7 = Companion.b(r72);
        L10:
            ArrayList r03 = this.f14250f;
            ArrayList r8 = new ArrayList(AbstractC1547m.i0(r03));
            Iterator r04 = r03.iterator();
        L12:
            if (r04.hasNext() == false) goto L14;
            r8.add(Companion.d(HttpUrl.j, (String) r04.next(), 0, 0, 7));
            goto L12
        L14:
            ArrayList r05 = this.g;
            String r9 = null;
            if (r05 != null) goto L17;
            ArrayList r10 = null;
        L25:
            String r06 = this.f14251h;
            if (r06 == null) goto L30;
            r9 = Companion.d(HttpUrl.j, r06, 0, 0, 7);
        L30:
            return new HttpUrl(r12, r22, r52, r6, r7, r8, r10, r9, toString());
        L17:
            r10 = new ArrayList(AbstractC1547m.i0(r05));
            Iterator r07 = r05.iterator();
        L19:
            if (r07.hasNext() == false) goto L25;
            String r11 = (String) r07.next();
            if (r11 != null) goto L23;
            String r112 = null;
        L24:
            r10.add(r112);
            goto L19
        L23:
            r112 = Companion.d(HttpUrl.j, r11, 0, 0, 3);
            goto L24
        L32:
            throw new IllegalStateException("host == null");
        L34:
            throw new IllegalStateException("scheme == null");
        }

        public final void b(HttpUrl r24, String r25) {
            l.g(r25, "input");
            byte[] r32 = Util.f14379a;
            int r33 = Util.n(0, r25.length(), r25);
            int r10 = Util.o(r33, r25.length(), r25);
            f14244i.getClass();
            if ((r10 - r33) >= 2) goto L5;
        L4:
            int r42 = -1;
        L39:
            if (r42 != (-1)) goto L41;
            if (r24 == null) goto L186;
            this.f14245a = r24.f14236a;
        L50:
            int r22 = r33;
            int r43 = 0;
        L51:
            char r15 = '/';
            char r6 = '\\';
            if (r22 >= r10) goto L57;
            int r52 = r22 + 1;
            char r23 = r25.charAt(r22);
            if (r23 == '\\') goto L56;
            if (r23 != '/') goto L57;
        L56:
            r43 = r43 + 1;
            r22 = r52;
        L57:
            ArrayList r53 = this.f14250f;
            char r26 = '?';
            char r9 = '#';
            if (r43 >= 2) goto L73;
            if (r24 == null) goto L73;
            if (l.c(r24.f14236a, this.f14245a) == false) goto L73;
            this.f14246b = r24.e();
            this.f14247c = r24.a();
            this.f14248d = r24.f14239d;
            this.f14249e = r24.f14240e;
            r53.clear();
            r53.addAll(r24.c());
            if (r33 != r10) goto L66;
        L67:
            String r17 = r24.d();
            if (r17 != null) goto L70;
            ArrayList r12 = null;
        L71:
            this.g = r12;
        L72:
            ArrayList r222 = r53;
        L129:
            int r8 = Util.f(r25, r33, r10, "?#");
            if (r33 == r8) goto L174;
            char r13 = r25.charAt(r33);
            if (r13 != '/') goto L135;
        L136:
            ArrayList r11 = r222;
            r11.clear();
            r11.add("");
            r33 = r33 + 1;
        L139:
            if (r33 >= r8) goto L174;
            int r122 = Util.f(r25, r33, r8, "/\\");
            if (r122 >= r8) goto L143;
            boolean r132 = true;
        L144:
            String r14 = Companion.a(HttpUrl.j, r25, r33, r122, " \"<>^`{}|/\\?#", 240);
            if (r14.equals(".") == true) goto L171;
            if (r14.equalsIgnoreCase("%2e") == true) goto L171;
            if (r14.equals("..") == true) goto L166;
            if (r14.equalsIgnoreCase("%2e.") == true) goto L166;
            if (r14.equalsIgnoreCase(".%2e") == true) goto L166;
            if (r14.equalsIgnoreCase("%2e%2e") == true) goto L166;
            if (((CharSequence) r11.get(r11.size() - 1)).length() != 0) goto L161;
            r11.set(r11.size() - 1, r14);
        L162:
            if (r132 == false) goto L171;
            r11.add("");
            goto L171
        L161:
            r11.add(r14);
        L166:
            if (((String) r11.remove(r11.size() - 1)).length() == 0) goto L168;
        L170:
            r11.add("");
            goto L171
        L168:
            if (r11.isEmpty() == true) goto L170;
            r11.set(r11.size() - 1, "");
        L171:
            if (r132 == true) goto L172;
            r33 = r122;
            goto L139
        L172:
            r33 = r122 + 1;
            goto L139
        L143:
            r132 = false;
            goto L144
        L135:
            if (r13 == '\\') goto L136;
            r11 = r222;
            r11.set(r222.size() - 1, "");
        L174:
            if (r8 < r10) goto L176;
        L178:
            if (r8 < r10) goto L180;
            return;
        L180:
            if (r25.charAt(r8) != '#') goto L228;
            this.f14251h = Companion.a(HttpUrl.j, r25, r8 + 1, r10, "", 176);
            return;
        L228:
            return;
        L176:
            if (r25.charAt(r8) != '?') goto L178;
            int r92 = Util.e(r25, '#', r8, r10);
            this.g = Companion.e(Companion.a(HttpUrl.j, r25, r8 + 1, r92, " \"'<>#", 208));
            r8 = r92;
            goto L178
        L70:
            r12 = Companion.e(Companion.a(HttpUrl.j, r17, 0, 0, " \"'<>#", 211));
            goto L71
        L66:
            if (r25.charAt(r33) != '#') goto L72;
        L73:
            int r82 = r33 + r43;
            boolean r112 = false;
            boolean r172 = false;
        L74:
            int r44 = Util.f(r25, r82, r10, "@/\\?#");
            if (r44 == r10) goto L77;
            char r16 = r25.charAt(r44);
        L78:
            if (r16 == 65535) goto L97;
            if (r16 == r9) goto L97;
            if (r16 == r15) goto L97;
            if (r16 == r6) goto L97;
            if (r16 == r26) goto L97;
            if (r16 != '@') goto L74;
            if (r112 == true) goto L95;
            int r18 = Util.e(r25, ':', r82, r44);
            Companion r182 = HttpUrl.j;
            ArrayList r223 = r53;
            String r19 = Companion.a(r182, r25, r82, r18, " \"':;<=>@[]^`{}|/\\?#", 240);
            if (r172 == false) goto L91;
            r19 = this.f14246b + "%40" + r19;
        L91:
            this.f14246b = r19;
            if (r18 == r44) goto L94;
            this.f14247c = Companion.a(r182, r25, r18 + 1, r44, " \"':;<=>@[]^`{}|/\\?#", 240);
            r112 = true;
        L94:
            int r152 = r44;
            r172 = true;
        L96:
            r82 = r152 + 1;
            r53 = r223;
            r26 = '?';
            r6 = '\\';
            r9 = '#';
            r15 = '/';
            goto L74
        L95:
            r223 = r53;
            StringBuilder r54 = new StringBuilder();
            r54.append(this.f14247c);
            r54.append("%40");
            r152 = r44;
            r54.append(Companion.a(HttpUrl.j, r25, r82, r44, " \"':;<=>@[]^`{}|/\\?#", 240));
            this.f14247c = r54.toString();
        L97:
            r222 = r53;
            int r45 = r82;
        L98:
            if (r45 >= r44) goto L109;
            char r110 = r25.charAt(r45);
            if (r110 != '[') goto L106;
        L101:
            r45 = r45 + 1;
            if (r45 >= r44) goto L108;
            if (r25.charAt(r45) != ']') goto L101;
        L108:
            r45 = r45 + 1;
            goto L98
        L106:
            if (r110 != ':') goto L108;
            int r93 = r45;
        L110:
            int r113 = r93 + 1;
            if (r113 >= r44) goto L125;
            Companion r27 = HttpUrl.j;
            this.f14248d = HostnamesKt.b(Companion.d(r27, r25, r82, r93, 4));
            int r111 = Integer.parseInt(Companion.a(r27, r25, r113, r44, "", 248));     // Catch: NumberFormatException -> L191
            if (1 > r111) goto L119;
            if (r111 >= 65536) goto L119;
        L120:
            this.f14249e = r111;
            if (r111 != (-1)) goto L127;
            StringBuilder r114 = new StringBuilder("Invalid URL port: \"");
            String r28 = r25.substring(r113, r44);
            l.f(r28, "this as java.lang.String…ing(startIndex, endIndex)");
            r114.append(r28);
            r114.append('\"');
            throw new IllegalArgumentException(r114.toString().toString());
        L127:
            if (this.f14248d == null) goto L183;
            r33 = r44;
            goto L129
        L183:
            StringBuilder r115 = new StringBuilder("Invalid URL host: \"");
            String r29 = r25.substring(r82, r93);
            l.f(r29, "this as java.lang.String…ing(startIndex, endIndex)");
            r115.append(r29);
            r115.append('\"');
            throw new IllegalArgumentException(r115.toString().toString());
        L119:
            r111 = -1;
            goto L120
        L125:
            this.f14248d = HostnamesKt.b(Companion.d(HttpUrl.j, r25, r82, r93, 4));
            String r116 = this.f14245a;
            l.d(r116);
            this.f14249e = Companion.b(r116);
            goto L127
        L109:
            r93 = r44;
            goto L110
        L77:
            r16 = 65535;
            goto L78
        L186:
            if (r25.length() <= 6) goto L188;
            String r117 = l.k("...", f.B0(6, r25));
        L190:
            throw new IllegalArgumentException(l.k(r117, "Expected URL scheme 'http' or 'https' but no scheme was found for "));
        L188:
            r117 = r25;
            goto L190
        L41:
            if (m.h0(r25, "https:", r33, true) == false) goto L44;
            this.f14245a = "https";
            r33 = r33 + 6;
            goto L50
        L44:
            if (m.h0(r25, "http:", r33, true) == false) goto L46;
            this.f14245a = "http";
            r33 = r33 + 5;
            goto L50
        L46:
            StringBuilder r210 = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
            String r34 = r25.substring(0, r42);
            l.f(r34, "this as java.lang.String…ing(startIndex, endIndex)");
            r210.append(r34);
            r210.append('\'');
            throw new IllegalArgumentException(r210.toString());
        L5:
            char r46 = r25.charAt(r33);
            char r62 = 'a';
            if (l.h(r46, 97) < 0) goto L10;
            if (l.h(r46, 122) > 0) goto L10;
        L14:
            r42 = r33 + 1;
        L15:
            if (r42 >= r10) goto L4;
            int r142 = r42 + 1;
            char r55 = r25.charAt(r42);
            if (r62 <= r55) goto L19;
        L21:
            if ('A' > r55) goto L25;
            if (r55 >= '[') goto L25;
        L36:
            r42 = r142;
            r62 = 'a';
        L25:
            if ('0' > r55) goto L29;
            if (r55 < ':') goto L36;
        L29:
            if (r55 == '+') goto L36;
            if (r55 == '-') goto L36;
            if (r55 == '.') goto L36;
            if (r55 != ':') goto L4;
        L19:
            if (r55 >= '{') goto L21;
        L10:
            if (l.h(r46, 65) < 0) goto L4;
            if (l.h(r46, 90) <= 0) goto L14;
            goto L14
        }

        public final String toString() {
            StringBuilder r02 = new StringBuilder();
            String r12 = this.f14245a;
            if (r12 == null) goto L5;
            r02.append(r12);
            r02.append("://");
        L7:
            if (this.f14246b.length() <= 0) goto L10;
        L11:
            r02.append(this.f14246b);
            if (this.f14247c.length() <= 0) goto L14;
            r02.append(':');
            r02.append(this.f14247c);
        L14:
            r02.append('@');
        L15:
            String r13 = this.f14248d;
            if (r13 != null) goto L18;
        L21:
            int r14 = this.f14249e;
            if (r14 == (-1)) goto L24;
        L25:
            if (r14 != (-1)) goto L28;
            Companion r15 = HttpUrl.j;
            String r32 = this.f14245a;
            l.d(r32);
            r15.getClass();
            r14 = Companion.b(r32);
        L28:
            String r33 = this.f14245a;
            if (r33 == null) goto L32;
            HttpUrl.j.getClass();
            if (r14 != Companion.b(r33)) goto L32;
        L33:
            Companion r16 = HttpUrl.j;
            ArrayList r22 = this.f14250f;
            r16.getClass();
            l.g(r22, "<this>");
            int r17 = r22.size();
            int r42 = 0;
        L34:
            if (r42 >= r17) goto L37;
            r02.append('/');
            r02.append((String) r22.get(r42));
            r42 = r42 + 1;
            goto L34
        L37:
            if (this.g == null) goto L53;
            r02.append('?');
            Companion r18 = HttpUrl.j;
            ArrayList r23 = this.g;
            l.d(r23);
            r18.getClass();
            e r19 = AbstractC0984a.V(AbstractC0984a.X(0, r23.size()), 2);
            int r34 = r19.f2831a;
            int r43 = r19.f2832b;
            int r110 = r19.f2833c;
            if (r110 <= 0) goto L41;
            if (r34 > r43) goto L41;
        L43:
            int r52 = r34 + r110;
            String r6 = (String) r23.get(r34);
            String r7 = (String) r23.get(r34 + 1);
            if (r34 <= 0) goto L46;
            r02.append('&');
        L46:
            r02.append(r6);
            if (r7 == null) goto L49;
            r02.append('=');
            r02.append(r7);
        L49:
            if (r34 == r43) goto L53;
            r34 = r52;
        L41:
            if (r110 >= 0) goto L53;
            if (r43 <= r34) goto L43;
        L53:
            if (this.f14251h == null) goto L55;
            r02.append('#');
            r02.append(this.f14251h);
        L55:
            String r03 = r02.toString();
            l.f(r03, "StringBuilder().apply(builderAction).toString()");
            return r03;
        L32:
            r02.append(':');
            r02.append(r14);
            goto L33
        L24:
            if (this.f14245a == null) goto L33;
        L18:
            if (f.m0(r13, ':') == false) goto L20;
            r02.append('[');
            r02.append(this.f14248d);
            r02.append(']');
            goto L21
        L20:
            r02.append(this.f14248d);
            goto L21
        L10:
            if (this.f14247c.length() <= 0) goto L15;
        L5:
            r02.append("//");
            goto L7
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        public static String a(Companion r17, String r18, int r19, int r20, String r21, int r22) {
            boolean r32 = false;
            if ((r22 & 1) == 0) goto L5;
            int r23 = 0;
        L7:
            if ((r22 & 2) == 0) goto L9;
            int r42 = r18.length();
        L11:
            if ((r22 & 8) == 0) goto L13;
            boolean r52 = false;
        L15:
            if ((r22 & 16) == 0) goto L17;
            boolean r7 = false;
        L19:
            if ((r22 & 32) == 0) goto L21;
            boolean r8 = false;
        L23:
            if ((r22 & 64) != 0) goto L26;
            r32 = true;
        L26:
            r17.getClass();
            l.g(r18, "<this>");
            int r6 = r23;
        L27:
            if (r6 >= r42) goto L86;
            int r9 = r18.codePointAt(r6);
            int r10 = 32;
            int r11 = 128;
            if (r9 < 32) goto L44;
            if (r9 == 127) goto L44;
            if (r9 < 128) goto L34;
            if (r32 == false) goto L44;
        L34:
            if (f.m0(r21, (char) r9) == true) goto L44;
            if (r9 != 37) goto L40;
            if (r52 == false) goto L44;
            if (r7 == false) goto L40;
            if (c(r6, r42, r18) == false) goto L44;
        L40:
            if (r9 != 43) goto L43;
            if (r8 == true) goto L44;
        L43:
            r6 = r6 + Character.charCount(r9);
        L44:
            g r92 = new g();
            r92.L(r23, r6, r18);
            g r24 = null;
        L45:
            if (r6 >= r42) goto L100;
            int r15 = r18.codePointAt(r6);
            if (r52 == true) goto L49;
        L57:
            if (r15 != 43) goto L63;
            if (r8 == false) goto L63;
            if (r52 == false) goto L61;
            String r13 = "+";
        L62:
            r92.M(r13);
        L84:
            r6 = r6 + Character.charCount(r15);
            r10 = 32;
            r11 = 128;
            goto L45
        L61:
            r13 = "%2B";
        L63:
            if (r15 < r10) goto L78;
            if (r15 == 127) goto L78;
            if (r15 < r11) goto L68;
            if (r32 == false) goto L78;
        L68:
            if (f.m0(r21, (char) r15) == true) goto L78;
            if (r15 != 37) goto L76;
            if (r52 == false) goto L78;
            if (r7 == false) goto L76;
            if (c(r6, r42, r18) == false) goto L78;
        L76:
            r92.N(r15);
        L78:
            if (r24 != null) goto L80;
            r24 = new g();
        L80:
            r24.N(r15);
        L82:
            if (r24.m() == true) goto L84;
            byte r132 = r24.s();
            r92.H(37);
            char[] r16 = HttpUrl.f14235k;
            r92.H(r16[((r132 & 255) >> 4) & 15]);
            r92.H(r16[r132 & 15]);
            goto L82
        L49:
            if (r15 == 9) goto L84;
            if (r15 == 10) goto L84;
            if (r15 == 12) goto L84;
            if (r15 != 13) goto L57;
        L100:
            return r92.z();
        L86:
            String r02 = r18.substring(r23, r42);
            l.f(r02, "this as java.lang.String…ing(startIndex, endIndex)");
            return r02;
        L21:
            r8 = true;
            goto L23
        L17:
            r7 = true;
            goto L19
        L13:
            r52 = true;
            goto L15
        L9:
            r42 = r20;
            goto L11
        L5:
            r23 = r19;
            goto L7
        }

        public static int b(String r12) {
            l.g(r12, "scheme");
            if (r12.equals("http") == false) goto L6;
            return 80;
        L6:
            if (r12.equals("https") == false) goto L8;
            return 443;
        L8:
            return -1;
        }

        public static boolean c(int r22, int r32, String r42) {
            int r02 = r22 + 2;
            if (r02 < r32) goto L5;
        L11:
            return false;
        L5:
            if (r42.charAt(r22) != '%') goto L11;
            if (Util.r(r42.charAt(r22 + 1)) == (-1)) goto L11;
            if (Util.r(r42.charAt(r02)) == (-1)) goto L11;
            return true;
        }

        public static String d(Companion r7, String r8, int r9, int r10, int r11) {
            boolean r12 = false;
            if ((r11 & 1) == 0) goto L6;
            r9 = 0;
        L6:
            if ((r11 & 2) == 0) goto L9;
            r10 = r8.length();
        L9:
            if ((r11 & 4) != 0) goto L12;
            r12 = true;
        L12:
            r7.getClass();
            l.g(r8, "<this>");
            int r72 = r9;
        L13:
            if (r72 >= r10) goto L35;
            int r112 = r72 + 1;
            char r02 = r8.charAt(r72);
            if (r02 == '%') goto L20;
            if (r02 != '+') goto L19;
            if (r12 == true) goto L20;
        L19:
            r72 = r112;
        L20:
            g r113 = new g();
            r113.L(r9, r72, r8);
        L21:
            if (r72 >= r10) goto L56;
            int r92 = r8.codePointAt(r72);
            if (r92 != 37) goto L30;
            int r03 = r72 + 2;
            if (r03 >= r10) goto L30;
            int r42 = Util.r(r8.charAt(r72 + 1));
            int r52 = Util.r(r8.charAt(r03));
            if (r42 == (-1)) goto L33;
            if (r52 == (-1)) goto L33;
            r113.H((r42 << 4) + r52);
            r72 = Character.charCount(r92) + r03;
        L33:
            r113.N(r92);
            r72 = r72 + Character.charCount(r92);
        L30:
            if (r92 != 43) goto L33;
            if (r12 == false) goto L33;
            r113.H(32);
            r72 = r72 + 1;
            goto L21
        L56:
            return r113.z();
        L35:
            String r73 = r8.substring(r9, r10);
            l.f(r73, "this as java.lang.String…ing(startIndex, endIndex)");
            return r73;
        }

        public static ArrayList e(String r6) {
            ArrayList r02 = new ArrayList();
            int r12 = 0;
        L4:
            if (r12 > r6.length()) goto L15;
            int r22 = f.r0(r6, '&', r12, 4);
            if (r22 != (-1)) goto L8;
            r22 = r6.length();
        L8:
            int r32 = f.r0(r6, '=', r12, 4);
            if (r32 == (-1)) goto L13;
            if (r32 > r22) goto L13;
            String r13 = r6.substring(r12, r32);
            l.f(r13, "this as java.lang.String…ing(startIndex, endIndex)");
            r02.add(r13);
            String r14 = r6.substring(r32 + 1, r22);
            l.f(r14, "this as java.lang.String…ing(startIndex, endIndex)");
            r02.add(r14);
        L14:
            r12 = r22 + 1;
        L13:
            String r15 = r6.substring(r12, r22);
            l.f(r15, "this as java.lang.String…ing(startIndex, endIndex)");
            r02.add(r15);
            r02.add(null);
            goto L14
        L15:
            return r02;
        }

        private Companion() {
        }
    }

    static {
        j = new Companion(0);
        f14235k = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public HttpUrl(String r12, String r22, String r32, String r42, int r52, ArrayList r6, ArrayList r7, String r8, String r9) {
        l.g(r12, "scheme");
        l.g(r42, "host");
        this.f14236a = r12;
        this.f14237b = r22;
        this.f14238c = r32;
        this.f14239d = r42;
        this.f14240e = r52;
        this.f14241f = r7;
        this.g = r8;
        this.f14242h = r9;
        this.f14243i = r12.equals("https");
    }

    public final String a() {
        if (this.f14238c.length() != 0) goto L6;
        return "";
    L6:
        int r02 = this.f14236a.length() + 3;
        String r12 = this.f14242h;
        String r03 = r12.substring(f.r0(r12, ':', r02, 4) + 1, f.r0(r12, '@', 0, 6));
        l.f(r03, "this as java.lang.String…ing(startIndex, endIndex)");
        return r03;
    }

    public final String b() {
        int r02 = this.f14236a.length() + 3;
        String r12 = this.f14242h;
        int r03 = f.r0(r12, '/', r02, 4);
        String r04 = r12.substring(r03, Util.f(r12, r03, r12.length(), "?#"));
        l.f(r04, "this as java.lang.String…ing(startIndex, endIndex)");
        return r04;
    }

    public final ArrayList c() {
        int r02 = this.f14236a.length() + 3;
        String r12 = this.f14242h;
        int r03 = f.r0(r12, '/', r02, 4);
        int r32 = Util.f(r12, r03, r12.length(), "?#");
        ArrayList r42 = new ArrayList();
    L3:
        if (r03 >= r32) goto L5;
        int r04 = r03 + 1;
        int r52 = Util.e(r12, '/', r04, r32);
        String r05 = r12.substring(r04, r52);
        l.f(r05, "this as java.lang.String…ing(startIndex, endIndex)");
        r42.add(r05);
        r03 = r52;
        goto L3
    L5:
        return r42;
    }

    public final String d() {
        if (this.f14241f != null) goto L6;
        return null;
    L6:
        String r02 = this.f14242h;
        int r12 = f.r0(r02, '?', 0, 6) + 1;
        String r03 = r02.substring(r12, Util.e(r02, '#', r12, r02.length()));
        l.f(r03, "this as java.lang.String…ing(startIndex, endIndex)");
        return r03;
    }

    public final String e() {
        if (this.f14237b.length() != 0) goto L6;
        return "";
    L6:
        int r02 = this.f14236a.length() + 3;
        String r22 = this.f14242h;
        String r03 = r22.substring(r02, Util.f(r22, r02, r22.length(), ":@"));
        l.f(r03, "this as java.lang.String…ing(startIndex, endIndex)");
        return r03;
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof HttpUrl) == true) goto L5;
    L7:
        return false;
    L5:
        if (l.c(((HttpUrl) r22).f14242h, this.f14242h) == false) goto L7;
        return true;
    }

    public final String f() {
        Builder r12 = new Builder();     // Catch: IllegalArgumentException -> L5
        r12.b(this, "/...");     // Catch: IllegalArgumentException -> L5
    L6:
        l.d(r12);
        Companion r8 = j;
        r12.f14246b = Companion.a(r8, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
        r12.f14247c = Companion.a(r8, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
        return r12.a().f14242h;
    L5:
        r12 = null;
        goto L6
    }

    public final URI g() {
        Builder r02 = new Builder();
        String r22 = this.f14236a;
        r02.f14245a = r22;
        r02.f14246b = e();
        r02.f14247c = a();
        r02.f14248d = this.f14239d;
        Companion r42 = j;
        r42.getClass();
        int r23 = Companion.b(r22);
        int r32 = this.f14240e;
        if (r32 != r23) goto L6;
        r32 = -1;
    L6:
        r02.f14249e = r32;
        ArrayList r24 = r02.f14250f;
        r24.clear();
        r24.addAll(c());
        String r52 = d();
        String r33 = null;
        if (r52 != null) goto L9;
        ArrayList r43 = null;
    L10:
        r02.g = r43;
        int r53 = 0;
        if (this.g != null) goto L13;
        String r44 = null;
    L14:
        r02.f14251h = r44;
        String r45 = r02.f14248d;
        if (r45 != null) goto L17;
        String r46 = null;
    L18:
        r02.f14248d = r46;
        int r47 = r24.size();
        int r9 = 0;
    L19:
        if (r9 >= r47) goto L21;
        r24.set(r9, Companion.a(j, (String) r24.get(r9), 0, 0, "[]", 227));
        r9 = r9 + 1;
        goto L19
    L21:
        ArrayList r25 = r02.g;
        if (r25 == null) goto L30;
        int r48 = r25.size();
    L24:
        if (r53 >= r48) goto L30;
        int r92 = r53 + 1;
        String r12 = (String) r25.get(r53);
        if (r12 != null) goto L28;
        String r10 = null;
    L29:
        r25.set(r53, r10);
        r53 = r92;
        goto L24
    L28:
        r10 = Companion.a(j, r12, 0, 0, "\\^`{|}", 195);
    L30:
        String r122 = r02.f14251h;
        if (r122 == null) goto L34;
        r33 = Companion.a(j, r122, 0, 0, " \"#<>\\^`{|}", 163);
    L34:
        r02.f14251h = r33;
        String r26 = r02.toString();
        return new URI(r26);
    L37:
        e = move-exception;
        Pattern r34 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");     // Catch: Exception -> L41
        l.f(r34, "compile(...)");     // Catch: Exception -> L41
        String r27 = r34.matcher(r26).replaceAll("");     // Catch: Exception -> L41
        l.f(r27, "replaceAll(...)");     // Catch: Exception -> L41
        URI r03 = URI.create(r27);     // Catch: Exception -> L41
        l.f(r03, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
        return r03;
    L42:
        throw new RuntimeException(e);
    L17:
        Pattern r93 = Pattern.compile("[\"<>^`{|}]");
        l.f(r93, "compile(...)");
        r46 = r93.matcher(r45).replaceAll("");
        l.f(r46, "replaceAll(...)");
        goto L18
    L13:
        String r49 = this.f14242h;
        r44 = r49.substring(f.r0(r49, '#', 0, 6) + 1);
        l.f(r44, "this as java.lang.String).substring(startIndex)");
        goto L14
    L9:
        r43 = Companion.e(Companion.a(r42, r52, 0, 0, " \"'<>#", 211));
        goto L10
    }

    public final int hashCode() {
        return this.f14242h.hashCode();
    }

    public final String toString() {
        return this.f14242h;
    }
}
