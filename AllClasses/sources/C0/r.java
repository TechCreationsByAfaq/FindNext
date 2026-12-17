package c0;

import A.C0016j;
import B.O;
import B3.C0091p;
import S.C0464d;
import java.util.List;
import p5.AbstractC1545k;
import r.C1585C;

/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f9703a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Object f9704b = null;

    static {
        f9703a = new Object();
        f9704b = new Object();
    }

    public static final void a(int r32, int r42) {
        if (r32 < 0) goto L6;
        if (r32 >= r42) goto L6;
        return;
    L6:
        throw new IndexOutOfBoundsException("index (" + r32 + ") is out of bound of [0, " + r42 + ')');
    }

    public static final int b(int[] r42, int r52) {
        int r02 = r42.length - 1;
        int r12 = 0;
    L3:
        if (r12 > r02) goto L11;
        int r22 = (r12 + r02) >>> 1;
        int r32 = r42[r22];
        if (r52 > r32) goto L6;
        if (r52 >= r32) goto L9;
        r02 = r22 - 1;
        goto L3
    L9:
        return r22;
    L6:
        r12 = r22 + 1;
        goto L3
    L11:
        return -(r12 + 1);
    }

    public static AbstractC0782g c() {
        return (AbstractC0782g) m.f9688a.get();
    }

    public static AbstractC0782g d(AbstractC0782g r6) {
        if ((r6 instanceof C0774D) == false) goto L8;
        C0774D r02 = (C0774D) r6;
        if (r02.f9648t != C0464d.B()) goto L8;
        r02.f9646r = null;
        return r6;
    L8:
        if ((r6 instanceof C0775E) == false) goto L12;
        C0775E r03 = (C0775E) r6;
        if (r03.f9651h != C0464d.B()) goto L12;
        r03.g = null;
        return r6;
    L12:
        AbstractC0782g r62 = m.h(r6, null, false);
        r62.j();
        return r62;
    }

    public static Object e(B5.c r8, B5.a r9) {
        if (r8 == null) goto L4;
        AbstractC0782g r02 = (AbstractC0782g) m.f9688a.get();
        if ((r02 instanceof C0774D) == false) goto L16;
        C0774D r12 = (C0774D) r02;
        if (r12.f9648t != C0464d.B()) goto L16;
        B5.c r22 = r12.f9646r;
        B5.c r32 = r12.f9647s;
        B5.c r82 = m.l(r8, r22, true);     // Catch: Throwable -> L13
        ((C0774D) r02).f9646r = r82;     // Catch: Throwable -> L13
        B5.c r83 = m.b(null, r32);     // Catch: Throwable -> L13
        ((C0774D) r02).f9647s = r83;     // Catch: Throwable -> L13
        Object r84 = r9.invoke();     // Catch: Throwable -> L13
        r12.f9646r = r22;
        r12.f9647s = r32;
        return r84;
    L13:
        th = move-exception;
        r12.f9646r = r22;
        r12.f9647s = r32;
        throw th;
    L16:
        if (r02 == null) goto L25;
        if ((r02 instanceof C0778c) == true) goto L25;
        if (r8 == null) goto L22;
        AbstractC0782g r85 = r02.t(r8);
    L43:
        AbstractC0782g r03 = r85.j();     // Catch: Throwable -> L38
        Object r92 = r9.invoke();     // Catch: Throwable -> L35
        AbstractC0782g.p(r03);     // Catch: Throwable -> L38
        r85.c();
        return r92;
    L35:
        th = move-exception;
        AbstractC0782g.p(r03);     // Catch: Throwable -> L38
        throw th;     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        r85.c();
        throw th;
    L22:
        return r9.invoke();
    L25:
        if ((r02 instanceof C0778c) == false) goto L28;
        C0778c r04 = (C0778c) r02;
    L29:
        r85 = new C0774D(r04, r8, null, true, false);
        goto L43
    L28:
        r04 = null;
        goto L29
    L4:
        return r9.invoke();
    }

    public static C0091p f(C0016j r22) {
        O r02 = m.f9688a;
        m.f(l.f9686c);
        Object r03 = m.f9689b;
        monitor-enter(r03);
        m.g = AbstractC1545k.D0((List) m.g, r22);     // Catch: Throwable -> L8
        monitor-exit(r03);
        return new C0091p(r22);
    L8:
        th = move-exception;
        throw th;
    }

    public static void g(AbstractC0782g r12, AbstractC0782g r22, B5.c r32) {
        if (r12 == r22) goto L4;
        r22.getClass();
        AbstractC0782g.p(r12);
        r22.c();
        return;
    L4:
        if ((r12 instanceof C0774D) == false) goto L7;
        ((C0774D) r12).f9646r = r32;
        return;
    L7:
        if ((r12 instanceof C0775E) == false) goto L10;
        ((C0775E) r12).g = r32;
        return;
    L10:
        throw new IllegalStateException(("Non-transparent snapshot was reused: " + r12).toString());
    }

    public static void h() {
        Object r02 = m.f9689b;
        monitor-enter(r02);
        C1585C r12 = ((C0777b) m.f9695i.get()).f9658h;     // Catch: Throwable -> L10
        boolean r22 = false;
        if (r12 == null) goto L12;
        if (r12.h() != true) goto L12;
        r22 = true;
    L12:
        monitor-exit(r02);
        if (r22 == false) goto L20;
        m.a();
        return;
    L20:
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public static final void i() {
        throw new UnsupportedOperationException();
    }
}
