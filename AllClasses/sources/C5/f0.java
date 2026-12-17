package c5;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: d, reason: collision with root package name */
    public static final Logger f9950d = null;

    /* renamed from: e, reason: collision with root package name */
    public static f0 f9951e;

    /* renamed from: a, reason: collision with root package name */
    public String f9952a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f9953b;

    /* renamed from: c, reason: collision with root package name */
    public Y2.n f9954c;

    static {
        f9950d = Logger.getLogger(f0.class.getName());
    }

    public f0() {
        this.f9952a = "unknown";
        this.f9953b = new LinkedHashSet();
        this.f9954c = Y2.n.f7477l;
    }

    public final synchronized void a(e0 r22) {
        monitor-enter(this);
        r22.getClass();     // Catch: Throwable -> L6
        this.f9953b.add(r22);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final e0 b(String r32) {
        if (r32 != null) goto L5;
        return null;
    L5:
        monitor-enter(this);
        Y2.n r02 = this.f9954c;     // Catch: Throwable -> L10
        monitor-exit(this);
        return (e0) r02.get(r32.toLowerCase(Locale.US));
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized void c() {
        monitor-enter(this);
        HashMap r02 = new HashMap();     // Catch: Throwable -> L13
        String r12 = "unknown";
        Iterator r22 = this.f9953b.iterator();     // Catch: Throwable -> L13
        char r32 = 0;
    L5:
        if (r22.hasNext() == false) goto L15;
        e0 r42 = (e0) r22.next();     // Catch: Throwable -> L13
        r42.getClass();     // Catch: Throwable -> L13
        if (((e0) r02.get("dns")) != null) goto L11;
        r02.put("dns", r42);     // Catch: Throwable -> L13
    L11:
        if (r32 >= 5) goto L5;
        r12 = "dns";
        r32 = 5;
        goto L5
    L15:
        this.f9954c = Y2.n.b(r02);     // Catch: Throwable -> L13
        this.f9952a = r12;     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }
}
