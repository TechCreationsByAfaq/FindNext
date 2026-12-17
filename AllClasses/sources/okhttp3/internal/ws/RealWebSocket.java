package okhttp3.internal.ws;

import A.AbstractC0028w;
import W3.a;
import Y5.g;
import Y5.j;
import Y5.s;
import Y5.t;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;
import kotlin.jvm.internal.l;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection$newWebSocketStreams$1;
import okhttp3.internal.ws.WebSocketReader;
import v0.c;

/* loaded from: classes.dex */
public final class RealWebSocket implements WebSocket, WebSocketReader.FrameCallback {

    /* renamed from: w, reason: collision with root package name */
    public static final List f14790w = null;

    /* renamed from: a, reason: collision with root package name */
    public final WebSocketListener f14791a;

    /* renamed from: b, reason: collision with root package name */
    public final Random f14792b;

    /* renamed from: c, reason: collision with root package name */
    public final long f14793c;

    /* renamed from: d, reason: collision with root package name */
    public WebSocketExtensions f14794d;

    /* renamed from: e, reason: collision with root package name */
    public final long f14795e;

    /* renamed from: f, reason: collision with root package name */
    public final String f14796f;
    public RealCall g;

    /* renamed from: h, reason: collision with root package name */
    public Task f14797h;

    /* renamed from: i, reason: collision with root package name */
    public WebSocketReader f14798i;
    public WebSocketWriter j;

    /* renamed from: k, reason: collision with root package name */
    public final TaskQueue f14799k;

    /* renamed from: l, reason: collision with root package name */
    public String f14800l;

    /* renamed from: m, reason: collision with root package name */
    public RealConnection$newWebSocketStreams$1 f14801m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayDeque f14802n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayDeque f14803o;

    /* renamed from: p, reason: collision with root package name */
    public long f14804p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f14805q;

    /* renamed from: r, reason: collision with root package name */
    public int f14806r;

    /* renamed from: s, reason: collision with root package name */
    public String f14807s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f14808t;

    /* renamed from: u, reason: collision with root package name */
    public int f14809u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f14810v;

    public static final class Close {

        /* renamed from: a, reason: collision with root package name */
        public final int f14814a;

        /* renamed from: b, reason: collision with root package name */
        public final j f14815b;

        public Close(int r12, j r22) {
            this.f14814a = r12;
            this.f14815b = r22;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    public static final class Message {

        /* renamed from: a, reason: collision with root package name */
        public final int f14816a;

        /* renamed from: b, reason: collision with root package name */
        public final j f14817b;

        public Message(int r12, j r22) {
            this.f14816a = r12;
            this.f14817b = r22;
        }
    }

    public static abstract class Streams implements Closeable {

        /* renamed from: a, reason: collision with root package name */
        public final t f14818a;

        /* renamed from: b, reason: collision with root package name */
        public final s f14819b;

        public Streams(t r22, s r32) {
            l.g(r22, "source");
            l.g(r32, "sink");
            this.f14818a = r22;
            this.f14819b = r32;
        }
    }

    public final class WriterTask extends Task {

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ RealWebSocket f14820e;

        public WriterTask(RealWebSocket r22) {
            l.g(r22, "this$0");
            this.f14820e = r22;
            super(l.k(" writer", r22.f14800l), true);
        }

        @Override // okhttp3.internal.concurrent.Task
        public final long a() {
            RealWebSocket r02 = this.f14820e;
            if (r02.l() == false) goto L13;
            return 0;
        L13:
            return -1;
        L7:
            e = move-exception;
            r02.e(e, null);
            return -1;
        }
    }

    static {
        new Companion(0);
        f14790w = c.W(Protocol.f14315d);
    }

    public RealWebSocket(TaskRunner r22, Request r32, WebSocketListener r42, Random r52, long r6, long r8) {
        l.g(r22, "taskRunner");
        this.f14791a = r42;
        this.f14792b = r52;
        this.f14793c = r6;
        this.f14794d = null;
        this.f14795e = r8;
        this.f14799k = r22.e();
        this.f14802n = new ArrayDeque();
        this.f14803o = new ArrayDeque();
        this.f14806r = -1;
        String r33 = r32.f14323b;
        if ("GET".equals(r33) == false) goto L7;
        j r23 = j.f7556d;
        byte[] r24 = new byte[16];
        r52.nextBytes(r24);
        this.f14796f = a.j(r24).a();
        return;
    L7:
        throw new IllegalArgumentException(l.k(r33, "Request must be GET: ").toString());
    }

    @Override // okhttp3.WebSocket
    public final boolean a(int r6, String r7) {
        monitor-enter(this);
        WebSocketProtocol.f14829a.getClass();     // Catch: Throwable -> L11
        String r02 = WebSocketProtocol.a(r6);     // Catch: Throwable -> L11
        if (r02 != null) goto L26;
        if (r7 == null) goto L13;
        j r03 = j.f7556d;     // Catch: Throwable -> L11
        j r04 = a.g(r7);     // Catch: Throwable -> L11
        if (r04.f7557a.length > 123) goto L10;
    L15:
        if (this.f14808t == false) goto L17;
    L22:
        monitor-exit(this);
        return false;
    L17:
        if (this.f14805q == true) goto L22;
        this.f14805q = true;     // Catch: Throwable -> L11
        this.f14803o.add(new Close(r6, r04));     // Catch: Throwable -> L11
        j();     // Catch: Throwable -> L11
        monitor-exit(this);
        return true;
    L10:
        throw new IllegalArgumentException(l.k(r7, "reason.size() > 123: ").toString());     // Catch: Throwable -> L11
    L13:
        r04 = null;
        goto L15
    L26:
        throw new IllegalArgumentException(r02.toString());     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @Override // okhttp3.WebSocket
    public final boolean b(String r22) {
        j r02 = j.f7556d;
        return k(1, a.g(r22));
    }

    @Override // okhttp3.WebSocket
    public final boolean c(j r22) {
        return k(2, r22);
    }

    public final void d(Response r52, Exchange r6) {
        int r22 = r52.f14344d;
        if (r22 != 101) goto L20;
        String r02 = Response.b("Connection", r52);
        if ("Upgrade".equalsIgnoreCase(r02) == false) goto L19;
        String r03 = Response.b("Upgrade", r52);
        if ("websocket".equalsIgnoreCase(r03) == false) goto L17;
        String r53 = Response.b("Sec-WebSocket-Accept", r52);
        j r04 = j.f7556d;
        String r05 = a.g(l.k("258EAFA5-E914-47DA-95CA-C5AB0DC85B11", this.f14796f)).b("SHA-1").a();
        if (l.c(r05, r53) == false) goto L15;
        if (r6 == null) goto L13;
        return;
    L13:
        throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
    L15:
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + r05 + "' but was '" + r53 + '\'');
    L17:
        throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + r03 + '\'');
    L19:
        throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + r02 + '\'');
    L20:
        StringBuilder r06 = new StringBuilder("Expected HTTP 101 response but was '");
        r06.append(r22);
        r06.append(' ');
        throw new ProtocolException(AbstractC0028w.q(r06, r52.f14343c, '\''));
    }

    public final void e(Exception r52, Response r6) {
        monitor-enter(this);
    L32:
        th = move-exception;
        throw th;
    L4:
        if (this.f14808t == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        this.f14808t = true;     // Catch: Throwable -> L32
        RealConnection$newWebSocketStreams$1 r02 = this.f14801m;     // Catch: Throwable -> L32
        this.f14801m = null;     // Catch: Throwable -> L32
        WebSocketReader r22 = this.f14798i;     // Catch: Throwable -> L32
        this.f14798i = null;     // Catch: Throwable -> L32
        WebSocketWriter r32 = this.j;     // Catch: Throwable -> L32
        this.j = null;     // Catch: Throwable -> L32
        this.f14799k.f();     // Catch: Throwable -> L32
        monitor-exit(this);
        this.f14791a.onFailure(this, r52, r6);     // Catch: Throwable -> L21
        if (r02 == null) goto L14;
        Util.c(r02);
    L14:
        if (r22 == null) goto L17;
        Util.c(r22);
    L17:
        if (r32 == null) goto L39;
        Util.c(r32);
        return;
    L39:
        return;
    L21:
        th = move-exception;
        if (r02 == null) goto L25;
        Util.c(r02);
    L25:
        if (r22 == null) goto L28;
        Util.c(r22);
    L28:
        if (r32 == null) goto L31;
        Util.c(r32);
    L31:
        throw th;
    }

    public final void f(String r10, RealConnection$newWebSocketStreams$1 r11) {
        l.g(r10, "name");
        WebSocketExtensions r02 = this.f14794d;
        l.d(r02);
        monitor-enter(this);
        this.f14800l = r10;     // Catch: Throwable -> L7
        this.f14801m = r11;     // Catch: Throwable -> L7
        this.j = new WebSocketWriter(r11.f14819b, this.f14792b, r02.f14823a, r02.f14825c, this.f14795e);     // Catch: Throwable -> L7
        this.f14797h = new WriterTask(this);     // Catch: Throwable -> L7
        long r12 = this.f14793c;     // Catch: Throwable -> L7
        if (r12 == 0) goto L10;
        final long r13 = TimeUnit.MILLISECONDS.toNanos(r12);     // Catch: Throwable -> L7
        TaskQueue r32 = this.f14799k;     // Catch: Throwable -> L7
        final String r102 = l.k(" ping", r10);     // Catch: Throwable -> L7
        r32.c(new RealWebSocket$initReaderAndWriter$lambda3$$inlined$schedule$1(r102, this, r13), r13);     // Catch: Throwable -> L7
    L10:
        if (this.f14803o.isEmpty() == true) goto L12;
        j();     // Catch: Throwable -> L7
    L12:
        monitor-exit(this);
        this.f14798i = new WebSocketReader(r11.f14818a, this, r02.f14823a, r02.f14827e);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void g() {
    L3:
        if (this.f14806r != (-1)) goto L54;
        WebSocketReader r02 = this.f14798i;
        l.d(r02);
        r02.c();
        if (r02.f14838n == true) goto L6;
        int r12 = r02.f14835f;
        if (r12 == 1) goto L15;
        if (r12 == 2) goto L15;
        byte[] r32 = Util.f14379a;
        String r13 = Integer.toHexString(r12);
        l.f(r13, "toHexString(this)");
        throw new ProtocolException(l.k(r13, "Unknown opcode: "));
    L15:
        if (r02.f14834e == true) goto L53;
        long r42 = r02.f14836l;
        g r9 = r02.f14841q;
        if (r42 <= 0) goto L20;
        r02.f14830a.f(r42, r9);
    L20:
        if (r02.f14837m == true) goto L22;
    L42:
        if (r02.f14834e == true) goto L48;
        r02.c();
        if (r02.f14838n == false) goto L48;
        r02.b();
    L48:
        if (r02.f14835f == 0) goto L15;
        int r03 = r02.f14835f;
        byte[] r33 = Util.f14379a;
        String r04 = Integer.toHexString(r03);
        l.f(r04, "toHexString(this)");
        throw new ProtocolException(l.k(r04, "Expected continuation opcode. Got: "));
    L22:
        if (r02.f14839o == false) goto L37;
        MessageInflater r22 = r02.f14842r;
        if (r22 != null) goto L26;
        r22 = new MessageInflater(r02.f14833d);
        r02.f14842r = r22;
    L26:
        g r43 = r22.f14787b;
        if (r43.f7555b != 0) goto L36;
        Inflater r52 = r22.f14788c;
        if (r22.f14786a == false) goto L31;
        r52.reset();
    L31:
        r43.j(r9);
        r43.J(65535);
        long r6 = r52.getBytesRead() + r43.f7555b;
    L32:
        r22.f14789d.b(Long.MAX_VALUE, r9);
        if (r52.getBytesRead() < r6) goto L32;
    L36:
        throw new IllegalArgumentException("Failed requirement.");
    L37:
        RealWebSocket r05 = r02.f14831b;
        WebSocketListener r23 = r05.f14791a;
        if (r12 == 1) goto L39;
        j r14 = r9.u(r9.f7555b);
        l.g(r14, "bytes");
        r23.onMessage(r05, r14);
        goto L3
    L39:
        r23.onMessage(r05, r9.z());
        goto L3
    L53:
        throw new IOException("closed");
    L6:
        r02.b();
        goto L3
    }

    public final void h(int r52, String r6) {
        if (r52 == (-1)) goto L48;
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L6:
        if (this.f14806r != (-1)) goto L44;
        this.f14806r = r52;     // Catch: Throwable -> L13
        this.f14807s = r6;     // Catch: Throwable -> L13
        RealConnection$newWebSocketStreams$1 r12 = null;
        if (this.f14805q == true) goto L10;
    L15:
        WebSocketReader r22 = null;
        WebSocketWriter r32 = null;
    L16:
        monitor-exit(this);
        this.f14791a.onClosing(this, r52, r6);     // Catch: Throwable -> L21
        if (r12 == null) goto L23;
        this.f14791a.onClosed(this, r52, r6);     // Catch: Throwable -> L21
    L23:
        if (r12 == null) goto L26;
        Util.c(r12);
    L26:
        if (r22 == null) goto L29;
        Util.c(r22);
    L29:
        if (r32 == null) goto L52;
        Util.c(r32);
        return;
    L52:
        return;
    L21:
        th = move-exception;
        if (r12 == null) goto L36;
        Util.c(r12);
    L36:
        if (r22 == null) goto L39;
        Util.c(r22);
    L39:
        if (r32 == null) goto L42;
        Util.c(r32);
    L42:
        throw th;
    L10:
        if (this.f14803o.isEmpty() == false) goto L15;
        RealConnection$newWebSocketStreams$1 r02 = this.f14801m;     // Catch: Throwable -> L13
        this.f14801m = null;     // Catch: Throwable -> L13
        r22 = this.f14798i;     // Catch: Throwable -> L13
        this.f14798i = null;     // Catch: Throwable -> L13
        r32 = this.j;     // Catch: Throwable -> L13
        this.j = null;     // Catch: Throwable -> L13
        this.f14799k.f();     // Catch: Throwable -> L13
        r12 = r02;
        goto L16
    L44:
        throw new IllegalStateException("already closed");     // Catch: Throwable -> L13
    L48:
        throw new IllegalArgumentException("Failed requirement.");
    }

    public final synchronized void i(j r22) {
        monitor-enter(this);
        l.g(r22, "payload");     // Catch: Throwable -> L10
        if (this.f14808t == false) goto L6;
    L15:
        monitor-exit(this);
        return;
    L6:
        if (this.f14805q == true) goto L8;
    L12:
        this.f14802n.add(r22);     // Catch: Throwable -> L10
        j();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        if (this.f14803o.isEmpty() == false) goto L12;
    L10:
        th = move-exception;
        throw th;
    }

    public final void j() {
        byte[] r02 = Util.f14379a;
        Task r03 = this.f14797h;
        if (r03 == null) goto L6;
        this.f14799k.c(r03, 0);
        return;
    }

    public final synchronized boolean k(int r9, j r10) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.f14808t == false) goto L6;
    L19:
        monitor-exit(this);
        return false;
    L6:
        if (this.f14805q == true) goto L19;
        long r22 = this.f14804p;     // Catch: Throwable -> L13
        byte[] r02 = r10.f7557a;     // Catch: Throwable -> L13
        if ((r02.length + r22) <= 16777216) goto L15;
        a(1001, null);     // Catch: Throwable -> L13
        monitor-exit(this);
        return false;
    L15:
        this.f14804p = r22 + r02.length;     // Catch: Throwable -> L13
        this.f14803o.add(new Message(r9, r10));     // Catch: Throwable -> L13
        j();     // Catch: Throwable -> L13
        monitor-exit(this);
        return true;
    }

    public final boolean l() {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.f14808t == false) goto L8;
        monitor-exit(this);
        return false;
    L8:
        WebSocketWriter r02 = this.j;     // Catch: Throwable -> L16
        Object r22 = this.f14802n.poll();     // Catch: Throwable -> L16
        Object r32 = null;
        if (r22 != null) goto L24;
        Object r52 = this.f14803o.poll();     // Catch: Throwable -> L16
        if ((r52 instanceof Close) == false) goto L20;
        int r12 = this.f14806r;     // Catch: Throwable -> L16
        String r6 = this.f14807s;     // Catch: Throwable -> L16
        if (r12 == (-1)) goto L18;
        RealConnection$newWebSocketStreams$1 r42 = this.f14801m;     // Catch: Throwable -> L16
        this.f14801m = null;     // Catch: Throwable -> L16
        WebSocketReader r7 = this.f14798i;     // Catch: Throwable -> L16
        this.f14798i = null;     // Catch: Throwable -> L16
        WebSocketWriter r8 = this.j;     // Catch: Throwable -> L16
        this.j = null;     // Catch: Throwable -> L16
        this.f14799k.f();     // Catch: Throwable -> L16
    L15:
        r32 = r52;
    L25:
        monitor-exit(this);
        if (r22 == null) goto L32;
        l.d(r02);     // Catch: Throwable -> L29
        r02.b(10, (j) r22);     // Catch: Throwable -> L29
    L61:
        if (r42 == null) goto L64;
        Util.c(r42);
    L64:
        if (r7 == null) goto L67;
        Util.c(r7);
    L67:
        if (r8 == null) goto L70;
        Util.c(r8);
    L70:
        return true;
    L32:
        if ((r32 instanceof Message) == false) goto L42;
        Message r33 = (Message) r32;     // Catch: Throwable -> L29
        l.d(r02);     // Catch: Throwable -> L29
        r02.c(r33.f14816a, r33.f14817b);     // Catch: Throwable -> L29
        monitor-enter(this);     // Catch: Throwable -> L29
        this.f14804p -= r33.f14817b.f7557a.length;
        monitor-exit(this);     // Catch: Throwable -> L29
        goto L61
    L38:
        th = move-exception;
        throw th;     // Catch: Throwable -> L29
    L42:
        if ((r32 instanceof Close) == false) goto L75;
        Close r34 = (Close) r32;     // Catch: Throwable -> L29
        l.d(r02);     // Catch: Throwable -> L29
        int r23 = r34.f14814a;     // Catch: Throwable -> L29
        j r35 = r34.f14815b;     // Catch: Throwable -> L29
        j r9 = j.f7556d;     // Catch: Throwable -> L29
        if (r23 != 0) goto L46;
        if (r35 != null) goto L46;
    L88:
        r02.b(8, r9);     // Catch: Throwable -> L71
        r02.f14851m = true;     // Catch: Throwable -> L29
        if (r42 == null) goto L61;
        WebSocketListener r03 = this.f14791a;     // Catch: Throwable -> L29
        l.d(r6);     // Catch: Throwable -> L29
        r03.onClosed(this, r12, r6);     // Catch: Throwable -> L29
        goto L61
    L71:
        th = move-exception;
        r02.f14851m = true;     // Catch: Throwable -> L29
        throw th;     // Catch: Throwable -> L29
    L46:
        if (r23 == 0) goto L52;
        WebSocketProtocol.f14829a.getClass();     // Catch: Throwable -> L29
        String r92 = WebSocketProtocol.a(r23);     // Catch: Throwable -> L29
        if (r92 == null) goto L52;
        throw new IllegalArgumentException(r92.toString());     // Catch: Throwable -> L29
    L52:
        g r93 = new g();     // Catch: Throwable -> L29
        r93.K(r23);     // Catch: Throwable -> L29
        if (r35 == null) goto L55;
        r93.E(r35);     // Catch: Throwable -> L29
    L55:
        r9 = r93.u(r93.f7555b);     // Catch: Throwable -> L29
        goto L88
    L75:
        throw new AssertionError();     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        if (r42 == null) goto L79;
        Util.c(r42);
    L79:
        if (r7 == null) goto L82;
        Util.c(r7);
    L82:
        if (r8 == null) goto L85;
        Util.c(r8);
    L85:
        throw th;
    L18:
        ((Close) r52).getClass();     // Catch: Throwable -> L16
        TaskQueue r43 = this.f14799k;     // Catch: Throwable -> L16
        final String r72 = l.k(" cancel", this.f14800l);     // Catch: Throwable -> L16
        r43.c(new RealWebSocket$writeOneFrame$lambda8$$inlined$execute$default$1(r72, this), TimeUnit.MILLISECONDS.toNanos(60000));     // Catch: Throwable -> L16
        r42 = null;
        r7 = null;
        r8 = null;
        goto L15
    L20:
        if (r52 != null) goto L23;
        monitor-exit(this);
        return false;
    L23:
        r6 = null;
        r7 = null;
        r8 = null;
        r12 = -1;
        r42 = null;
        goto L15
    L24:
        r6 = null;
        r7 = null;
        r8 = null;
        r12 = -1;
        r42 = null;
        goto L25
    }
}
