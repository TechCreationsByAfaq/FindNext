package o;

import android.R;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* renamed from: o.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1463p0 {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f13886a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f13887b = null;

    static {
        f13886a = new int[]{R.attr.state_checked};
        f13887b = new int[0];
        new Rect();
    }

    public static void a(Drawable r32) {
        String r02 = r32.getClass().getName();
        int r12 = Build.VERSION.SDK_INT;
        if (r12 >= 29) goto L5;
        return;
    L5:
        if (r12 < 31) goto L7;
        return;
    L7:
        if ("android.graphics.drawable.ColorStateListDrawable".equals(r02) == false) goto L19;
        int[] r03 = r32.getState();
        if (r03 != null) goto L11;
    L14:
        r32.setState(f13886a);
    L15:
        r32.setState(r03);
        return;
    L11:
        if (r03.length == 0) goto L14;
        r32.setState(f13887b);
        goto L15
    }

    public static PorterDuff.Mode b(int r12, PorterDuff.Mode r22) {
        if (r12 == 3) goto L21;
        if (r12 == 5) goto L19;
        if (r12 == 9) goto L17;
        switch(r12) {
            case 14: goto L15;
            case 15: goto L13;
            case 16: goto L11;
            default: goto L9;
        };
    L9:
        return r22;
    L11:
        return PorterDuff.Mode.ADD;
    L13:
        return PorterDuff.Mode.SCREEN;
    L15:
        return PorterDuff.Mode.MULTIPLY;
    L17:
        return PorterDuff.Mode.SRC_ATOP;
    L19:
        return PorterDuff.Mode.SRC_IN;
    L21:
        return PorterDuff.Mode.SRC_OVER;
    }
}
