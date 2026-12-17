package com.mapbox.maps.debugoptions;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.mapbox.maps.UtilsKt;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class CrossView extends View {
    private final Paint greenPaint;

    public /* synthetic */ CrossView(Context r12, AttributeSet r22, int r32, int r42, f r52) {
        if ((r42 & 2) == 0) goto L6;
        r22 = null;
    L6:
        if ((r42 & 4) == 0) goto L8;
        r32 = 0;
    L8:
        this(r12, r22, r32);
    }

    @Override // android.view.View
    public void onDraw(Canvas r14) {
        l.g(r14, "canvas");
        float r6 = r14.getHeight() / 2.0f;
        float r10 = r14.getWidth() / 2.0f;
        r14.drawLine(0.0f, r6, r14.getWidth(), r6, this.greenPaint);
        r14.drawLine(r10, 0.0f, r10, r14.getHeight(), this.greenPaint);
    }

    public CrossView(Context r22, AttributeSet r32, int r42) {
        l.g(r22, "context");
        super(r22, r32, r42);
        Paint r33 = new Paint(0);
        r33.setColor(PaddingDebugViewKt.access$getGREEN_DARK$p());
        r33.setStrokeWidth(UtilsKt.toDP(Float.valueOf(1.0f), r22).floatValue());
        this.greenPaint = r33;
    }
}
