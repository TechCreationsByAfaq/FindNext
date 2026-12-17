package okhttp3.internal;

import D5.b;
import K5.e;
import K5.f;
import W3.a;
import Y5.AbstractC0551b;
import Y5.g;
import Y5.j;
import Y5.t;
import Y5.z;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.ResponseBody$Companion$asResponseBody$1;
import okhttp3.internal.http2.Header;
import p5.AbstractC1545k;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final class Util {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f14379a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Headers f14380b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final ResponseBody$Companion$asResponseBody$1 f14381c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final TimeZone f14382d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final e f14383e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final String f14384f = null;

    /* JADX WARN: Type inference failed for: r5v0, types: [okhttp3.ResponseBody$Companion$asResponseBody$1] */
    static {
        byte[] r12 = new byte[0];
        f14379a = r12;
        Headers.f14232b.getClass();
        f14380b = Headers.Companion.c(new String[0]);
        ResponseBody.f14365a.getClass();
        final g r22 = new g();
        r22.F(r12);
        final long r32 = 0;
        f14381c = new ResponseBody$Companion$asResponseBody$1(r32, r22);
        RequestBody.Companion.c(RequestBody.Companion, r12, null, 0, 7);
        j r13 = j.f7556d;
        AbstractC0551b.g(new j[]{a.f("efbbbf"), a.f("feff"), a.f("fffe"), a.f("0000ffff"), a.f("ffff0000")});
        TimeZone r14 = TimeZone.getTimeZone("GMT");
        l.d(r14);
        f14382d = r14;
        f14383e = new e("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        String r15 = f.x0(OkHttpClient.class.getName(), "okhttp3.");
        if (f.n0(r15, "Client") == false) goto L5;
        r15 = r15.substring(0, r15.length() - 6);
        l.f(r15, "substring(...)");
    L5:
        f14384f = r15;
    }

    public static final void A(IOException r22, List r32) {
        l.g(r22, "<this>");
        if (r32.size() <= 1) goto L5;
        System.out.println(r32);
    L5:
        Iterator r33 = r32.iterator();
    L7:
        if (r33.hasNext() == false) goto L9;
        b.i(r22, (Exception) r33.next());
        goto L7
    }

    public static final boolean a(HttpUrl r22, HttpUrl r32) {
        l.g(r22, "<this>");
        l.g(r32, "other");
        if (l.c(r22.f14239d, r32.f14239d) == true) goto L5;
    L9:
        return false;
    L5:
        if (r22.f14240e != r32.f14240e) goto L9;
        if (l.c(r22.f14236a, r32.f14236a) == false) goto L9;
        return true;
    }

    public static final int b(String r52, long r6, TimeUnit r8) {
        if (r6 < 0) goto L20;
        if (r8 == null) goto L18;
        long r62 = r8.toMillis(r6);
        if (r62 > 2147483647L) goto L16;
        if (r62 != 0) goto L14;
        if (r6 <= 0) goto L14;
        throw new IllegalArgumentException(l.k(" too small.", r52).toString());
    L14:
        return (int) r62;
    L16:
        throw new IllegalArgumentException(l.k(" too large.", r52).toString());
    L18:
        throw new IllegalStateException("unit == null");
    L20:
        throw new IllegalStateException(l.k(" < 0", r52).toString());
    }

    public static final void c(Closeable r12) {
        l.g(r12, "<this>");
        r12.close();     // Catch: Exception -> L7 RuntimeException -> L5
        return;
    L5:
        e = move-exception;
        throw e;
    }

    public static final void d(Socket r22) {
        l.g(r22, "<this>");
        r22.close();     // Catch: Exception -> L12 RuntimeException -> L5 AssertionError -> L10
        return;
    L10:
        e = move-exception;
        throw e;
    L5:
        e = move-exception;
        if (l.c(e.getMessage(), "bio == null") == false) goto L9;
        return;
    L9:
        throw e;
    }

    public static final int e(String r22, char r32, int r42, int r52) {
        l.g(r22, "<this>");
    L3:
        if (r42 >= r52) goto L8;
        int r02 = r42 + 1;
        if (r22.charAt(r42) == r32) goto L6;
        r42 = r02;
        goto L3
    L6:
        return r42;
    L8:
        return r52;
    }

    public static final int f(String r22, int r32, int r42, String r52) {
        l.g(r22, "<this>");
    L3:
        if (r32 >= r42) goto L8;
        int r02 = r32 + 1;
        if (f.m0(r52, r22.charAt(r32)) == true) goto L6;
        r32 = r02;
        goto L3
    L6:
        return r32;
    L8:
        return r42;
    }

    public static /* synthetic */ int g(String r12, char r22, int r32, int r42, int r52) {
        if ((r52 & 2) == 0) goto L6;
        r32 = 0;
    L6:
        if ((r52 & 4) == 0) goto L9;
        r42 = r12.length();
    L9:
        return e(r12, r22, r32, r42);
    }

    public static final boolean h(z r12, TimeUnit r22) {
        l.g(r22, "timeUnit");
        return u(r12, 100, r22);
    L5:
        return false;
    }

    public static final String i(String r22, Object... r32) {
        l.g(r22, "format");
        Locale r02 = Locale.US;
        Object[] r33 = Arrays.copyOf(r32, r32.length);
        return String.format(r02, r22, Arrays.copyOf(r33, r33.length));
    }

    public static final boolean j(String[] r6, String[] r7, Comparator r8) {
        l.g(r6, "<this>");
        l.g(r8, "comparator");
        if (r6.length == 0) goto L18;
        if (r7 == null) goto L18;
        if (r7.length == 0) goto L18;
        int r02 = r6.length;
        int r22 = 0;
    L10:
        if (r22 >= r02) goto L18;
        String r32 = r6[r22];
        r22 = r22 + 1;
        J5.b r42 = l.i(r7);
    L13:
        if (r42.hasNext() == false) goto L10;
        if (r8.compare(r32, (String) r42.next()) != 0) goto L13;
        return true;
    L18:
        return false;
    }

    public static final long k(Response r22) {
        String r23 = r22.f14346f.c("Content-Length");
        if (r23 == null) goto L10;
        return Long.parseLong(r23);
    L11:
        return -1;
    L10:
        return -1;
    }

    public static final List l(Object... r12) {
        l.g(r12, "elements");
        Object[] r13 = (Object[]) r12.clone();
        List r14 = Collections.unmodifiableList(AbstractC1546l.e0(Arrays.copyOf(r13, r13.length)));
        l.f(r14, "unmodifiableList(listOf(*elements.clone()))");
        return r14;
    }

    public static final int m(String r52) {
        int r02 = r52.length();
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L11;
        int r22 = r12 + 1;
        char r32 = r52.charAt(r12);
        if (l.h(r32, 31) <= 0) goto L10;
        if (l.h(r32, 127) >= 0) goto L10;
        r12 = r22;
    L10:
        return r12;
    L11:
        return -1;
    }

    public static final int n(int r32, int r42, String r52) {
        l.g(r52, "<this>");
    L3:
        if (r32 >= r42) goto L20;
        int r02 = r32 + 1;
        char r12 = r52.charAt(r32);
        if (r12 == '\t') goto L18;
        if (r12 == '\n') goto L18;
        if (r12 == '\f') goto L18;
        if (r12 == '\r') goto L18;
        if (r12 == ' ') goto L18;
        return r32;
    L18:
        r32 = r02;
        goto L3
    L20:
        return r42;
    }

    public static final int o(int r32, int r42, String r52) {
        l.g(r52, "<this>");
        int r43 = r42 - 1;
        if (r32 > r43) goto L23;
    L4:
        int r02 = r43 - 1;
        char r12 = r52.charAt(r43);
        if (r12 != '\t') goto L8;
    L18:
        if (r43 == r32) goto L23;
        r43 = r02;
        goto L4
    L8:
        if (r12 == '\n') goto L18;
        if (r12 == '\f') goto L18;
        if (r12 == '\r') goto L18;
        if (r12 == ' ') goto L18;
        return r43 + 1;
    L23:
        return r32;
    }

    public static final String[] p(String[] r8, String[] r9, Comparator r10) {
        l.g(r9, "other");
        l.g(r10, "comparator");
        ArrayList r02 = new ArrayList();
        int r12 = r8.length;
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L9;
        String r42 = r8[r32];
        r32 = r32 + 1;
        int r52 = r9.length;
        int r6 = 0;
    L5:
        if (r6 >= r52) goto L3;
        String r7 = r9[r6];
        r6 = r6 + 1;
        if (r10.compare(r42, r7) != 0) goto L5;
        r02.add(r42);
        goto L3
    L9:
        Object[] r82 = r02.toArray(new String[0]);
        if (r82 == null) goto L14;
        return (String[]) r82;
    L14:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    public static final boolean q(String r12) {
        l.g(r12, "name");
        if (r12.equalsIgnoreCase("Authorization") == false) goto L5;
    L12:
        return true;
    L5:
        if (r12.equalsIgnoreCase("Cookie") == true) goto L12;
        if (r12.equalsIgnoreCase("Proxy-Authorization") == true) goto L12;
        if (r12.equalsIgnoreCase("Set-Cookie") == true) goto L12;
        return false;
    }

    public static final int r(char r22) {
        if ('0' > r22) goto L8;
        if (r22 >= ':') goto L8;
        return r22 - '0';
    L8:
        if ('a' > r22) goto L13;
        if (r22 >= 'g') goto L13;
        return r22 - 'W';
    L13:
        if ('A' <= r22) goto L15;
    L17:
        return -1;
    L15:
        if (r22 >= 'G') goto L17;
        return r22 - '7';
    }

    public static final int s(t r22) {
        l.g(r22, "<this>");
        int r02 = ((r22.d() & 255) << 16) | ((r22.d() & 255) << 8);
        return (r22.d() & 255) | r02;
    }

    public static final int t(g r32) {
        int r02 = 0;
    L4:
        if (r32.m() == true) goto L8;
        if (r32.n(0) != 61) goto L8;
        r02 = r02 + 1;
        r32.s();
    L8:
        return r02;
    }

    public static final boolean u(z r11, int r12, TimeUnit r13) {
        l.g(r13, "timeUnit");
        long r02 = System.nanoTime();
        if (r11.a().e() == false) goto L5;
        long r52 = r11.a().c() - r02;
    L6:
        r11.a().d(Math.min(r52, r13.toNanos(r12)) + r02);
        g r122 = new g();     // Catch: Throwable -> L12 InterruptedIOException -> L24
    L8:
        if (r11.g(8192, r122) == (-1)) goto L15;
        r122.b();     // Catch: Throwable -> L12 InterruptedIOException -> L24
        goto L8
    L15:
        if (r52 != Long.MAX_VALUE) goto L17;
        r11.a().a();
    L18:
        return true;
    L17:
        r11.a().d(r02 + r52);
        goto L18
    L12:
        th = move-exception;
        if (r52 != Long.MAX_VALUE) goto L22;
        r11.a().a();
    L23:
        throw th;
    L22:
        r11.a().d(r02 + r52);
    L25:
        if (r52 != Long.MAX_VALUE) goto L27;
        r11.a().a();
    L28:
        return false;
    L27:
        r11.a().d(r02 + r52);
        goto L28
    L5:
        r52 = Long.MAX_VALUE;
        goto L6
    }

    public static final Headers v(List r32) {
        Headers.Builder r02 = new Headers.Builder();
        Iterator r33 = r32.iterator();
    L4:
        if (r33.hasNext() == false) goto L7;
        Header r12 = (Header) r33.next();
        r02.b(r12.f14567a.l(), r12.f14568b.l());
        goto L4
    L7:
        return r02.c();
    }

    public static final String w(HttpUrl r32, boolean r42) {
        l.g(r32, "<this>");
        String r12 = r32.f14239d;
        if (f.l0(r12, ":", false) == false) goto L5;
        r12 = "[" + r12 + ']';
    L5:
        int r02 = r32.f14240e;
        if (r42 == true) goto L10;
        HttpUrl.j.getClass();
        if (r02 != HttpUrl.Companion.b(r32.f14236a)) goto L10;
        return r12;
    L10:
        return r12 + ':' + r02;
    }

    public static final List x(List r12) {
        l.g(r12, "<this>");
        List r13 = Collections.unmodifiableList(AbstractC1545k.L0(r12));
        l.f(r13, "unmodifiableList(toMutableList())");
        return r13;
    }

    public static final int y(int r22, String r32) {
        if (r32 != null) goto L17;
        Long r33 = null;
    L5:
        if (r33 != null) goto L7;
        return r22;
    L7:
        long r23 = r33.longValue();     // Catch: NumberFormatException -> L16
        if (r23 <= 2147483647L) goto L12;
        return com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L12:
        if (r23 >= 0) goto L15;
        return 0;
    L15:
        return (int) r23;
    L21:
        return r22;
    L17:
        r33 = Long.valueOf(Long.parseLong(r32));     // Catch: NumberFormatException -> L16
        goto L5
    }

    public static final String z(int r02, int r12, String r22) {
        int r03 = n(r02, r12, r22);
        String r04 = r22.substring(r03, o(r03, r12, r22));
        l.f(r04, "this as java.lang.String…ing(startIndex, endIndex)");
        return r04;
    }
}
