package H3;

import F3.k;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final long f2792d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static final long f2793e = 0;

    /* renamed from: a, reason: collision with root package name */
    public final k f2794a;

    /* renamed from: b, reason: collision with root package name */
    public long f2795b;

    /* renamed from: c, reason: collision with root package name */
    public int f2796c;

    static {
        f2792d = TimeUnit.HOURS.toMillis(24);
        f2793e = TimeUnit.MINUTES.toMillis(30);
    }

    public d() {
        if (W3.a.f7178a != null) goto L5;
        Pattern r02 = k.f2276c;
        W3.a.f7178a = new W3.a();
    L5:
        W3.a r03 = W3.a.f7178a;
        if (k.f2277d != null) goto L8;
        k.f2277d = new k(r03);
    L8:
        this.f2794a = k.f2277d;
    }

    public final synchronized long a(int r7) {
        monitor-enter(this);
        if (r7 != 429) goto L6;
    L11:
        boolean r72 = true;
    L24:
        if (r72 == true) goto L18;
        long r02 = f2792d;     // Catch: Throwable -> L16
        monitor-exit(this);
        return r02;
    L18:
        double r03 = Math.pow(2.0d, this.f2796c);     // Catch: Throwable -> L16
        this.f2794a.getClass();     // Catch: Throwable -> L16
        long r04 = (long) Math.min(r03 + ((long) (Math.random() * 1000.0d)), f2793e);
        monitor-exit(this);
        return r04;
    L16:
        th = move-exception;
        throw th;
    L6:
        if (r7 >= 500) goto L8;
    L10:
        r72 = false;
        goto L24
    L8:
        if (r7 >= 600) goto L10;
        goto L10
    }

    public final synchronized boolean b() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.f2796c == 0) goto L12;
        this.f2794a.f2278a.getClass();     // Catch: Throwable -> L10
        if (System.currentTimeMillis() > this.f2795b) goto L12;
        boolean r02 = false;
    L13:
        monitor-exit(this);
        return r02;
    L12:
        r02 = true;
        goto L13
    }

    public final synchronized void c() {
        monitor-enter(this);
        this.f2796c = 0;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void d(int r52) {
        monitor-enter(this);
        if (r52 < 200) goto L8;
        if (r52 >= 300) goto L8;
    L17:
        c();     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L8:
        if (r52 == 401) goto L17;
        if (r52 == 404) goto L17;
        this.f2796c++;
        long r02 = a(r52);     // Catch: Throwable -> L15
        this.f2794a.f2278a.getClass();     // Catch: Throwable -> L15
        this.f2795b = System.currentTimeMillis() + r02;     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L15:
        th = move-exception;
        throw th;
    }
}
