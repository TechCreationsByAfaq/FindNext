package Z2;

import d4.AbstractC0984a;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;

/* loaded from: classes.dex */
public class e {

    /* renamed from: c, reason: collision with root package name */
    public static final c f7619c = null;

    /* renamed from: a, reason: collision with root package name */
    public final a f7620a;

    /* renamed from: b, reason: collision with root package name */
    public final Character f7621b;

    static {
        f7619c = new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new e("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new e("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        new b(new a("base16()", "0123456789ABCDEF".toCharArray()));
    }

    public e(a r32, Character r42) {
        r32.getClass();
        this.f7620a = r32;
        if (r42 == null) goto L9;
        char r02 = r42.charValue();
        byte[] r33 = r32.g;
        if (r02 >= r33.length) goto L9;
        if (r33[r02] == (-1)) goto L9;
        boolean r34 = false;
    L10:
        v0.c.n(r42, "Padding character %s was already in alphabet", r34);
        this.f7621b = r42;
        return;
    L9:
        r34 = true;
        goto L10
    }

    public final byte[] a(String r6) {
        CharSequence r62 = f(r6);     // Catch: d -> L8
        int r02 = (int) (((this.f7620a.f7614d * r62.length()) + 7) / 8);     // Catch: d -> L8
        byte[] r12 = new byte[r02];     // Catch: d -> L8
        int r63 = b(r12, r62);     // Catch: d -> L8
        if (r63 == r02) goto L13;
        byte[] r03 = new byte[r63];     // Catch: d -> L8
        System.arraycopy(r12, 0, r03, 0, r63);     // Catch: d -> L8
        return r03;
    L13:
        return r12;
    L8:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public int b(byte[] r18, CharSequence r19) {
        CharSequence r12 = f(r19);
        int r22 = r12.length();
        a r32 = this.f7620a;
        if (r32.f7617h[r22 % r32.f7615e] == false) goto L20;
        int r42 = 0;
        int r52 = 0;
    L6:
        if (r42 >= r12.length()) goto L18;
        long r6 = 0;
        int r8 = 0;
        int r9 = 0;
    L8:
        int r10 = r32.f7614d;
        int r11 = r32.f7615e;
        if (r8 >= r11) goto L14;
        r6 = r6 << r10;
        if ((r42 + r8) >= r12.length()) goto L13;
        r6 = r6 | r32.a(r12.charAt(r9 + r42));
        r9 = r9 + 1;
    L13:
        r8 = r8 + 1;
        goto L8
    L14:
        int r82 = r32.f7616f;
        int r122 = (r82 * 8) - (r9 * r10);
        int r83 = (r82 - 1) * 8;
    L15:
        if (r83 < r122) goto L17;
        r18[r52] = (byte) ((r6 >>> r83) & 255);
        r83 = r83 - 8;
        r52 = r52 + 1;
        goto L15
    L17:
        r42 = r42 + r11;
        goto L6
    L18:
        return r52;
    L20:
        throw new d("Invalid input length " + r12.length());
    }

    public final String c(byte[] r6) {
        int r02 = r6.length;
        v0.c.w(0, r02, r6.length);
        a r22 = this.f7620a;
        int r32 = r22.f7615e;
        StringBuilder r12 = new StringBuilder(AbstractC0984a.B(r02, r22.f7616f, RoundingMode.CEILING) * r32);
        e(r12, r6, r02);     // Catch: IOException -> L6
        return r12.toString();
    L6:
        e = move-exception;
        throw new AssertionError(e);
    }

    public final void d(StringBuilder r9, byte[] r10, int r11, int r12) {
        v0.c.w(r11, r11 + r12, r10.length);
        a r02 = this.f7620a;
        int r22 = 0;
        if (r12 > r02.f7616f) goto L5;
        boolean r13 = true;
    L6:
        v0.c.q(r13);
        long r32 = 0;
        int r14 = 0;
    L8:
        if (r14 >= r12) goto L10;
        r32 = (r32 | (r10[r11 + r14] & 255)) << 8;
        r14 = r14 + 1;
        goto L8
    L10:
        int r112 = r02.f7614d;
        int r102 = ((r12 + 1) * 8) - r112;
    L12:
        if (r22 >= (r12 * 8)) goto L14;
        r9.append(r02.f7612b[((int) (r32 >>> (r102 - r22))) & r02.f7613c]);
        r22 = r22 + r112;
        goto L12
    L14:
        Character r103 = this.f7621b;
        if (r103 != null) goto L17;
        return;
    L17:
        if (r22 >= (r02.f7616f * 8)) goto L23;
        r9.append(r103.charValue());
        r22 = r22 + r112;
        goto L17
    L23:
        return;
    L5:
        r13 = false;
        goto L6
    }

    public void e(StringBuilder r52, byte[] r6, int r7) {
        int r12 = 0;
        v0.c.w(0, r7, r6.length);
    L3:
        if (r12 >= r7) goto L5;
        a r02 = this.f7620a;
        d(r52, r6, r12, Math.min(r02.f7616f, r7 - r12));
        r12 = r12 + r02.f7616f;
        goto L3
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof e) == false) goto L10;
        e r43 = (e) r42;
        a r02 = r43.f7620a;
        if (this.f7620a.equals(r02) == true) goto L7;
        return false;
    L7:
        if (Objects.equals(this.f7621b, r43.f7621b) == false) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    public final CharSequence f(CharSequence r42) {
        Character r02 = this.f7621b;
        if (r02 != null) goto L5;
        return r42;
    L5:
        char r03 = r02.charValue();
        int r12 = r42.length() - 1;
    L6:
        if (r12 < 0) goto L12;
        if (r42.charAt(r12) != r03) goto L12;
        r12 = r12 - 1;
    L12:
        return r42.subSequence(0, r12 + 1);
    }

    public final int hashCode() {
        return this.f7620a.hashCode() ^ Objects.hashCode(this.f7621b);
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("BaseEncoding.");
        a r12 = this.f7620a;
        r02.append(r12);
        if ((8 % r12.f7614d) == 0) goto L9;
        Character r13 = this.f7621b;
        if (r13 != null) goto L7;
        r02.append(".omitPadding()");
        goto L9
    L7:
        r02.append(".withPadChar('");
        r02.append(r13);
        r02.append("')");
    L9:
        return r02.toString();
    }

    public e(String r32, String r42) {
        this(new a(r32, r42.toCharArray()), '=');
    }
}
