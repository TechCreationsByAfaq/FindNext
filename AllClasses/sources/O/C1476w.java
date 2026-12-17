package o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import s5.AbstractC1693g;

/* renamed from: o.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1476w extends ImageView {

    /* renamed from: a, reason: collision with root package name */
    public final C1458n f13963a;

    /* renamed from: b, reason: collision with root package name */
    public final B.K f13964b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f13965c;

    public C1476w(Context r32) {
        this(r32, null, 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1458n r02 = this.f13963a;
        if (r02 == null) goto L5;
        r02.a();
    L5:
        B.K r03 = this.f13964b;
        if (r03 == null) goto L9;
        r03.a();
        return;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1458n r02 = this.f13963a;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.b();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1458n r02 = this.f13963a;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.c();
    }

    public ColorStateList getSupportImageTintList() {
        B.K r12 = this.f13964b;
        if (r12 == null) goto L8;
        g5.b r13 = (g5.b) r12.f296d;
        if (r13 != null) goto L7;
        return null;
    L7:
        return (ColorStateList) r13.f12156c;
    L8:
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        B.K r12 = this.f13964b;
        if (r12 == null) goto L8;
        g5.b r13 = (g5.b) r12.f296d;
        if (r13 != null) goto L7;
        return null;
    L7:
        return (PorterDuff.Mode) r13.f12157d;
    L8:
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        if ((((ImageView) this.f13964b.f295c).getBackground() instanceof RippleDrawable) == false) goto L5;
    L7:
        return false;
    L5:
        if (super.hasOverlappingRendering() == false) goto L7;
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable r12) {
        super.setBackgroundDrawable(r12);
        C1458n r13 = this.f13963a;
        if (r13 == null) goto L6;
        r13.e();
        return;
    }

    @Override // android.view.View
    public void setBackgroundResource(int r22) {
        super.setBackgroundResource(r22);
        C1458n r02 = this.f13963a;
        if (r02 == null) goto L6;
        r02.f(r22);
        return;
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap r12) {
        super.setImageBitmap(r12);
        B.K r13 = this.f13964b;
        if (r13 == null) goto L6;
        r13.a();
        return;
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable r32) {
        B.K r02 = this.f13964b;
        if (r02 == null) goto L8;
        if (r32 == null) goto L8;
        if (this.f13965c == true) goto L8;
        r02.f294b = r32.getLevel();
    L8:
        super.setImageDrawable(r32);
        if (r02 == null) goto L16;
        r02.a();
        if (this.f13965c == true) goto L17;
        ImageView r33 = (ImageView) r02.f295c;
        if (r33.getDrawable() == null) goto L18;
        r33.getDrawable().setLevel(r02.f294b);
        return;
    L18:
        return;
    L17:
        return;
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int r12) {
        super.setImageLevel(r12);
        this.f13965c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int r42) {
        B.K r02 = this.f13964b;
        if (r02 == null) goto L13;
        ImageView r12 = (ImageView) r02.f295c;
        if (r42 == 0) goto L10;
        Drawable r43 = AbstractC1693g.C(r12.getContext(), r42);
        if (r43 == null) goto L9;
        AbstractC1463p0.a(r43);
    L9:
        r12.setImageDrawable(r43);
    L11:
        r02.a();
        return;
    L10:
        r12.setImageDrawable(null);
        goto L11
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri r12) {
        super.setImageURI(r12);
        B.K r13 = this.f13964b;
        if (r13 == null) goto L6;
        r13.a();
        return;
    }

    public void setSupportBackgroundTintList(ColorStateList r22) {
        C1458n r02 = this.f13963a;
        if (r02 == null) goto L6;
        r02.h(r22);
        return;
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode r22) {
        C1458n r02 = this.f13963a;
        if (r02 == null) goto L6;
        r02.i(r22);
        return;
    }

    public void setSupportImageTintList(ColorStateList r32) {
        B.K r02 = this.f13964b;
        if (r02 != null) goto L5;
        return;
    L5:
        if (((g5.b) r02.f296d) != null) goto L7;
        r02.f296d = new g5.b();
    L7:
        g5.b r12 = (g5.b) r02.f296d;
        r12.f12156c = r32;
        r12.f12155b = true;
        r02.a();
    }

    public void setSupportImageTintMode(PorterDuff.Mode r32) {
        B.K r02 = this.f13964b;
        if (r02 != null) goto L5;
        return;
    L5:
        if (((g5.b) r02.f296d) != null) goto L7;
        r02.f296d = new g5.b();
    L7:
        g5.b r12 = (g5.b) r02.f296d;
        r12.f12157d = r32;
        r12.f12154a = true;
        r02.a();
    }

    public C1476w(Context r12, AttributeSet r22, int r32) {
        i1.a(r12);
        super(r12, r22, r32);
        this.f13965c = false;
        h1.a(this, getContext());
        C1458n r13 = new C1458n(this);
        this.f13963a = r13;
        r13.d(r22, r32);
        B.K r14 = new B.K(this);
        this.f13964b = r14;
        r14.g(r22, r32);
    }
}
