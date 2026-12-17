package r1;

import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.view.MotionEvent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes.dex */
public abstract /* synthetic */ class i0 {
    public static /* bridge */ /* synthetic */ float a(MotionEvent r02, int r12) {
        return r02.getRawX(r12);
    }

    public static /* bridge */ /* synthetic */ Insets b(WindowInsets r02) {
        return r02.getTappableElementInsets();
    }

    public static /* bridge */ /* synthetic */ RecordingCanvas c(RenderNode r02) {
        return r02.beginRecording();
    }

    public static /* synthetic */ RenderNode d() {
        return new RenderNode("AndroidEdgeEffectOverscrollEffect");
    }

    public static /* synthetic */ WindowInsets.Builder e(WindowInsets r12) {
        return new WindowInsets.Builder(r12);
    }

    public static /* bridge */ /* synthetic */ WindowInsets f(WindowInsets r02, int r12, int r22, int r32, int r42) {
        return r02.inset(r12, r22, r32, r42);
    }

    public static /* bridge */ /* synthetic */ AccessibilityNodeInfo.AccessibilityAction g() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP;
    }

    public static /* bridge */ /* synthetic */ void h(Canvas r02, RenderNode r12) {
        r02.drawRenderNode(r12);
    }

    public static /* bridge */ /* synthetic */ void i(RenderNode r02) {
        r02.endRecording();
    }

    public static /* bridge */ /* synthetic */ void j(RenderNode r12, int r22, int r32) {
        r12.setPosition(0, 0, r22, r32);
    }

    public static /* bridge */ /* synthetic */ float k(MotionEvent r02, int r12) {
        return r02.getRawY(r12);
    }

    public static /* bridge */ /* synthetic */ Insets l(WindowInsets r02) {
        return r02.getMandatorySystemGestureInsets();
    }

    public static /* bridge */ /* synthetic */ AccessibilityNodeInfo.AccessibilityAction m() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN;
    }

    public static /* bridge */ /* synthetic */ Insets n(WindowInsets r02) {
        return r02.getSystemGestureInsets();
    }

    public static /* bridge */ /* synthetic */ AccessibilityNodeInfo.AccessibilityAction o() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT;
    }

    public static /* bridge */ /* synthetic */ AccessibilityNodeInfo.AccessibilityAction p() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT;
    }
}
