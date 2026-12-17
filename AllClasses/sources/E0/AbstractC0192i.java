package E0;

import M0.C0327f;
import android.content.ClipData;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.fonts.Font;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.StrictMode;
import android.view.ContentInfo;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import android.view.ScrollCaptureTarget;
import android.view.Surface;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationCallback;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;

/* renamed from: E0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0192i {
    public static /* bridge */ /* synthetic */ void A(View r02, ViewTranslationCallback r12) {
        r02.setViewTranslationCallback(r12);
    }

    public static /* bridge */ /* synthetic */ void B(ViewTranslationRequest.Builder r12, TranslationRequestValue r22) {
        r12.setValue("android:text", r22);
    }

    public static /* bridge */ /* synthetic */ boolean C(Location r02) {
        return r02.isMock();
    }

    public static /* bridge */ /* synthetic */ void D(View r12) {
        r12.setRenderEffect(null);
    }

    public static /* bridge */ /* synthetic */ int a(Configuration r02) {
        return r02.fontWeightAdjustment;
    }

    public static /* bridge */ /* synthetic */ Shader.TileMode b() {
        return Shader.TileMode.DECAL;
    }

    public static /* bridge */ /* synthetic */ StrictMode.VmPolicy.Builder c(StrictMode.VmPolicy.Builder r02) {
        return r02.permitUnsafeIntentLaunch();
    }

    public static /* synthetic */ ContentInfo.Builder d(ClipData r12, int r22) {
        return new ContentInfo.Builder(r12, r22);
    }

    public static /* bridge */ /* synthetic */ ContentInfo e(ContentInfo.Builder r02) {
        return r02.build();
    }

    public static /* bridge */ /* synthetic */ ContentInfo f(Object r02) {
        return (ContentInfo) r02;
    }

    public static /* bridge */ /* synthetic */ ScrollCaptureSession g(Object r02) {
        return (ScrollCaptureSession) r02;
    }

    public static /* synthetic */ ScrollCaptureTarget h(View r12, Rect r22, Point r32, ScrollCaptureCallback r42) {
        return new ScrollCaptureTarget(r12, r22, r32, r42);
    }

    public static /* bridge */ /* synthetic */ Surface i(ScrollCaptureSession r02) {
        return r02.getSurface();
    }

    public static /* bridge */ /* synthetic */ TranslationRequestValue j(C0327f r02) {
        return TranslationRequestValue.forText(r02);
    }

    public static /* bridge */ /* synthetic */ TranslationResponseValue k(ViewTranslationResponse r12) {
        return r12.getValue("android:text");
    }

    public static /* synthetic */ ViewTranslationRequest.Builder l(AutofillId r12, long r22) {
        return new ViewTranslationRequest.Builder(r12, r22);
    }

    public static /* bridge */ /* synthetic */ ViewTranslationRequest m(ViewTranslationRequest.Builder r02) {
        return r02.build();
    }

    public static /* bridge */ /* synthetic */ ViewTranslationResponse n(Object r02) {
        return (ViewTranslationResponse) r02;
    }

    public static /* bridge */ /* synthetic */ CharSequence o(TranslationResponseValue r02) {
        return r02.getText();
    }

    public static /* synthetic */ void p() {
    }

    public static /* bridge */ /* synthetic */ void q(Canvas r02, NinePatch r12, Rect r22, Paint r32) {
        r02.drawPatch(r12, r22, r32);
    }

    public static /* bridge */ /* synthetic */ void r(Canvas r02, NinePatch r12, RectF r22, Paint r32) {
        r02.drawPatch(r12, r22, r32);
    }

    public static /* bridge */ /* synthetic */ void s(Canvas r02, int[] r12, int r22, float[] r32, int r42, int r52, Font r6, Paint r7) {
        r02.drawGlyphs(r12, r22, r32, r42, r52, r6, r7);
    }

    public static /* bridge */ /* synthetic */ void t(RenderNode r12) {
        r12.setRenderEffect(null);
    }

    public static /* bridge */ /* synthetic */ void u(Location r02, boolean r12) {
        r02.setMock(r12);
    }

    public static /* bridge */ /* synthetic */ void v(ContentInfo.Builder r02, int r12) {
        r02.setFlags(r12);
    }

    public static /* bridge */ /* synthetic */ void w(ContentInfo.Builder r02, Uri r12) {
        r02.setLinkUri(r12);
    }

    public static /* bridge */ /* synthetic */ void x(ContentInfo.Builder r02, Bundle r12) {
        r02.setExtras(r12);
    }

    public static /* bridge */ /* synthetic */ void y(ScrollCaptureTarget r02, Rect r12) {
        r02.setScrollBounds(r12);
    }

    public static /* bridge */ /* synthetic */ void z(View r02) {
        r02.clearViewTranslationCallback();
    }
}
