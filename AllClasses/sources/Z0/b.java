package Z0;

import r.C1591I;
import s.AbstractC1670a;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final float[] f7597a = null;

    /* renamed from: b, reason: collision with root package name */
    public static volatile C1591I f7598b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object[] f7599c = null;

    static {
        f7597a = new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
        f7598b = new C1591I(0);
        Object[] r22 = new Object[0];
        f7599c = r22;
        monitor-enter(r22);
        f7598b.f((int) 115.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));     // Catch: Throwable -> L11
        f7598b.f((int) 130.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));     // Catch: Throwable -> L11
        f7598b.f((int) 150.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));     // Catch: Throwable -> L11
        f7598b.f((int) 180.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));     // Catch: Throwable -> L11
        f7598b.f((int) 200.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));     // Catch: Throwable -> L11
        monitor-exit(r22);
        if (((f7598b.f15008a[0] / 100.0f) - 0.01f) <= 1.03f) goto L10;
        return;
    L10:
        throw new IllegalStateException("You should only apply non-linear scaling to font scales > 1");
    L11:
        th = move-exception;
        throw th;
    }

    public static a a(float r10) {
        int r02 = 0;
        if (r10 < 1.03f) goto L27;
        int r42 = (int) (r10 * 100.0f);
        a r22 = (a) f7598b.d(r42);
        if (r22 == null) goto L7;
        return r22;
    L7:
        C1591I r23 = f7598b;
        int r24 = AbstractC1670a.a(r23.f15010c, r42, r23.f15008a);
        if (r24 >= 0) goto L10;
        int r25 = -(r24 + 1);
        int r43 = r25 - 1;
        if (r25 < f7598b.f15010c) goto L14;
        c r26 = new c(new float[]{1.0f}, new float[]{r10});
        b(r10, r26);
        return r26;
    L14:
        float[] r52 = f7597a;
        if (r43 >= 0) goto L17;
        a r44 = new c(r52, r52);
        float r7 = 1.0f;
    L18:
        float r8 = f7598b.f15008a[r25] / 100.0f;
        if (r7 != r8) goto L21;
        float r32 = 0.0f;
    L22:
        float r33 = (Math.max(0.0f, Math.min(1.0f, r32)) * 1.0f) + 0.0f;
        a r27 = (a) f7598b.f15009b[r25];
        float[] r72 = new float[9];
    L23:
        if (r02 >= 9) goto L25;
        float r82 = r52[r02];
        float r9 = r44.b(r82);
        r72[r02] = ((r27.b(r82) - r9) * r33) + r9;
        r02 = r02 + 1;
        goto L23
    L25:
        c r28 = new c(r52, r72);
        b(r10, r28);
        return r28;
    L21:
        r32 = (r10 - r7) / (r8 - r7);
        goto L22
    L17:
        r7 = f7598b.f15008a[r43] / 100.0f;
        r44 = (a) f7598b.f15009b[r43];
        goto L18
    L10:
        return (a) f7598b.f15009b[r24];
    L27:
        return null;
    }

    public static void b(float r32, c r42) {
        Object[] r02 = f7599c;
        monitor-enter(r02);
        C1591I r12 = f7598b.b();     // Catch: Throwable -> L7
        r12.f((int) (r32 * 100.0f), r42);     // Catch: Throwable -> L7
        f7598b = r12;     // Catch: Throwable -> L7
        monitor-exit(r02);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
