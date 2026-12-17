package P5;

import java.util.Arrays;
import o5.C1514n;
import s5.InterfaceC1690d;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public d[] f5603a;

    /* renamed from: b, reason: collision with root package name */
    public int f5604b;

    /* renamed from: c, reason: collision with root package name */
    public int f5605c;

    /* renamed from: d, reason: collision with root package name */
    public y f5606d;

    public final d a() {
        monitor-enter(this);
        d[] r02 = this.f5603a;     // Catch: Throwable -> L6
        if (r02 != null) goto L9;
        r02 = d();     // Catch: Throwable -> L6
        this.f5603a = r02;     // Catch: Throwable -> L6
    L11:
        int r12 = this.f5605c;     // Catch: Throwable -> L6
    L12:
        d r22 = r02[r12];     // Catch: Throwable -> L6
        if (r22 != null) goto L15;
        r22 = c();     // Catch: Throwable -> L6
        r02[r12] = r22;     // Catch: Throwable -> L6
    L15:
        r12 = r12 + 1;     // Catch: Throwable -> L6
        if (r12 < r02.length) goto L19;
        r12 = 0;
    L19:
        if (r22.a(this) == false) goto L12;
        this.f5605c = r12;     // Catch: Throwable -> L6
        this.f5604b++;
        y r03 = this.f5606d;     // Catch: Throwable -> L6
        monitor-exit(this);
        if (r03 == null) goto L24;
        r03.x(1);
    L24:
        return r22;
    L9:
        if (this.f5604b < r02.length) goto L11;
        Object[] r04 = Arrays.copyOf(r02, r02.length * 2);     // Catch: Throwable -> L6
        kotlin.jvm.internal.l.f(r04, "copyOf(...)");     // Catch: Throwable -> L6
        this.f5603a = (d[]) r04;     // Catch: Throwable -> L6
        r02 = (d[]) r04;     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public abstract d c();

    public abstract d[] d();

    public final void e(d r7) {
        monitor-enter(this);
        int r02 = this.f5604b - 1;
        this.f5604b = r02;     // Catch: Throwable -> L6
        y r22 = this.f5606d;     // Catch: Throwable -> L6
        int r32 = 0;
        if (r02 != 0) goto L8;
        this.f5605c = 0;     // Catch: Throwable -> L6
    L8:
        kotlin.jvm.internal.l.e(r7, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");     // Catch: Throwable -> L6
        InterfaceC1690d[] r72 = r7.b(this);     // Catch: Throwable -> L6
        monitor-exit(this);
        int r03 = r72.length;
    L11:
        if (r32 >= r03) goto L16;
        InterfaceC1690d r42 = r72[r32];
        if (r42 == null) goto L15;
        r42.resumeWith(C1514n.f14137a);
    L15:
        r32 = r32 + 1;
        goto L11
    L16:
        if (r22 == null) goto L26;
        r22.x(-1);
        return;
    L26:
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final y f() {
        monitor-enter(this);
        y r02 = this.f5606d;     // Catch: Throwable -> L7
        if (r02 != null) goto L9;
        int r12 = this.f5604b;     // Catch: Throwable -> L7
        r02 = new y(1, com.google.android.gms.common.api.f.API_PRIORITY_OTHER, N5.a.f4296b);     // Catch: Throwable -> L7
        r02.n(Integer.valueOf(r12));     // Catch: Throwable -> L7
        this.f5606d = r02;     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return r02;
    L7:
        th = move-exception;
        throw th;
    }
}
