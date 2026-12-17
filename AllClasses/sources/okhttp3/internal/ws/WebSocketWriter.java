package okhttp3.internal.ws;

import Y5.AbstractC0551b;
import Y5.f;
import Y5.g;
import Y5.j;
import Y5.k;
import Y5.s;
import Y5.u;
import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import kotlin.jvm.internal.l;
import u4.c;

/* loaded from: classes.dex */
public final class WebSocketWriter implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final s f14844a;

    /* renamed from: b, reason: collision with root package name */
    public final Random f14845b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f14846c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f14847d;

    /* renamed from: e, reason: collision with root package name */
    public final long f14848e;

    /* renamed from: f, reason: collision with root package name */
    public final g f14849f;

    /* renamed from: l, reason: collision with root package name */
    public final g f14850l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14851m;

    /* renamed from: n, reason: collision with root package name */
    public MessageDeflater f14852n;

    /* renamed from: o, reason: collision with root package name */
    public final byte[] f14853o;

    /* renamed from: p, reason: collision with root package name */
    public final f f14854p;

    public WebSocketWriter(s r22, Random r32, boolean r42, boolean r52, long r6) {
        l.g(r22, "sink");
        this.f14844a = r22;
        this.f14845b = r32;
        this.f14846c = r42;
        this.f14847d = r52;
        this.f14848e = r6;
        this.f14849f = new g();
        this.f14850l = r22.f7578b;
        this.f14853o = new byte[4];
        this.f14854p = new f();
    }

    public final void b(int r6, j r7) {
        if (this.f14851m == true) goto L14;
        int r02 = r7.c();
        if (r02 > 125) goto L12;
        g r12 = this.f14850l;
        r12.H(r6 | 128);
        r12.H(r02 | 128);
        byte[] r62 = this.f14853o;
        l.d(r62);
        this.f14845b.nextBytes(r62);
        r12.F(r62);
        if (r02 <= 0) goto L9;
        long r22 = r12.f7555b;
        r12.E(r7);
        f r72 = this.f14854p;
        l.d(r72);
        r12.r(r72);
        r72.c(r22);
        WebSocketProtocol.f14829a.getClass();
        WebSocketProtocol.b(r72, r62);
        r72.close();
    L9:
        this.f14844a.flush();
        return;
    L12:
        throw new IllegalArgumentException("Payload size must be less than or equal to 125");
    L14:
        throw new IOException("closed");
    }

    public final void c(int r17, j r18) {
        if (this.f14851m == true) goto L62;
        g r32 = this.f14849f;
        r32.E(r18);
        int r52 = r17 | 128;
        if (this.f14846c == true) goto L7;
    L43:
        long r6 = r32.f7555b;
        g r02 = this.f14850l;
        r02.H(r52);
        if (r6 > 125) goto L47;
        r02.H(((int) r6) | 128);
    L50:
        byte[] r22 = this.f14853o;
        l.d(r22);
        this.f14845b.nextBytes(r22);
        r02.F(r22);
        if (r6 <= 0) goto L53;
        f r53 = this.f14854p;
        l.d(r53);
        r32.r(r53);
        r53.c(0);
        WebSocketProtocol.f14829a.getClass();
        WebSocketProtocol.b(r53, r22);
        r53.close();
    L53:
        r02.i(r6, r32);
        s r03 = this.f14844a;
        if (r03.f7579c == true) goto L60;
        g r23 = r03.f7578b;
        long r33 = r23.f7555b;
        if (r33 <= 0) goto L69;
        r03.f7577a.i(r33, r23);
        return;
    L69:
        return;
    L60:
        throw new IllegalStateException("closed");
    L47:
        if (r6 > 65535) goto L49;
        r02.H(254);
        r02.K((int) r6);
        goto L50
    L49:
        r02.H(255);
        u r54 = r02.D(8);
        int r8 = r54.f7585c;
        byte[] r11 = r54.f7583a;
        r11[r8] = (byte) ((r6 >>> 56) & 255);
        r11[r8 + 1] = (byte) ((r6 >>> 48) & 255);
        r11[r8 + 2] = (byte) ((r6 >>> 40) & 255);
        r11[r8 + 3] = (byte) ((r6 >>> 32) & 255);
        r11[r8 + 4] = (byte) ((r6 >>> 24) & 255);
        r11[r8 + 5] = (byte) ((r6 >>> 16) & 255);
        r11[r8 + 6] = (byte) ((r6 >>> 8) & 255);
        r11[r8 + 7] = (byte) (255 & r6);
        r54.f7585c = r8 + 8;
        r02.f7555b += 8;
        goto L50
    L7:
        if (r18.f7557a.length < this.f14848e) goto L43;
        MessageDeflater r24 = this.f14852n;
        if (r24 != null) goto L11;
        r24 = new MessageDeflater(this.f14847d);
        this.f14852n = r24;
    L11:
        g r55 = r24.f14782b;
        if (r55.f7555b != 0) goto L42;
        if (r24.f14781a == false) goto L16;
        r24.f14783c.reset();
    L16:
        long r82 = r32.f7555b;
        k r25 = r24.f14784d;
        r25.i(r82, r32);
        r25.flush();
        j r26 = MessageDeflaterKt.f14785a;
        long r83 = r55.f7555b;
        byte[] r10 = r26.f7557a;
        long r112 = r83 - r10.length;
        int r13 = r10.length;
        if (r112 < 0) goto L39;
        if (r13 < 0) goto L39;
        if ((r83 - r112) < r13) goto L39;
        if (r10.length < r13) goto L39;
        int r62 = 0;
    L25:
        if (r62 >= r13) goto L30;
        if (r55.n(r62 + r112) != r26.f7557a[r62]) goto L39;
        r62 = r62 + 1;
        goto L25
    L30:
        long r63 = r55.f7555b - 4;
        f r27 = r55.r(AbstractC0551b.f7534a);
        r27.b(r63);     // Catch: Throwable -> L33
        c.b(r27, null);
    L40:
        r32.i(r55.f7555b, r55);
        r52 = r17 | 192;
    L33:
        th = move-exception;
        throw th;     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        c.b(r27, th);
        throw th;
    L39:
        r55.H(0);
        goto L40
    L42:
        throw new IllegalArgumentException("Failed requirement.");
    L62:
        throw new IOException("closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        MessageDeflater r02 = this.f14852n;
        if (r02 == null) goto L7;
        r02.close();
        return;
    }
}
