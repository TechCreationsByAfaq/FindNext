package I;

import android.app.Activity;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.RectF;
import android.graphics.text.LineBreakConfig;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import c.AbstractDialogC0757m;
import c.C0737C;

/* loaded from: classes.dex */
public abstract /* synthetic */ class i {
    public static /* bridge */ /* synthetic */ ApplicationInfo a(PackageManager r02, String r12, PackageManager.ApplicationInfoFlags r22) {
        return r02.getApplicationInfo(r12, r22);
    }

    public static /* bridge */ /* synthetic */ PackageInfo b(PackageManager r02, String r12, PackageManager.PackageInfoFlags r22) {
        return r02.getPackageInfo(r12, r22);
    }

    public static /* bridge */ /* synthetic */ PackageManager.ApplicationInfoFlags c() {
        return PackageManager.ApplicationInfoFlags.of(128);
    }

    public static /* bridge */ /* synthetic */ PackageManager.PackageInfoFlags d() {
        return PackageManager.PackageInfoFlags.of(0);
    }

    public static /* synthetic */ LineBreakConfig.Builder e() {
        return new LineBreakConfig.Builder();
    }

    public static /* bridge */ /* synthetic */ LineBreakConfig.Builder f(LineBreakConfig.Builder r02, int r12) {
        return r02.setLineBreakStyle(r12);
    }

    public static /* bridge */ /* synthetic */ LineBreakConfig g(LineBreakConfig.Builder r02) {
        return r02.build();
    }

    public static /* bridge */ /* synthetic */ BoringLayout.Metrics h(CharSequence r22, TextPaint r32, TextDirectionHeuristic r42) {
        return BoringLayout.isBoring(r22, r32, r42, true, null);
    }

    public static /* synthetic */ BoringLayout i(CharSequence r13, TextPaint r14, int r15, Layout.Alignment r16, float r17, float r18, BoringLayout.Metrics r19, boolean r20, boolean r21, TextUtils.TruncateAt r22, int r23) {
        return new BoringLayout(r13, r14, r15, r16, r17, r18, r19, r20, r22, r23, r21);
    }

    public static /* bridge */ /* synthetic */ AccessibilityNodeInfo.AccessibilityAction j() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS;
    }

    public static /* bridge */ /* synthetic */ CursorAnchorInfo.Builder k(CursorAnchorInfo.Builder r02, EditorBoundsInfo r12) {
        return r02.setEditorBoundsInfo(r12);
    }

    public static /* synthetic */ EditorBoundsInfo.Builder l() {
        return new EditorBoundsInfo.Builder();
    }

    public static /* bridge */ /* synthetic */ EditorBoundsInfo.Builder m(EditorBoundsInfo.Builder r02, RectF r12) {
        return r02.setEditorBounds(r12);
    }

    public static /* bridge */ /* synthetic */ EditorBoundsInfo n(EditorBoundsInfo.Builder r02) {
        return r02.build();
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedCallback o(Object r02) {
        return (OnBackInvokedCallback) r02;
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedDispatcher p(Activity r02) {
        return r02.getOnBackInvokedDispatcher();
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedDispatcher q(AbstractDialogC0757m r02) {
        return r02.getOnBackInvokedDispatcher();
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedDispatcher r(Object r02) {
        return (OnBackInvokedDispatcher) r02;
    }

    public static /* bridge */ /* synthetic */ void s(StaticLayout.Builder r02, LineBreakConfig r12) {
        r02.setLineBreakConfig(r12);
    }

    public static /* bridge */ /* synthetic */ void t(InputMethodManager r02, View r12) {
        r02.startStylusHandwriting(r12);
    }

    public static /* bridge */ /* synthetic */ void u(OnBackInvokedDispatcher r02, OnBackInvokedCallback r12) {
        r02.unregisterOnBackInvokedCallback(r12);
    }

    public static /* bridge */ /* synthetic */ void v(OnBackInvokedDispatcher r12, C0737C r22) {
        r12.registerOnBackInvokedCallback(1000000, r22);
    }

    public static /* bridge */ /* synthetic */ boolean w(BoringLayout r02) {
        return r02.isFallbackLineSpacingEnabled();
    }

    public static /* bridge */ /* synthetic */ boolean x(StaticLayout r02) {
        return r02.isFallbackLineSpacingEnabled();
    }

    public static /* bridge */ /* synthetic */ LineBreakConfig.Builder y(LineBreakConfig.Builder r02, int r12) {
        return r02.setLineBreakWordStyle(r12);
    }

    public static /* bridge */ /* synthetic */ EditorBoundsInfo.Builder z(EditorBoundsInfo.Builder r02, RectF r12) {
        return r02.setHandwritingBounds(r12);
    }
}
