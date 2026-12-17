package Z2;

import d4.AbstractC0984a;
import java.math.RoundingMode;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f7611a;

    /* renamed from: b, reason: collision with root package name */
    public final char[] f7612b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7613c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7614d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7615e;

    /* renamed from: f, reason: collision with root package name */
    public final int f7616f;
    public final byte[] g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f7617h;

    public a(String r9, char[] r10) {
        int r02 = 0;
        byte[] r32 = new byte[128];
        Arrays.fill(r32, (byte) -1);
        int r52 = 0;
    L4:
        if (r52 >= r10.length) goto L20;
        char r6 = r10[r52];
        if (r6 >= 128) goto L8;
        boolean r7 = true;
    L9:
        if (r7 == false) goto L19;
        if (r32[r6] != (-1)) goto L13;
        boolean r72 = true;
    L14:
        if (r72 == false) goto L17;
        r32[r6] = (byte) r52;
        r52 = r52 + 1;
        goto L4
    L17:
        throw new IllegalArgumentException(D5.b.F("Duplicate character: %s", new Object[]{Character.valueOf(r6)}));
    L13:
        r72 = false;
        goto L14
    L19:
        throw new IllegalArgumentException(D5.b.F("Non-ASCII character: %s", new Object[]{Character.valueOf(r6)}));
    L8:
        r7 = false;
        goto L9
    L20:
        this.f7611a = r9;
        this.f7612b = r10;
        int r92 = AbstractC0984a.J(r10.length, RoundingMode.UNNECESSARY);     // Catch: ArithmeticException -> L28
        this.f7614d = r92;     // Catch: ArithmeticException -> L28
        int r22 = Integer.numberOfTrailingZeros(r92);
        int r42 = 1 << (3 - r22);
        this.f7615e = r42;
        this.f7616f = r92 >> r22;
        this.f7613c = r10.length - 1;
        this.g = r32;
        boolean[] r93 = new boolean[r42];
    L24:
        if (r02 >= this.f7616f) goto L26;
        r93[AbstractC0984a.B(r02 * 8, this.f7614d, RoundingMode.CEILING)] = true;
        r02 = r02 + 1;
        goto L24
    L26:
        this.f7617h = r93;
        return;
    L28:
        e = move-exception;
        throw new IllegalArgumentException("Illegal alphabet length " + r10.length, e);
    }

    public final int a(char r52) {
        if (r52 > 127) goto L16;
        byte r22 = this.g[r52];
        if (r22 == (-1)) goto L7;
        return r22;
    L7:
        if (r52 <= ' ') goto L13;
        if (r52 == 127) goto L13;
        throw new d("Unrecognized character: " + r52);
    L13:
        throw new d("Unrecognized character: 0x" + Integer.toHexString(r52));
    L16:
        throw new d("Unrecognized character: 0x" + Integer.toHexString(r52));
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof a) == false) goto L6;
        a r23 = (a) r22;
        r23.getClass();
        return Arrays.equals(this.f7612b, r23.f7612b);
    L6:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7612b) + 1237;
    }

    public final String toString() {
        return this.f7611a;
    }
}
