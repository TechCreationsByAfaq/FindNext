package Z2;

/* loaded from: classes.dex */
public final class c extends e {
    public c(String r32, String r42) {
        this(new a(r32, r42.toCharArray()), '=');
    }

    @Override // Z2.e
    public final int b(byte[] r9, CharSequence r10) {
        CharSequence r102 = f(r10);
        int r02 = r102.length();
        a r12 = this.f7620a;
        if (r12.f7617h[r02 % r12.f7615e] == false) goto L16;
        int r03 = 0;
        int r22 = 0;
    L6:
        if (r03 >= r102.length()) goto L14;
        int r52 = r03 + 2;
        int r32 = (r12.a(r102.charAt(r03 + 1)) << 12) | (r12.a(r102.charAt(r03)) << 18);
        int r42 = r22 + 1;
        r9[r22] = (byte) (r32 >>> 16);
        if (r52 < r102.length()) goto L9;
        r22 = r42;
        r03 = r52;
        goto L6
    L9:
        int r6 = r03 + 3;
        int r33 = r32 | (r12.a(r102.charAt(r52)) << 6);
        int r53 = r22 + 2;
        r9[r42] = (byte) ((r33 >>> 8) & 255);
        if (r6 < r102.length()) goto L11;
        r22 = r53;
        r03 = r6;
        goto L6
    L11:
        r03 = r03 + 4;
        r22 = r22 + 3;
        r9[r53] = (byte) ((r33 | r12.a(r102.charAt(r6))) & 255);
        goto L6
    L14:
        return r22;
    L16:
        throw new d("Invalid input length " + r102.length());
    }

    @Override // Z2.e
    public final void e(StringBuilder r7, byte[] r8, int r9) {
        int r12 = 0;
        v0.c.w(0, r9, r8.length);
        int r02 = r9;
    L4:
        if (r02 < 3) goto L6;
        int r42 = r12 + 2;
        int r22 = ((r8[r12 + 1] & 255) << 8) | ((r8[r12] & 255) << 16);
        r12 = r12 + 3;
        int r23 = r22 | (r8[r42] & 255);
        a r43 = this.f7620a;
        r7.append(r43.f7612b[r23 >>> 18]);
        char[] r44 = r43.f7612b;
        r7.append(r44[(r23 >>> 12) & 63]);
        r7.append(r44[(r23 >>> 6) & 63]);
        r7.append(r44[r23 & 63]);
        r02 = r02 - 3;
        goto L4
    L6:
        if (r12 >= r9) goto L10;
        d(r7, r8, r12, r9 - r12);
        return;
    }

    public c(a r12, Character r22) {
        super(r12, r22);
        if (r12.f7612b.length != 64) goto L5;
        boolean r13 = true;
    L6:
        v0.c.q(r13);
        return;
    L5:
        r13 = false;
        goto L6
    }
}
