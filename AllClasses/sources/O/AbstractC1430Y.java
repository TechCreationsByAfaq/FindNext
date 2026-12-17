package o;

import android.widget.TextView;

/* renamed from: o.Y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1430Y {
    public static int a(TextView r02) {
        return r02.getAutoSizeStepGranularity();
    }

    public static void b(TextView r02, int r12, int r22, int r32, int r42) {
        r02.setAutoSizeTextTypeUniformWithConfiguration(r12, r22, r32, r42);
    }

    public static void c(TextView r02, int[] r12, int r22) {
        r02.setAutoSizeTextTypeUniformWithPresetSizes(r12, r22);
    }

    public static boolean d(TextView r02, String r12) {
        return r02.setFontVariationSettings(r12);
    }
}
