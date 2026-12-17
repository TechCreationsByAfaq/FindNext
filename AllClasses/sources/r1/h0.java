package r1;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import j1.C1226c;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class h0 extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static Field f15325e = null;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f15326f = false;
    public static Constructor g = null;

    /* renamed from: h, reason: collision with root package name */
    public static boolean f15327h = false;

    /* renamed from: c, reason: collision with root package name */
    public WindowInsets f15328c;

    /* renamed from: d, reason: collision with root package name */
    public C1226c f15329d;

    public h0() {
        this.f15328c = i();
    }

    private static WindowInsets i() {
        if (f15326f == false) goto L31;
    L9:
        Field r12 = f15325e;
        if (r12 == null) goto L18;
        WindowInsets r13 = (WindowInsets) r12.get(null);     // Catch: ReflectiveOperationException -> L15
        if (r13 == null) goto L18;
        return new WindowInsets(r13);
    L15:
        e = move-exception;
        Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e);
    L18:
        if (f15327h == false) goto L37;
    L24:
        Constructor r14 = g;
        if (r14 != null) goto L33;
    L30:
        return null;
    L33:
        return (WindowInsets) r14.newInstance(new Object[]{new Rect()});
    L28:
        e = move-exception;
        Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e);
        goto L30
    L37:
        g = WindowInsets.class.getConstructor(new Class[]{Rect.class});     // Catch: ReflectiveOperationException -> L21
    L23:
        f15327h = true;
    L21:
        e = move-exception;
        Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e);
        goto L23
    L31:
        f15325e = WindowInsets.class.getDeclaredField("CONSUMED");     // Catch: ReflectiveOperationException -> L6
    L8:
        f15326f = true;
    L6:
        e = move-exception;
        Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e);
        goto L8
    }

    @Override // r1.l0
    public u0 b() {
        a();
        u0 r02 = u0.c(null, this.f15328c);
        C1226c[] r12 = this.f15333b;
        r0 r22 = r02.f15355a;
        r22.q(r12);
        r22.s(this.f15329d);
        return r02;
    }

    @Override // r1.l0
    public void e(C1226c r12) {
        this.f15329d = r12;
    }

    @Override // r1.l0
    public void g(C1226c r52) {
        WindowInsets r02 = this.f15328c;
        if (r02 == null) goto L6;
        int r12 = r52.f12668a;
        int r22 = r52.f12670c;
        int r32 = r52.f12671d;
        this.f15328c = r02.replaceSystemWindowInsets(r12, r52.f12669b, r22, r32);
        return;
    }

    public h0(u0 r12) {
        super(r12);
        this.f15328c = r12.b();
    }
}
