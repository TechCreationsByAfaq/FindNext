package m0;

import l0.C1292u;

/* renamed from: m0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1340g {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1336c f13351a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC1336c f13352b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC1336c f13353c;

    /* renamed from: d, reason: collision with root package name */
    public final float[] f13354d;

    public C1340g(AbstractC1336c r12, AbstractC1336c r22, AbstractC1336c r32, float[] r42) {
        this.f13351a = r12;
        this.f13352b = r22;
        this.f13353c = r32;
        this.f13354d = r42;
    }

    public long a(long r10) {
        float r02 = C1292u.h(r10);
        float r12 = C1292u.g(r10);
        float r22 = C1292u.e(r10);
        float r7 = C1292u.d(r10);
        AbstractC1336c r102 = this.f13352b;
        long r32 = r102.d(r02, r12, r22);
        float r11 = Float.intBitsToFloat((int) (r32 >> 32));
        float r33 = Float.intBitsToFloat((int) (r32 & 4294967295L));
        float r103 = r102.e(r02, r12, r22);
        float[] r03 = this.f13354d;
        if (r03 == null) goto L5;
        r11 = r11 * r03[0];
        r33 = r33 * r03[1];
        r103 = r103 * r03[2];
    L5:
        float r42 = r11;
        float r52 = r33;
        AbstractC1336c r34 = this.f13353c;
        return r34.f(r42, r52, r103, r7, this.f13351a);
    }

    public C1340g(AbstractC1336c r12, AbstractC1336c r13, int r14) {
        long r42 = r12.f13328b;
        long r6 = AbstractC1335b.f13322a;
        if (AbstractC1335b.a(r42, r6) == false) goto L5;
        AbstractC1336c r43 = AbstractC1343j.a(r12);
    L7:
        if (AbstractC1335b.a(r13.f13328b, r6) == false) goto L9;
        AbstractC1336c r52 = AbstractC1343j.a(r13);
    L10:
        float[] r8 = null;
        if (r14 != 3) goto L28;
        boolean r142 = AbstractC1335b.a(r12.f13328b, r6);
        boolean r62 = AbstractC1335b.a(r13.f13328b, r6);
        if (r142 == false) goto L16;
        if (r62 == true) goto L28;
    L16:
        if (r142 == true) goto L18;
        if (r62 == false) goto L28;
    L18:
        if (r142 == true) goto L21;
        r12 = r13;
    L21:
        float[] r7 = AbstractC1343j.f13360e;
        C1352s r122 = ((C1350q) r12).f13374d;
        if (r142 == false) goto L24;
        float[] r143 = r122.a();
    L25:
        if (r62 == false) goto L27;
        r7 = r122.a();
    L27:
        r8 = new float[]{r143[0] / r7[0], r143[1] / r7[1], r143[2] / r7[2]};
        goto L28
    L24:
        r143 = r7;
    L28:
        this(r13, r43, r52, r8);
        return;
    L9:
        r52 = r13;
        goto L10
    L5:
        r43 = r12;
        goto L7
    }
}
