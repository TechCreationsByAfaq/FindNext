package i;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Constructor;
import r.C1590H;

/* renamed from: i.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1173v {

    /* renamed from: b, reason: collision with root package name */
    public static final Class[] f12457b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f12458c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f12459d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f12460e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f12461f = null;
    public static final String[] g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final C1590H f12462h = null;

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f12463a;

    static {
        f12457b = new Class[]{Context.class, AttributeSet.class};
        f12458c = new int[]{R.attr.onClick};
        f12459d = new int[]{R.attr.accessibilityHeading};
        f12460e = new int[]{R.attr.accessibilityPaneTitle};
        f12461f = new int[]{R.attr.screenReaderFocusable};
        g = new String[]{"android.widget.", "android.view.", "android.webkit."};
        f12462h = new C1590H(0);
    }

    public C1173v() {
        this.f12463a = new Object[2];
    }

    public final View a(Context r32, String r42, String r52) {
        C1590H r02 = f12462h;
        Constructor r12 = (Constructor) r02.get(r42);
        if (r12 != null) goto L8;
        if (r52 != null) goto L12;
        String r53 = r42;
    L7:
        r12 = Class.forName(r53, false, r32.getClassLoader()).asSubclass(View.class).getConstructor(f12457b);     // Catch: Exception -> L10
        r02.put(r42, r12);     // Catch: Exception -> L10
        goto L8
    L12:
        r53 = r52.concat(r42);     // Catch: Exception -> L10
    L10:
        return null;
    L8:
        r12.setAccessible(true);     // Catch: Exception -> L10
        return (View) r12.newInstance(this.f12463a);
    }
}
