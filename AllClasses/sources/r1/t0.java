package r1;

/* loaded from: classes.dex */
public abstract class t0 {
    public static int a(int r42) {
        int r02 = 0;
        int r22 = 1;
    L4:
        if (r22 > 256) goto L33;
        if ((r42 & r22) == 0) goto L32;
        if (r22 != 1) goto L9;
        int r32 = N0.h.x();
    L24:
        r02 = r02 | r32;
        goto L32
    L9:
        if (r22 != 2) goto L11;
        r32 = N0.h.C();
        goto L24
    L11:
        if (r22 != 4) goto L13;
        r32 = N0.h.D();
        goto L24
    L13:
        if (r22 != 8) goto L15;
        r32 = N0.h.b();
        goto L24
    L15:
        if (r22 != 16) goto L17;
        r32 = s0.a();
        goto L24
    L17:
        if (r22 != 32) goto L19;
        r32 = s0.e();
        goto L24
    L19:
        if (r22 != 64) goto L21;
        r32 = s0.h();
        goto L24
    L21:
        if (r22 != 128) goto L32;
        r32 = s0.j();
    L32:
        r22 = r22 << 1;
        goto L4
    L33:
        return r02;
    }
}
