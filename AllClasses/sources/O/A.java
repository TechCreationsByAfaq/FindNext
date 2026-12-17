package O;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class A {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f4350a = false;

    static {
        f4350a = kotlin.jvm.internal.l.c(Build.DEVICE, "layoutlib");
    }

    public static final r a(ViewGroup r42) {
        int r02 = r42.getChildCount();
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L8;
        View r22 = r42.getChildAt(r12);
        if ((r22 instanceof r) == true) goto L12;
        r12 = r12 + 1;
        goto L3
    L12:
        return (r) r22;
    L8:
        r r23 = new r(r42.getContext());
        r42.addView(r23);
        return r23;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.ViewParent] */
    public static final ViewGroup b(View r22) {
    L3:
        if ((r22 instanceof ViewGroup) == true) goto L10;
        ?? r02 = r22.getParent();
        if ((r02 instanceof View) == false) goto L8;
        r22 = r02;
        goto L3
    L8:
        throw new IllegalArgumentException(("Couldn't find a valid parent for " + r22 + ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?").toString());
    L10:
        return (ViewGroup) r22;
    }
}
