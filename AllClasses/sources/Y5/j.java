package Y5;

import java.io.Serializable;
import java.security.MessageDigest;
import java.util.Arrays;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public class j implements Serializable, Comparable {

    /* renamed from: d, reason: collision with root package name */
    public static final j f7556d = null;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f7557a;

    /* renamed from: b, reason: collision with root package name */
    public transient int f7558b;

    /* renamed from: c, reason: collision with root package name */
    public transient String f7559c;

    static {
        f7556d = new j(new byte[0]);
    }

    public j(byte[] r22) {
        kotlin.jvm.internal.l.g(r22, "data");
        this.f7557a = r22;
    }

    public static final j g(byte... r22) {
        kotlin.jvm.internal.l.g(r22, "data");
        byte[] r23 = Arrays.copyOf(r22, r22.length);
        kotlin.jvm.internal.l.f(r23, "copyOf(this, size)");
        return new j(r23);
    }

    public String a() {
        byte[] r02 = AbstractC0550a.f7533a;
        byte[] r12 = this.f7557a;
        kotlin.jvm.internal.l.g(r12, "<this>");
        kotlin.jvm.internal.l.g(r02, "map");
        byte[] r22 = new byte[((r12.length + 2) / 3) * 4];
        int r42 = r12.length - (r12.length % 3);
        int r52 = 0;
        int r6 = 0;
    L3:
        if (r52 >= r42) goto L5;
        byte r8 = r12[r52];
        int r9 = r52 + 2;
        byte r7 = r12[r52 + 1];
        r52 = r52 + 3;
        byte r92 = r12[r9];
        r22[r6] = r02[(r8 & 255) >> 2];
        r22[r6 + 1] = r02[((r8 & 3) << 4) | ((r7 & 255) >> 4)];
        int r82 = r6 + 3;
        r22[r6 + 2] = r02[((r7 & 15) << 2) | ((r92 & 255) >> 6)];
        r6 = r6 + 4;
        r22[r82] = r02[r92 & 63];
        goto L3
    L5:
        int r72 = r12.length - r42;
        if (r72 == 1) goto L10;
        if (r72 != 2) goto L12;
        int r43 = r52 + 1;
        byte r53 = r12[r52];
        byte r13 = r12[r43];
        r22[r6] = r02[(r53 & 255) >> 2];
        r22[r6 + 1] = r02[((r53 & 3) << 4) | ((r13 & 255) >> 4)];
        r22[r6 + 2] = r02[(r13 & 15) << 2];
        r22[r6 + 3] = 61;
    L12:
        return new String(r22, K5.a.f3495a);
    L10:
        byte r14 = r12[r52];
        r22[r6] = r02[(r14 & 255) >> 2];
        r22[r6 + 1] = r02[(r14 & 3) << 4];
        r22[r6 + 2] = 61;
        r22[r6 + 3] = 61;
        goto L12
    }

    public j b(String r42) {
        MessageDigest r43 = MessageDigest.getInstance(r42);
        int r02 = c();
        r43.update(this.f7557a, 0, r02);
        byte[] r44 = r43.digest();
        kotlin.jvm.internal.l.f(r44, "digestBytes");
        return new j(r44);
    }

    public int c() {
        return this.f7557a.length;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object r10) {
        j r102 = (j) r10;
        kotlin.jvm.internal.l.g(r102, "other");
        int r02 = c();
        int r12 = r102.c();
        int r22 = Math.min(r02, r12);
        int r42 = 0;
    L4:
        if (r42 >= r22) goto L11;
        int r7 = f(r42) & 255;
        int r8 = r102.f(r42) & 255;
        if (r7 != r8) goto L8;
        r42 = r42 + 1;
        goto L4
    L8:
        if (r7 >= r8) goto L18;
    L15:
        return -1;
    L18:
        return 1;
    L11:
        if (r02 == r12) goto L19;
        if (r02 >= r12) goto L18;
    L19:
        return 0;
    }

    public String d() {
        byte[] r02 = this.f7557a;
        char[] r12 = new char[r02.length * 2];
        int r22 = r02.length;
        int r32 = 0;
        int r42 = 0;
    L3:
        if (r32 >= r22) goto L6;
        byte r52 = r02[r32];
        int r6 = r42 + 1;
        char[] r7 = Z5.b.f7625a;
        r12[r42] = r7[(r52 >> 4) & 15];
        r42 = r42 + 2;
        r12[r6] = r7[r52 & 15];
        r32 = r32 + 1;
        goto L3
    L6:
        return new String(r12);
    }

    public byte[] e() {
        return this.f7557a;
    }

    public boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof j) == false) goto L13;
        j r62 = (j) r6;
        int r12 = r62.c();
        byte[] r32 = this.f7557a;
        if (r12 != r32.length) goto L13;
        if (r62.i(0, r32, 0, r32.length) == false) goto L13;
        return true;
    L13:
        return false;
    }

    public byte f(int r22) {
        return this.f7557a[r22];
    }

    public boolean h(int r32, j r42) {
        kotlin.jvm.internal.l.g(r42, "other");
        return r42.i(0, this.f7557a, 0, r32);
    }

    public int hashCode() {
        int r02 = this.f7558b;
        if (r02 != 0) goto L7;
        int r03 = Arrays.hashCode(this.f7557a);
        this.f7558b = r03;
        return r03;
    L7:
        return r02;
    }

    public boolean i(int r32, byte[] r42, int r52, int r6) {
        kotlin.jvm.internal.l.g(r42, "other");
        if (r32 < 0) goto L12;
        byte[] r02 = this.f7557a;
        if (r32 > (r02.length - r6)) goto L12;
        if (r52 < 0) goto L12;
        if (r52 > (r42.length - r6)) goto L12;
        if (AbstractC0551b.a(r02, r32, r42, r52, r6) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public j j() {
        int r02 = 0;
    L3:
        byte[] r12 = this.f7557a;
        if (r02 >= r12.length) goto L22;
        byte r22 = r12[r02];
        if (r22 < 65) goto L20;
        if (r22 > 90) goto L20;
        byte[] r13 = Arrays.copyOf(r12, r12.length);
        kotlin.jvm.internal.l.f(r13, "copyOf(this, size)");
        int r52 = r02 + 1;
        r13[r02] = (byte) (r22 + 32);
    L12:
        if (r52 >= r13.length) goto L31;
        byte r03 = r13[r52];
        if (r03 < 65) goto L18;
        if (r03 > 90) goto L18;
        r13[r52] = (byte) (r03 + 32);
    L18:
        r52 = r52 + 1;
        goto L12
    L31:
        return new j(r13);
    L20:
        r02 = r02 + 1;
        goto L3
    L22:
        return this;
    }

    public byte[] k() {
        byte[] r02 = this.f7557a;
        byte[] r03 = Arrays.copyOf(r02, r02.length);
        kotlin.jvm.internal.l.f(r03, "copyOf(this, size)");
        return r03;
    }

    public final String l() {
        String r02 = this.f7559c;
        if (r02 != null) goto L6;
        byte[] r03 = e();
        kotlin.jvm.internal.l.g(r03, "<this>");
        String r12 = new String(r03, K5.a.f3495a);
        this.f7559c = r12;
        return r12;
    L6:
        return r02;
    }

    public void m(g r32, int r42) {
        kotlin.jvm.internal.l.g(r32, "buffer");
        r32.G(this.f7557a, 0, r42);
    }

    public String toString() {
        byte[] r12 = this.f7557a;
        if (r12.length != 0) goto L5;
        return "[size=0]";
    L5:
        int r22 = r12.length;
        int r42 = 0;
        int r52 = 0;
        int r6 = 0;
    L7:
        if (r42 >= r22) goto L181;
        byte r9 = r12[r42];
        if (r9 >= 0) goto L10;
        if ((r9 >> 5) != (-2)) goto L83;
        int r32 = r42 + 1;
        if (r22 <= r32) goto L52;
        byte r33 = r12[r32];
        if ((r33 & 192) != 128) goto L80;
        int r34 = (r33 ^ 3968) ^ (r9 << 6);
        if (r34 < 128) goto L58;
        int r7 = r6 + 1;
        if (r6 == 64) goto L181;
        if (r34 == 10) goto L72;
        if (r34 == 13) goto L72;
        if (r34 < 0) goto L68;
        if (r34 >= 32) goto L68;
    L22:
        r52 = -1;
    L68:
        if (127 > r34) goto L72;
        if (r34 < 160) goto L22;
    L72:
        if (r34 == 65533) goto L22;
        if (r34 >= 65536) goto L77;
        int r10 = 1;
    L78:
        r52 = r52 + r10;
        r42 = r42 + 2;
    L79:
        r6 = r7;
        goto L7
    L77:
        r10 = 2;
        goto L78
    L58:
        if (r6 != 64) goto L22;
    L80:
        if (r6 != 64) goto L22;
    L52:
        if (r6 != 64) goto L22;
    L83:
        if ((r9 >> 4) != (-2)) goto L127;
        int r35 = r42 + 2;
        if (r22 <= r35) goto L86;
        byte r72 = r12[r42 + 1];
        if ((r72 & 192) != 128) goto L124;
        byte r36 = r12[r35];
        if ((r36 & 192) != 128) goto L122;
        int r37 = ((r36 ^ (-123008)) ^ (r72 << 6)) ^ (r9 << 12);
        if (r37 < 2048) goto L94;
        if (55296 > r37) goto L100;
        if (r37 >= 57344) goto L100;
        if (r6 != 64) goto L22;
    L100:
        r7 = r6 + 1;
        if (r6 == 64) goto L181;
        if (r37 == 10) goto L115;
        if (r37 == 13) goto L115;
        if (r37 < 0) goto L110;
        if (r37 < 32) goto L22;
    L110:
        if (127 > r37) goto L115;
        if (r37 < 160) goto L22;
    L115:
        if (r37 == 65533) goto L22;
        if (r37 >= 65536) goto L120;
        int r102 = 1;
    L121:
        r52 = r52 + r102;
        r42 = r42 + 3;
        goto L79
    L120:
        r102 = 2;
        goto L121
    L94:
        if (r6 != 64) goto L22;
    L122:
        if (r6 != 64) goto L22;
    L124:
        if (r6 != 64) goto L22;
    L86:
        if (r6 != 64) goto L22;
    L127:
        if ((r9 >> 3) != (-2)) goto L179;
        int r38 = r42 + 3;
        if (r22 <= r38) goto L130;
        byte r73 = r12[r42 + 1];
        if ((r73 & 192) != 128) goto L177;
        byte r15 = r12[r42 + 2];
        if ((r15 & 192) != 128) goto L175;
        byte r39 = r12[r38];
        if ((r39 & 192) != 128) goto L173;
        int r310 = (((r39 ^ 3678080) ^ (r15 << 6)) ^ (r73 << 12)) ^ (r9 << 18);
        if (r310 > 1114111) goto L140;
        if (55296 > r310) goto L147;
        if (r310 >= 57344) goto L147;
        if (r6 != 64) goto L22;
    L147:
        if (r310 < 65536) goto L148;
        r7 = r6 + 1;
        if (r6 == 64) goto L181;
        if (r310 == 10) goto L166;
        if (r310 == 13) goto L166;
        if (r310 < 0) goto L161;
        if (r310 < 32) goto L22;
    L161:
        if (127 > r310) goto L166;
        if (r310 < 160) goto L22;
    L166:
        if (r310 == 65533) goto L22;
        if (r310 >= 65536) goto L171;
        int r103 = 1;
    L172:
        r52 = r52 + r103;
        r42 = r42 + 4;
        goto L79
    L171:
        r103 = 2;
        goto L172
    L148:
        if (r6 != 64) goto L22;
    L140:
        if (r6 != 64) goto L22;
    L173:
        if (r6 != 64) goto L22;
    L175:
        if (r6 != 64) goto L22;
    L177:
        if (r6 != 64) goto L22;
    L130:
        if (r6 != 64) goto L22;
    L179:
        if (r6 != 64) goto L22;
    L10:
        int r16 = r6 + 1;
        if (r6 == 64) goto L181;
        if (r9 == 10) goto L21;
        if (r9 == 13) goto L21;
        if (r9 < 0) goto L18;
        if (r9 < 32) goto L22;
    L18:
        if (127 > r9) goto L21;
        if (r9 < 160) goto L22;
    L21:
        if (r9 == 65533) goto L22;
        if (r9 >= 65536) goto L25;
        int r62 = 1;
    L26:
        r52 = r52 + r62;
        r42 = r42 + 1;
    L27:
        r6 = r16;
        if (r42 >= r22) goto L7;
        byte r92 = r12[r42];
        if (r92 < 0) goto L7;
        r42 = r42 + 1;
        r16 = r6 + 1;
        if (r6 == 64) goto L181;
        if (r92 == 10) goto L42;
        if (r92 == 13) goto L42;
        if (r92 < 0) goto L39;
        if (r92 < 32) goto L22;
    L39:
        if (127 > r92) goto L42;
        if (r92 < 160) goto L22;
    L42:
        if (r92 == 65533) goto L22;
        if (r92 >= 65536) goto L46;
        int r63 = 1;
    L47:
        r52 = r52 + r63;
        goto L27
    L46:
        r63 = 2;
        goto L47
    L25:
        r62 = 2;
    L181:
        if (r52 == (-1)) goto L183;
        String r64 = l();
        String r74 = r64.substring(0, r52);
        kotlin.jvm.internal.l.f(r74, "this as java.lang.String…ing(startIndex, endIndex)");
        String r75 = K5.m.g0(K5.m.g0(K5.m.g0(r74, "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
        if (r52 >= r64.length()) goto L198;
        return "[size=" + r12.length + " text=" + r75 + "…]";
    L198:
        return "[text=" + r75 + ']';
    L183:
        if (r12.length <= 64) goto L245;
        StringBuilder r43 = new StringBuilder("[size=");
        r43.append(r12.length);
        r43.append(" hex=");
        if (64 > r12.length) goto L193;
        if (64 != r12.length) goto L190;
        j r311 = this;
    L191:
        r43.append(r311.d());
        r43.append("…]");
        return r43.toString();
    L190:
        AbstractC1693g.r(64, r12.length);
        byte[] r13 = Arrays.copyOfRange(r12, 0, 64);
        kotlin.jvm.internal.l.f(r13, "copyOfRange(...)");
        r311 = new j(r13);
        goto L191
    L193:
        throw new IllegalArgumentException(S0.r.t(new StringBuilder("endIndex > length("), r12.length, ')').toString());
    L245:
        return "[hex=" + d() + ']';
    }
}
