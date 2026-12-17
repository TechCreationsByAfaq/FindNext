package c5;

import e5.C1070p1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import l5.C1333y;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: c, reason: collision with root package name */
    public static final Logger f9901c = null;

    /* renamed from: d, reason: collision with root package name */
    public static O f9902d;

    /* renamed from: e, reason: collision with root package name */
    public static final List f9903e = null;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f9904a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f9905b;

    static {
        Logger r02 = Logger.getLogger(O.class.getName());
        f9901c = r02;
        ArrayList r12 = new ArrayList();
        boolean r32 = C1070p1.f11756a;     // Catch: ClassNotFoundException -> L5
        r12.add(C1070p1.class);     // Catch: ClassNotFoundException -> L5
    L13:
        r12.add(C1333y.class);     // Catch: ClassNotFoundException -> L9
    L11:
        f9903e = Collections.unmodifiableList(r12);
        return;
    L9:
        e = move-exception;
        r02.log(Level.FINE, "Unable to find round-robin LoadBalancer", e);
    L5:
        e = move-exception;
        r02.log(Level.WARNING, "Unable to find pick-first LoadBalancer", e);
        goto L13
    }

    public O() {
        this.f9904a = new LinkedHashSet();
        this.f9905b = new LinkedHashMap();
    }

    public static synchronized O b() {
        monitor-enter(O.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (f9902d != null) goto L13;
        List r12 = AbstractC0834w.f(N.class, f9903e, N.class.getClassLoader(), new C0820h(6));     // Catch: Throwable -> L10
        f9902d = new O();     // Catch: Throwable -> L10
        Iterator r13 = r12.iterator();     // Catch: Throwable -> L10
    L8:
        if (r13.hasNext() == false) goto L12;
        N r22 = (N) r13.next();     // Catch: Throwable -> L10
        f9901c.fine("Service loader found " + r22);     // Catch: Throwable -> L10
        f9902d.a(r22);     // Catch: Throwable -> L10
        goto L8
    L12:
        f9902d.d();     // Catch: Throwable -> L10
    L13:
        O r14 = f9902d;     // Catch: Throwable -> L10
        monitor-exit(O.class);
        return r14;
    }

    public final synchronized void a(N r22) {
        monitor-enter(this);
        r22.getClass();     // Catch: Throwable -> L6
        this.f9904a.add(r22);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized N c(String r32) {
        monitor-enter(this);
        LinkedHashMap r02 = this.f9905b;     // Catch: Throwable -> L6
        v0.c.t(r32, "policy");     // Catch: Throwable -> L6
        N r33 = (N) r02.get(r32);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r33;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void d() {
        monitor-enter(this);
        this.f9905b.clear();     // Catch: Throwable -> L11
        Iterator r02 = this.f9904a.iterator();     // Catch: Throwable -> L11
    L4:
        if (r02.hasNext() == false) goto L13;
        N r12 = (N) r02.next();     // Catch: Throwable -> L11
        String r22 = r12.a();     // Catch: Throwable -> L11
        if (((N) this.f9905b.get(r22)) != null) goto L4;
        this.f9905b.put(r22, r12);     // Catch: Throwable -> L11
        goto L4
    L13:
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
