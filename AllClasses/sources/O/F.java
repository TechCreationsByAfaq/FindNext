package O;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import l0.C1292u;

/* loaded from: classes.dex */
public final class F extends RippleDrawable {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4364a;

    /* renamed from: b, reason: collision with root package name */
    public C1292u f4365b;

    /* renamed from: c, reason: collision with root package name */
    public Integer f4366c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f4367d;

    public F(boolean r52) {
        ColorStateList r02 = ColorStateList.valueOf(-16777216);
        if (r52 == false) goto L5;
        ColorDrawable r22 = new ColorDrawable(-1);
    L6:
        super(r02, null, r22);
        this.f4364a = r52;
        return;
    L5:
        r22 = null;
        goto L6
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (this.f4364a == true) goto L5;
        this.f4367d = true;
    L5:
        Rect r02 = super.getDirtyBounds();
        this.f4367d = false;
        return r02;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.f4367d;
    }
}
