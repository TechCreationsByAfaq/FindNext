package com.google.android.gms.internal.base;

import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
final class zaj extends Drawable.ConstantState {
    int zaa;
    int zab;

    public zaj(zaj r22) {
        if (r22 == null) goto L6;
        this.zaa = r22.zaa;
        this.zab = r22.zab;
        return;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.zaa;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new zak(this);
    }
}
