package c;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Field;

/* renamed from: c.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0768x extends AbstractC0765u {

    /* renamed from: a, reason: collision with root package name */
    public final Field f9626a;

    /* renamed from: b, reason: collision with root package name */
    public final Field f9627b;

    /* renamed from: c, reason: collision with root package name */
    public final Field f9628c;

    public C0768x(Field r12, Field r22, Field r32) {
        this.f9626a = r12;
        this.f9627b = r22;
        this.f9628c = r32;
    }

    @Override // c.AbstractC0765u
    public final boolean a(InputMethodManager r32) {
        this.f9628c.set(r32, null);     // Catch: IllegalAccessException -> L4
        return true;
    L4:
        return false;
    }

    @Override // c.AbstractC0765u
    public final Object b(InputMethodManager r22) {
        return this.f9626a.get(r22);
    L4:
        return null;
    }

    @Override // c.AbstractC0765u
    public final View c(InputMethodManager r32) {
        return (View) this.f9627b.get(r32);
    L9:
        return null;
    }
}
