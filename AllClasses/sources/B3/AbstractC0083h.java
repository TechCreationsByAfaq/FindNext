package B3;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.opengl.GLES30;
import android.os.LocaleList;
import android.os.UserManager;
import android.telephony.TelephonyManager;
import android.text.Html;
import android.text.Spanned;
import android.text.style.LocaleSpan;
import android.view.PointerIcon;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import com.google.android.gms.internal.common.zzac;
import com.google.android.gms.internal.location.zzeu;
import com.google.android.gms.internal.p002firebaseauthapi.zzag;
import java.util.Locale;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;

/* renamed from: B3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0083h {
    public static /* bridge */ /* synthetic */ boolean A(Context r02) {
        return r02.isDeviceProtectedStorage();
    }

    public static /* bridge */ /* synthetic */ boolean B(UserManager r02) {
        return r02.isUserUnlocked();
    }

    public static /* bridge */ /* synthetic */ IntStream C(CharSequence r02) {
        return r02.chars();
    }

    public static /* bridge */ /* synthetic */ void D(ConnectivityManager r02, C0086k r12) {
        r02.registerDefaultNetworkCallback(r12);
    }

    public static /* bridge */ /* synthetic */ int a(ApplicationInfo r02) {
        return r02.minSdkVersion;
    }

    public static /* bridge */ /* synthetic */ int b(LocaleList r02) {
        return r02.size();
    }

    public static /* bridge */ /* synthetic */ int c(TelephonyManager r02) {
        return r02.getDataNetworkType();
    }

    public static /* bridge */ /* synthetic */ long d(E4.d r22) {
        return r22.getTotalDuration();
    }

    public static /* bridge */ /* synthetic */ Context e(Context r02) {
        return r02.createDeviceProtectedStorageContext();
    }

    public static /* bridge */ /* synthetic */ LocaleList f() {
        return LocaleList.getDefault();
    }

    public static /* synthetic */ LocaleList g(Locale[] r12) {
        return new LocaleList(r12);
    }

    public static /* bridge */ /* synthetic */ Spanned h(String r12) {
        return Html.fromHtml(r12, 0);
    }

    public static /* synthetic */ LocaleSpan i(LocaleList r12) {
        return new LocaleSpan(r12);
    }

    public static /* bridge */ /* synthetic */ PointerIcon j(Context r12) {
        return PointerIcon.getSystemIcon(r12, 1000);
    }

    public static /* bridge */ /* synthetic */ PointerIcon k(Context r02, int r12) {
        return PointerIcon.getSystemIcon(r02, r12);
    }

    public static /* bridge */ /* synthetic */ PointerIcon l(View r02) {
        return r02.getPointerIcon();
    }

    public static /* bridge */ /* synthetic */ Locale m(LocaleList r02, int r12) {
        return r02.get(r12);
    }

    public static /* bridge */ /* synthetic */ Spliterator n(zzac r12) {
        return Spliterators.spliterator(r12, 1296);
    }

    public static /* bridge */ /* synthetic */ Spliterator o(zzag r12) {
        return Spliterators.spliterator(r12, 1296);
    }

    public static /* bridge */ /* synthetic */ Spliterator p(zzeu r12) {
        return Spliterators.spliterator(r12, 1296);
    }

    public static /* bridge */ /* synthetic */ IntStream q(CharSequence r02) {
        return r02.codePoints();
    }

    public static /* bridge */ /* synthetic */ void r(int r7, int r8) {
        GLES30.glReadPixels(0, 0, r7, r8, 6408, 5121, 0);
    }

    public static /* bridge */ /* synthetic */ void s(U0.e r02, LocaleList r12) {
        r02.setTextLocales(r12);
    }

    public static /* bridge */ /* synthetic */ void t(ConnectivityManager r02, C0086k r12) {
        r02.registerDefaultNetworkCallback(r12);
    }

    public static /* bridge */ /* synthetic */ void u(View r02, PointerIcon r12) {
        r02.setPointerIcon(r12);
    }

    public static /* bridge */ /* synthetic */ void v(EditorInfo r12) {
        r12.hintLocales = null;
    }

    public static /* bridge */ /* synthetic */ void w(EditorInfo r02, LocaleList r12) {
        r02.hintLocales = r12;
    }

    public static /* bridge */ /* synthetic */ void x(Consumer r02, Rect r12) {
        r02.accept(r12);
    }

    public static /* bridge */ /* synthetic */ void y(Consumer r02, Object r12) {
        r02.accept(r12);
    }

    public static /* bridge */ /* synthetic */ void z(IntConsumer r02, int r12) {
        r02.accept(r12);
    }
}
