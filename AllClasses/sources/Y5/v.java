package Y5;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    public static final u f7589a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final int f7590b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicReference[] f7591c = null;

    static {
        int r7 = 0;
        f7589a = new u(new byte[0], 0, 0, false, false);
        int r02 = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f7590b = r02;
        AtomicReference[] r12 = new AtomicReference[r02];
    L3:
        if (r7 >= r02) goto L5;
        r12[r7] = new AtomicReference();
        r7 = r7 + 1;
        goto L3
    L5:
        f7591c = r12;
    }

    public static final void a(u r6) {
        kotlin.jvm.internal.l.g(r6, "segment");
        if (r6.f7588f != null) goto L23;
        if (r6.g != null) goto L23;
        if (r6.f7586d == false) goto L9;
        return;
    L9:
        AtomicReference r02 = f7591c[(int) (Thread.currentThread().getId() & (f7590b - 1))];
        u r12 = f7589a;
        u r22 = (u) r02.getAndSet(r12);
        if (r22 != r12) goto L13;
        return;
    L13:
        if (r22 == null) goto L15;
        int r32 = r22.f7585c;
    L17:
        if (r32 < 65536) goto L20;
        r02.set(r22);
        return;
    L20:
        r6.f7588f = r22;
        r6.f7584b = 0;
        r6.f7585c = r32 + 8192;
        r02.set(r6);
        return;
    L15:
        r32 = 0;
    L23:
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static final u b() {
        AtomicReference r02 = f7591c[(int) (Thread.currentThread().getId() & (f7590b - 1))];
        u r12 = f7589a;
        u r22 = (u) r02.getAndSet(r12);
        if (r22 != r12) goto L7;
        return new u();
    L7:
        if (r22 != null) goto L10;
        r02.set(null);
        return new u();
    L10:
        r02.set(r22.f7588f);
        r22.f7588f = null;
        r22.f7585c = 0;
        return r22;
    }
}
