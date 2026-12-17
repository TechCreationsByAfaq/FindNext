package o;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import g1.AbstractC1126h;
import h.AbstractC1133a;
import j1.AbstractC1224a;

/* loaded from: classes.dex */
public abstract class h1 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f13812a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f13813b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f13814c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f13815d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f13816e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f13817f = null;
    public static final int[] g = null;

    static {
        f13812a = new ThreadLocal();
        f13813b = new int[]{-16842910};
        f13814c = new int[]{R.attr.state_focused};
        f13815d = new int[]{R.attr.state_pressed};
        f13816e = new int[]{R.attr.state_checked};
        f13817f = new int[0];
        g = new int[1];
    }

    public static void a(View r32, Context r42) {
        TypedArray r43 = r42.obtainStyledAttributes(AbstractC1133a.j);
    L7:
        th = move-exception;
        r43.recycle();
        throw th;
    L4:
        if (r43.hasValue(117) == true) goto L9;
        Log.e("ThemeUtils", "View " + r32.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");     // Catch: Throwable -> L7
    L9:
        r43.recycle();
    }

    public static int b(Context r42, int r52) {
        ColorStateList r02 = d(r42, r52);
        if (r02 != null) goto L5;
    L8:
        ThreadLocal r03 = f13812a;
        TypedValue r12 = (TypedValue) r03.get();
        if (r12 != null) goto L11;
        r12 = new TypedValue();
        r03.set(r12);
    L11:
        r42.getTheme().resolveAttribute(R.attr.disabledAlpha, r12, true);
        float r04 = r12.getFloat();
        int r43 = c(r42, r52);
        int r53 = Math.round(Color.alpha(r43) * r04);
        int r05 = AbstractC1224a.f12666a;
        if (r53 < 0) goto L18;
        if (r53 > 255) goto L18;
        return (r43 & 16777215) | (r53 << 24);
    L18:
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    L5:
        if (r02.isStateful() == false) goto L8;
        return r02.getColorForState(f13813b, r02.getDefaultColor());
    }

    public static int c(Context r22, int r32) {
        int[] r02 = g;
        r02[0] = r32;
        TypedArray r23 = r22.obtainStyledAttributes(null, r02);
        int r33 = r23.getColor(0, 0);     // Catch: Throwable -> L6
        r23.recycle();
        return r33;
    L6:
        th = move-exception;
        r23.recycle();
        throw th;
    }

    public static ColorStateList d(Context r22, int r32) {
        int[] r02 = g;
        r02[0] = r32;
        TypedArray r33 = r22.obtainStyledAttributes(null, r02);
    L13:
        th = move-exception;
        r33.recycle();
        throw th;
    L4:
        if (r33.hasValue(0) == false) goto L10;
        int r03 = r33.getResourceId(0, 0);     // Catch: Throwable -> L13
        if (r03 == 0) goto L10;
        ColorStateList r23 = AbstractC1126h.getColorStateList(r22, r03);     // Catch: Throwable -> L13
        if (r23 == null) goto L10;
    L11:
        r33.recycle();
        return r23;
    L10:
        r23 = r33.getColorStateList(0);     // Catch: Throwable -> L13
        goto L11
    }
}
