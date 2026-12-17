package Q5;

import L5.X;
import L5.Y;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public class u {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6000b = null;
    private volatile /* synthetic */ int _size$volatile;

    /* renamed from: a, reason: collision with root package name */
    public X[] f6001a;

    static {
        f6000b = AtomicIntegerFieldUpdater.newUpdater(u.class, "_size$volatile");
    }

    public final void a(X r52) {
        r52.e((Y) this);
        X[] r02 = this.f6001a;
        AtomicIntegerFieldUpdater r12 = f6000b;
        if (r02 != null) goto L6;
        r02 = new X[4];
        this.f6001a = r02;
    L8:
        int r22 = r12.get(this);
        r12.set(this, r22 + 1);
        r02[r22] = r52;
        r52.f3574b = r22;
        d(r22);
        return;
    L6:
        if (r12.get(this) < r02.length) goto L8;
        Object[] r03 = Arrays.copyOf(r02, r12.get(this) * 2);
        kotlin.jvm.internal.l.f(r03, "copyOf(...)");
        r02 = (X[]) r03;
        this.f6001a = r02;
        goto L8
    }

    public final void b(X r22) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (r22.c() == null) goto L7;
        c(r22.f3574b);     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
    }

    public final X c(int r9) {
        Object[] r02 = this.f6001a;
        kotlin.jvm.internal.l.d(r02);
        AtomicIntegerFieldUpdater r12 = f6000b;
        r12.set(this, r12.get(this) - 1);
        if (r9 >= r12.get(this)) goto L22;
        e(r9, r12.get(this));
        int r22 = (r9 - 1) / 2;
        if (r9 <= 0) goto L9;
        X r42 = r02[r9];
        kotlin.jvm.internal.l.d(r42);
        Object r52 = r02[r22];
        kotlin.jvm.internal.l.d(r52);
        if (r42.compareTo(r52) >= 0) goto L9;
        e(r9, r22);
        d(r22);
    L9:
        int r23 = r9 * 2;
        int r43 = r23 + 1;
        if (r43 >= r12.get(this)) goto L22;
        Object[] r53 = this.f6001a;
        kotlin.jvm.internal.l.d(r53);
        int r24 = r23 + 2;
        if (r24 >= r12.get(this)) goto L17;
        Comparable r6 = r53[r24];
        kotlin.jvm.internal.l.d(r6);
        Object r7 = r53[r43];
        kotlin.jvm.internal.l.d(r7);
        if (r6.compareTo(r7) >= 0) goto L17;
    L18:
        Comparable r44 = r53[r9];
        kotlin.jvm.internal.l.d(r44);
        Comparable r54 = r53[r24];
        kotlin.jvm.internal.l.d(r54);
        if (r44.compareTo(r54) <= 0) goto L22;
        e(r9, r24);
        r9 = r24;
    L17:
        r24 = r43;
    L22:
        X r92 = r02[r12.get(this)];
        kotlin.jvm.internal.l.d(r92);
        r92.e(null);
        r92.f3574b = -1;
        r02[r12.get(this)] = null;
        return r92;
    }

    public final void d(int r42) {
    L2:
        if (r42 <= 0) goto L3;
        X[] r02 = this.f6001a;
        kotlin.jvm.internal.l.d(r02);
        int r12 = (r42 - 1) / 2;
        X r22 = r02[r12];
        kotlin.jvm.internal.l.d(r22);
        X r03 = r02[r42];
        kotlin.jvm.internal.l.d(r03);
        if (r22.compareTo(r03) <= 0) goto L6;
        e(r42, r12);
        r42 = r12;
        goto L2
    L6:
        return;
    }

    public final void e(int r42, int r52) {
        X[] r02 = this.f6001a;
        kotlin.jvm.internal.l.d(r02);
        X r12 = r02[r52];
        kotlin.jvm.internal.l.d(r12);
        X r22 = r02[r42];
        kotlin.jvm.internal.l.d(r22);
        r02[r42] = r12;
        r02[r52] = r22;
        r12.f3574b = r42;
        r22.f3574b = r52;
    }
}
