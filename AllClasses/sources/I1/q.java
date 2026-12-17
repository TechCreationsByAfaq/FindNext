package I1;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.A;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2960a;

    /* renamed from: b, reason: collision with root package name */
    public int f2961b;

    /* renamed from: c, reason: collision with root package name */
    public int f2962c;

    /* renamed from: d, reason: collision with root package name */
    public int f2963d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f2964e;

    /* renamed from: f, reason: collision with root package name */
    public Object f2965f;
    public Object g;

    public q() {
        this.f2960a = 1;
        this.f2964e = new D3.f(7);
        this.f2965f = new HashMap(0, 0.75f);
        this.g = new LinkedHashSet();
    }

    public Object a(Object r42) {
        D3.f r02 = (D3.f) this.f2964e;
        monitor-enter(r02);
        Object r12 = ((HashMap) this.f2965f).get(r42);     // Catch: Throwable -> L9
        if (r12 == null) goto L11;
        ((LinkedHashSet) this.g).remove(r42);     // Catch: Throwable -> L9
        ((LinkedHashSet) this.g).add(r42);     // Catch: Throwable -> L9
        this.f2962c++;
        monitor-exit(r02);
        return r12;
    L11:
        this.f2963d++;
        monitor-exit(r02);
        return null;
    L9:
        th = move-exception;
        throw th;
    }

    public Object b(Object r32, Object r42) {
        if (r32 == null) goto L20;
        D3.f r02 = (D3.f) this.f2964e;
        monitor-enter(r02);
        this.f2961b = f() + 1;     // Catch: Throwable -> L8
        Object r43 = ((HashMap) this.f2965f).put(r32, r42);     // Catch: Throwable -> L8
        if (r43 == null) goto L11;
        this.f2961b = f() - 1;     // Catch: Throwable -> L8
    L11:
        if (((LinkedHashSet) this.g).contains(r32) == false) goto L13;
        ((LinkedHashSet) this.g).remove(r32);     // Catch: Throwable -> L8
    L13:
        ((LinkedHashSet) this.g).add(r32);     // Catch: Throwable -> L8
        monitor-exit(r02);
        g();
        return r43;
    L8:
        th = move-exception;
        throw th;
    L20:
        throw null;
    }

    public Object c(Object r42) {
        D3.f r02 = (D3.f) this.f2964e;
        monitor-enter(r02);
        Object r12 = ((HashMap) this.f2965f).remove(r42);     // Catch: Throwable -> L8
        ((LinkedHashSet) this.g).remove(r42);     // Catch: Throwable -> L8
        if (r12 == null) goto L10;
        this.f2961b = f() - 1;     // Catch: Throwable -> L8
    L10:
        monitor-exit(r02);
        return r12;
    L8:
        th = move-exception;
        throw th;
    }

    public void d() {
        this.f2961b = 1;
        this.f2965f = (t) this.f2964e;
        this.f2963d = 0;
    }

    public boolean e() {
        J1.a r02 = ((t) this.f2965f).f2979b.c();
        int r12 = r02.a(6);
        if (r12 == 0) goto L8;
        if (((ByteBuffer) r02.f3110d).get(r12 + r02.f3107a) == 0) goto L8;
        return true;
    L8:
        if (this.f2962c != 65039) goto L10;
        return true;
    L10:
        return false;
    }

    public int f() {
        D3.f r02 = (D3.f) this.f2964e;
        monitor-enter(r02);
        int r12 = this.f2961b;     // Catch: Throwable -> L7
        monitor-exit(r02);
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public void g() {
    L2:
        D3.f r02 = (D3.f) this.f2964e;
        monitor-enter(r02);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (f() < 0) goto L31;
        if (((HashMap) this.f2965f).isEmpty() == false) goto L14;
        if (f() != 0) goto L31;
    L14:
        if (((HashMap) this.f2965f).isEmpty() != ((LinkedHashSet) this.g).isEmpty()) goto L31;
        if (f() > 16) goto L18;
    L24:
        Object r12 = null;
        Object r22 = null;
    L25:
        monitor-exit(r02);
        if (r12 != null) goto L29;
        if (r22 != null) goto L29;
        return;
    L29:
        kotlin.jvm.internal.l.d(r12);
        kotlin.jvm.internal.l.d(r22);
        goto L2
    L18:
        if (((HashMap) this.f2965f).isEmpty() == true) goto L24;
        r12 = AbstractC1545k.t0((LinkedHashSet) this.g);     // Catch: Throwable -> L11
        r22 = ((HashMap) this.f2965f).get(r12);     // Catch: Throwable -> L11
        if (r22 == null) goto L23;
        A.c((HashMap) this.f2965f).remove(r12);     // Catch: Throwable -> L11
        LinkedHashSet r32 = (LinkedHashSet) this.g;     // Catch: Throwable -> L11
        A.a(r32);     // Catch: Throwable -> L11
        r32.remove(r12);     // Catch: Throwable -> L11
        int r33 = f();     // Catch: Throwable -> L11
        kotlin.jvm.internal.l.d(r12);     // Catch: Throwable -> L11
        this.f2961b = r33 - 1;     // Catch: Throwable -> L11
        goto L25
    L23:
        throw new IllegalStateException("inconsistent state");     // Catch: Throwable -> L11
    L31:
        throw new IllegalStateException("map/keySet size inconsistency");     // Catch: Throwable -> L11
    }

    public String toString() {
        switch(this.f2960a) {
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        D3.f r12 = (D3.f) this.f2964e;
        monitor-enter(r12);
        int r22 = this.f2962c;     // Catch: Throwable -> L11
        int r32 = this.f2963d + r22;     // Catch: Throwable -> L11
        if (r32 == 0) goto L13;
        int r23 = (r22 * 100) / r32;     // Catch: Throwable -> L11
    L14:
        String r02 = "LruCache[maxSize=16,hits=" + this.f2962c + ",misses=" + this.f2963d + ",hitRate=" + r23 + "%]";     // Catch: Throwable -> L11
        monitor-exit(r12);
        return r02;
    L13:
        r23 = 0;
    L11:
        th = move-exception;
        throw th;
    L5:
        return super.toString();
    }

    public q(t r22) {
        this.f2960a = 0;
        this.f2961b = 1;
        this.f2964e = r22;
        this.f2965f = r22;
    }
}
