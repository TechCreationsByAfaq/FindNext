package o;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;

/* renamed from: o.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1432a extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final ActionBarContainer f13759a;

    public C1432a(ActionBarContainer r12) {
        this.f13759a = r12;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas r32) {
        ActionBarContainer r02 = this.f13759a;
        if (r02.f8758l == false) goto L7;
        Drawable r03 = r02.f8757f;
        if (r03 == null) goto L16;
        r03.draw(r32);
        return;
    L16:
        return;
    L7:
        Drawable r12 = r02.f8755d;
        if (r12 == null) goto L10;
        r12.draw(r32);
    L10:
        Drawable r13 = r02.f8756e;
        if (r13 != null) goto L13;
        return;
    L13:
        if (r02.f8759m == false) goto L19;
        r13.draw(r32);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline r32) {
        ActionBarContainer r02 = this.f13759a;
        if (r02.f8758l == true) goto L5;
        Drawable r03 = r02.f8755d;
        if (r03 == null) goto L13;
        r03.getOutline(r32);
        return;
    L13:
        return;
    L5:
        if (r02.f8757f == null) goto L11;
        r02.f8755d.getOutline(r32);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r12) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter r12) {
    }
}
