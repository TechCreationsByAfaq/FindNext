package okhttp3.internal.publicsuffix;

import A.AbstractC0028w;
import J5.d;
import J5.i;
import K5.f;
import Y5.B;
import Y5.o;
import Y5.q;
import Y5.t;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import kotlin.jvm.internal.l;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import p5.AbstractC1545k;
import p5.C1553s;
import v0.c;

/* loaded from: classes.dex */
public final class PublicSuffixDatabase {

    /* renamed from: e, reason: collision with root package name */
    public static final Companion f14770e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f14771f = null;
    public static final List g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final PublicSuffixDatabase f14772h = null;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f14773a;

    /* renamed from: b, reason: collision with root package name */
    public final CountDownLatch f14774b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f14775c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f14776d;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        public static final String a(Companion r18, byte[] r19, byte[][] r20, int r21) {
            int r22 = -1;
            r18.getClass();
            int r42 = r19.length;
            int r6 = 0;
        L3:
            if (r6 >= r42) goto L43;
            int r7 = (r6 + r42) / 2;
        L6:
            if (r7 <= r22) goto L10;
            if (r19[r7] == 10) goto L10;
            r7 = r7 + r22;
        L10:
            int r9 = r7 + 1;
            int r10 = 1;
        L11:
            int r11 = r9 + r10;
            if (r19[r11] == 10) goto L14;
            r10 = r10 + 1;
            goto L11
        L14:
            int r8 = r11 - r9;
            int r12 = r21;
            boolean r102 = false;
            int r13 = 0;
            int r14 = 0;
        L15:
            if (r102 == false) goto L17;
            int r103 = 46;
            boolean r15 = false;
        L18:
            byte r23 = r19[r9 + r14];
            byte[] r16 = Util.f14379a;
            int r104 = r103 - (r23 & 255);
            if (r104 != 0) goto L28;
            r14 = r14 + 1;
            r13 = r13 + 1;
            if (r14 == r8) goto L28;
            if (r20[r12].length == r13) goto L27;
            r102 = r15;
            goto L15
        L27:
            if (r12 == (r20.length - 1)) goto L28;
            r12 = r12 + 1;
            r102 = true;
            r13 = -1;
        L28:
            if (r104 >= 0) goto L31;
        L29:
            r42 = r7;
        L30:
            r22 = -1;
            goto L3
        L31:
            if (r104 <= 0) goto L33;
        L32:
            r6 = r11 + 1;
            goto L30
        L33:
            int r24 = r8 - r14;
            int r105 = r20[r12].length - r13;
            int r122 = r12 + 1;
            int r132 = r20.length;
        L34:
            if (r122 >= r132) goto L36;
            r105 = r105 + r20[r122].length;
            r122 = r122 + 1;
            goto L34
        L36:
            if (r105 < r24) goto L29;
            if (r105 > r24) goto L32;
            Charset r17 = StandardCharsets.UTF_8;
            l.f(r17, "UTF_8");
            return new String(r19, r9, r8, r17);
        L17:
            byte r152 = r20[r12][r13];
            byte[] r162 = Util.f14379a;
            int r153 = r152 & 255;
            r15 = r102;
            r103 = r153;
            goto L18
        L43:
            return null;
        }

        private Companion() {
        }
    }

    static {
        f14770e = new Companion(0);
        f14771f = new byte[]{42};
        g = c.W("*");
        f14772h = new PublicSuffixDatabase();
    }

    public PublicSuffixDatabase() {
        this.f14773a = new AtomicBoolean(false);
        this.f14774b = new CountDownLatch(1);
    }

    public static List c(String r32) {
        List r33 = f.y0(r32, new char[]{'.'});
        if (l.c(AbstractC1545k.A0(r33), "") == true) goto L5;
        return r33;
    L5:
        return AbstractC1545k.s0(r33);
    }

    public final String a(String r15) {
        int r02 = 0;
        String r22 = IDN.toUnicode(r15);
        l.f(r22, "unicodeDomain");
        List r23 = c(r22);
        if (this.f14773a.get() == false) goto L5;
    L120:
        this.f14774b.await();     // Catch: InterruptedException -> L23
    L25:
        if (this.f14775c == null) goto L117;
        int r32 = r23.size();
        byte[][] r42 = new byte[r32][];
        int r52 = 0;
    L27:
        if (r52 >= r32) goto L29;
        String r6 = (String) r23.get(r52);
        Charset r7 = StandardCharsets.UTF_8;
        l.f(r7, "UTF_8");
        byte[] r62 = r6.getBytes(r7);
        l.f(r62, "this as java.lang.String).getBytes(charset)");
        r42[r52] = r62;
        r52 = r52 + 1;
        goto L27
    L29:
        int r53 = 0;
    L31:
        if (r53 >= r32) goto L40;
        int r8 = r53 + 1;
        Companion r9 = f14770e;
        byte[] r10 = this.f14775c;
        if (r10 == null) goto L38;
        String r54 = Companion.a(r9, r10, r42, r53);
        if (r54 != null) goto L41;
        r53 = r8;
    L41:
        if (r32 <= 1) goto L52;
        byte[][] r82 = (byte[][]) r42.clone();
        int r92 = r82.length - 1;
        int r102 = 0;
    L43:
        if (r102 >= r92) goto L52;
        int r11 = r102 + 1;
        r82[r102] = f14771f;
        Companion r12 = f14770e;
        byte[] r13 = this.f14775c;
        if (r13 == null) goto L50;
        String r103 = Companion.a(r12, r13, r82, r102);
        if (r103 != null) goto L53;
        r102 = r11;
    L53:
        if (r103 == null) goto L64;
        int r33 = r32 - 1;
        int r72 = 0;
    L55:
        if (r72 >= r33) goto L64;
        int r83 = r72 + 1;
        Companion r93 = f14770e;
        byte[] r112 = this.f14776d;
        if (r112 == null) goto L62;
        String r73 = Companion.a(r93, r112, r42, r72);
        if (r73 != null) goto L66;
        r72 = r83;
    L66:
        if (r73 == null) goto L68;
        List r34 = f.y0(l.k(r73, "!"), new char[]{'.'});
    L88:
        if (r23.size() != r34.size()) goto L93;
        if (((String) r34.get(0)).charAt(0) == '!') goto L93;
        return null;
    L93:
        if (((String) r34.get(0)).charAt(0) != '!') goto L96;
        int r24 = r23.size();
        int r35 = r34.size();
    L95:
        int r25 = r24 - r35;
        i r36 = new J5.l(c(r15), 3);
        if (r25 < 0) goto L115;
        if (r25 != 0) goto L102;
    L105:
        StringBuilder r152 = new StringBuilder();
        r152.append("");
        Iterator r37 = r36.iterator();
    L107:
        if (r37.hasNext() == false) goto L112;
        Object r43 = r37.next();
        r02 = r02 + 1;
        if (r02 <= 1) goto L111;
        r152.append(".");
    L111:
        c.j(r152, r43, null);
        goto L107
    L112:
        r152.append("");
        return r152.toString();
    L102:
        if ((r36 instanceof d) == false) goto L104;
        r36 = ((d) r36).a(r25);
        goto L105
    L104:
        r36 = new J5.c(r36, r25);
        goto L105
    L115:
        throw new IllegalArgumentException(AbstractC0028w.o("Requested element count ", r25, " is less than zero.").toString());
    L96:
        r24 = r23.size();
        r35 = r34.size() + 1;
        goto L95
    L68:
        if (r54 != null) goto L71;
        if (r103 != null) goto L71;
        r34 = g;
    L71:
        if (r54 != null) goto L73;
        List r44 = null;
    L74:
        List r55 = C1553s.f14914a;
        if (r44 != null) goto L77;
        r44 = r55;
    L77:
        if (r103 != null) goto L79;
        List r38 = null;
    L80:
        if (r38 == null) goto L84;
        r55 = r38;
    L84:
        if (r44.size() <= r55.size()) goto L86;
        r34 = r44;
        goto L88
    L86:
        r34 = r55;
        goto L88
    L79:
        r38 = f.y0(r103, new char[]{'.'});
        goto L80
    L73:
        r44 = f.y0(r54, new char[]{'.'});
        goto L74
    L62:
        l.l("publicSuffixExceptionListBytes");
        throw null;
    L64:
        r73 = null;
        goto L66
    L50:
        l.l("publicSuffixListBytes");
        throw null;
    L52:
        r103 = null;
        goto L53
    L38:
        l.l("publicSuffixListBytes");
        throw null;
    L40:
        r54 = null;
        goto L41
    L117:
        throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
    L23:
        Thread.currentThread().interrupt();
        goto L25
    L5:
        if (this.f14773a.compareAndSet(false, true) == false) goto L120;
        boolean r39 = false;
    L118:
        b();     // Catch: Throwable -> L10 IOException -> L12 InterruptedIOException -> L16
    L8:
        if (r39 == false) goto L25;
    L9:
        Thread.currentThread().interrupt();
    L10:
        th = move-exception;
        if (r39 == false) goto L20;
        Thread.currentThread().interrupt();
    L20:
        throw th;
    L16:
        Thread.interrupted();     // Catch: Throwable -> L10
        r39 = true;
    L12:
        e = move-exception;
        Platform.f14741a.getClass();     // Catch: Throwable -> L10
        Platform.f14742b.getClass();     // Catch: Throwable -> L10
        Platform.i("Failed to read public suffix list", 5, e);     // Catch: Throwable -> L10
        if (r39 == false) goto L25;
        goto L25
    }

    public final void b() {
        InputStream r02 = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (r02 != null) goto L5;
        return;
    L5:
        Logger r22 = q.f7575a;
        t r03 = new t(new o(new Y5.d(1, r02, new B())));
        long r12 = r03.k();     // Catch: Throwable -> L16
        r03.q(r12);     // Catch: Throwable -> L16
        byte[] r13 = r03.f7581b.t(r12);     // Catch: Throwable -> L16
        long r23 = r03.k();     // Catch: Throwable -> L16
        r03.q(r23);     // Catch: Throwable -> L16
        byte[] r24 = r03.f7581b.t(r23);     // Catch: Throwable -> L16
        u4.c.b(r03, null);
        monitor-enter(this);
        this.f14775c = r13;     // Catch: Throwable -> L13
        this.f14776d = r24;     // Catch: Throwable -> L13
        monitor-exit(this);
        this.f14774b.countDown();
        return;
    L13:
        th = move-exception;
        throw th;
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        u4.c.b(r03, th);
        throw th;
    }
}
