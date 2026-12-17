package okhttp3.internal.connection;

import D5.b;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.l;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Dispatcher;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheInterceptor;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.http.BridgeInterceptor;
import okhttp3.internal.http.CallServerInterceptor;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RetryAndFollowUpInterceptor;
import okhttp3.internal.platform.Platform;
import p5.AbstractC1551q;

/* loaded from: classes.dex */
public final class RealCall implements Call {

    /* renamed from: a, reason: collision with root package name */
    public final OkHttpClient f14445a;

    /* renamed from: b, reason: collision with root package name */
    public final Request f14446b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f14447c;

    /* renamed from: d, reason: collision with root package name */
    public final RealConnectionPool f14448d;

    /* renamed from: e, reason: collision with root package name */
    public final EventListener f14449e;

    /* renamed from: f, reason: collision with root package name */
    public final RealCall$timeout$1 f14450f;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f14451l;

    /* renamed from: m, reason: collision with root package name */
    public Object f14452m;

    /* renamed from: n, reason: collision with root package name */
    public ExchangeFinder f14453n;

    /* renamed from: o, reason: collision with root package name */
    public RealConnection f14454o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f14455p;

    /* renamed from: q, reason: collision with root package name */
    public Exchange f14456q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f14457r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f14458s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f14459t;

    /* renamed from: u, reason: collision with root package name */
    public volatile boolean f14460u;

    /* renamed from: v, reason: collision with root package name */
    public volatile Exchange f14461v;

    /* renamed from: w, reason: collision with root package name */
    public volatile RealConnection f14462w;

    public final class AsyncCall implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final Callback f14463a;

        /* renamed from: b, reason: collision with root package name */
        public volatile AtomicInteger f14464b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RealCall f14465c;

        public AsyncCall(RealCall r22, Callback r32) {
            l.g(r22, "this$0");
            l.g(r32, "responseCallback");
            this.f14465c = r22;
            this.f14463a = r32;
            this.f14464b = new AtomicInteger(0);
        }

        @Override // java.lang.Runnable
        public final void run() {
            String r02 = l.k(this.f14465c.f14446b.f14322a.f(), "OkHttp ");
            RealCall r12 = this.f14465c;
            Thread r22 = Thread.currentThread();
            String r32 = r22.getName();
            r22.setName(r02);
            r12.f14450f.i();     // Catch: Throwable -> L11
            boolean r42 = true;
            this.f14463a.onResponse(r12, r12.g());     // Catch: Throwable -> L13 IOException -> L15
            Dispatcher r03 = r12.f14445a.f14267a;     // Catch: Throwable -> L11
        L9:
            r03.b(this);     // Catch: Throwable -> L11
            r22.setName(r32);
            return;
        L15:
            IOException e6 = e;
        L27:
            if (r42 == false) goto L29;
            Platform.f14741a.getClass();     // Catch: Throwable -> L22
            Platform r43 = Platform.f14742b;     // Catch: Throwable -> L22
            String r52 = l.k(RealCall.a(r12), "Callback failure for ");     // Catch: Throwable -> L22
            r43.getClass();     // Catch: Throwable -> L22
            Platform.i(r52, 4, e6);     // Catch: Throwable -> L22
        L30:
            r03 = r12.f14445a.f14267a;     // Catch: Throwable -> L11
            goto L9
        L29:
            this.f14463a.onFailure(r12, e6);     // Catch: Throwable -> L22
        L13:
            Throwable th = th;
        L19:
            r12.cancel();     // Catch: Throwable -> L22
            if (r42 == true) goto L24;
            IOException r44 = new IOException(l.k(th, "canceled due to "));     // Catch: Throwable -> L22
            b.i(r44, th);     // Catch: Throwable -> L22
            this.f14463a.onFailure(r12, r44);     // Catch: Throwable -> L22
        L24:
            throw th;     // Catch: Throwable -> L22
        L22:
            th = move-exception;
            r12.f14445a.f14267a.b(this);     // Catch: Throwable -> L11
            throw th;     // Catch: Throwable -> L11
        L25:
            e = move-exception;
            r42 = false;
            e6 = e;
        L17:
            th = move-exception;
            r42 = false;
            th = th;
        L11:
            th = move-exception;
            r22.setName(r32);
            throw th;
        }
    }

    public static final class CallReference extends WeakReference<RealCall> {

        /* renamed from: a, reason: collision with root package name */
        public final Object f14466a;

        public CallReference(RealCall r22, Object r32) {
            l.g(r22, "referent");
            super(r22);
            this.f14466a = r32;
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [Y5.B, okhttp3.internal.connection.RealCall$timeout$1] */
    public RealCall(OkHttpClient r22, Request r32, boolean r42) {
        this.f14445a = r22;
        this.f14446b = r32;
        this.f14447c = r42;
        this.f14448d = r22.f14268b.f14191a;
        this.f14449e = r22.f14271e.b(this);
        ?? r23 = new RealCall$timeout$1(this);
        r23.g(0, TimeUnit.MILLISECONDS);
        this.f14450f = r23;
        this.f14451l = new AtomicBoolean();
        this.f14459t = true;
    }

    public static final String a(RealCall r22) {
        StringBuilder r02 = new StringBuilder();
        if (r22.f14460u == false) goto L5;
        String r12 = "canceled ";
    L6:
        r02.append(r12);
        if (r22.f14447c == false) goto L9;
        String r13 = "web socket";
    L10:
        r02.append(r13);
        r02.append(" to ");
        r02.append(r22.f14446b.f14322a.f());
        return r02.toString();
    L9:
        r13 = "call";
        goto L10
    L5:
        r12 = "";
        goto L6
    }

    public final void b(RealConnection r32) {
        byte[] r02 = Util.f14379a;
        if (this.f14454o != null) goto L7;
        this.f14454o = r32;
        r32.f14480p.add(new CallReference(this, this.f14452m));
        return;
    L7:
        throw new IllegalStateException("Check failed.");
    }

    @Override // okhttp3.Call
    public final void c(Callback r6) {
        l.g(r6, "responseCallback");
        if (this.f14451l.compareAndSet(false, true) == false) goto L30;
        Platform.f14741a.getClass();
        this.f14452m = Platform.f14742b.g();
        this.f14449e.callStart(this);
        Dispatcher r02 = this.f14445a.f14267a;
        AsyncCall r12 = new AsyncCall(this, r6);
        r02.getClass();
        monitor-enter(r02);
        r02.f14219c.add(r12);     // Catch: Throwable -> L26
        if (this.f14447c == true) goto L23;
        String r62 = this.f14446b.f14322a.f14239d;     // Catch: Throwable -> L26
        Iterator r22 = r02.f14220d.iterator();     // Catch: Throwable -> L26
    L10:
        if (r22.hasNext() == false) goto L14;
        AsyncCall r32 = (AsyncCall) r22.next();     // Catch: Throwable -> L26
        if (l.c(r32.f14465c.f14446b.f14322a.f14239d, r62) == false) goto L10;
    L21:
        if (r32 == null) goto L23;
        r12.f14464b = r32.f14464b;     // Catch: Throwable -> L26
        goto L23
    L14:
        Iterator r23 = r02.f14219c.iterator();     // Catch: Throwable -> L26
    L16:
        if (r23.hasNext() == false) goto L20;
        r32 = (AsyncCall) r23.next();     // Catch: Throwable -> L26
        if (l.c(r32.f14465c.f14446b.f14322a.f14239d, r62) == false) goto L16;
    L20:
        r32 = null;
    L23:
        monitor-exit(r02);
        r02.f();
        return;
    L26:
        th = move-exception;
        throw th;
    L30:
        throw new IllegalStateException("Already Executed");
    }

    @Override // okhttp3.Call
    public final void cancel() {
        if (this.f14460u == false) goto L5;
        return;
    L5:
        this.f14460u = true;
        Exchange r02 = this.f14461v;
        if (r02 == null) goto L9;
        r02.f14423d.cancel();
    L9:
        RealConnection r03 = this.f14462w;
        if (r03 == null) goto L16;
        Socket r04 = r03.f14469c;
        if (r04 == null) goto L16;
        Util.d(r04);
    L16:
        this.f14449e.canceled(this);
    }

    public final Object clone() {
        return new RealCall(this.f14445a, this.f14446b, this.f14447c);
    }

    public final IOException d(IOException r42) {
        byte[] r02 = Util.f14379a;
        RealConnection r03 = this.f14454o;
        if (r03 == null) goto L21;
        monitor-enter(r03);
        Socket r12 = j();     // Catch: Throwable -> L17
        monitor-exit(r03);
        if (this.f14454o != null) goto L13;
        if (r12 == null) goto L12;
        Util.d(r12);
    L12:
        this.f14449e.connectionReleased(this, r03);
        goto L21
    L13:
        if (r12 == null) goto L21;
        throw new IllegalStateException("Check failed.");
    L17:
        th = move-exception;
        throw th;
    L21:
        if (this.f14455p == false) goto L24;
    L22:
        IOException r04 = r42;
    L29:
        if (r42 == null) goto L31;
        EventListener r43 = this.f14449e;
        l.d(r04);
        r43.callFailed(this, r04);
    L32:
        return r04;
    L31:
        this.f14449e.callEnd(this);
        goto L32
    L24:
        if (j() == false) goto L22;
        r04 = new InterruptedIOException("timeout");
        if (r42 == null) goto L29;
        r04.initCause(r42);
        goto L29
    }

    @Override // okhttp3.Call
    public final Request e() {
        return this.f14446b;
    }

    public final void f(boolean r42) {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.f14459t == false) goto L15;
        monitor-exit(this);
        if (r42 == false) goto L12;
        Exchange r43 = this.f14461v;
        if (r43 == null) goto L12;
        r43.f14423d.cancel();
        r43.f14420a.h(r43, true, true, null);
    L12:
        this.f14456q = null;
        return;
    L15:
        throw new IllegalStateException("released");     // Catch: Throwable -> L16
    }

    public final Response g() {
        ArrayList r22 = new ArrayList();
        AbstractC1551q.k0(this.f14445a.f14269c, r22);
        r22.add(new RetryAndFollowUpInterceptor(this.f14445a));
        r22.add(new BridgeInterceptor(this.f14445a.f14276o));
        r22.add(new CacheInterceptor());
        r22.add(ConnectInterceptor.f14415a);
        if (this.f14447c == true) goto L5;
        AbstractC1551q.k0(this.f14445a.f14270d, r22);
    L5:
        r22.add(new CallServerInterceptor(this.f14447c));
        Request r52 = this.f14446b;
        OkHttpClient r02 = this.f14445a;
        boolean r12 = false;
        Response r23 = new RealInterceptorChain(this, r22, 0, null, r52, r02.f14261A, r02.f14262B, r02.f14263C).b(this.f14446b);     // Catch: Throwable -> L12 IOException -> L14
        if (this.f14460u == true) goto L10;
        i(null);
        return r23;
    L10:
        Util.c(r23);     // Catch: Throwable -> L12 IOException -> L14
        throw new IOException("Canceled");     // Catch: Throwable -> L12 IOException -> L14
    L14:
        e = move-exception;
        IOException r13 = i(e);     // Catch: Throwable -> L20
        if (r13 == null) goto L19;
        throw r13;     // Catch: Throwable -> L20
    L19:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        th = th;
        r12 = true;
    L23:
        if (r12 == true) goto L25;
        i(null);
    L25:
        throw th;
    L12:
        th = th;
        goto L23
    }

    public final IOException h(Exchange r22, boolean r32, boolean r42, IOException r52) {
        l.g(r22, "exchange");
        if (r22.equals(this.f14461v) == true) goto L5;
        return r52;
    L5:
        monitor-enter(this);
        boolean r23 = false;
        if (r32 == true) goto L46;
    L13:
        if (r42 == true) goto L15;
    L35:
        boolean r33 = false;
    L36:
        monitor-exit(this);
        if (r23 == false) goto L42;
        this.f14461v = null;
        RealConnection r24 = this.f14454o;
        if (r24 == null) goto L42;
        r24.h();
    L42:
        if (r33 == true) goto L44;
        return r52;
    L44:
        return d(r52);
    L15:
        if (this.f14458s == false) goto L35;
    L16:
        if (r32 == false) goto L18;
        this.f14457r = false;     // Catch: Throwable -> L11
    L18:
        if (r42 == false) goto L20;
        this.f14458s = false;     // Catch: Throwable -> L11
    L20:
        boolean r34 = this.f14457r;     // Catch: Throwable -> L11
        if (r34 == false) goto L23;
    L25:
        boolean r02 = false;
    L26:
        if (r34 == false) goto L28;
    L32:
        r33 = r23;
        r23 = r02;
        goto L36
    L28:
        if (this.f14458s == true) goto L32;
        if (this.f14459t == true) goto L32;
        r23 = true;
    L11:
        th = move-exception;
        throw th;
    L23:
        if (this.f14458s == true) goto L25;
        r02 = true;
        goto L26
    L46:
        if (this.f14457r == true) goto L16;
        goto L16
    }

    public final IOException i(IOException r32) {
        monitor-enter(this);
        boolean r12 = false;
        if (this.f14459t == false) goto L12;
        this.f14459t = false;     // Catch: Throwable -> L10
        if (this.f14457r == true) goto L12;
        if (this.f14458s == true) goto L12;
        r12 = true;
    L12:
        monitor-exit(this);
        if (r12 == true) goto L15;
        return r32;
    L15:
        return d(r32);
    L10:
        th = move-exception;
        throw th;
    }

    public final Socket j() {
        RealConnection r12 = this.f14454o;
        l.d(r12);
        byte[] r22 = Util.f14379a;
        ArrayList r23 = r12.f14480p;
        Iterator r32 = r23.iterator();
        int r42 = 0;
    L4:
        if (r32.hasNext() == false) goto L9;
        if (l.c(((Reference) r32.next()).get(), this) == true) goto L10;
        r42 = r42 + 1;
    L10:
        if (r42 == (-1)) goto L23;
        r23.remove(r42);
        this.f14454o = null;
        if (r23.isEmpty() == false) goto L21;
        r12.f14481q = System.nanoTime();
        RealConnectionPool r24 = this.f14448d;
        r24.getClass();
        byte[] r43 = Util.f14379a;
        boolean r44 = r12.j;
        TaskQueue r52 = r24.f14489b;
        if (r44 == true) goto L16;
        TaskQueue.d(r52, r24.f14490c);
        goto L21
    L16:
        r12.j = true;
        ConcurrentLinkedQueue r02 = r24.f14491d;
        r02.remove(r12);
        if (r02.isEmpty() == false) goto L19;
        r52.a();
    L19:
        Socket r03 = r12.f14470d;
        l.d(r03);
        return r03;
    L21:
        return null;
    L23:
        throw new IllegalStateException("Check failed.");
    L9:
        r42 = -1;
        goto L10
    }

    @Override // okhttp3.Call
    public final boolean k() {
        return this.f14460u;
    }
}
