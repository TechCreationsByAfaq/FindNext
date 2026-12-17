package com.google.android.gms.internal.base;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
final class zai extends Drawable {
    private static final zai zaa = null;
    private static final zah zab = null;

    static {
        zaa = new zai();
        zab = new zah(null);
    }

    private zai() {
    }

    public static /* bridge */ /* synthetic */ zai zaa() {
        return zaa;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas r12) {
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return zab;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r12) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter r12) {
    }
}
