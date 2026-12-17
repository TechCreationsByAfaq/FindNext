package Y1;

import android.animation.TypeEvaluator;

/* loaded from: classes.dex */
public final class g implements TypeEvaluator {

    /* renamed from: a, reason: collision with root package name */
    public static final g f7389a = null;

    static {
        f7389a = new g();
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float r12, Object r13, Object r14) {
        int r132 = ((Integer) r13).intValue();
        float r02 = ((r132 >> 24) & 255) / 255.0f;
        int r142 = ((Integer) r14).intValue();
        float r42 = ((r142 >> 24) & 255) / 255.0f;
        float r22 = (float) Math.pow(((r132 >> 16) & 255) / 255.0f, 2.2d);
        float r32 = (float) Math.pow(((r132 >> 8) & 255) / 255.0f, 2.2d);
        float r133 = (float) Math.pow((r132 & 255) / 255.0f, 2.2d);
        float r52 = (float) Math.pow(((r142 >> 16) & 255) / 255.0f, 2.2d);
        float r6 = ((((float) Math.pow(((r142 >> 8) & 255) / 255.0f, 2.2d)) - r32) * r12) + r32;
        float r143 = ((((float) Math.pow((r142 & 255) / 255.0f, 2.2d)) - r133) * r12) + r133;
        float r43 = (((r42 - r02) * r12) + r02) * 255.0f;
        float r122 = ((float) Math.pow(((r52 - r22) * r12) + r22, 0.45454545454545453d)) * 255.0f;
        float r134 = ((float) Math.pow(r6, 0.45454545454545453d)) * 255.0f;
        float r144 = ((float) Math.pow(r143, 0.45454545454545453d)) * 255.0f;
        return Integer.valueOf((((Math.round(r122) << 16) | (Math.round(r43) << 24)) | (Math.round(r134) << 8)) | Math.round(r144));
    }
}
