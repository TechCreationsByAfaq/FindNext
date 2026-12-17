package i;

import android.content.res.Configuration;
import android.location.GnssStatus;
import android.os.LocaleList;
import android.security.NetworkSecurityPolicy;
import android.text.TextPaint;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.function.DoubleUnaryOperator;

/* renamed from: i.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1162k {
    public static /* bridge */ /* synthetic */ double a(DoubleUnaryOperator r02, double r12) {
        return r02.applyAsDouble(r12);
    }

    public static /* bridge */ /* synthetic */ int b(LocaleList r02) {
        return r02.hashCode();
    }

    public static /* bridge */ /* synthetic */ GnssStatus c(Object r02) {
        return (GnssStatus) r02;
    }

    public static /* bridge */ /* synthetic */ LocaleList d(Configuration r02) {
        return r02.getLocales();
    }

    public static /* bridge */ /* synthetic */ LocaleList e(TextPaint r02) {
        return r02.getTextLocales();
    }

    public static /* bridge */ /* synthetic */ LocaleList f(Object r02) {
        return (LocaleList) r02;
    }

    public static /* bridge */ /* synthetic */ LocaleList g(String r02) {
        return LocaleList.forLanguageTags(r02);
    }

    public static /* bridge */ /* synthetic */ AccessibilityNodeInfo.AccessibilityAction h() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS;
    }

    public static /* bridge */ /* synthetic */ String i(LocaleList r02) {
        return r02.toLanguageTags();
    }

    public static /* bridge */ /* synthetic */ void j(Configuration r02, LocaleList r12) {
        r02.setLocales(r12);
    }

    public static /* bridge */ /* synthetic */ void k(LocaleList r02) {
        LocaleList.setDefault(r02);
    }

    public static /* bridge */ /* synthetic */ void l(AccessibilityNodeInfo r02, boolean r12) {
        r02.setImportantForAccessibility(r12);
    }

    public static /* bridge */ /* synthetic */ boolean m(LocaleList r02) {
        return r02.isEmpty();
    }

    public static /* bridge */ /* synthetic */ boolean n(LocaleList r02, Object r12) {
        return r02.equals(r12);
    }

    public static /* bridge */ /* synthetic */ boolean o(NetworkSecurityPolicy r02, String r12) {
        return r02.isCleartextTrafficPermitted(r12);
    }

    public static /* bridge */ /* synthetic */ boolean p(AccessibilityNodeInfo r02) {
        return r02.isImportantForAccessibility();
    }

    public static /* bridge */ /* synthetic */ String q(LocaleList r02) {
        return r02.toString();
    }
}
