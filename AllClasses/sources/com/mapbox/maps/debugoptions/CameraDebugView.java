package com.mapbox.maps.debugoptions;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.UtilsKt;
import java.util.Arrays;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import o.C1439d0;

/* loaded from: classes.dex */
public final class CameraDebugView extends C1439d0 {
    public /* synthetic */ CameraDebugView(Context r12, AttributeSet r22, int r32, int r42, f r52) {
        if ((r42 & 2) == 0) goto L6;
        r22 = null;
    L6:
        if ((r42 & 4) == 0) goto L8;
        r32 = 0;
    L8:
        this(r12, r22, r32);
    }

    public final void update(CameraState r12) {
        l.g(r12, "cameraState");
        SpannableStringBuilder r02 = new SpannableStringBuilder();
        StyleSpan r13 = new StyleSpan(1);
        int r32 = r02.length();
        r02.append("lat:");
        r02.setSpan(r13, r32, r02.length(), 17);
        SpannableStringBuilder r03 = r02.append(String.format(" %.4f", Arrays.copyOf(new Object[]{Double.valueOf(r12.getCenter().latitude())}, 1))).append("\n");
        l.f(r03, "SpannableStringBuilder()…e()))\n      .append(\"\\n\")");
        StyleSpan r7 = new StyleSpan(1);
        int r8 = r03.length();
        r03.append("lon:");
        r03.setSpan(r7, r8, r03.length(), 17);
        SpannableStringBuilder r04 = r03.append(String.format(" %.4f", Arrays.copyOf(new Object[]{Double.valueOf(r12.getCenter().longitude())}, 1))).append("\n");
        l.f(r04, "SpannableStringBuilder()…e()))\n      .append(\"\\n\")");
        StyleSpan r33 = new StyleSpan(1);
        int r6 = r04.length();
        r04.append("zoom:");
        r04.setSpan(r33, r6, r04.length(), 17);
        SpannableStringBuilder r05 = r04.append(String.format(" %.2f", Arrays.copyOf(new Object[]{Double.valueOf(r12.getZoom())}, 1)));
        if (r12.getBearing() == 0.0d) goto L7;
        r05.append("\n");
        StyleSpan r34 = new StyleSpan(1);
        int r72 = r05.length();
        r05.append("bearing:");
        r05.setSpan(r34, r72, r05.length(), 17);
        r05.append(String.format(" %.2f", Arrays.copyOf(new Object[]{Double.valueOf(r12.getBearing())}, 1)));
    L7:
        if (r12.getPitch() == 0.0d) goto L10;
        r05.append("\n");
        StyleSpan r14 = new StyleSpan(1);
        int r35 = r05.length();
        r05.append("pitch:");
        r05.setSpan(r14, r35, r05.length(), 17);
        r05.append(String.format(" %.2f", Arrays.copyOf(new Object[]{Double.valueOf(r12.getPitch())}, 1)));
    L10:
        setText(r05);
    }

    public CameraDebugView(Context r32, AttributeSet r42, int r52) {
        l.g(r32, "context");
        super(r32, r42, r52);
        setTypeface(Typeface.MONOSPACE);
        int r43 = (int) UtilsKt.toDP(Float.valueOf(4.0f), r32).floatValue();
        setTextSize(13.0f);
        setPadding(r43, r43, r43, r43);
        setTextColor(-16777216);
        int r44 = (int) UtilsKt.toDP(Float.valueOf(8.0f), r32).floatValue();
        int r53 = (int) UtilsKt.toDP(Float.valueOf(48.0f), r32).floatValue();
        FrameLayout.LayoutParams r02 = new FrameLayout.LayoutParams(-2, -2);
        r02.setMargins(r44, r53, 0, 0);
        setLayoutParams(r02);
        float r33 = UtilsKt.toDP(Float.valueOf(5.0f), r32).floatValue();
        GradientDrawable r45 = new GradientDrawable();
        r45.setCornerRadius(r33);
        r45.setColor(-1);
        setBackground(r45);
    }
}
