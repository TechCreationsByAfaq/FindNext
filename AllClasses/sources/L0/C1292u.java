package l0;

import A.AbstractC0028w;
import m0.AbstractC1336c;
import m0.AbstractC1341h;
import m0.AbstractC1343j;
import m0.C1337d;
import m0.C1340g;
import r.C1609r;

/* renamed from: l0.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1292u {

    /* renamed from: b, reason: collision with root package name */
    public static final long f13066b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static final long f13067c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static final long f13068d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static final long f13069e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static final long f13070f = 0;
    public static final long g = 0;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f13071h = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f13072a;

    static {
        f13066b = M.d(4278190080L);
        M.d(4282664004L);
        M.d(4287137928L);
        M.d(4291611852L);
        f13067c = M.d(4294967295L);
        f13068d = M.d(4294901760L);
        M.d(4278255360L);
        f13069e = M.d(4278190335L);
        M.d(4294967040L);
        M.d(4278255615L);
        M.d(4294902015L);
        f13070f = M.c(0);
        g = M.b(0.0f, 0.0f, 0.0f, 0.0f, C1337d.f13346s);
    }

    public /* synthetic */ C1292u(long r12) {
        this.f13072a = r12;
    }

    public static final long a(long r42, AbstractC1336c r6) {
        AbstractC1336c r02 = f(r42);
        int r12 = r02.f13329c;
        int r22 = r6.f13329c;
        if ((r12 | r22) >= 0) goto L5;
        C1340g r62 = AbstractC1343j.e(r02, r6);
    L10:
        return r62.a(r42);
    L5:
        C1609r r32 = AbstractC1341h.f13355a;
        int r13 = r12 | (r22 << 6);
        Object r23 = r32.f(r13);
        if (r23 != null) goto L8;
        r23 = AbstractC1343j.e(r02, r6);
        r32.i(r13, r23);
    L8:
        r62 = (C1340g) r23;
        goto L10
    }

    public static long b(float r32, long r42) {
        return M.b(h(r42), g(r42), e(r42), r32, f(r42));
    }

    public static final boolean c(long r02, long r22) {
        if (r02 != r22) goto L5;
        return true;
    L5:
        return false;
    }

    public static final float d(long r42) {
        if ((63 & r42) != 0) goto L6;
        float r43 = (float) T3.A.J((r42 >>> 56) & 255);
        float r52 = 255.0f;
    L7:
        return r43 / r52;
    L6:
        r43 = (float) T3.A.J((r42 >>> 6) & 1023);
        r52 = 1023.0f;
        goto L7
    }

    public static final float e(long r52) {
        if ((63 & r52) == 0) goto L22;
        short r53 = (short) ((r52 >>> 16) & 65535);
        int r12 = Short.MIN_VALUE & r53;
        int r6 = ((65535 & r53) >>> 10) & 31;
        int r54 = r53 & 1023;
        if (r6 != 0) goto L13;
        if (r54 == 0) goto L12;
        float r55 = Float.intBitsToFloat(r54 + 1056964608) - B.f12986a;
        if (r12 != 0) goto L23;
        return r55;
    L23:
        return -r55;
    L12:
        int r56 = 0;
        int r62 = 0;
    L21:
        return Float.intBitsToFloat(((r56 << 23) | (r12 << 16)) | r62);
    L13:
        int r57 = r54 << 13;
        if (r6 != 31) goto L19;
        int r63 = 255;
        if (r57 == 0) goto L18;
        r57 = r57 | 4194304;
    L18:
        int r42 = r63;
        r62 = r57;
        r56 = r42;
        goto L21
    L19:
        r63 = r6 + 112;
        goto L18
    L22:
        return ((float) T3.A.J((r52 >>> 32) & 255)) / 255.0f;
    }

    public static final AbstractC1336c f(long r22) {
        float[] r02 = C1337d.f13330a;
        AbstractC1336c[] r32 = C1337d.f13348u;
        return r32[(int) (r22 & 63)];
    }

    public static final float g(long r52) {
        if ((63 & r52) == 0) goto L22;
        short r53 = (short) ((r52 >>> 32) & 65535);
        int r02 = Short.MIN_VALUE & r53;
        int r6 = ((65535 & r53) >>> 10) & 31;
        int r54 = r53 & 1023;
        if (r6 != 0) goto L13;
        if (r54 == 0) goto L12;
        float r55 = Float.intBitsToFloat(r54 + 1056964608) - B.f12986a;
        if (r02 != 0) goto L23;
        return r55;
    L23:
        return -r55;
    L12:
        int r56 = 0;
        int r62 = 0;
    L21:
        return Float.intBitsToFloat(((r56 << 23) | (r02 << 16)) | r62);
    L13:
        int r57 = r54 << 13;
        if (r6 != 31) goto L19;
        int r63 = 255;
        if (r57 == 0) goto L18;
        r57 = r57 | 4194304;
    L18:
        int r42 = r63;
        r62 = r57;
        r56 = r42;
        goto L21
    L19:
        r63 = r6 + 112;
        goto L18
    L22:
        return ((float) T3.A.J((r52 >>> 40) & 255)) / 255.0f;
    }

    public static final float h(long r52) {
        if ((63 & r52) == 0) goto L22;
        short r53 = (short) ((r52 >>> 48) & 65535);
        int r02 = Short.MIN_VALUE & r53;
        int r6 = ((65535 & r53) >>> 10) & 31;
        int r54 = r53 & 1023;
        if (r6 != 0) goto L13;
        if (r54 == 0) goto L12;
        float r55 = Float.intBitsToFloat(r54 + 1056964608) - B.f12986a;
        if (r02 != 0) goto L23;
        return r55;
    L23:
        return -r55;
    L12:
        int r56 = 0;
        int r62 = 0;
    L21:
        return Float.intBitsToFloat(((r56 << 23) | (r02 << 16)) | r62);
    L13:
        int r57 = r54 << 13;
        if (r6 != 31) goto L19;
        int r63 = 255;
        if (r57 == 0) goto L18;
        r57 = r57 | 4194304;
    L18:
        int r42 = r63;
        r62 = r57;
        r56 = r42;
        goto L21
    L19:
        r63 = r6 + 112;
        goto L18
    L22:
        return ((float) T3.A.J((r52 >>> 48) & 255)) / 255.0f;
    }

    public static int i(long r22) {
        return (int) (r22 ^ (r22 >>> 32));
    }

    public static String j(long r32) {
        StringBuilder r02 = new StringBuilder("Color(");
        r02.append(h(r32));
        r02.append(", ");
        r02.append(g(r32));
        r02.append(", ");
        r02.append(e(r32));
        r02.append(", ");
        r02.append(d(r32));
        r02.append(", ");
        return AbstractC0028w.q(r02, f(r32).f13327a, ')');
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof C1292u) == false) goto L10;
        long r22 = ((C1292u) r7).f13072a;
        if (this.f13072a != r22) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return i(this.f13072a);
    }

    public final String toString() {
        return j(this.f13072a);
    }
}
