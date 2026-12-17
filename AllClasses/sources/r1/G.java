package r1;

import android.view.View;
import com.neartrack.familygps.R;
import java.util.Objects;
import r.C1590H;
import u1.AbstractC1776a;

/* loaded from: classes.dex */
public abstract class G {
    public static void a(View r32, L r42) {
        C1590H r12 = (C1590H) r32.getTag(R.id.tag_unhandled_key_listeners);
        if (r12 != null) goto L5;
        r12 = new C1590H(0);
        r32.setTag(R.id.tag_unhandled_key_listeners, r12);
    L5:
        Objects.requireNonNull(r42);
        View.OnUnhandledKeyEventListener r02 = new F();
        r12.put(r42, r02);
        r32.addOnUnhandledKeyEventListener(r02);
    }

    public static CharSequence b(View r02) {
        return r02.getAccessibilityPaneTitle();
    }

    public static boolean c(View r02) {
        return r02.isAccessibilityHeading();
    }

    public static boolean d(View r02) {
        return r02.isScreenReaderFocusable();
    }

    public static void e(View r12, L r22) {
        C1590H r02 = (C1590H) r12.getTag(R.id.tag_unhandled_key_listeners);
        if (r02 != null) goto L5;
        return;
    L5:
        View.OnUnhandledKeyEventListener r23 = (View.OnUnhandledKeyEventListener) r02.get(r22);
        if (r23 == null) goto L9;
        r12.removeOnUnhandledKeyEventListener(r23);
        return;
    }

    public static <T> T f(View r02, int r12) {
        return (T) r02.requireViewById(r12);
    }

    public static void g(View r02, boolean r12) {
        r02.setAccessibilityHeading(r12);
    }

    public static void h(View r02, CharSequence r12) {
        r02.setAccessibilityPaneTitle(r12);
    }

    public static void i(View r02, AbstractC1776a r12) {
        r02.setAutofillId(null);
    }

    public static void j(View r02, boolean r12) {
        r02.setScreenReaderFocusable(r12);
    }
}
