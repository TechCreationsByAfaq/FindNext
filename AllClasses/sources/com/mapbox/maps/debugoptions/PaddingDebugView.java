package com.mapbox.maps.debugoptions;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.UtilsKt;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final class PaddingDebugView extends FrameLayout {
    private final TextView bottom;
    private final TextView left;
    private final FrameLayout paddingFrame;
    private final TextView right;
    private final TextView top;

    public /* synthetic */ PaddingDebugView(Context r12, AttributeSet r22, int r32, int r42, f r52) {
        if ((r42 & 2) == 0) goto L6;
        r22 = null;
    L6:
        if ((r42 & 4) == 0) goto L8;
        r32 = 0;
    L8:
        this(r12, r22, r32);
    }

    public final void update(EdgeInsets r9) {
        l.g(r9, "padding");
        FrameLayout r02 = this.paddingFrame;
        ViewGroup.LayoutParams r12 = r02.getLayoutParams();
        l.e(r12, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r13 = (FrameLayout.LayoutParams) r12;
        Double r22 = Double.valueOf(r9.getLeft());
        Context r32 = getContext();
        l.f(r32, "context");
        int r23 = (int) UtilsKt.toDP(r22, r32).doubleValue();
        Double r33 = Double.valueOf(r9.getTop());
        Context r52 = getContext();
        l.f(r52, "context");
        int r34 = (int) UtilsKt.toDP(r33, r52).doubleValue();
        Double r53 = Double.valueOf(r9.getRight());
        Context r6 = getContext();
        l.f(r6, "context");
        int r54 = (int) UtilsKt.toDP(r53, r6).doubleValue();
        Double r62 = Double.valueOf(r9.getBottom());
        Context r7 = getContext();
        l.f(r7, "context");
        r13.setMargins(r23, r34, r54, (int) UtilsKt.toDP(r62, r7).doubleValue());
        r02.setLayoutParams(r13);
        this.top.setText(String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(r9.getTop())}, 1)));
        this.left.setText(String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(r9.getLeft())}, 1)));
        this.right.setText(String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(r9.getRight())}, 1)));
        this.bottom.setText(String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(r9.getBottom())}, 1)));
    }

    public PaddingDebugView(Context r17, AttributeSet r18, int r19) {
        l.g(r17, "context");
        super(r17, r18, r19);
        FrameLayout r12 = new FrameLayout(r17);
        this.paddingFrame = r12;
        TextView r8 = new TextView(r17);
        this.top = r8;
        TextView r9 = new TextView(r17);
        this.left = r9;
        TextView r10 = new TextView(r17);
        this.right = r10;
        TextView r11 = new TextView(r17);
        this.bottom = r11;
        GradientDrawable r22 = new GradientDrawable();
        r22.setColor(0);
        Float r13 = Float.valueOf(1.0f);
        r22.setStroke((int) UtilsKt.toDP(r13, r17).floatValue(), PaddingDebugViewKt.access$getGREEN_DARK$p());
        r12.setBackground(r22);
        r12.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        View r15 = new CrossView(r17, null, 0, 6, null);
        Float r23 = Float.valueOf(15.0f);
        FrameLayout.LayoutParams r14 = new FrameLayout.LayoutParams((int) UtilsKt.toDP(r23, r17).floatValue(), (int) UtilsKt.toDP(r23, r17).floatValue());
        r14.gravity = 17;
        r15.setLayoutParams(r14);
        Iterator r16 = AbstractC1546l.e0(new TextView[]{r8, r9, r10, r11}).iterator();
    L4:
        if (r16.hasNext() == false) goto L18;
        TextView r32 = (TextView) r16.next();
        r32.setTypeface(Typeface.MONOSPACE);
        r32.setTextSize(10.0f);
        r32.setTextColor(-1);
        r32.setBackgroundColor(PaddingDebugViewKt.access$getGREEN_DARK$p());
        FrameLayout.LayoutParams r42 = new FrameLayout.LayoutParams(-2, -2);
        if (r32.equals(this.top) == false) goto L9;
        r42.gravity = 1;
    L17:
        r42.leftMargin = (int) UtilsKt.toDP(r13, r17).floatValue();
        r42.rightMargin = (int) UtilsKt.toDP(r13, r17).floatValue();
        r32.setLayoutParams(r42);
        r32.setPadding((int) UtilsKt.toDP(r13, r17).floatValue(), 0, (int) UtilsKt.toDP(r13, r17).floatValue(), 0);
        this.paddingFrame.addView(r32);
        goto L4
    L9:
        if (r32.equals(this.left) == false) goto L12;
        r42.gravity = 16;
        goto L17
    L12:
        if (r32.equals(this.right) == false) goto L15;
        r42.gravity = 21;
        goto L17
    L15:
        if (r32.equals(this.bottom) == false) goto L17;
        r42.gravity = 81;
        goto L17
    L18:
        this.paddingFrame.addView(r15);
        addView(this.paddingFrame);
    }
}
