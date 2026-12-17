package c;

import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Field;

/* renamed from: c.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0766v extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0766v f9624a = null;

    static {
        f9624a = new C0766v(0);
    }

    @Override // B5.a
    public final Object invoke() {
        Field r12 = InputMethodManager.class.getDeclaredField("mServedView");     // Catch: NoSuchFieldException -> L4
        r12.setAccessible(true);     // Catch: NoSuchFieldException -> L4
        Field r32 = InputMethodManager.class.getDeclaredField("mNextServedView");     // Catch: NoSuchFieldException -> L4
        r32.setAccessible(true);     // Catch: NoSuchFieldException -> L4
        Field r02 = InputMethodManager.class.getDeclaredField("mH");     // Catch: NoSuchFieldException -> L4
        r02.setAccessible(true);     // Catch: NoSuchFieldException -> L4
        return new C0768x(r02, r12, r32);
    L5:
        return C0767w.f9625a;
    }
}
