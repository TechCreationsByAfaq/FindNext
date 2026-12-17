package A;

/* renamed from: A.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0014h {

    /* renamed from: a, reason: collision with root package name */
    public static final T f131a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final T f132b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final T f133c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0007c f134d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C0007c f135e = null;

    static {
        f131a = new T(4);
        f132b = new T(3);
        f133c = new T(5);
        f134d = new C0007c(0);
        new C0007c(3);
        f135e = new C0007c(2);
        new C0007c(1);
    }

    public static void a(int r52, int[] r6, int[] r7, boolean r8) {
        int r02 = r6.length;
        int r12 = 0;
        int r22 = 0;
        int r32 = 0;
    L3:
        if (r22 >= r02) goto L5;
        r32 = r32 + r6[r22];
        r22 = r22 + 1;
        goto L3
    L5:
        float r53 = (r52 - r32) / 2;
        if (r8 == true) goto L10;
        int r82 = r6.length;
        int r03 = 0;
    L8:
        if (r12 >= r82) goto L14;
        int r23 = r6[r12];
        r7[r03] = Math.round(r53);
        r53 = r53 + r23;
        r12 = r12 + 1;
        r03 = r03 + 1;
        goto L8
    L14:
        return;
    L10:
        int r83 = r6.length;
    L11:
        r83 = r83 - 1;
        if ((-1) >= r83) goto L18;
        int r04 = r6[r83];
        r7[r83] = Math.round(r53);
        r53 = r53 + r04;
        goto L11
    }

    public static void b(int[] r52, int[] r6, boolean r7) {
        int r02 = 0;
        if (r7 == true) goto L7;
        int r72 = r52.length;
        int r12 = 0;
        int r22 = 0;
    L5:
        if (r02 >= r72) goto L11;
        int r32 = r52[r02];
        r6[r12] = r22;
        r22 = r22 + r32;
        r02 = r02 + 1;
        r12 = r12 + 1;
        goto L5
    L11:
        return;
    L7:
        int r73 = r52.length;
    L8:
        r73 = r73 - 1;
        if ((-1) >= r73) goto L14;
        int r13 = r52[r73];
        r6[r73] = r02;
        r02 = r02 + r13;
        goto L8
    }

    public static void c(int r52, int[] r6, int[] r7, boolean r8) {
        int r02 = r6.length;
        int r12 = 0;
        int r22 = 0;
        int r32 = 0;
    L3:
        if (r22 >= r02) goto L5;
        r32 = r32 + r6[r22];
        r22 = r22 + 1;
        goto L3
    L5:
        int r53 = r52 - r32;
        if (r8 == true) goto L10;
        int r82 = r6.length;
        int r03 = 0;
    L8:
        if (r12 >= r82) goto L14;
        int r23 = r6[r12];
        r7[r03] = r53;
        r53 = r53 + r23;
        r12 = r12 + 1;
        r03 = r03 + 1;
        goto L8
    L14:
        return;
    L10:
        int r83 = r6.length;
    L11:
        r83 = r83 - 1;
        if ((-1) >= r83) goto L18;
        int r04 = r6[r83];
        r7[r83] = r53;
        r53 = r53 + r04;
        goto L11
    }

    public static void d(int r6, int[] r7, int[] r8, boolean r9) {
        int r02 = r7.length;
        int r12 = 0;
        int r22 = 0;
        int r32 = 0;
    L3:
        if (r22 >= r02) goto L6;
        r32 = r32 + r7[r22];
        r22 = r22 + 1;
        goto L3
    L6:
        if (r7.length != 0) goto L8;
        float r62 = 0.0f;
    L9:
        float r03 = r62 / 2;
        if (r9 == true) goto L14;
        int r92 = r7.length;
        int r23 = 0;
    L12:
        if (r12 >= r92) goto L18;
        int r33 = r7[r12];
        r8[r23] = Math.round(r03);
        r03 = r03 + (r33 + r62);
        r12 = r12 + 1;
        r23 = r23 + 1;
        goto L12
    L18:
        return;
    L14:
        int r93 = r7.length;
    L15:
        r93 = r93 - 1;
        if ((-1) >= r93) goto L22;
        int r13 = r7[r93];
        r8[r93] = Math.round(r03);
        r03 = r03 + (r13 + r62);
        goto L15
    L22:
        return;
    L8:
        r62 = (r6 - r32) / r7.length;
        goto L9
    }

    public static void e(int r6, int[] r7, int[] r8, boolean r9) {
        if (r7.length != 0) goto L5;
        return;
    L5:
        int r02 = r7.length;
        int r12 = 0;
        int r22 = 0;
        int r32 = 0;
    L6:
        if (r22 >= r02) goto L8;
        r32 = r32 + r7[r22];
        r22 = r22 + 1;
        goto L6
    L8:
        float r62 = (r6 - r32) / Math.max(r7.length - 1, 1);
        if (r9 == true) goto L11;
    L13:
        float r03 = 0.0f;
    L14:
        if (r9 == true) goto L18;
        int r92 = r7.length;
        int r23 = 0;
    L16:
        if (r12 >= r92) goto L22;
        int r33 = r7[r12];
        r8[r23] = Math.round(r03);
        r03 = r03 + (r33 + r62);
        r12 = r12 + 1;
        r23 = r23 + 1;
        goto L16
    L22:
        return;
    L18:
        int r93 = r7.length - 1;
    L20:
        if ((-1) >= r93) goto L26;
        int r13 = r7[r93];
        r8[r93] = Math.round(r03);
        r03 = r03 + (r13 + r62);
        r93 = r93 - 1;
        goto L20
    L26:
        return;
    L11:
        if (r7.length != 1) goto L13;
        r03 = r62;
        goto L14
    }

    public static void f(int r6, int[] r7, int[] r8, boolean r9) {
        int r02 = r7.length;
        int r12 = 0;
        int r22 = 0;
        int r32 = 0;
    L3:
        if (r22 >= r02) goto L5;
        r32 = r32 + r7[r22];
        r22 = r22 + 1;
        goto L3
    L5:
        float r62 = (r6 - r32) / (r7.length + 1);
        if (r9 == true) goto L10;
        int r92 = r7.length;
        float r23 = r62;
        int r03 = 0;
    L8:
        if (r12 >= r92) goto L14;
        int r33 = r7[r12];
        r8[r03] = Math.round(r23);
        r23 = r23 + (r33 + r62);
        r12 = r12 + 1;
        r03 = r03 + 1;
        goto L8
    L14:
        return;
    L10:
        int r93 = r7.length - 1;
        float r04 = r62;
    L12:
        if ((-1) >= r93) goto L18;
        int r13 = r7[r93];
        r8[r93] = Math.round(r04);
        r04 = r04 + (r13 + r62);
        r93 = r93 - 1;
        goto L12
    }

    public static C0011e g(float r32) {
        return new C0011e(r32, true, C0013g.f125a);
    }
}
