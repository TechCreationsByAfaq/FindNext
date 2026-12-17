package j1;

import android.graphics.Color;

/* renamed from: j1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1224a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f12666a = 0;

    static {
        new ThreadLocal();
    }

    public static int a(double r17, double r19, double r21) {
        double r02 = (((-0.4986d) * r21) + (((-1.5372d) * r19) + (3.2406d * r17))) / 100.0d;
        double r42 = ((0.0415d * r21) + ((1.8758d * r19) + ((-0.9689d) * r17))) / 100.0d;
        double r6 = ((1.057d * r21) + (((-0.204d) * r19) + (0.0557d * r17))) / 100.0d;
        if (r02 <= 0.0031308d) goto L5;
        double r03 = (Math.pow(r02, 0.4166666666666667d) * 1.055d) - 0.055d;
    L7:
        if (r42 <= 0.0031308d) goto L9;
        double r43 = (Math.pow(r42, 0.4166666666666667d) * 1.055d) - 0.055d;
    L11:
        if (r6 <= 0.0031308d) goto L13;
        double r22 = (Math.pow(r6, 0.4166666666666667d) * 1.055d) - 0.055d;
    L14:
        int r04 = (int) Math.round(r03 * 255.0d);
        int r8 = 0;
        if (r04 >= 0) goto L17;
        int r05 = 0;
    L18:
        int r44 = (int) Math.round(r43 * 255.0d);
        if (r44 >= 0) goto L21;
        int r45 = 0;
    L22:
        int r23 = (int) Math.round(r22 * 255.0d);
        if (r23 < 0) goto L27;
        r8 = Math.min(r23, 255);
    L27:
        return Color.rgb(r05, r45, r8);
    L21:
        r45 = Math.min(r44, 255);
        goto L22
    L17:
        r05 = Math.min(r04, 255);
        goto L18
    L13:
        r22 = r6 * 12.92d;
        goto L14
    L9:
        r43 = r42 * 12.92d;
        goto L11
    L5:
        r03 = r02 * 12.92d;
        goto L7
    }

    public static int b(int r6, int r7) {
        int r02 = Color.alpha(r7);
        int r12 = Color.alpha(r6);
        int r32 = 255 - r12;
        int r22 = 255 - ((r32 * (255 - r02)) / 255);
        return Color.argb(r22, c(Color.red(r6), r12, Color.red(r7), r02, r22), c(Color.green(r6), r12, Color.green(r7), r02, r22), c(Color.blue(r6), r12, Color.blue(r7), r02, r22));
    }

    public static int c(int r02, int r12, int r22, int r32, int r42) {
        if (r42 != 0) goto L5;
        return 0;
    L5:
        int r03 = (r02 * 255) * r12;
        int r13 = 255 - r12;
        return ((r13 * (r22 * r32)) + r03) / (r42 * 255);
    }
}
