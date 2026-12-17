package m0;

import l0.M;

/* renamed from: m0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1344k extends AbstractC1336c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13361d;

    public /* synthetic */ C1344k(int r12, int r22, long r32, String r52) {
        this.f13361d = r22;
        super(r52, r32, r12);
    }

    @Override // m0.AbstractC1336c
    public final float a(int r22) {
        switch(this.f13361d) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        return 2.0f;
    L6:
        if (r22 != 0) goto L8;
        return 100.0f;
    L8:
        return 128.0f;
    }

    @Override // m0.AbstractC1336c
    public final float b(int r22) {
        switch(this.f13361d) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        return -2.0f;
    L6:
        if (r22 != 0) goto L8;
        return 0.0f;
    L8:
        return -128.0f;
    }

    @Override // m0.AbstractC1336c
    public final long d(float r52, float r6, float r7) {
        switch(this.f13361d) {
            case 0: goto L20;
            default: goto L5;
        };
    L5:
        if (r52 >= (-2.0f)) goto L7;
        r52 = -2.0f;
    L7:
        float r02 = 2.0f;
        if (r52 <= 2.0f) goto L11;
        r52 = 2.0f;
    L11:
        if (r6 >= (-2.0f)) goto L14;
        r6 = -2.0f;
    L14:
        if (r6 > 2.0f) goto L18;
        r02 = r6;
    L18:
        return (Float.floatToRawIntBits(r52) << 32) | (Float.floatToRawIntBits(r02) & 4294967295L);
    L20:
        if (r52 >= 0.0f) goto L23;
        r52 = 0.0f;
    L23:
        if (r52 <= 100.0f) goto L26;
        r52 = 100.0f;
    L26:
        if (r6 >= (-128.0f)) goto L29;
        r6 = -128.0f;
    L29:
        if (r6 <= 128.0f) goto L31;
        r6 = 128.0f;
    L31:
        float r53 = (r52 + 16.0f) / 116.0f;
        float r62 = (r6 * 0.002f) + r53;
        if (r62 <= 0.20689656f) goto L34;
        float r03 = (r62 * r62) * r62;
    L36:
        if (r53 <= 0.20689656f) goto L38;
        float r63 = (r53 * r53) * r53;
    L39:
        float[] r54 = AbstractC1343j.f13360e;
        float r04 = r03 * r54[0];
        float r64 = r63 * r54[1];
        return (Float.floatToRawIntBits(r64) & 4294967295L) | (Float.floatToRawIntBits(r04) << 32);
    L38:
        r63 = (r53 - 0.13793103f) * 0.12841855f;
        goto L39
    L34:
        r03 = (r62 - 0.13793103f) * 0.12841855f;
        goto L36
    }

    @Override // m0.AbstractC1336c
    public final float e(float r22, float r32, float r42) {
        switch(this.f13361d) {
            case 0: goto L12;
            default: goto L5;
        };
    L5:
        if (r42 >= (-2.0f)) goto L8;
        r42 = -2.0f;
    L8:
        if (r42 > 2.0f) goto L10;
        return r42;
    L10:
        return 2.0f;
    L12:
        if (r22 >= 0.0f) goto L15;
        r22 = 0.0f;
    L15:
        if (r22 <= 100.0f) goto L18;
        r22 = 100.0f;
    L18:
        if (r42 >= (-128.0f)) goto L21;
        r42 = -128.0f;
    L21:
        if (r42 <= 128.0f) goto L23;
        r42 = 128.0f;
    L23:
        float r23 = ((r22 + 16.0f) / 116.0f) - (r42 * 0.005f);
        if (r23 <= 0.20689656f) goto L26;
        float r33 = (r23 * r23) * r23;
    L28:
        return r33 * AbstractC1343j.f13360e[2];
    L26:
        r33 = 0.12841855f * (r23 - 0.13793103f);
        goto L28
    }

    @Override // m0.AbstractC1336c
    public final long f(float r7, float r8, float r9, float r10, AbstractC1336c r11) {
        switch(this.f13361d) {
            case 0: goto L25;
            default: goto L5;
        };
    L25:
        float[] r02 = AbstractC1343j.f13360e;
        float r72 = r7 / r02[0];
        float r82 = r8 / r02[1];
        float r92 = r9 / r02[2];
        if (r72 <= 0.008856452f) goto L28;
        float r73 = (float) Math.cbrt(r72);
    L30:
        if (r82 <= 0.008856452f) goto L32;
        float r83 = (float) Math.cbrt(r82);
    L34:
        if (r92 <= 0.008856452f) goto L36;
        float r93 = (float) Math.cbrt(r92);
    L37:
        float r03 = (116.0f * r83) - 16.0f;
        float r74 = (r73 - r83) * 500.0f;
        float r84 = (r83 - r93) * 200.0f;
        if (r03 >= 0.0f) goto L41;
        r03 = 0.0f;
    L41:
        if (r03 <= 100.0f) goto L44;
        r03 = 100.0f;
    L44:
        if (r74 >= (-128.0f)) goto L46;
        r74 = -128.0f;
    L46:
        float r12 = 128.0f;
        if (r74 <= 128.0f) goto L50;
        r74 = 128.0f;
    L50:
        if (r84 >= (-128.0f)) goto L53;
        r84 = -128.0f;
    L53:
        if (r84 > 128.0f) goto L57;
        r12 = r84;
    L57:
        return M.b(r03, r74, r12, r10, r11);
    L36:
        r93 = (r92 * 7.787037f) + 0.13793103f;
        goto L37
    L32:
        r83 = (r82 * 7.787037f) + 0.13793103f;
        goto L34
    L28:
        r73 = (r72 * 7.787037f) + 0.13793103f;
        goto L30
    L5:
        if (r7 >= (-2.0f)) goto L7;
        r7 = -2.0f;
    L7:
        float r13 = 2.0f;
        if (r7 <= 2.0f) goto L11;
        r7 = 2.0f;
    L11:
        if (r8 >= (-2.0f)) goto L14;
        r8 = -2.0f;
    L14:
        if (r8 <= 2.0f) goto L17;
        r8 = 2.0f;
    L17:
        if (r9 >= (-2.0f)) goto L20;
        r9 = -2.0f;
    L20:
        if (r9 > 2.0f) goto L24;
        r13 = r9;
    L24:
        return M.b(r7, r8, r13, r10, r11);
    }
}
