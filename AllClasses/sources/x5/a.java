package X5;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.graphics.BlendMode;
import android.graphics.Insets;
import android.net.ssl.SSLSockets;
import android.view.Window;
import androidx.lifecycle.N;
import c1.s;
import java.util.ArrayList;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ BlendMode A() {
        return BlendMode.EXCLUSION;
    }

    public static /* bridge */ /* synthetic */ BlendMode B() {
        return BlendMode.MULTIPLY;
    }

    public static /* bridge */ /* synthetic */ BlendMode C() {
        return BlendMode.HUE;
    }

    public static /* bridge */ /* synthetic */ BlendMode D() {
        return BlendMode.SATURATION;
    }

    public static /* bridge */ /* synthetic */ int a(Insets r02) {
        return r02.left;
    }

    public static /* bridge */ /* synthetic */ ComponentName b(ActivityManager.RunningTaskInfo r02) {
        return r02.topActivity;
    }

    public static /* bridge */ /* synthetic */ BlendMode c() {
        return BlendMode.CLEAR;
    }

    public static /* bridge */ /* synthetic */ void d(Activity r02, N.a r12) {
        r02.registerActivityLifecycleCallbacks(r12);
    }

    public static /* bridge */ /* synthetic */ void e(Window r12) {
        r12.setStatusBarContrastEnforced(false);
    }

    public static /* bridge */ /* synthetic */ void f(Window r02, boolean r12) {
        r02.setNavigationBarContrastEnforced(r12);
    }

    public static /* bridge */ /* synthetic */ void g(s r02, ArrayList r12) {
        r02.setSystemGestureExclusionRects(r12);
    }

    public static /* bridge */ /* synthetic */ void h(SSLSocket r12) {
        SSLSockets.setUseSessionTickets(r12, true);
    }

    public static /* bridge */ /* synthetic */ boolean i(ActivityManager.RecentTaskInfo r02) {
        return r02.isRunning;
    }

    public static /* bridge */ /* synthetic */ boolean j(SSLSocket r02) {
        return SSLSockets.isSupportedSocket(r02);
    }

    public static /* bridge */ /* synthetic */ int k(Insets r02) {
        return r02.top;
    }

    public static /* bridge */ /* synthetic */ BlendMode l() {
        return BlendMode.COLOR_BURN;
    }

    public static /* bridge */ /* synthetic */ BlendMode m() {
        return BlendMode.COLOR;
    }

    public static /* bridge */ /* synthetic */ BlendMode n() {
        return BlendMode.DST_ATOP;
    }

    public static /* bridge */ /* synthetic */ BlendMode o() {
        return BlendMode.LUMINOSITY;
    }

    public static /* bridge */ /* synthetic */ BlendMode p() {
        return BlendMode.SRC_OVER;
    }

    public static /* bridge */ /* synthetic */ BlendMode q() {
        return BlendMode.DST;
    }

    public static /* bridge */ /* synthetic */ BlendMode r() {
        return BlendMode.DST_OVER;
    }

    public static /* bridge */ /* synthetic */ BlendMode s() {
        return BlendMode.SRC_IN;
    }

    public static /* bridge */ /* synthetic */ BlendMode t() {
        return BlendMode.DST_IN;
    }

    public static /* bridge */ /* synthetic */ int u(Insets r02) {
        return r02.right;
    }

    public static /* bridge */ /* synthetic */ BlendMode v() {
        return BlendMode.SRC;
    }

    public static /* bridge */ /* synthetic */ int w(Insets r02) {
        return r02.bottom;
    }

    public static /* bridge */ /* synthetic */ BlendMode x() {
        return BlendMode.HARD_LIGHT;
    }

    public static /* bridge */ /* synthetic */ BlendMode y() {
        return BlendMode.SOFT_LIGHT;
    }

    public static /* bridge */ /* synthetic */ BlendMode z() {
        return BlendMode.DIFFERENCE;
    }
}
