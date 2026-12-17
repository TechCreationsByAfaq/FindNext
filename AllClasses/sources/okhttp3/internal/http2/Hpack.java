package okhttp3.internal.http2;

import Y5.g;
import Y5.j;
import Y5.t;
import com.google.android.gms.common.api.f;
import com.mapbox.common.HttpHeaders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.l;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Http2Reader;
import okhttp3.internal.http2.Huffman;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class Hpack {

    /* renamed from: a, reason: collision with root package name */
    public static final Hpack f14570a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Header[] f14571b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Map f14572c = null;

    public static final class Reader {

        /* renamed from: a, reason: collision with root package name */
        public int f14573a;

        /* renamed from: b, reason: collision with root package name */
        public final ArrayList f14574b;

        /* renamed from: c, reason: collision with root package name */
        public final t f14575c;

        /* renamed from: d, reason: collision with root package name */
        public Header[] f14576d;

        /* renamed from: e, reason: collision with root package name */
        public int f14577e;

        /* renamed from: f, reason: collision with root package name */
        public int f14578f;
        public int g;

        public Reader(Http2Reader.ContinuationSource r22) {
            this.f14573a = 4096;
            this.f14574b = new ArrayList();
            this.f14575c = new t(r22);
            this.f14576d = new Header[8];
            this.f14577e = 7;
        }

        public final int a(int r52) {
            int r02 = 0;
            if (r52 <= 0) goto L10;
            int r12 = this.f14576d.length;
        L5:
            r12 = r12 - 1;
            int r22 = this.f14577e;
            if (r12 < r22) goto L9;
            if (r52 <= 0) goto L9;
            Header r23 = this.f14576d[r12];
            l.d(r23);
            int r24 = r23.f14569c;
            r52 = r52 - r24;
            this.g -= r24;
            this.f14578f--;
            r02 = r02 + 1;
        L9:
            Header[] r53 = this.f14576d;
            System.arraycopy(r53, r22 + 1, r53, (r22 + 1) + r02, this.f14578f);
            this.f14577e += r02;
        L10:
            return r02;
        }

        public final j b(int r42) {
            if (r42 < 0) goto L6;
            Hpack r02 = Hpack.f14570a;
            r02.getClass();
            Header[] r12 = Hpack.f14571b;
            if (r42 > (r12.length - 1)) goto L6;
            r02.getClass();
            return r12[r42].f14567a;
        L6:
            Hpack.f14570a.getClass();
            int r13 = (this.f14577e + 1) + (r42 - Hpack.f14571b.length);
            if (r13 < 0) goto L13;
            Header[] r03 = this.f14576d;
            if (r13 >= r03.length) goto L13;
            Header r43 = r03[r13];
            l.d(r43);
            return r43.f14567a;
        L13:
            throw new IOException(l.k(Integer.valueOf(r42 + 1), "Header index too large "));
        }

        public final void c(Header r7) {
            this.f14574b.add(r7);
            int r02 = this.f14573a;
            int r22 = r7.f14569c;
            if (r22 <= r02) goto L6;
            AbstractC1544j.e0(this.f14576d);
            this.f14577e = this.f14576d.length - 1;
            this.f14578f = 0;
            this.g = 0;
            return;
        L6:
            a((this.g + r22) - r02);
            int r03 = this.f14578f + 1;
            Header[] r32 = this.f14576d;
            if (r03 <= r32.length) goto L9;
            Header[] r04 = new Header[r32.length * 2];
            System.arraycopy(r32, 0, r04, r32.length, r32.length);
            this.f14577e = this.f14576d.length - 1;
            this.f14576d = r04;
        L9:
            int r05 = this.f14577e;
            this.f14577e = r05 - 1;
            this.f14576d[r05] = r7;
            this.f14578f++;
            this.g += r22;
        }

        public final j d() {
            t r12 = this.f14575c;
            byte r22 = r12.d();
            byte[] r32 = Util.f14379a;
            int r33 = r22 & 255;
            int r52 = 0;
            if ((r22 & 128) != 128) goto L5;
            boolean r23 = true;
        L6:
            long r34 = e(r33, 127);
            if (r23 == false) goto L26;
            g r24 = new g();
            Huffman.f14701a.getClass();
            l.g(r12, "source");
            Huffman.Node r6 = Huffman.f14704d;
            Huffman.Node r10 = r6;
            long r8 = 0;
            int r7 = 0;
        L10:
            if (r8 >= r34) goto L17;
            r8 = r8 + 1;
            byte r11 = r12.d();
            byte[] r122 = Util.f14379a;
            r52 = (r52 << 8) | (r11 & 255);
            r7 = r7 + 8;
        L12:
            if (r7 < 8) goto L10;
            Huffman.Node[] r102 = r10.f14705a;
            l.d(r102);
            r10 = r102[(r52 >>> (r7 - 8)) & 255];
            l.d(r10);
            if (r10.f14705a == null) goto L15;
            r7 = r7 - 8;
            goto L12
        L15:
            r24.H(r10.f14706b);
            r7 = r7 - r10.f14707c;
            r10 = r6;
        L17:
            if (r7 <= 0) goto L38;
            Huffman.Node[] r35 = r10.f14705a;
            l.d(r35);
            Huffman.Node r13 = r35[(r52 << (8 - r7)) & 255];
            l.d(r13);
            if (r13.f14705a != null) goto L38;
            int r36 = r13.f14707c;
            if (r36 > r7) goto L38;
            r24.H(r13.f14706b);
            r7 = r7 - r36;
            r10 = r6;
        L38:
            return r24.u(r24.f7555b);
        L26:
            return r12.e(r34);
        L5:
            r23 = false;
            goto L6
        }

        public final int e(int r42, int r52) {
            int r43 = r42 & r52;
            if (r43 >= r52) goto L5;
            return r43;
        L5:
            int r44 = 0;
        L6:
            byte r02 = this.f14575c.d();
            byte[] r12 = Util.f14379a;
            int r13 = r02 & 255;
            if ((r02 & 128) == 0) goto L10;
            r52 = r52 + ((r02 & 127) << r44);
            r44 = r44 + 7;
            goto L6
        L10:
            return r52 + (r13 << r44);
        }
    }

    public static final class Writer {

        /* renamed from: a, reason: collision with root package name */
        public final g f14579a;

        /* renamed from: b, reason: collision with root package name */
        public int f14580b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f14581c;

        /* renamed from: d, reason: collision with root package name */
        public int f14582d;

        /* renamed from: e, reason: collision with root package name */
        public Header[] f14583e;

        /* renamed from: f, reason: collision with root package name */
        public int f14584f;
        public int g;

        /* renamed from: h, reason: collision with root package name */
        public int f14585h;

        public Writer(g r12) {
            this.f14579a = r12;
            this.f14580b = f.API_PRIORITY_OTHER;
            this.f14582d = 4096;
            this.f14583e = new Header[8];
            this.f14584f = 7;
        }

        public final void a(int r52) {
            if (r52 <= 0) goto L12;
            int r02 = this.f14583e.length - 1;
            int r12 = 0;
        L4:
            int r22 = this.f14584f;
            if (r02 < r22) goto L8;
            if (r52 <= 0) goto L8;
            Header r23 = this.f14583e[r02];
            l.d(r23);
            r52 = r52 - r23.f14569c;
            int r24 = this.f14585h;
            Header r32 = this.f14583e[r02];
            l.d(r32);
            this.f14585h = r24 - r32.f14569c;
            this.g--;
            r12 = r12 + 1;
            r02 = r02 - 1;
        L8:
            Header[] r53 = this.f14583e;
            int r25 = r22 + 1;
            System.arraycopy(r53, r25, r53, r25 + r12, this.g);
            Header[] r54 = this.f14583e;
            int r03 = this.f14584f + 1;
            Arrays.fill(r54, r03, r03 + r12, null);
            this.f14584f += r12;
            return;
        }

        public final void b(Header r7) {
            int r02 = this.f14582d;
            int r22 = r7.f14569c;
            if (r22 <= r02) goto L6;
            Header[] r72 = this.f14583e;
            AbstractC1544j.c0(r72, 0, r72.length);
            this.f14584f = this.f14583e.length - 1;
            this.g = 0;
            this.f14585h = 0;
            return;
        L6:
            a((this.f14585h + r22) - r02);
            int r03 = this.g + 1;
            Header[] r32 = this.f14583e;
            if (r03 <= r32.length) goto L9;
            Header[] r04 = new Header[r32.length * 2];
            System.arraycopy(r32, 0, r04, r32.length, r32.length);
            this.f14584f = this.f14583e.length - 1;
            this.f14583e = r04;
        L9:
            int r05 = this.f14584f;
            this.f14584f = r05 - 1;
            this.f14583e[r05] = r7;
            this.g++;
            this.f14585h += r22;
        }

        public final void c(j r13) {
            l.g(r13, "data");
            g r12 = this.f14579a;
            Huffman.f14701a.getClass();
            int r22 = r13.c();
            int r32 = 0;
            int r6 = 0;
            long r7 = 0;
        L3:
            if (r6 >= r22) goto L6;
            int r9 = r6 + 1;
            byte r62 = r13.f(r6);
            byte[] r10 = Util.f14379a;
            byte[] r102 = Huffman.f14703c;
            r7 = r7 + r102[r62 & 255];
            r6 = r9;
            goto L3
        L6:
            if (((int) ((r7 + 7) >> 3)) >= r13.c()) goto L16;
            g r23 = new g();
            Huffman.f14701a.getClass();
            int r63 = r13.c();
            long r8 = 0;
            int r42 = 0;
        L8:
            if (r32 >= r63) goto L13;
            int r52 = r32 + 1;
            byte r33 = r13.f(r32);
            byte[] r103 = Util.f14379a;
            int r34 = r33 & 255;
            int r104 = Huffman.f14702b[r34];
            byte r35 = Huffman.f14703c[r34];
            r8 = (r8 << r35) | r104;
            r42 = r42 + r35;
        L10:
            if (r42 < 8) goto L12;
            r42 = r42 - 8;
            r23.H((int) (r8 >> r42));
            goto L10
        L12:
            r32 = r52;
            goto L8
        L13:
            if (r42 <= 0) goto L15;
            r23.H((int) ((255 >>> r42) | (r8 << (8 - r42))));
        L15:
            j r132 = r23.u(r23.f7555b);
            e(r132.c(), 127, 128);
            r12.E(r132);
            return;
        L16:
            e(r13.c(), 127, 0);
            r12.E(r13);
        }

        public final void d(ArrayList r15) {
            if (this.f14581c == false) goto L8;
            int r02 = this.f14580b;
            if (r02 >= this.f14582d) goto L7;
            e(r02, 31, 32);
        L7:
            this.f14581c = false;
            this.f14580b = f.API_PRIORITY_OTHER;
            e(this.f14582d, 31, 32);
        L8:
            int r03 = r15.size();
            int r22 = 0;
        L9:
            if (r22 >= r03) goto L47;
            int r32 = r22 + 1;
            Header r23 = (Header) r15.get(r22);
            j r42 = r23.f14567a.j();
            Hpack.f14570a.getClass();
            Integer r52 = (Integer) Hpack.f14572c.get(r42);
            j r7 = r23.f14568b;
            if (r52 == null) goto L23;
            int r53 = r52.intValue();
            int r8 = r53 + 1;
            if (2 <= r8) goto L15;
        L22:
            int r54 = r8;
            r8 = -1;
        L24:
            if (r8 != (-1)) goto L35;
            int r9 = this.f14584f + 1;
            int r10 = this.f14583e.length;
        L26:
            if (r9 >= r10) goto L35;
            int r11 = r9 + 1;
            Header r12 = this.f14583e[r9];
            l.d(r12);
            if (l.c(r12.f14567a, r42) == false) goto L34;
            Header r122 = this.f14583e[r9];
            l.d(r122);
            if (l.c(r122.f14568b, r7) == true) goto L31;
            if (r54 != (-1)) goto L34;
            int r92 = r9 - this.f14584f;
            Hpack.f14570a.getClass();
            r54 = Hpack.f14571b.length + r92;
            goto L34
        L31:
            int r93 = r9 - this.f14584f;
            Hpack.f14570a.getClass();
            r8 = Hpack.f14571b.length + r93;
        L34:
            r9 = r11;
        L35:
            if (r8 == (-1)) goto L38;
            e(r8, 127, 128);
        L46:
            r22 = r32;
            goto L9
        L38:
            if (r54 != (-1)) goto L40;
            this.f14579a.H(64);
            c(r42);
            c(r7);
            b(r23);
            goto L46
        L40:
            j r6 = Header.f14562d;
            r42.getClass();
            l.g(r6, "prefix");
            if (r42.h(r6.c(), r6) == true) goto L43;
        L45:
            e(r54, 63, 64);
            c(r7);
            b(r23);
            goto L46
        L43:
            if (l.c(Header.f14566i, r42) == true) goto L45;
            e(r54, 15, 0);
            c(r7);
            goto L46
        L15:
            if (r8 >= 8) goto L22;
            Header[] r94 = Hpack.f14571b;
            if (l.c(r94[r53].f14568b, r7) == false) goto L20;
            r54 = r8;
            goto L24
        L20:
            if (l.c(r94[r8].f14568b, r7) == false) goto L22;
            r8 = r53 + 2;
            r54 = r8;
            goto L24
        L23:
            r54 = -1;
            r8 = -1;
            goto L24
        }

        public final void e(int r22, int r32, int r42) {
            g r02 = this.f14579a;
            if (r22 >= r32) goto L6;
            r02.H(r22 | r42);
            return;
        L6:
            r02.H(r42 | r32);
            int r23 = r22 - r32;
        L8:
            if (r23 < 128) goto L10;
            r02.H(128 | (r23 & 127));
            r23 = r23 >>> 7;
            goto L8
        L10:
            r02.H(r23);
        }
    }

    static {
        f14570a = new Hpack();
        Header r02 = new Header(Header.f14566i, "");
        j r32 = Header.f14564f;
        Header r12 = new Header(r32, "GET");
        Header r42 = new Header(r32, "POST");
        j r52 = Header.g;
        Header r33 = new Header(r52, "/");
        Header r6 = new Header(r52, "/index.html");
        j r7 = Header.f14565h;
        Header r53 = new Header(r7, "http");
        Header r8 = new Header(r7, "https");
        j r9 = Header.f14563e;
        int r15 = 0;
        Header[] r22 = {r02, r12, r42, r33, r6, r53, r8, new Header(r9, "200"), new Header(r9, "204"), new Header(r9, "206"), new Header(r9, "304"), new Header(r9, "400"), new Header(r9, "404"), new Header(r9, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header(HttpHeaders.ACCEPT, ""), new Header("access-control-allow-origin", ""), new Header(HttpHeaders.AGE, ""), new Header("allow", ""), new Header("authorization", ""), new Header(HttpHeaders.CACHE_CONTROL, ""), new Header("content-disposition", ""), new Header(HttpHeaders.CONTENT_ENCODING, ""), new Header("content-language", ""), new Header(HttpHeaders.CONTENT_LENGTH, ""), new Header("content-location", ""), new Header("content-range", ""), new Header(HttpHeaders.CONTENT_TYPE, ""), new Header("cookie", ""), new Header(HttpHeaders.DATE, ""), new Header(HttpHeaders.ETAG, ""), new Header("expect", ""), new Header("expires", ""), new Header("from", ""), new Header("host", ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header(HttpHeaders.IF_NONE_MATCH, ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header(HttpHeaders.LAST_MODIFIED, ""), new Header("link", ""), new Header("location", ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header("refresh", ""), new Header(HttpHeaders.RETRY_AFTER, ""), new Header("server", ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header(HttpHeaders.USER_AGENT, ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};
        f14571b = r22;
        LinkedHashMap r13 = new LinkedHashMap(r22.length);
        int r34 = r22.length;
    L3:
        if (r15 >= r34) goto L8;
        int r43 = r15 + 1;
        if (r13.containsKey(r22[r15].f14567a) == true) goto L7;
        r13.put(r22[r15].f14567a, Integer.valueOf(r15));
    L7:
        r15 = r43;
        goto L3
    L8:
        Map r03 = Collections.unmodifiableMap(r13);
        l.f(r03, "unmodifiableMap(result)");
        f14572c = r03;
    }

    private Hpack() {
    }

    public static void a(j r42) {
        l.g(r42, "name");
        int r02 = r42.c();
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L12;
        int r22 = r12 + 1;
        byte r13 = r42.f(r12);
        if (65 > r13) goto L11;
        if (r13 > 90) goto L11;
        throw new IOException(l.k(r42.l(), "PROTOCOL_ERROR response malformed: mixed case name: "));
    L11:
        r12 = r22;
        goto L3
    }
}
