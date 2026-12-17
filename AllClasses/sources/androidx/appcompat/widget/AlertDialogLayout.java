package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.neartrack.familygps.R;
import java.util.WeakHashMap;
import o.A0;
import o.C1483z0;
import r1.N;

/* loaded from: classes.dex */
public class AlertDialogLayout extends A0 {
    public AlertDialogLayout(Context r22, AttributeSet r32) {
        super(r22, r32, 0);
    }

    public static int k(View r32) {
        WeakHashMap r02 = N.f15274a;
        int r03 = r32.getMinimumHeight();
        if (r03 <= 0) goto L6;
        return r03;
    L6:
        if ((r32 instanceof ViewGroup) == false) goto L11;
        ViewGroup r33 = (ViewGroup) r32;
        if (r33.getChildCount() != 1) goto L11;
        return k(r33.getChildAt(0));
    L11:
        return 0;
    }

    @Override // o.A0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        int r02 = getPaddingLeft();
        int r142 = r14 - r12;
        int r122 = r142 - getPaddingRight();
        int r143 = (r142 - r02) - getPaddingRight();
        int r16 = getMeasuredHeight();
        int r22 = getChildCount();
        int r32 = getGravity();
        int r42 = r32 & 112;
        int r33 = r32 & 8388615;
        if (r42 != 16) goto L5;
        int r132 = (((r15 - r13) - r16) / 2) + getPaddingTop();
    L9:
        Drawable r152 = getDividerDrawable();
        int r17 = 0;
        if (r152 != null) goto L12;
        int r153 = 0;
    L13:
        if (r17 >= r22) goto L34;
        View r43 = getChildAt(r17);
        if (r43 == null) goto L33;
        if (r43.getVisibility() == 8) goto L33;
        int r52 = r43.getMeasuredWidth();
        int r6 = r43.getMeasuredHeight();
        C1483z0 r7 = (C1483z0) r43.getLayoutParams();
        int r8 = ((LinearLayout.LayoutParams) r7).gravity;
        if (r8 >= 0) goto L21;
        r8 = r33;
    L21:
        WeakHashMap r9 = N.f15274a;
        int r82 = Gravity.getAbsoluteGravity(r8, getLayoutDirection()) & 7;
        if (r82 != 1) goto L24;
        int r83 = (((r143 - r52) / 2) + r02) + ((LinearLayout.LayoutParams) r7).leftMargin;
        int r92 = ((LinearLayout.LayoutParams) r7).rightMargin;
    L27:
        int r84 = r83 - r92;
    L30:
        if (j(r17) == false) goto L32;
        r132 = r132 + r153;
    L32:
        int r133 = r132 + ((LinearLayout.LayoutParams) r7).topMargin;
        r43.layout(r84, r133, r52 + r84, r133 + r6);
        r132 = (r6 + ((LinearLayout.LayoutParams) r7).bottomMargin) + r133;
        goto L33
    L24:
        if (r82 == 5) goto L26;
        r84 = ((LinearLayout.LayoutParams) r7).leftMargin + r02;
        goto L30
    L26:
        r83 = r122 - r52;
        r92 = ((LinearLayout.LayoutParams) r7).rightMargin;
    L33:
        r17 = r17 + 1;
        goto L13
    L34:
        return;
    L12:
        r153 = r152.getIntrinsicHeight();
        goto L13
    L5:
        if (r42 == 80) goto L7;
        r132 = getPaddingTop();
        goto L9
    L7:
        r132 = ((getPaddingTop() + r15) - r13) - r16;
        goto L9
    }

    @Override // o.A0, android.view.View
    public final void onMeasure(int r17, int r18) {
        int r7 = getChildCount();
        View r12 = null;
        View r32 = null;
        View r42 = null;
        int r52 = 0;
    L4:
        if (r52 >= r7) goto L22;
        View r9 = getChildAt(r52);
        if (r9.getVisibility() == 8) goto L21;
        int r8 = r9.getId();
        if (r8 != R.id.topPanel) goto L12;
        r12 = r9;
        goto L21
    L12:
        if (r8 != R.id.buttonPanel) goto L15;
        r32 = r9;
        goto L21
    L15:
        if (r8 != R.id.contentPanel) goto L17;
    L18:
        if (r42 != null) goto L19;
        r42 = r9;
    L19:
        super.onMeasure(r17, r18);
        return;
    L17:
        if (r8 != R.id.customPanel) goto L19;
    L21:
        r52 = r52 + 1;
        goto L4
    L22:
        int r53 = View.MeasureSpec.getMode(r18);
        int r92 = View.MeasureSpec.getSize(r18);
        int r10 = View.MeasureSpec.getMode(r17);
        int r122 = getPaddingBottom() + getPaddingTop();
        if (r12 == null) goto L25;
        r12.measure(r17, 0);
        r122 = r122 + r12.getMeasuredHeight();
        int r13 = View.combineMeasuredStates(0, r12.getMeasuredState());
    L26:
        if (r32 == null) goto L28;
        r32.measure(r17, 0);
        int r11 = k(r32);
        int r132 = r32.getMeasuredHeight() - r11;
        r122 = r122 + r11;
        r13 = View.combineMeasuredStates(r13, r32.getMeasuredState());
    L29:
        if (r42 == null) goto L34;
        if (r53 != 0) goto L32;
        int r14 = 0;
    L33:
        r42.measure(r17, r14);
        int r142 = r42.getMeasuredHeight();
        r122 = r122 + r142;
        r13 = View.combineMeasuredStates(r13, r42.getMeasuredState());
    L35:
        int r93 = r92 - r122;
        if (r32 == null) goto L41;
        int r123 = r122 - r11;
        int r133 = Math.min(r93, r132);
        if (r133 <= 0) goto L40;
        r93 = r93 - r133;
        r11 = r11 + r133;
    L40:
        r32.measure(r17, View.MeasureSpec.makeMeasureSpec(r11, 1073741824));
        r122 = r123 + r32.getMeasuredHeight();
        r13 = View.combineMeasuredStates(r13, r32.getMeasuredState());
    L41:
        if (r42 == null) goto L44;
        if (r93 <= 0) goto L44;
        r42.measure(r17, View.MeasureSpec.makeMeasureSpec(r142 + r93, r53));
        r122 = (r122 - r142) + r42.getMeasuredHeight();
        r13 = View.combineMeasuredStates(r13, r42.getMeasuredState());
    L44:
        int r33 = 0;
        int r43 = 0;
    L45:
        if (r33 >= r7) goto L50;
        View r54 = getChildAt(r33);
        if (r54.getVisibility() == 8) goto L49;
        r43 = Math.max(r43, r54.getMeasuredWidth());
    L49:
        r33 = r33 + 1;
        goto L45
    L50:
        setMeasuredDimension(View.resolveSizeAndState((getPaddingRight() + getPaddingLeft()) + r43, r17, r13), View.resolveSizeAndState(r122, r18, 0));
        if (r10 == 1073741824) goto L75;
        int r102 = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int r112 = 0;
    L53:
        if (r112 >= r7) goto L76;
        View r15 = getChildAt(r112);
        if (r15.getVisibility() == 8) goto L59;
        C1483z0 r124 = (C1483z0) r15.getLayoutParams();
        if (((LinearLayout.LayoutParams) r124).width != (-1)) goto L59;
        int r134 = ((LinearLayout.LayoutParams) r124).height;
        ((LinearLayout.LayoutParams) r124).height = r15.getMeasuredHeight();
        measureChildWithMargins(r15, r102, 0, r18, 0);
        ((LinearLayout.LayoutParams) r124).height = r134;
    L59:
        r112 = r112 + 1;
        goto L53
    L76:
        return;
    L75:
        return;
    L32:
        r14 = View.MeasureSpec.makeMeasureSpec(Math.max(0, r92 - r122), r53);
        goto L33
    L34:
        r142 = 0;
        goto L35
    L28:
        r11 = 0;
        r132 = 0;
        goto L29
    L25:
        r13 = 0;
        goto L26
    }
}
