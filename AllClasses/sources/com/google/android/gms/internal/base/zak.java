package com.google.android.gms.internal.base;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* loaded from: classes.dex */
public final class zak extends Drawable implements Drawable.Callback {
    private int zaa;
    private long zab;
    private int zac;
    private int zad;
    private int zae;
    private int zaf;
    private boolean zag;
    private boolean zah;
    private zaj zai;
    private Drawable zaj;
    private Drawable zak;
    private boolean zal;
    private boolean zam;
    private boolean zan;
    private int zao;

    public zak(Drawable r32, Drawable r42) {
        this(null);
        if (r32 != null) goto L5;
        r32 = zai.zaa();
    L5:
        this.zaj = r32;
        r32.setCallback(this);
        zaj r02 = this.zai;
        int r12 = r02.zab;
        r02.zab = r32.getChangingConfigurations() | r12;
        if (r42 != null) goto L8;
        r42 = zai.zaa();
    L8:
        this.zak = r42;
        r42.setCallback(this);
        zaj r33 = this.zai;
        int r03 = r33.zab;
        r33.zab = r42.getChangingConfigurations() | r03;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas r8) {
        int r02 = this.zaa;
        int r22 = 0;
        if (r02 == 1) goto L15;
        if (r02 == 2) goto L7;
    L5:
        boolean r42 = true;
    L16:
        int r03 = this.zaf;
        boolean r12 = this.zag;
        Drawable r52 = this.zaj;
        Drawable r6 = this.zak;
        if (r42 == false) goto L27;
        if (r12 == false) goto L21;
        if (r03 == 0) goto L22;
    L23:
        int r13 = this.zad;
        if (r03 != r13) goto L36;
        r6.setAlpha(r13);
        r6.draw(r8);
        return;
    L36:
        return;
    L22:
        r52.draw(r8);
        r03 = r22;
        goto L23
    L21:
        r22 = r03;
        goto L22
    L27:
        if (r12 == false) goto L29;
        r52.setAlpha(this.zad - r03);
        r22 = 1;
    L29:
        r52.draw(r8);
        if (r22 == 0) goto L32;
        r52.setAlpha(this.zad);
    L32:
        if (r03 <= 0) goto L34;
        r6.setAlpha(r03);
        r6.draw(r8);
        r6.setAlpha(this.zad);
    L34:
        invalidateSelf();
        return;
    L7:
        if (this.zab < 0) goto L5;
        float r04 = (SystemClock.uptimeMillis() - this.zab) / this.zae;
        if (r04 < 1.0f) goto L11;
        r42 = true;
    L12:
        if (r42 == false) goto L14;
        this.zaa = 0;
    L14:
        this.zaf = (int) ((this.zac * Math.min(r04, 1.0f)) + 0.0f);
        goto L16
    L11:
        r42 = false;
        goto L12
    L15:
        this.zab = SystemClock.uptimeMillis();
        this.zaa = 2;
        r42 = false;
        goto L16
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        int r02 = super.getChangingConfigurations();
        zaj r12 = this.zai;
        return (r02 | r12.zaa) | r12.zab;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (zac() == false) goto L6;
        zaj r02 = this.zai;
        r02.zaa = getChangingConfigurations();
        return this.zai;
    L6:
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return Math.max(this.zaj.getIntrinsicHeight(), this.zak.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.max(this.zaj.getIntrinsicWidth(), this.zak.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (this.zan == true) goto L6;
        this.zao = Drawable.resolveOpacity(this.zaj.getOpacity(), this.zak.getOpacity());
        this.zan = true;
    L6:
        return this.zao;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable r12) {
        Drawable.Callback r13 = getCallback();
        if (r13 == null) goto L6;
        r13.invalidateDrawable(this);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (this.zah == false) goto L5;
    L11:
        return this;
    L5:
        if (super.mutate() != this) goto L11;
        if (zac() == false) goto L10;
        this.zaj.mutate();
        this.zak.mutate();
        this.zah = true;
        goto L11
    L10:
        throw new IllegalStateException("One or more children of this LayerDrawable does not have constant state; this drawable cannot be mutated.");
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect r22) {
        this.zaj.setBounds(r22);
        this.zak.setBounds(r22);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable r12, Runnable r22, long r32) {
        Drawable.Callback r13 = getCallback();
        if (r13 == null) goto L6;
        r13.scheduleDrawable(this, r22, r32);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r32) {
        if (this.zaf != this.zad) goto L5;
        this.zaf = r32;
    L5:
        this.zad = r32;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter r22) {
        this.zaj.setColorFilter(r22);
        this.zak.setColorFilter(r22);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable r12, Runnable r22) {
        Drawable.Callback r13 = getCallback();
        if (r13 == null) goto L6;
        r13.unscheduleDrawable(this, r22);
        return;
    }

    public final Drawable zaa() {
        return this.zak;
    }

    public final void zab(int r12) {
        this.zac = this.zad;
        this.zaf = 0;
        this.zae = 250;
        this.zaa = 1;
        invalidateSelf();
    }

    public final boolean zac() {
        if (this.zal == true) goto L11;
        boolean r12 = false;
        if (this.zaj.getConstantState() != null) goto L7;
    L9:
        this.zam = r12;
        this.zal = true;
        goto L11
    L7:
        if (this.zak.getConstantState() == null) goto L9;
        r12 = true;
    L11:
        return this.zam;
    }

    public zak(zaj r32) {
        this.zaa = 0;
        this.zad = 255;
        this.zaf = 0;
        this.zag = true;
        this.zai = new zaj(r32);
    }
}
