package okhttp3.internal.ws;

import Y5.g;
import Y5.j;
import Y5.t;
import Y5.u;
import Y5.v;
import Y5.z;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import okhttp3.internal.Util;

/* loaded from: classes.dex */
public final class WebSocketReader implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final t f14830a;

    /* renamed from: b, reason: collision with root package name */
    public final RealWebSocket f14831b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f14832c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f14833d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f14834e;

    /* renamed from: f, reason: collision with root package name */
    public int f14835f;

    /* renamed from: l, reason: collision with root package name */
    public long f14836l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14837m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f14838n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f14839o;

    /* renamed from: p, reason: collision with root package name */
    public final g f14840p;

    /* renamed from: q, reason: collision with root package name */
    public final g f14841q;

    /* renamed from: r, reason: collision with root package name */
    public MessageInflater f14842r;

    /* renamed from: s, reason: collision with root package name */
    public final byte[] f14843s;

    public interface FrameCallback {
    }

    public WebSocketReader(t r22, RealWebSocket r32, boolean r42, boolean r52) {
        l.g(r22, "source");
        this.f14830a = r22;
        this.f14831b = r32;
        this.f14832c = r42;
        this.f14833d = r52;
        this.f14840p = new g();
        this.f14841q = new g();
        this.f14843s = null;
    }

    public final void b() {
        long r02 = this.f14836l;
        g r52 = this.f14840p;
        if (r02 <= 0) goto L5;
        this.f14830a.f(r02, r52);
    L5:
        int r03 = this.f14835f;
        RealWebSocket r12 = this.f14831b;
        switch(r03) {
            case 8: goto L18;
            case 9: goto L17;
            case 10: goto L9;
            default: goto L7;
        };
    L7:
        int r13 = this.f14835f;
        byte[] r22 = Util.f14379a;
        String r14 = Integer.toHexString(r13);
        l.f(r14, "toHexString(this)");
        throw new ProtocolException(l.k(r14, "Unknown control opcode: "));
    L9:
        j r04 = r52.u(r52.f7555b);
        monitor-enter(r12);
        l.g(r04, "payload");     // Catch: Throwable -> L14
        r12.f14810v = false;     // Catch: Throwable -> L14
        monitor-exit(r12);
        return;
    L14:
        th = move-exception;
        throw th;
    L17:
        r12.i(r52.u(r52.f7555b));
        return;
    L18:
        long r6 = r52.f7555b;
        if (r6 == 1) goto L31;
        if (r6 == 0) goto L27;
        short r05 = r52.x();
        String r23 = r52.z();
        WebSocketProtocol.f14829a.getClass();
        String r32 = WebSocketProtocol.a(r05);
        if (r32 != null) goto L26;
    L28:
        r12.h(r05, r23);
        this.f14834e = true;
        return;
    L26:
        throw new ProtocolException(r32);
    L27:
        r23 = "";
        r05 = 1005;
        goto L28
    L31:
        throw new ProtocolException("Malformed close payload length of 1.");
    }

    public final void c() {
        WebSocketReader r12 = this;
        if (r12.f14834e == true) goto L102;
        t r8 = r12.f14830a;
        long r9 = r8.f7580a.a().h();
        z r11 = r8.f7580a;
        r11.a().b();
        byte r122 = r8.d();     // Catch: Throwable -> L98
        byte[] r13 = Util.f14379a;     // Catch: Throwable -> L98
        r11.a().g(r9, TimeUnit.NANOSECONDS);
        int r92 = r122 & 15;
        r12.f14835f = r92;
        if ((r122 & 128) == 0) goto L9;
        boolean r10 = true;
    L10:
        r12.f14837m = r10;
        if ((r122 & 8) == 0) goto L13;
        boolean r132 = true;
    L14:
        r12.f14838n = r132;
        if (r132 == false) goto L21;
        if (r10 == true) goto L21;
        throw new ProtocolException("Control frames must be final.");
    L21:
        if ((r122 & 64) == 0) goto L23;
        boolean r102 = true;
    L25:
        if (r92 == 1) goto L31;
        if (r92 == 2) goto L31;
        if (r102 == false) goto L40;
        throw new ProtocolException("Unexpected rsv1 flag");
    L40:
        if ((r122 & 32) != 0) goto L97;
        if ((r122 & 16) != 0) goto L95;
        byte r93 = r8.d();
        if ((r93 & 128) == 0) goto L46;
        boolean r103 = true;
    L47:
        if (r103 == true) goto L93;
        long r123 = r93 & 127;
        r12.f14836l = r123;
        g r112 = r8.f7581b;
        if (r123 != 126) goto L52;
        r12.f14836l = r8.n() & 65535;
    L71:
        if (r12.f14838n == true) goto L73;
    L77:
        if (r103 == false) goto L91;
        byte[] r22 = r12.f14843s;
        l.d(r22);
        r8.q(r22.length);     // Catch: EOFException -> L81
        r112.v(r22);
        return;
    L81:
        e = move-exception;
        int r32 = 0;
    L83:
        long r42 = r112.f7555b;
        if (r42 <= 0) goto L90;
        int r43 = r112.q(r22, r32, (int) r42);
        if (r43 == (-1)) goto L89;
        r32 = r32 + r43;
        goto L83
    L89:
        throw new AssertionError();
    L90:
        throw e;
    L91:
        return;
    L73:
        if (r12.f14836l <= 125) goto L77;
        throw new ProtocolException("Control frame must be less than 125B.");
    L52:
        if (r123 != 127) goto L71;
        r8.q(8);
        if (r112.f7555b < 8) goto L69;
        u r94 = r112.f7554a;
        l.d(r94);
        int r124 = r94.f7584b;
        int r133 = r94.f7585c;
        if ((r133 - r124) >= 8) goto L58;
        long r23 = ((r112.w() & 4294967295L) << 32) | (r112.w() & 4294967295L);
    L63:
        r12.f14836l = r23;
        if (r23 >= 0) goto L71;
        StringBuilder r24 = new StringBuilder("Frame length 0x");
        String r33 = Long.toHexString(r12.f14836l);
        l.f(r33, "toHexString(this)");
        r24.append(r33);
        r24.append(" > 0x7FFFFFFFFFFFFFFF");
        throw new ProtocolException(r24.toString());
    L58:
        byte[] r14 = r94.f7583a;
        int r34 = r124 + 7;
        long r02 = ((((((r14[2 + r124] & 255) << 40) | (((r14[r124] & 255) << 56) | ((r14[1 + r124] & 255) << 48))) | ((r14[r124 + 3] & 255) << 32)) | ((r14[r124 + 4] & 255) << 24)) | ((r14[r124 + 5] & 255) << 16)) | ((r14[r124 + 6] & 255) << 8);
        int r125 = r124 + 8;
        r23 = (r14[r34] & 255) | r02;
        r112.f7555b -= 8;
        if (r125 != r133) goto L61;
        r112.f7554a = r94.a();
        v.a(r94);
    L62:
        r12 = this;
        goto L63
    L61:
        r94.f7584b = r125;
        goto L62
    L69:
        throw new EOFException();
    L93:
        throw new ProtocolException("Server-sent frames must not be masked.");
    L46:
        r103 = false;
        goto L47
    L95:
        throw new ProtocolException("Unexpected rsv3 flag");
    L97:
        throw new ProtocolException("Unexpected rsv2 flag");
    L31:
        if (r102 == true) goto L33;
        boolean r95 = false;
    L38:
        r12.f14839o = r95;
        goto L40
    L33:
        if (r12.f14832c == false) goto L36;
        r95 = true;
        goto L38
    L36:
        throw new ProtocolException("Unexpected rsv1 flag");
    L23:
        r102 = false;
        goto L25
    L13:
        r132 = false;
        goto L14
    L9:
        r10 = false;
    L98:
        th = move-exception;
        r11.a().g(r9, TimeUnit.NANOSECONDS);
        throw th;
    L102:
        throw new IOException("closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        MessageInflater r02 = this.f14842r;
        if (r02 == null) goto L7;
        r02.close();
        return;
    }
}
