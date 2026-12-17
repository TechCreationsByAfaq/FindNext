package w3;

import java.math.RoundingMode;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    public static final byte[][] f16364c = null;

    /* renamed from: a, reason: collision with root package name */
    public byte[] f16365a;

    /* renamed from: b, reason: collision with root package name */
    public int f16366b;

    static {
        f16364c = new byte[][]{new byte[]{0, 0}, new byte[]{-128, 0}, new byte[]{-64, 0}, new byte[]{-32, 0}, new byte[]{-16, 0}, new byte[]{-8, 0}, new byte[]{-4, 0}, new byte[]{-2, 0}, new byte[]{-1, 0}, new byte[]{-1, -128}, new byte[]{-1, -64}};
    }

    public final void a(int r32) {
        int r33 = r32 + this.f16366b;
        byte[] r02 = this.f16365a;
        if (r33 > r02.length) goto L5;
        return;
    L5:
        int r12 = r02.length * 2;
        if (r12 < r33) goto L9;
        r33 = r12;
    L9:
        this.f16365a = Arrays.copyOf(r02, r33);
    }

    public final void b(byte r32) {
        if (r32 != 0) goto L5;
        d((byte) 0);
        d((byte) -1);
        return;
    L5:
        if (r32 != (-1)) goto L7;
        d((byte) -1);
        d((byte) 0);
        return;
    L7:
        d(r32);
    }

    public final void c(byte r32) {
        if (r32 != 0) goto L5;
        e((byte) 0);
        e((byte) -1);
        return;
    L5:
        if (r32 != (-1)) goto L7;
        e((byte) -1);
        e((byte) 0);
        return;
    L7:
        e(r32);
    }

    public final void d(byte r42) {
        a(1);
        byte[] r02 = this.f16365a;
        int r12 = this.f16366b;
        this.f16366b = r12 + 1;
        r02[r12] = r42;
    }

    public final void e(byte r42) {
        a(1);
        byte[] r02 = this.f16365a;
        int r12 = this.f16366b;
        this.f16366b = r12 + 1;
        r02[r12] = (byte) (~r42);
    }

    public final void f(long r12) {
        if (r12 >= 0) goto L5;
        long r7 = ~r12;
    L6:
        byte[][] r10 = f16364c;
        if (r7 >= 64) goto L11;
        a(1);
        byte[] r02 = this.f16365a;
        int r13 = this.f16366b;
        this.f16366b = r13 + 1;
        r02[r13] = (byte) (r12 ^ r10[1][0]);
        return;
    L11:
        if (r7 >= 0) goto L13;
        r7 = ~r7;
    L13:
        int r42 = u4.c.m(65 - Long.numberOfLeadingZeros(r7), 7, RoundingMode.UP);
        a(r42);
        if (r42 < 2) goto L31;
        if (r12 >= 0) goto L17;
        byte r52 = -1;
    L18:
        int r6 = this.f16366b;
        if (r42 != 10) goto L22;
        int r14 = 2 + r6;
        byte[] r72 = this.f16365a;
        r72[r6] = r52;
        r72[r6 + 1] = r52;
    L25:
        int r53 = (r42 - 1) + r6;
    L26:
        if (r53 < r14) goto L28;
        this.f16365a[r53] = (byte) (255 & r12);
        r12 = r12 >> 8;
        r53 = r53 - 1;
        goto L26
    L28:
        byte[] r122 = this.f16365a;
        int r132 = this.f16366b;
        byte r03 = r122[r132];
        byte[] r15 = r10[r42];
        r122[r132] = (byte) (r03 ^ r15[0]);
        int r04 = r132 + 1;
        r122[r04] = (byte) (r15[1] ^ r122[r04]);
        this.f16366b = r132 + r42;
        return;
    L22:
        if (r42 != 9) goto L24;
        r14 = r6 + 1;
        this.f16365a[r6] = r52;
        goto L25
    L24:
        r14 = r6;
        goto L25
    L17:
        r52 = 0;
        goto L18
    L31:
        throw new AssertionError(String.format("Invalid length (%d) returned by signedNumLength", new Object[]{Integer.valueOf(r42)}));
    L5:
        r7 = r12;
        goto L6
    }
}
