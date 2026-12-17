package G2;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.PrecomputedText;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes.dex */
public abstract /* synthetic */ class d {
    public static /* bridge */ /* synthetic */ PrecomputedText.Params.Builder A(PrecomputedText.Params.Builder r02, int r12) {
        return r02.setHyphenationFrequency(r12);
    }

    public static /* bridge */ /* synthetic */ void B(View r02, int r12) {
        r02.setOutlineAmbientShadowColor(r12);
    }

    public static /* bridge */ /* synthetic */ void C(WindowManager.LayoutParams r12) {
        r12.layoutInDisplayCutoutMode = 3;
    }

    public static /* bridge */ /* synthetic */ Signature[] D(SigningInfo r02) {
        return r02.getApkContentsSigners();
    }

    public static /* bridge */ /* synthetic */ int a(PrecomputedText.Params r02) {
        return r02.getBreakStrategy();
    }

    public static /* bridge */ /* synthetic */ int b(DisplayCutout r02) {
        return r02.hashCode();
    }

    public static /* bridge */ /* synthetic */ long c(PackageInfo r22) {
        return r22.getLongVersionCode();
    }

    public static /* bridge */ /* synthetic */ SigningInfo d(PackageInfo r02) {
        return r02.signingInfo;
    }

    public static /* bridge */ /* synthetic */ Typeface e(Typeface r02, int r12, boolean r22) {
        return Typeface.create(r02, r12, r22);
    }

    public static /* bridge */ /* synthetic */ Handler f(Looper r02) {
        return Handler.createAsync(r02);
    }

    public static /* bridge */ /* synthetic */ PrecomputedText.Params.Builder g(PrecomputedText.Params.Builder r02, int r12) {
        return r02.setBreakStrategy(r12);
    }

    public static /* bridge */ /* synthetic */ PrecomputedText.Params.Builder h(PrecomputedText.Params.Builder r02, TextDirectionHeuristic r12) {
        return r02.setTextDirection(r12);
    }

    public static /* synthetic */ PrecomputedText.Params.Builder i(TextPaint r12) {
        return new PrecomputedText.Params.Builder(r12);
    }

    public static /* bridge */ /* synthetic */ TextDirectionHeuristic j(PrecomputedText.Params r02) {
        return r02.getTextDirection();
    }

    public static /* bridge */ /* synthetic */ TextPaint k(PrecomputedText.Params r02) {
        return r02.getTextPaint();
    }

    public static /* bridge */ /* synthetic */ DisplayCutout l(WindowInsets r02) {
        return r02.getDisplayCutout();
    }

    public static /* bridge */ /* synthetic */ WindowInsets m(WindowInsets r02) {
        return r02.consumeDisplayCutout();
    }

    public static /* bridge */ /* synthetic */ String n() {
        return Application.getProcessName();
    }

    public static /* bridge */ /* synthetic */ void o(PrecomputedText.Params.Builder r02) {
        r02.build();
    }

    public static /* bridge */ /* synthetic */ void p(StaticLayout.Builder r02, boolean r12) {
        r02.setUseLineSpacingFromFallbacks(r12);
    }

    public static /* bridge */ /* synthetic */ void q(View r02) {
        r02.resetPivot();
    }

    public static /* bridge */ /* synthetic */ void r(View r02, int r12) {
        r02.setOutlineSpotShadowColor(r12);
    }

    public static /* bridge */ /* synthetic */ void s(WindowManager.LayoutParams r12) {
        r12.layoutInDisplayCutoutMode = 1;
    }

    public static /* bridge */ /* synthetic */ void t(AccessibilityNodeInfo r02, CharSequence r12) {
        r02.setPaneTitle(r12);
    }

    public static /* bridge */ /* synthetic */ void u(AccessibilityNodeInfo r02, boolean r12) {
        r02.setScreenReaderFocusable(r12);
    }

    public static /* bridge */ /* synthetic */ boolean v() {
        return Process.isIsolated();
    }

    public static /* bridge */ /* synthetic */ boolean w(SigningInfo r02) {
        return r02.hasMultipleSigners();
    }

    public static /* bridge */ /* synthetic */ boolean x(CharSequence r02) {
        return r02 instanceof PrecomputedText;
    }

    public static /* bridge */ /* synthetic */ Signature[] y(SigningInfo r02) {
        return r02.getSigningCertificateHistory();
    }

    public static /* bridge */ /* synthetic */ int z(PrecomputedText.Params r02) {
        return r02.getHyphenationFrequency();
    }
}
