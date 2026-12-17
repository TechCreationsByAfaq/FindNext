package r1;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import java.util.List;
import v1.AbstractC1821a;

/* loaded from: classes.dex */
public abstract class H {
    public static View.AccessibilityDelegate a(View r02) {
        return r02.getAccessibilityDelegate();
    }

    public static ContentCaptureSession b(View r02) {
        return r02.getContentCaptureSession();
    }

    public static List<Rect> c(View r02) {
        return r02.getSystemGestureExclusionRects();
    }

    public static void d(View r02, Context r12, int[] r22, AttributeSet r32, TypedArray r42, int r52, int r6) {
        r02.saveAttributeDataForStyleable(r12, r22, r32, r42, r52, r6);
    }

    public static void e(View r02, AbstractC1821a r12) {
        r02.setContentCaptureSession(null);
    }

    public static void f(View r02, List<Rect> r12) {
        r02.setSystemGestureExclusionRects(r12);
    }
}
