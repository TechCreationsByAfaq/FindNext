package okhttp3.internal.connection;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.l;
import okhttp3.Address;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.connection.RouteSelector;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;

/* loaded from: classes.dex */
public final class ExchangeFinder {

    /* renamed from: a, reason: collision with root package name */
    public final RealConnectionPool f14437a;

    /* renamed from: b, reason: collision with root package name */
    public final Address f14438b;

    /* renamed from: c, reason: collision with root package name */
    public final RealCall f14439c;

    /* renamed from: d, reason: collision with root package name */
    public final EventListener f14440d;

    /* renamed from: e, reason: collision with root package name */
    public RouteSelector.Selection f14441e;

    /* renamed from: f, reason: collision with root package name */
    public RouteSelector f14442f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f14443h;

    /* renamed from: i, reason: collision with root package name */
    public int f14444i;
    public Route j;

    public ExchangeFinder(RealConnectionPool r22, Address r32, RealCall r42, EventListener r52) {
        l.g(r22, "connectionPool");
        l.g(r42, "call");
        l.g(r52, "eventListener");
        this.f14437a = r22;
        this.f14438b = r32;
        this.f14439c = r42;
        this.f14440d = r52;
    }

    public final RealConnection a(int r15, int r16, int r17, int r18, boolean r19, boolean r20) {
    L4:
        if (this.f14439c.f14460u == true) goto L97;
        RealConnection r22 = this.f14439c.f14454o;
        if (r22 == null) goto L30;
        monitor-enter(r22);
        if (r22.j == false) goto L11;
    L16:
        Socket r42 = this.f14439c.j();     // Catch: Throwable -> L14
    L17:
        monitor-exit(r22);
        if (this.f14439c.f14454o == null) goto L24;
        if (r42 != null) goto L23;
    L67:
        if (r22.j(r20) == true) goto L68;
        r22.l();
        if (this.j != null) goto L4;
        RouteSelector.Selection r23 = this.f14441e;
        if (r23 != null) goto L75;
        boolean r24 = true;
    L76:
        if (r24 == true) goto L4;
        RouteSelector r25 = this.f14442f;
        if (r25 != null) goto L81;
        boolean r26 = true;
    L82:
        if (r26 == true) goto L4;
        throw new IOException("exhausted all routes");
    L81:
        r26 = r25.a();
        goto L82
    L75:
        r24 = r23.a();
        goto L76
    L68:
        return r22;
    L23:
        throw new IllegalStateException("Check failed.");
    L24:
        if (r42 == null) goto L27;
        Util.d(r42);
    L27:
        this.f14440d.connectionReleased(this.f14439c, r22);
        goto L30
    L11:
        if (b(r22.f14468b.f14368a.f14146h) == false) goto L16;
        r42 = null;
    L14:
        th = move-exception;
        throw th;
    L30:
        this.g = 0;
        this.f14443h = 0;
        this.f14444i = 0;
        if (this.f14437a.a(this.f14438b, this.f14439c, null, false) == false) goto L33;
        r22 = this.f14439c.f14454o;
        l.d(r22);
        this.f14440d.connectionAcquired(this.f14439c, r22);
        goto L67
    L33:
        Route r43 = this.j;
        if (r43 == null) goto L37;
        this.j = null;
    L36:
        ArrayList r52 = null;
    L57:
        r22 = new RealConnection(this.f14437a, r43);
        this.f14439c.f14462w = r22;
        r22.c(r15, r16, r17, r18, r19, this.f14439c, this.f14440d);     // Catch: Throwable -> L89
        this.f14439c.f14462w = null;
        this.f14439c.f14445a.f14266F.a(r22.f14468b);
        if (this.f14437a.a(this.f14438b, this.f14439c, r52, true) == false) goto L62;
        RealConnection r32 = this.f14439c.f14454o;
        l.d(r32);
        this.j = r43;
        Socket r27 = r22.f14470d;
        l.d(r27);
        Util.d(r27);
        this.f14440d.connectionAcquired(this.f14439c, r32);
        r22 = r32;
        goto L67
    L62:
        monitor-enter(r22);
        RealConnectionPool r33 = this.f14437a;     // Catch: Throwable -> L86
        r33.getClass();     // Catch: Throwable -> L86
        byte[] r44 = Util.f14379a;     // Catch: Throwable -> L86
        r33.f14491d.add(r22);     // Catch: Throwable -> L86
        TaskQueue.d(r33.f14489b, r33.f14490c);     // Catch: Throwable -> L86
        this.f14439c.b(r22);     // Catch: Throwable -> L86
        monitor-exit(r22);
        this.f14440d.connectionAcquired(this.f14439c, r22);
    L86:
        th = move-exception;
        throw th;
    L89:
        th = move-exception;
        this.f14439c.f14462w = null;
        throw th;
    L37:
        RouteSelector.Selection r45 = this.f14441e;
        if (r45 != null) goto L40;
    L46:
        RouteSelector r46 = this.f14442f;
        if (r46 != null) goto L49;
        Address r53 = this.f14438b;
        RealCall r6 = this.f14439c;
        r46 = new RouteSelector(r53, r6.f14445a.f14266F, r6, this.f14440d);
        this.f14442f = r46;
    L49:
        RouteSelector.Selection r47 = r46.b();
        this.f14441e = r47;
        r52 = r47.f14504a;
        if (this.f14439c.f14460u == true) goto L95;
        if (this.f14437a.a(this.f14438b, this.f14439c, r52, false) == false) goto L55;
        r22 = this.f14439c.f14454o;
        l.d(r22);
        this.f14440d.connectionAcquired(this.f14439c, r22);
        goto L67
    L55:
        if (r47.a() == false) goto L93;
        int r28 = r47.f14505b;
        r47.f14505b = r28 + 1;
        r43 = (Route) r47.f14504a.get(r28);
        goto L57
    L93:
        throw new NoSuchElementException();
    L95:
        throw new IOException("Canceled");
    L40:
        if (r45.a() == false) goto L46;
        RouteSelector.Selection r29 = this.f14441e;
        l.d(r29);
        if (r29.a() == false) goto L45;
        int r48 = r29.f14505b;
        r29.f14505b = r48 + 1;
        r43 = (Route) r29.f14504a.get(r48);
        goto L36
    L45:
        throw new NoSuchElementException();
    L97:
        throw new IOException("Canceled");
    }

    public final boolean b(HttpUrl r42) {
        l.g(r42, "url");
        HttpUrl r02 = this.f14438b.f14146h;
        int r12 = r02.f14240e;
        if (r42.f14240e == r12) goto L5;
    L7:
        return false;
    L5:
        if (l.c(r42.f14239d, r02.f14239d) == false) goto L7;
        return true;
    }

    public final void c(IOException r32) {
        l.g(r32, "e");
        this.j = null;
        if ((r32 instanceof StreamResetException) == false) goto L8;
        if (((StreamResetException) r32).f14712a != ErrorCode.f14558l) goto L8;
        this.g++;
        return;
    L8:
        if ((r32 instanceof ConnectionShutdownException) == false) goto L10;
        this.f14443h++;
        return;
    L10:
        this.f14444i++;
    }
}
