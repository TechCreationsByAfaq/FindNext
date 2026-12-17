package Z2;

/* loaded from: classes.dex */
public final class b extends e {

    /* renamed from: d, reason: collision with root package name */
    public final char[] f7618d;

    public b(a r52) {
        super(r52, null);
        this.f7618d = new char[512];
        char[] r53 = r52.f7612b;
        int r22 = 0;
        if (r53.length != 16) goto L5;
        boolean r02 = true;
    L6:
        v0.c.q(r02);
    L8:
        if (r22 >= 256) goto L10;
        char[] r03 = this.f7618d;
        r03[r22] = r53[r22 >>> 4];
        r03[r22 | 256] = r53[r22 & 15];
        r22 = r22 + 1;
        goto L8
    L10:
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // Z2.e
    public final int b(byte[] r6, CharSequence r7) {
        if ((r7.length() % 2) == 1) goto L10;
        int r02 = 0;
        int r12 = 0;
    L6:
        if (r02 >= r7.length()) goto L8;
        char r22 = r7.charAt(r02);
        a r32 = this.f7620a;
        r6[r12] = (byte) ((r32.a(r22) << 4) | r32.a(r7.charAt(r02 + 1)));
        r02 = r02 + 2;
        r12 = r12 + 1;
        goto L6
    L8:
        return r12;
    L10:
        throw new d("Invalid input length " + r7.length());
    }

    @Override // Z2.e
    public final void e(StringBuilder r52, byte[] r6, int r7) {
        int r12 = 0;
        v0.c.w(0, r7, r6.length);
    L3:
        if (r12 >= r7) goto L5;
        int r02 = r6[r12] & 255;
        char[] r22 = this.f7618d;
        r52.append(r22[r02]);
        r52.append(r22[r02 | 256]);
        r12 = r12 + 1;
        goto L3
    }
}
