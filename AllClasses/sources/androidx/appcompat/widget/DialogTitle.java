package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.Layout;
import android.util.AttributeSet;
import h.AbstractC1133a;
import o.C1439d0;

/* loaded from: classes.dex */
public class DialogTitle extends C1439d0 {
    public DialogTitle(Context r12, AttributeSet r22) {
        super(r12, r22);
    }

    @Override // o.C1439d0, android.widget.TextView, android.view.View
    public final void onMeasure(int r7, int r8) {
        super.onMeasure(r7, r8);
        Layout r02 = getLayout();
        if (r02 == null) goto L13;
        int r12 = r02.getLineCount();
        if (r12 > 0) goto L7;
        return;
    L7:
        if (r02.getEllipsisCount(r12 - 1) <= 0) goto L15;
        setSingleLine(false);
        setMaxLines(2);
        TypedArray r13 = getContext().obtainStyledAttributes(null, AbstractC1133a.f12225w, R.attr.textAppearanceMedium, R.style.TextAppearance.Medium);
        int r22 = r13.getDimensionPixelSize(0, 0);
        if (r22 == 0) goto L11;
        setTextSize(0, r22);
    L11:
        r13.recycle();
        super.onMeasure(r7, r8);
        return;
    L15:
        return;
    }
}
