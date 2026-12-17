package okhttp3;

import A.AbstractC0028w;
import K5.m;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MediaType {

    /* renamed from: c, reason: collision with root package name */
    public static final Companion f14252c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f14253d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f14254e = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f14255a;

    /* renamed from: b, reason: collision with root package name */
    public final String[] f14256b;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        public static MediaType a(String r9) {
            Matcher r02 = MediaType.f14253d.matcher(r9);
            if (r02.lookingAt() == false) goto L32;
            String r32 = r02.group(1);
            l.f(r32, "typeSubtype.group(1)");
            Locale r42 = Locale.US;
            l.f(r42, "US");
            l.f(r32.toLowerCase(r42), "this as java.lang.String).toLowerCase(locale)");
            String r6 = r02.group(2);
            l.f(r6, "typeSubtype.group(2)");
            l.f(r6.toLowerCase(r42), "this as java.lang.String).toLowerCase(locale)");
            ArrayList r43 = new ArrayList();
            Matcher r52 = MediaType.f14254e.matcher(r9);
            int r03 = r02.end();
        L6:
            if (r03 >= r9.length()) goto L25;
            r52.region(r03, r9.length());
            if (r52.lookingAt() == false) goto L23;
            String r04 = r52.group(1);
            if (r04 == null) goto L11;
            String r62 = r52.group(2);
            if (r62 != null) goto L16;
            r62 = r52.group(3);
        L22:
            r43.add(r04);
            r43.add(r62);
            r03 = r52.end();
            goto L6
        L16:
            if (m.i0(r62, "'", false) == false) goto L22;
            if (r62.endsWith("'") == false) goto L22;
            if (r62.length() <= 2) goto L22;
            r62 = r62.substring(1, r62.length() - 1);
            l.f(r62, "this as java.lang.String…ing(startIndex, endIndex)");
            goto L22
        L11:
            r03 = r52.end();
            goto L6
        L23:
            StringBuilder r12 = new StringBuilder("Parameter is not formatted correctly: \"");
            String r05 = r9.substring(r03);
            l.f(r05, "this as java.lang.String).substring(startIndex)");
            r12.append(r05);
            r12.append("\" for: \"");
            throw new IllegalArgumentException(AbstractC0028w.q(r12, r9, '\"').toString());
        L25:
            Object[] r13 = r43.toArray(new String[0]);
            if (r13 == null) goto L30;
            return new MediaType(r9, (String[]) r13);
        L30:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        L32:
            throw new IllegalArgumentException(("No subtype found for: \"" + r9 + '\"').toString());
        }

        private Companion() {
        }
    }

    static {
        f14252c = new Companion(0);
        f14253d = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
        f14254e = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    }

    public MediaType(String r12, String[] r22) {
        this.f14255a = r12;
        this.f14256b = r22;
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof MediaType) == true) goto L5;
    L7:
        return false;
    L5:
        if (l.c(((MediaType) r22).f14255a, this.f14255a) == false) goto L7;
        return true;
    }

    public final int hashCode() {
        return this.f14255a.hashCode();
    }

    public final String toString() {
        return this.f14255a;
    }
}
