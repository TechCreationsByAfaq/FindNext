package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public class ActivityChooserView$InnerLayout extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f8820a = null;

    static {
        f8820a = new int[]{R.attr.background};
    }

    public ActivityChooserView$InnerLayout(Context r32, AttributeSet r42) {
        super(r32, r42);
        TypedArray r43 = r32.obtainStyledAttributes(r42, f8820a);
        if (r43.hasValue(0) == false) goto L7;
        int r12 = r43.getResourceId(0, 0);
        if (r12 == 0) goto L7;
        Drawable r33 = AbstractC1693g.C(r32, r12);
    L8:
        setBackgroundDrawable(r33);
        r43.recycle();
        return;
    L7:
        r33 = r43.getDrawable(0);
        goto L8
    }
}
