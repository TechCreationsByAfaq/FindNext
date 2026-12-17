package okhttp3;

import A.AbstractC0028w;
import K5.f;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;

/* loaded from: classes.dex */
public final class Cookie {
    public static final Companion j = null;

    /* renamed from: k, reason: collision with root package name */
    public static final Pattern f14202k = null;

    /* renamed from: l, reason: collision with root package name */
    public static final Pattern f14203l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final Pattern f14204m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final Pattern f14205n = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f14206a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14207b;

    /* renamed from: c, reason: collision with root package name */
    public final long f14208c;

    /* renamed from: d, reason: collision with root package name */
    public final String f14209d;

    /* renamed from: e, reason: collision with root package name */
    public final String f14210e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f14211f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f14212h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f14213i;

    public static final class Builder {
        public Builder() {
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        public static int a(String r42, int r52, int r6, boolean r7) {
        L2:
            if (r52 >= r6) goto L33;
            int r02 = r52 + 1;
            char r12 = r42.charAt(r52);
            if (r12 >= ' ') goto L8;
            if (r12 == '\t') goto L8;
        L28:
            boolean r13 = true;
        L30:
            if (r13 == (!r7)) goto L31;
            r52 = r02;
            goto L2
        L31:
            return r52;
        L8:
            if (r12 >= 127) goto L28;
            if (r12 > '9') goto L15;
            if ('0' <= r12) goto L28;
        L15:
            if (r12 > 'z') goto L20;
            if ('a' <= r12) goto L28;
        L20:
            if (r12 > 'Z') goto L25;
            if ('A' <= r12) goto L28;
        L25:
            if (r12 == ':') goto L28;
            r13 = false;
            goto L30
        L33:
            return r6;
        }

        public static long b(int r14, String r15) {
            int r12 = a(r15, 0, r14, false);
            Matcher r22 = Cookie.f14205n.matcher(r15);
            int r42 = -1;
            int r52 = -1;
            int r6 = -1;
            int r7 = -1;
            int r8 = -1;
            int r9 = -1;
        L4:
            if (r12 >= r14) goto L24;
            int r122 = a(r15, r12 + 1, r14, true);
            r22.region(r12, r122);
            if (r52 == (-1)) goto L8;
        L10:
            if (r6 == (-1)) goto L12;
        L14:
            if (r7 != (-1)) goto L18;
            Pattern r11 = Cookie.f14203l;
            if (r22.usePattern(r11).matches() == false) goto L18;
            String r72 = r22.group(1);
            l.f(r72, "matcher.group(1)");
            Locale r13 = Locale.US;
            l.f(r13, "US");
            String r16 = r72.toLowerCase(r13);
            l.f(r16, "this as java.lang.String).toLowerCase(locale)");
            String r73 = r11.pattern();
            l.f(r73, "MONTH_PATTERN.pattern()");
            r7 = f.q0(6, r73, r16, false) / 4;
        L22:
            r12 = a(r15, r122 + 1, r14, false);
        L18:
            if (r42 != (-1)) goto L22;
            if (r22.usePattern(Cookie.f14202k).matches() == false) goto L22;
            String r43 = r22.group(1);
            l.f(r43, "matcher.group(1)");
            r42 = Integer.parseInt(r43);
            goto L22
        L12:
            if (r22.usePattern(Cookie.f14204m).matches() == false) goto L14;
            String r62 = r22.group(1);
            l.f(r62, "matcher.group(1)");
            r6 = Integer.parseInt(r62);
            goto L22
        L8:
            if (r22.usePattern(Cookie.f14205n).matches() == false) goto L10;
            String r53 = r22.group(1);
            l.f(r53, "matcher.group(1)");
            r52 = Integer.parseInt(r53);
            String r17 = r22.group(2);
            l.f(r17, "matcher.group(2)");
            r8 = Integer.parseInt(r17);
            String r18 = r22.group(3);
            l.f(r18, "matcher.group(3)");
            r9 = Integer.parseInt(r18);
            goto L22
        L24:
            if (70 <= r42) goto L26;
        L28:
            if (r42 < 0) goto L32;
            if (r42 >= 70) goto L32;
            r42 = r42 + 2000;
        L32:
            if (r42 < 1601) goto L58;
            if (r7 == (-1)) goto L56;
            if (1 > r6) goto L54;
            if (r6 >= 32) goto L54;
            if (r52 < 0) goto L52;
            if (r52 >= 24) goto L52;
            if (r8 < 0) goto L50;
            if (r8 >= 60) goto L50;
            if (r9 < 0) goto L48;
            if (r9 >= 60) goto L48;
            GregorianCalendar r142 = new GregorianCalendar(Util.f14382d);
            r142.setLenient(false);
            r142.set(1, r42);
            r142.set(2, r7 - 1);
            r142.set(5, r6);
            r142.set(11, r52);
            r142.set(12, r8);
            r142.set(13, r9);
            r142.set(14, 0);
            return r142.getTimeInMillis();
        L48:
            throw new IllegalArgumentException("Failed requirement.");
        L50:
            throw new IllegalArgumentException("Failed requirement.");
        L52:
            throw new IllegalArgumentException("Failed requirement.");
        L54:
            throw new IllegalArgumentException("Failed requirement.");
        L56:
            throw new IllegalArgumentException("Failed requirement.");
        L58:
            throw new IllegalArgumentException("Failed requirement.");
        L26:
            if (r42 >= 100) goto L28;
            r42 = r42 + 1900;
            goto L28
        }

        private Companion() {
        }
    }

    static {
        j = new Companion(0);
        f14202k = Pattern.compile("(\\d{2,4})[^\\d]*");
        f14203l = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
        f14204m = Pattern.compile("(\\d{1,2})[^\\d]*");
        f14205n = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
    }

    public Cookie(String r12, String r22, long r32, String r52, String r6, boolean r7, boolean r8, boolean r9, boolean r10) {
        this.f14206a = r12;
        this.f14207b = r22;
        this.f14208c = r32;
        this.f14209d = r52;
        this.f14210e = r6;
        this.f14211f = r7;
        this.g = r8;
        this.f14212h = r9;
        this.f14213i = r10;
    }

    public final boolean equals(Object r52) {
        if ((r52 instanceof Cookie) == false) goto L23;
        Cookie r53 = (Cookie) r52;
        if (l.c(r53.f14206a, this.f14206a) == false) goto L23;
        if (l.c(r53.f14207b, this.f14207b) == false) goto L23;
        if (r53.f14208c != this.f14208c) goto L23;
        if (l.c(r53.f14209d, this.f14209d) == false) goto L23;
        if (l.c(r53.f14210e, this.f14210e) == false) goto L23;
        if (r53.f14211f != this.f14211f) goto L23;
        if (r53.g != this.g) goto L23;
        if (r53.f14212h != this.f14212h) goto L23;
        if (r53.f14213i != this.f14213i) goto L23;
        return true;
    L23:
        return false;
    }

    public final int hashCode() {
        int r02 = AbstractC0028w.m(AbstractC0028w.m(527, 31, this.f14206a), 31, this.f14207b);
        long r32 = this.f14208c;
        int r03 = AbstractC0028w.m(AbstractC0028w.m((r02 + ((int) (r32 ^ (r32 >>> 32)))) * 31, 31, this.f14209d), 31, this.f14210e);
        int r12 = 1237;
        if (this.f14211f == false) goto L5;
        int r42 = 1231;
    L6:
        int r04 = (r03 + r42) * 31;
        if (this.g == false) goto L9;
        int r43 = 1231;
    L10:
        int r05 = (r04 + r43) * 31;
        if (this.f14212h == false) goto L13;
        int r44 = 1231;
    L14:
        int r06 = (r05 + r44) * 31;
        if (this.f14213i == false) goto L18;
        r12 = 1231;
    L18:
        return r06 + r12;
    L13:
        r44 = 1237;
        goto L14
    L9:
        r43 = 1237;
        goto L10
    L5:
        r42 = 1237;
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append(this.f14206a);
        r02.append('=');
        r02.append(this.f14207b);
        if (this.f14212h == false) goto L9;
        long r12 = this.f14208c;
        if (r12 != Long.MIN_VALUE) goto L7;
        r02.append("; max-age=0");
        goto L9
    L7:
        r02.append("; expires=");
        Date r32 = new Date(r12);
        String r13 = DatesKt.f14508a.get().format(r32);
        l.f(r13, "STANDARD_DATE_FORMAT.get().format(this)");
        r02.append(r13);
    L9:
        if (this.f14213i == true) goto L11;
        r02.append("; domain=");
        r02.append(this.f14209d);
    L11:
        r02.append("; path=");
        r02.append(this.f14210e);
        if (this.f14211f == false) goto L15;
        r02.append("; secure");
    L15:
        if (this.g == false) goto L17;
        r02.append("; httponly");
    L17:
        String r03 = r02.toString();
        l.f(r03, "toString()");
        return r03;
    }
}
