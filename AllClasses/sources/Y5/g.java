package Y5;

import A.AbstractC0028w;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class g implements i, h, Cloneable, ByteChannel {

    /* renamed from: a, reason: collision with root package name */
    public u f7554a;

    /* renamed from: b, reason: collision with root package name */
    public long f7555b;

    public final void A(long r7) {
    L3:
        if (r7 <= 0) goto L11;
        u r02 = this.f7554a;
        if (r02 == null) goto L10;
        int r12 = (int) Math.min(r7, r02.f7585c - r02.f7584b);
        long r42 = r12;
        this.f7555b -= r42;
        r7 = r7 - r42;
        int r22 = r02.f7584b + r12;
        r02.f7584b = r22;
        if (r22 != r02.f7585c) goto L3;
        this.f7554a = r02.a();
        v.a(r02);
        goto L3
    L10:
        throw new EOFException();
    }

    public final j B() {
        long r02 = this.f7555b;
        if (r02 > 2147483647L) goto L7;
        return C((int) r02);
    L7:
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f7555b).toString());
    }

    public final j C(int r9) {
        if (r9 == 0) goto L19;
        AbstractC0551b.e(this.f7555b, 0, r9);
        u r02 = this.f7554a;
        int r12 = 0;
        int r22 = 0;
        int r32 = 0;
    L5:
        if (r22 >= r9) goto L11;
        kotlin.jvm.internal.l.d(r02);
        int r42 = r02.f7585c;
        int r52 = r02.f7584b;
        if (r42 == r52) goto L10;
        r22 = r22 + (r42 - r52);
        r32 = r32 + 1;
        r02 = r02.f7588f;
        goto L5
    L10:
        throw new AssertionError("s.limit == s.pos");
    L11:
        byte[][] r03 = new byte[r32][];
        int[] r23 = new int[r32 * 2];
        u r53 = this.f7554a;
        int r43 = 0;
    L12:
        if (r12 >= r9) goto L15;
        kotlin.jvm.internal.l.d(r53);
        r03[r43] = r53.f7583a;
        r12 = r12 + (r53.f7585c - r53.f7584b);
        r23[r43] = Math.min(r12, r9);
        r23[r43 + r32] = r53.f7584b;
        r53.f7586d = true;
        r43 = r43 + 1;
        r53 = r53.f7588f;
        goto L12
    L15:
        return new w(r03, r23);
    L19:
        return j.f7556d;
    }

    public final u D(int r42) {
        if (r42 < 1) goto L18;
        if (r42 > 8192) goto L18;
        u r12 = this.f7554a;
        if (r12 != null) goto L9;
        u r43 = v.b();
        this.f7554a = r43;
        r43.g = r43;
        r43.f7588f = r43;
        return r43;
    L9:
        u r13 = r12.g;
        kotlin.jvm.internal.l.d(r13);
        if ((r13.f7585c + r42) <= 8192) goto L12;
    L15:
        u r44 = v.b();
        r13.b(r44);
        return r44;
    L12:
        if (r13.f7587e == false) goto L15;
        return r13;
    L18:
        throw new IllegalArgumentException("unexpected capacity");
    }

    public final void E(j r22) {
        kotlin.jvm.internal.l.g(r22, "byteString");
        r22.m(this, r22.c());
    }

    public final void F(byte[] r32) {
        kotlin.jvm.internal.l.g(r32, "source");
        G(r32, 0, r32.length);
    }

    public final void G(byte[] r10, int r11, int r12) {
        kotlin.jvm.internal.l.g(r10, "source");
        long r7 = r12;
        AbstractC0551b.e(r10.length, r11, r7);
        int r122 = r12 + r11;
    L3:
        if (r11 >= r122) goto L5;
        u r02 = D(1);
        int r13 = Math.min(r122 - r11, 8192 - r02.f7585c);
        int r32 = r11 + r13;
        AbstractC1544j.W(r10, r02.f7585c, r02.f7583a, r11, r32);
        r02.f7585c += r13;
        r11 = r32;
        goto L3
    L5:
        this.f7555b += r7;
    }

    public final void H(int r52) {
        u r02 = D(1);
        int r12 = r02.f7585c;
        r02.f7585c = r12 + 1;
        r02.f7583a[r12] = (byte) r52;
        this.f7555b++;
    }

    public final void I(long r13) {
        if (r13 != 0) goto L5;
        H(48);
        return;
    L5:
        long r12 = (r13 >>> 1) | r13;
        long r14 = r12 | (r12 >>> 2);
        long r15 = r14 | (r14 >>> 4);
        long r16 = r15 | (r15 >>> 8);
        long r17 = r16 | (r16 >>> 16);
        long r18 = r17 | (r17 >>> 32);
        long r19 = r18 - ((r18 >>> 1) & 6148914691236517205L);
        long r8 = ((r19 >>> 2) & 3689348814741910323L) + (r19 & 3689348814741910323L);
        long r110 = ((r8 >>> 4) + r8) & 1085102592571150095L;
        long r111 = r110 + (r110 >>> 8);
        long r112 = r111 + (r111 >>> 16);
        int r113 = (int) ((((r112 & 63) + ((r112 >>> 32) & 63)) + 3) / 4);
        u r22 = D(r113);
        int r32 = r22.f7585c;
        int r52 = (r32 + r113) - 1;
    L6:
        if (r52 < r32) goto L8;
        r22.f7583a[r52] = Z5.a.f7624a[(int) (15 & r13)];
        r13 = r13 >>> 4;
        r52 = r52 - 1;
        goto L6
    L8:
        r22.f7585c += r113;
        this.f7555b += r113;
    }

    public final void J(int r8) {
        u r12 = D(4);
        int r22 = r12.f7585c;
        byte[] r52 = r12.f7583a;
        r52[r22] = (byte) ((r8 >>> 24) & 255);
        r52[r22 + 1] = (byte) ((r8 >>> 16) & 255);
        r52[r22 + 2] = (byte) ((r8 >>> 8) & 255);
        r52[r22 + 3] = (byte) (r8 & 255);
        r12.f7585c = r22 + 4;
        this.f7555b += 4;
    }

    public final void K(int r7) {
        u r12 = D(2);
        int r22 = r12.f7585c;
        byte[] r52 = r12.f7583a;
        r52[r22] = (byte) ((r7 >>> 8) & 255);
        r52[r22 + 1] = (byte) (r7 & 255);
        r12.f7585c = r22 + 2;
        this.f7555b += 2;
    }

    public final void L(int r10, int r11, String r12) {
        kotlin.jvm.internal.l.g(r12, "string");
        if (r10 < 0) goto L45;
        if (r11 < r10) goto L43;
        if (r11 > r12.length()) goto L40;
    L7:
        if (r10 >= r11) goto L39;
        char r02 = r12.charAt(r10);
        if (r02 < 128) goto L10;
        if (r02 < 2048) goto L19;
        if (r02 < 55296) goto L38;
        if (r02 > 57343) goto L38;
        int r22 = r10 + 1;
        if (r22 >= r11) goto L29;
        char r42 = r12.charAt(r22);
    L31:
        if (r02 > 56319) goto L37;
        if (56320 > r42) goto L37;
        if (r42 >= 57344) goto L37;
        int r03 = (((r02 & 1023) << 10) | (r42 & 1023)) + 65536;
        u r43 = D(4);
        int r52 = r43.f7585c;
        byte[] r7 = r43.f7583a;
        r7[r52] = (byte) ((r03 >> 18) | 240);
        r7[r52 + 1] = (byte) (((r03 >> 12) & 63) | 128);
        r7[r52 + 2] = (byte) (((r03 >> 6) & 63) | 128);
        r7[r52 + 3] = (byte) ((r03 & 63) | 128);
        r43.f7585c = r52 + 4;
        this.f7555b += 4;
        r10 = r10 + 2;
    L37:
        H(63);
        r10 = r22;
        goto L7
    L29:
        r42 = 0;
    L38:
        u r44 = D(3);
        int r53 = r44.f7585c;
        byte[] r72 = r44.f7583a;
        r72[r53] = (byte) ((r02 >> '\f') | 224);
        r72[r53 + 1] = (byte) ((63 & (r02 >> 6)) | 128);
        r72[r53 + 2] = (byte) ((r02 & '?') | 128);
        r44.f7585c = r53 + 3;
        this.f7555b += 3;
    L20:
        r10 = r10 + 1;
        goto L7
    L19:
        u r32 = D(2);
        int r45 = r32.f7585c;
        byte[] r6 = r32.f7583a;
        r6[r45] = (byte) ((r02 >> 6) | 192);
        r6[r45 + 1] = (byte) ((r02 & '?') | 128);
        r32.f7585c = r45 + 2;
        this.f7555b += 2;
        goto L20
    L10:
        u r23 = D(1);
        int r33 = r23.f7585c - r10;
        int r46 = Math.min(r11, 8192 - r33);
        int r54 = r10 + 1;
        byte[] r62 = r23.f7583a;
        r62[r10 + r33] = (byte) r02;
    L11:
        r10 = r54;
        if (r10 >= r46) goto L16;
        char r04 = r12.charAt(r10);
        if (r04 >= 128) goto L16;
        r54 = r10 + 1;
        r62[r10 + r33] = (byte) r04;
    L16:
        int r05 = r23.f7585c;
        int r34 = (r33 + r10) - r05;
        r23.f7585c = r05 + r34;
        this.f7555b += r34;
        goto L7
    L39:
        return;
    L40:
        StringBuilder r102 = f5.f.u("endIndex > string.length: ", r11, " > ");
        r102.append(r12.length());
        throw new IllegalArgumentException(r102.toString().toString());
    L43:
        throw new IllegalArgumentException(AbstractC0028w.n("endIndex < beginIndex: ", r11, r10, " < ").toString());
    L45:
        throw new IllegalArgumentException(f5.f.q(r10, "beginIndex < 0: ").toString());
    }

    public final void M(String r32) {
        kotlin.jvm.internal.l.g(r32, "string");
        L(0, r32.length(), r32);
    }

    public final void N(int r20) {
        int r22 = 0;
        if (r20 >= 128) goto L6;
        H(r20);
        return;
    L6:
        if (r20 >= 2048) goto L9;
        u r23 = D(2);
        int r32 = r23.f7585c;
        byte[] r52 = r23.f7583a;
        r52[r32] = (byte) ((r20 >> 6) | 192);
        r52[1 + r32] = (byte) ((r20 & 63) | 128);
        r23.f7585c = r32 + 2;
        this.f7555b += 2;
        return;
    L9:
        if (55296 > r20) goto L14;
        if (r20 >= 57344) goto L14;
        H(63);
        return;
    L14:
        if (r20 >= 65536) goto L17;
        u r24 = D(3);
        int r33 = r24.f7585c;
        byte[] r10 = r24.f7583a;
        r10[r33] = (byte) ((r20 >> 12) | 224);
        r10[1 + r33] = (byte) (((r20 >> 6) & 63) | 128);
        r10[2 + r33] = (byte) ((r20 & 63) | 128);
        r24.f7585c = r33 + 3;
        this.f7555b += 3;
        return;
    L17:
        if (r20 > 1114111) goto L20;
        u r25 = D(4);
        int r53 = r25.f7585c;
        byte[] r12 = r25.f7583a;
        r12[r53] = (byte) ((r20 >> 18) | 240);
        r12[1 + r53] = (byte) (((r20 >> 12) & 63) | 128);
        r12[2 + r53] = (byte) (((r20 >> 6) & 63) | 128);
        r12[3 + r53] = (byte) ((r20 & 63) | 128);
        r25.f7585c = r53 + 4;
        this.f7555b += 4;
        return;
    L20:
        StringBuilder r102 = new StringBuilder("Unexpected code point: 0x");
        if (r20 == 0) goto L35;
        char[] r11 = Z5.b.f7625a;
        char[] r112 = {r11[(r20 >> 28) & 15], r11[(r20 >> 24) & 15], r11[(r20 >> 20) & 15], r11[(r20 >> 16) & 15], r11[(r20 >> 12) & 15], r11[(r20 >> 8) & 15], r11[(r20 >> 4) & 15], r11[r20 & 15]};
    L23:
        if (r22 >= 8) goto L28;
        if (r112[r22] != '0') goto L28;
        r22 = r22 + 1;
    L28:
        if (r22 < 0) goto L34;
        if (r22 > 8) goto L32;
        String r13 = new String(r112, r22, 8 - r22);
    L36:
        r102.append(r13);
        throw new IllegalArgumentException(r102.toString());
    L32:
        throw new IllegalArgumentException(AbstractC0028w.o("startIndex: ", r22, " > endIndex: 8"));
    L34:
        throw new IndexOutOfBoundsException(AbstractC0028w.o("startIndex: ", r22, ", endIndex: 8, size: 8"));
    L35:
        r13 = "0";
        goto L36
    }

    @Override // Y5.z
    public final B a() {
        return B.f7529d;
    }

    public final void b() {
        A(this.f7555b);
    }

    public final Object clone() {
        return f();
    }

    public final long d() {
        long r02 = this.f7555b;
        if (r02 == 0) goto L12;
        u r22 = this.f7554a;
        kotlin.jvm.internal.l.d(r22);
        u r23 = r22.g;
        kotlin.jvm.internal.l.d(r23);
        if (r23.f7585c >= 8192) goto L11;
        if (r23.f7587e == false) goto L11;
        r02 = r02 - (r3 - r23.f7584b);
    L11:
        return r02;
    L12:
        return 0;
    }

    public final boolean equals(Object r19) {
        if (this != r19) goto L6;
    L4:
        return true;
    L6:
        if ((r19 instanceof g) == true) goto L8;
    L7:
        return false;
    L8:
        long r52 = this.f7555b;
        g r12 = (g) r19;
        if (r52 != r12.f7555b) goto L7;
        if (r52 == 0) goto L4;
        u r32 = this.f7554a;
        kotlin.jvm.internal.l.d(r32);
        u r13 = r12.f7554a;
        kotlin.jvm.internal.l.d(r13);
        int r53 = r32.f7584b;
        int r6 = r13.f7584b;
        long r9 = 0;
    L16:
        if (r9 >= this.f7555b) goto L4;
        long r11 = Math.min(r32.f7585c - r53, r13.f7585c - r6);
        long r132 = 0;
    L19:
        if (r132 >= r11) goto L25;
        int r15 = r53 + 1;
        byte r22 = r32.f7583a[r53];
        int r54 = r6 + 1;
        if (r22 != r13.f7583a[r6]) goto L7;
        r132 = r132 + 1;
        r6 = r54;
        r53 = r15;
        goto L19
    L25:
        if (r53 != r32.f7585c) goto L28;
        u r23 = r32.f7588f;
        kotlin.jvm.internal.l.d(r23);
        r53 = r23.f7584b;
        r32 = r23;
    L28:
        if (r6 != r13.f7585c) goto L30;
        r13 = r13.f7588f;
        kotlin.jvm.internal.l.d(r13);
        r6 = r13.f7584b;
    L30:
        r9 = r9 + r11;
        goto L16
    }

    public final g f() {
        g r02 = new g();
        if (this.f7555b == 0) goto L9;
        u r12 = this.f7554a;
        kotlin.jvm.internal.l.d(r12);
        u r22 = r12.c();
        r02.f7554a = r22;
        r22.g = r22;
        r22.f7588f = r22;
        u r32 = r12.f7588f;
    L6:
        if (r32 == r12) goto L8;
        u r42 = r22.g;
        kotlin.jvm.internal.l.d(r42);
        kotlin.jvm.internal.l.d(r32);
        r42.b(r32.c());
        r32 = r32.f7588f;
        goto L6
    L8:
        r02.f7555b = this.f7555b;
    L9:
        return r02;
    }

    @Override // Y5.z
    public final long g(long r52, g r7) {
        kotlin.jvm.internal.l.g(r7, "sink");
        if (r52 < 0) goto L13;
        long r22 = this.f7555b;
        if (r22 != 0) goto L8;
        return -1;
    L8:
        if (r52 <= r22) goto L10;
        r52 = r22;
    L10:
        r7.i(r52, this);
        return r52;
    L13:
        throw new IllegalArgumentException(S0.r.p("byteCount < 0: ", r52).toString());
    }

    public final void h(g r8, long r9, long r11) {
        kotlin.jvm.internal.l.g(r8, "out");
        AbstractC0551b.e(this.f7555b, r9, r11);
        if (r11 == 0) goto L16;
        r8.f7555b += r11;
        u r22 = this.f7554a;
    L6:
        kotlin.jvm.internal.l.d(r22);
        long r32 = r22.f7585c - r22.f7584b;
        if (r9 < r32) goto L10;
        r9 = r9 - r32;
        r22 = r22.f7588f;
    L10:
        if (r11 <= 0) goto L21;
        kotlin.jvm.internal.l.d(r22);
        u r33 = r22.c();
        int r42 = r33.f7584b + ((int) r9);
        r33.f7584b = r42;
        r33.f7585c = Math.min(r42 + ((int) r11), r33.f7585c);
        u r92 = r8.f7554a;
        if (r92 != null) goto L14;
        r33.g = r33;
        r33.f7588f = r33;
        r8.f7554a = r33;
    L15:
        r11 = r11 - (r33.f7585c - r33.f7584b);
        r22 = r22.f7588f;
        r9 = 0;
        goto L10
    L14:
        u r93 = r92.g;
        kotlin.jvm.internal.l.d(r93);
        r93.b(r33);
        goto L15
    L21:
        return;
    }

    public final int hashCode() {
        u r02 = this.f7554a;
        if (r02 != null) goto L5;
        return 0;
    L5:
        int r12 = 1;
    L6:
        int r22 = r02.f7584b;
        int r32 = r02.f7585c;
    L7:
        if (r22 >= r32) goto L9;
        r12 = (r12 * 31) + r02.f7583a[r22];
        r22 = r22 + 1;
        goto L7
    L9:
        r02 = r02.f7588f;
        kotlin.jvm.internal.l.d(r02);
        if (r02 != this.f7554a) goto L6;
        return r12;
    }

    @Override // Y5.x
    public final void i(long r9, g r11) {
        kotlin.jvm.internal.l.g(r11, "source");
        if (r11 == this) goto L55;
        AbstractC0551b.e(r11.f7555b, 0, r9);
    L6:
        if (r9 <= 0) goto L65;
        u r02 = r11.f7554a;
        kotlin.jvm.internal.l.d(r02);
        int r03 = r02.f7585c;
        u r12 = r11.f7554a;
        kotlin.jvm.internal.l.d(r12);
        long r04 = r03 - r12.f7584b;
        int r13 = 0;
        if (r9 >= r04) goto L34;
        u r05 = this.f7554a;
        if (r05 == null) goto L12;
        u r06 = r05.g;
    L13:
        if (r06 != null) goto L15;
    L23:
        u r07 = r11.f7554a;
        kotlin.jvm.internal.l.d(r07);
        int r22 = (int) r9;
        if (r22 <= 0) goto L33;
        if (r22 > (r07.f7585c - r07.f7584b)) goto L33;
        if (r22 < 1024) goto L30;
        u r32 = r07.c();
    L31:
        r32.f7585c = r32.f7584b + r22;
        r07.f7584b += r22;
        u r08 = r07.g;
        kotlin.jvm.internal.l.d(r08);
        r08.b(r32);
        r11.f7554a = r32;
        goto L34
    L30:
        r32 = v.b();
        int r42 = r07.f7584b;
        AbstractC1544j.W(r07.f7583a, 0, r32.f7583a, r42, r42 + r22);
    L33:
        throw new IllegalArgumentException("byteCount out of range");
    L15:
        if (r06.f7587e == false) goto L23;
        long r23 = r06.f7585c + r9;
        if (r06.f7586d == false) goto L19;
        int r43 = 0;
    L21:
        if ((r23 - r43) > 8192) goto L23;
        u r14 = r11.f7554a;
        kotlin.jvm.internal.l.d(r14);
        r14.d(r06, (int) r9);
        r11.f7555b -= r9;
        this.f7555b += r9;
        return;
    L19:
        r43 = r06.f7584b;
        goto L21
    L12:
        r06 = null;
    L34:
        u r09 = r11.f7554a;
        kotlin.jvm.internal.l.d(r09);
        long r24 = r09.f7585c - r09.f7584b;
        r11.f7554a = r09.a();
        u r44 = this.f7554a;
        if (r44 != null) goto L37;
        this.f7554a = r09;
        r09.g = r09;
        r09.f7588f = r09;
    L50:
        r11.f7555b -= r24;
        this.f7555b += r24;
        r9 = r9 - r24;
        goto L6
    L37:
        u r45 = r44.g;
        kotlin.jvm.internal.l.d(r45);
        r45.b(r09);
        u r46 = r09.g;
        if (r46 == r09) goto L52;
        kotlin.jvm.internal.l.d(r46);
        if (r46.f7587e == false) goto L50;
        int r47 = r09.f7585c - r09.f7584b;
        u r52 = r09.g;
        kotlin.jvm.internal.l.d(r52);
        int r53 = 8192 - r52.f7585c;
        u r6 = r09.g;
        kotlin.jvm.internal.l.d(r6);
        if (r6.f7586d == true) goto L47;
        u r15 = r09.g;
        kotlin.jvm.internal.l.d(r15);
        r13 = r15.f7584b;
    L47:
        if (r47 > (r53 + r13)) goto L50;
        u r16 = r09.g;
        kotlin.jvm.internal.l.d(r16);
        r09.d(r16, r47);
        r09.a();
        v.a(r09);
        goto L50
    L52:
        throw new IllegalStateException("cannot compact");
    L65:
        return;
    L55:
        throw new IllegalArgumentException("source == this");
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // Y5.h
    public final long j(z r7) {
        long r02 = 0;
    L3:
        long r22 = r7.g(8192, this);
        if (r22 == (-1)) goto L6;
        r02 = r02 + r22;
        goto L3
    L6:
        return r02;
    }

    @Override // Y5.h
    public final /* bridge */ /* synthetic */ h l(String r12) {
        M(r12);
        return this;
    }

    public final boolean m() {
        if (this.f7555b != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final byte n(long r8) {
        AbstractC0551b.e(this.f7555b, r8, 1);
        u r02 = this.f7554a;
        if (r02 == null) goto L16;
        long r12 = this.f7555b;
        if ((r12 - r8) < r8) goto L7;
        long r13 = 0;
    L11:
        int r32 = r02.f7585c;
        int r42 = r02.f7584b;
        long r52 = (r32 - r42) + r13;
        if (r52 > r8) goto L15;
        r02 = r02.f7588f;
        kotlin.jvm.internal.l.d(r02);
        r13 = r52;
        goto L11
    L15:
        return r02.f7583a[(int) ((r42 + r8) - r13)];
    L7:
        if (r12 <= r8) goto L20;
        r02 = r02.g;
        kotlin.jvm.internal.l.d(r02);
        r12 = r12 - (r02.f7585c - r02.f7584b);
        goto L7
    L20:
        return r02.f7583a[(int) ((r02.f7584b + r8) - r12)];
    L16:
        kotlin.jvm.internal.l.d(null);
        throw null;
    }

    public final long o(byte r10, long r11, long r13) {
        long r02 = 0;
        if (0 > r11) goto L43;
        if (r11 > r13) goto L43;
        long r22 = this.f7555b;
        if (r13 <= r22) goto L10;
        r13 = r22;
    L10:
        if (r11 == r13) goto L53;
        u r42 = this.f7554a;
        if (r42 != null) goto L16;
        return -1;
    L16:
        if ((r22 - r11) < r11) goto L18;
    L29:
        long r23 = (r42.f7585c - r42.f7584b) + r02;
        if (r23 > r11) goto L33;
        r42 = r42.f7588f;
        kotlin.jvm.internal.l.d(r42);
        r02 = r23;
    L33:
        if (r02 >= r13) goto L56;
        int r24 = (int) Math.min(r42.f7585c, (r42.f7584b + r13) - r02);
        int r112 = (int) ((r42.f7584b + r11) - r02);
    L35:
        if (r112 >= r24) goto L40;
        if (r42.f7583a[r112] == r10) goto L52;
        r112 = r112 + 1;
        goto L35
    L52:
        return (r112 - r42.f7584b) + r02;
    L40:
        r02 = r02 + (r42.f7585c - r42.f7584b);
        r42 = r42.f7588f;
        kotlin.jvm.internal.l.d(r42);
        r11 = r02;
        goto L33
    L56:
        return -1;
    L18:
        if (r22 <= r11) goto L21;
        r42 = r42.g;
        kotlin.jvm.internal.l.d(r42);
        r22 = r22 - (r42.f7585c - r42.f7584b);
    L21:
        if (r22 >= r13) goto L55;
        int r03 = (int) Math.min(r42.f7585c, (r42.f7584b + r13) - r22);
        int r113 = (int) ((r42.f7584b + r11) - r22);
    L23:
        if (r113 >= r03) goto L28;
        if (r42.f7583a[r113] == r10) goto L41;
        r113 = r113 + 1;
        goto L23
    L41:
        return (r113 - r42.f7584b) + r22;
    L28:
        r22 = r22 + (r42.f7585c - r42.f7584b);
        r42 = r42.f7588f;
        kotlin.jvm.internal.l.d(r42);
        r11 = r22;
        goto L21
    L55:
        return -1;
    L53:
        return -1;
    L43:
        throw new IllegalArgumentException(("size=" + this.f7555b + " fromIndex=" + r11 + " toIndex=" + r13).toString());
    }

    public final long p(j r14) {
        kotlin.jvm.internal.l.g(r14, "targetBytes");
        u r02 = this.f7554a;
        if (r02 == null) goto L85;
        long r32 = this.f7555b;
        long r52 = 0;
        byte[] r142 = r14.f7557a;
        if (r32 < 0) goto L8;
        r32 = 0;
    L38:
        long r11 = (r02.f7585c - r02.f7584b) + r32;
        if (r11 > 0) goto L42;
        r02 = r02.f7588f;
        kotlin.jvm.internal.l.d(r02);
        r32 = r11;
        goto L38
    L42:
        if (r142.length != 2) goto L55;
        byte r7 = r142[0];
        byte r143 = r142[1];
    L45:
        if (r32 >= this.f7555b) goto L88;
        int r53 = (int) ((r02.f7584b + r52) - r32);
        int r6 = r02.f7585c;
    L47:
        if (r53 >= r6) goto L53;
        byte r8 = r02.f7583a[r53];
        if (r8 == r7) goto L22;
        if (r8 == r143) goto L22;
        r53 = r53 + 1;
    L22:
        int r144 = r02.f7584b;
    L66:
        return (r53 - r144) + r32;
    L53:
        r52 = (r02.f7585c - r02.f7584b) + r32;
        r02 = r02.f7588f;
        kotlin.jvm.internal.l.d(r02);
        r32 = r52;
        goto L45
    L88:
        return -1;
    L55:
        if (r32 >= this.f7555b) goto L89;
        r53 = (int) ((r02.f7584b + r52) - r32);
        int r62 = r02.f7585c;
    L57:
        if (r53 >= r62) goto L65;
        byte r72 = r02.f7583a[r53];
        int r82 = r142.length;
        int r9 = 0;
    L59:
        if (r9 >= r82) goto L64;
        if (r72 == r142[r9]) goto L33;
        r9 = r9 + 1;
    L33:
        r144 = r02.f7584b;
        goto L66
    L64:
        r53 = r53 + 1;
        goto L57
    L65:
        r52 = (r02.f7585c - r02.f7584b) + r32;
        r02 = r02.f7588f;
        kotlin.jvm.internal.l.d(r02);
        r32 = r52;
        goto L55
    L89:
        return -1;
    L8:
        if (r32 <= 0) goto L11;
        r02 = r02.g;
        kotlin.jvm.internal.l.d(r02);
        r32 = r32 - (r02.f7585c - r02.f7584b);
        goto L8
    L11:
        if (r142.length != 2) goto L26;
        byte r73 = r142[0];
        byte r145 = r142[1];
    L14:
        if (r32 >= this.f7555b) goto L86;
        r53 = (int) ((r02.f7584b + r52) - r32);
        int r63 = r02.f7585c;
    L16:
        if (r53 >= r63) goto L24;
        byte r83 = r02.f7583a[r53];
        if (r83 == r73) goto L22;
        if (r83 == r145) goto L22;
        r53 = r53 + 1;
        goto L16
    L24:
        r52 = (r02.f7585c - r02.f7584b) + r32;
        r02 = r02.f7588f;
        kotlin.jvm.internal.l.d(r02);
        r32 = r52;
        goto L14
    L86:
        return -1;
    L26:
        if (r32 >= this.f7555b) goto L87;
        r53 = (int) ((r02.f7584b + r52) - r32);
        int r64 = r02.f7585c;
    L28:
        if (r53 >= r64) goto L36;
        byte r74 = r02.f7583a[r53];
        int r84 = r142.length;
        int r92 = 0;
    L30:
        if (r92 >= r84) goto L35;
        if (r74 == r142[r92]) goto L33;
        r92 = r92 + 1;
        goto L30
    L35:
        r53 = r53 + 1;
        goto L28
    L36:
        r52 = (r02.f7585c - r02.f7584b) + r32;
        r02 = r02.f7588f;
        kotlin.jvm.internal.l.d(r02);
        r32 = r52;
        goto L26
    L87:
        return -1;
    L85:
        return -1;
    }

    public final int q(byte[] r8, int r9, int r10) {
        kotlin.jvm.internal.l.g(r8, "sink");
        AbstractC0551b.e(r8.length, r9, r10);
        u r02 = this.f7554a;
        if (r02 != null) goto L5;
        return -1;
    L5:
        int r102 = Math.min(r10, r02.f7585c - r02.f7584b);
        int r12 = r02.f7584b;
        AbstractC1544j.W(r02.f7583a, r9, r8, r12, r12 + r102);
        int r82 = r02.f7584b + r102;
        r02.f7584b = r82;
        this.f7555b -= r102;
        if (r82 != r02.f7585c) goto L9;
        this.f7554a = r02.a();
        v.a(r02);
    L9:
        return r102;
    }

    public final f r(f r22) {
        kotlin.jvm.internal.l.g(r22, "unsafeCursor");
        byte[] r02 = Z5.a.f7624a;
        if (r22 != AbstractC0551b.f7534a) goto L6;
        r22 = new f();
    L6:
        if (r22.f7547a != null) goto L10;
        r22.f7547a = this;
        r22.f7548b = true;
        return r22;
    L10:
        throw new IllegalStateException("already attached to a buffer");
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer r7) {
        kotlin.jvm.internal.l.g(r7, "sink");
        u r02 = this.f7554a;
        if (r02 != null) goto L6;
        return -1;
    L6:
        int r12 = Math.min(r7.remaining(), r02.f7585c - r02.f7584b);
        r7.put(r02.f7583a, r02.f7584b, r12);
        int r72 = r02.f7584b + r12;
        r02.f7584b = r72;
        this.f7555b -= r12;
        if (r72 != r02.f7585c) goto L9;
        this.f7554a = r02.a();
        v.a(r02);
    L9:
        return r12;
    }

    public final byte s() {
        if (this.f7555b == 0) goto L10;
        u r02 = this.f7554a;
        kotlin.jvm.internal.l.d(r02);
        int r12 = r02.f7584b;
        int r22 = r02.f7585c;
        int r32 = r12 + 1;
        byte r13 = r02.f7583a[r12];
        this.f7555b--;
        if (r32 != r22) goto L7;
        this.f7554a = r02.a();
        v.a(r02);
    L8:
        return r13;
    L7:
        r02.f7584b = r32;
        goto L8
    L10:
        throw new EOFException();
    }

    public final byte[] t(long r32) {
        if (r32 < 0) goto L13;
        if (r32 > 2147483647L) goto L13;
        if (this.f7555b < r32) goto L11;
        byte[] r33 = new byte[(int) r32];
        v(r33);
        return r33;
    L11:
        throw new EOFException();
    L13:
        throw new IllegalArgumentException(S0.r.p("byteCount: ", r32).toString());
    }

    public final String toString() {
        return B().toString();
    }

    public final j u(long r32) {
        if (r32 < 0) goto L16;
        if (r32 > 2147483647L) goto L16;
        if (this.f7555b < r32) goto L14;
        if (r32 < 4096) goto L12;
        j r02 = C((int) r32);
        A(r32);
        return r02;
    L12:
        return new j(t(r32));
    L14:
        throw new EOFException();
    L16:
        throw new IllegalArgumentException(S0.r.p("byteCount: ", r32).toString());
    }

    public final void v(byte[] r42) {
        kotlin.jvm.internal.l.g(r42, "sink");
        int r02 = 0;
    L4:
        if (r02 >= r42.length) goto L10;
        int r12 = q(r42, r02, r42.length - r02);
        if (r12 == (-1)) goto L9;
        r02 = r02 + r12;
        goto L4
    L9:
        throw new EOFException();
    }

    public final int w() {
        if (this.f7555b < 4) goto L14;
        u r02 = this.f7554a;
        kotlin.jvm.internal.l.d(r02);
        int r12 = r02.f7584b;
        int r42 = r02.f7585c;
        if ((r42 - r12) < 4) goto L15;
        byte[] r6 = r02.f7583a;
        int r52 = ((r6[r12 + 1] & 255) << 16) | ((r6[r12] & 255) << 24);
        int r7 = r12 + 3;
        int r53 = r52 | ((r6[r12 + 2] & 255) << 8);
        int r13 = r12 + 4;
        int r54 = r53 | (r6[r7] & 255);
        this.f7555b -= 4;
        if (r13 != r42) goto L10;
        this.f7554a = r02.a();
        v.a(r02);
    L12:
        return r54;
    L10:
        r02.f7584b = r13;
        goto L12
    L15:
        return ((((s() & 255) << 24) | ((s() & 255) << 16)) | ((s() & 255) << 8)) | (s() & 255);
    L14:
        throw new EOFException();
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer r7) {
        kotlin.jvm.internal.l.g(r7, "source");
        int r02 = r7.remaining();
        int r12 = r02;
    L3:
        if (r12 <= 0) goto L5;
        u r22 = D(1);
        int r32 = Math.min(r12, 8192 - r22.f7585c);
        r7.get(r22.f7583a, r22.f7585c, r32);
        r12 = r12 - r32;
        r22.f7585c += r32;
        goto L3
    L5:
        this.f7555b += r02;
        return r02;
    }

    public final short x() {
        if (this.f7555b < 2) goto L14;
        u r02 = this.f7554a;
        kotlin.jvm.internal.l.d(r02);
        int r12 = r02.f7584b;
        int r42 = r02.f7585c;
        if ((r42 - r12) < 2) goto L15;
        int r52 = r12 + 1;
        byte[] r7 = r02.f7583a;
        int r8 = (r7[r12] & 255) << 8;
        int r13 = r12 + 2;
        int r53 = (r7[r52] & 255) | r8;
        this.f7555b -= 2;
        if (r13 != r42) goto L10;
        this.f7554a = r02.a();
        v.a(r02);
    L12:
        return (short) r53;
    L10:
        r02.f7584b = r13;
        goto L12
    L15:
        return (short) (((s() & 255) << 8) | (s() & 255));
    L14:
        throw new EOFException();
    }

    public final String y(long r7, Charset r9) {
        kotlin.jvm.internal.l.g(r9, "charset");
        if (r7 < 0) goto L22;
        if (r7 > 2147483647L) goto L22;
        if (this.f7555b < r7) goto L20;
        if (r7 != 0) goto L11;
        return "";
    L11:
        u r02 = this.f7554a;
        kotlin.jvm.internal.l.d(r02);
        int r12 = r02.f7584b;
        if ((r12 + r7) > r02.f7585c) goto L14;
        int r32 = (int) r7;
        String r22 = new String(r02.f7583a, r12, r32, r9);
        int r92 = r02.f7584b + r32;
        r02.f7584b = r92;
        this.f7555b -= r7;
        if (r92 != r02.f7585c) goto L18;
        this.f7554a = r02.a();
        v.a(r02);
    L18:
        return r22;
    L14:
        return new String(t(r7), r9);
    L20:
        throw new EOFException();
    L22:
        throw new IllegalArgumentException(S0.r.p("byteCount: ", r7).toString());
    }

    public final String z() {
        return y(this.f7555b, K5.a.f3495a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, Y5.x
    public final void close() {
    }

    @Override // Y5.x, java.io.Flushable
    public final void flush() {
    }
}
