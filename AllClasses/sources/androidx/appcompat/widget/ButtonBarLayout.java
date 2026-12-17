package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.neartrack.familygps.R;
import h.AbstractC1133a;
import java.util.WeakHashMap;
import r1.N;

/* loaded from: classes.dex */
public class ButtonBarLayout extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    public boolean f8821a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f8822b;

    /* renamed from: c, reason: collision with root package name */
    public int f8823c;

    public ButtonBarLayout(Context r8, AttributeSet r9) {
        super(r8, r9);
        this.f8823c = -1;
        int[] r32 = AbstractC1133a.f12213k;
        TypedArray r02 = r8.obtainStyledAttributes(r9, r32);
        N.g(this, r8, r32, r9, r02, 0);
        this.f8821a = r02.getBoolean(0, true);
        r02.recycle();
        if (getOrientation() != 1) goto L6;
        setStacked(this.f8821a);
        return;
    }

    private void setStacked(boolean r22) {
        if (this.f8822b == r22) goto L20;
        if (r22 == true) goto L6;
    L7:
        this.f8822b = r22;
        setOrientation(r22 ? 1 : 0);
        if (r22 == false) goto L10;
        int r02 = 8388613;
    L11:
        setGravity(r02);
        View r03 = findViewById(R.id.spacer);
        if (r03 == null) goto L17;
        if (r22 == false) goto L15;
        int r23 = 8;
    L16:
        r03.setVisibility(r23);
        goto L17
    L15:
        r23 = 4;
    L17:
        int r24 = getChildCount() - 2;
    L18:
        if (r24 < 0) goto L23;
        bringChildToFront(getChildAt(r24));
        r24 = r24 - 1;
        goto L18
    L23:
        return;
    L10:
        r02 = 80;
        goto L11
    L6:
        if (this.f8821a == true) goto L7;
        return;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int r7, int r8) {
        int r12 = View.MeasureSpec.getSize(r7);
        int r32 = 0;
        if (this.f8821a == false) goto L11;
        if (r12 > this.f8823c) goto L7;
    L9:
        this.f8823c = r12;
        goto L11
    L7:
        if (this.f8822b == false) goto L9;
        setStacked(false);
    L11:
        if (this.f8822b == false) goto L13;
    L15:
        int r13 = r7;
        boolean r22 = false;
    L16:
        super.onMeasure(r13, r8);
        if (this.f8821a == true) goto L19;
    L23:
        if (r22 == false) goto L25;
        super.onMeasure(r7, r8);
    L25:
        int r14 = getChildCount();
        int r23 = 0;
    L26:
        int r42 = -1;
        if (r23 >= r14) goto L32;
        if (getChildAt(r23).getVisibility() == 0) goto L33;
        r23 = r23 + 1;
    L33:
        if (r23 < 0) goto L46;
        View r15 = getChildAt(r23);
        LinearLayout.LayoutParams r33 = (LinearLayout.LayoutParams) r15.getLayoutParams();
        int r16 = ((r15.getMeasuredHeight() + getPaddingTop()) + r33.topMargin) + r33.bottomMargin;
        if (this.f8822b == false) goto L45;
        int r24 = r23 + 1;
        int r34 = getChildCount();
    L37:
        if (r24 >= r34) goto L42;
        if (getChildAt(r24).getVisibility() == 0) goto L40;
        r24 = r24 + 1;
        goto L37
    L40:
        r42 = r24;
    L42:
        if (r42 < 0) goto L44;
        r32 = (getChildAt(r42).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f))) + r16;
        goto L46
    L44:
        r32 = r16;
        goto L46
    L45:
        r32 = getPaddingBottom() + r16;
    L46:
        WeakHashMap r02 = N.f15274a;
        if (getMinimumHeight() == r32) goto L56;
        setMinimumHeight(r32);
        if (r8 != 0) goto L57;
        super.onMeasure(r7, r8);
        return;
    L57:
        return;
    L56:
        return;
    L32:
        r23 = -1;
        goto L33
    L19:
        if (this.f8822b == true) goto L23;
        if ((getMeasuredWidthAndState() & (-16777216)) != 16777216) goto L23;
        setStacked(true);
        r22 = true;
        goto L23
    L13:
        if (View.MeasureSpec.getMode(r7) != 1073741824) goto L15;
        r13 = View.MeasureSpec.makeMeasureSpec(r12, Integer.MIN_VALUE);
        r22 = true;
        goto L16
    }

    public void setAllowStacking(boolean r22) {
        if (this.f8821a == r22) goto L11;
        this.f8821a = r22;
        if (r22 == false) goto L7;
    L9:
        requestLayout();
        return;
    L7:
        if (this.f8822b == false) goto L9;
        setStacked(false);
        goto L9
    }
}
