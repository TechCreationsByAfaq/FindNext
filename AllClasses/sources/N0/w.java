package N0;

import android.text.Layout;

/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static final Layout.Alignment f4104a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Layout.Alignment f4105b = null;

    static {
        Layout.Alignment[] r02 = Layout.Alignment.values();
        Layout.Alignment r12 = Layout.Alignment.ALIGN_NORMAL;
        int r22 = r02.length;
        int r42 = 0;
        Layout.Alignment r32 = r12;
    L3:
        if (r42 >= r22) goto L11;
        Layout.Alignment r52 = r02[r42];
        if (kotlin.jvm.internal.l.c(r52.name(), "ALIGN_LEFT") == false) goto L8;
        r12 = r52;
    L10:
        r42 = r42 + 1;
        goto L3
    L8:
        if (kotlin.jvm.internal.l.c(r52.name(), "ALIGN_RIGHT") == false) goto L10;
        r32 = r52;
        goto L10
    L11:
        f4104a = r12;
        f4105b = r32;
    }
}
