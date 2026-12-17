package K1;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;

/* loaded from: classes.dex */
public final class j implements TransformationMethod {

    /* renamed from: a, reason: collision with root package name */
    public final TransformationMethod f3449a;

    public j(TransformationMethod r12) {
        this.f3449a = r12;
    }

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence r32, View r42) {
        if (r42.isInEditMode() == false) goto L5;
        return r32;
    L5:
        TransformationMethod r02 = this.f3449a;
        if (r02 == null) goto L8;
        r32 = r02.getTransformation(r32, r42);
    L8:
        if (r32 != null) goto L10;
        return r32;
    L10:
        if (I1.j.a().b() != 1) goto L15;
        I1.j r43 = I1.j.a();
        r43.getClass();
        return r43.f(0, r32.length(), 0, r32);
    L15:
        return r32;
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View r7, CharSequence r8, boolean r9, int r10, Rect r11) {
        TransformationMethod r02 = this.f3449a;
        if (r02 == null) goto L6;
        r02.onFocusChanged(r7, r8, r9, r10, r11);
        return;
    }
}
