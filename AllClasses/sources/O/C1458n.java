package o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import h.AbstractC1133a;
import java.util.WeakHashMap;
import l0.C1278f;

/* renamed from: o.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1458n {

    /* renamed from: a, reason: collision with root package name */
    public final View f13871a;

    /* renamed from: b, reason: collision with root package name */
    public final C1466r f13872b;

    /* renamed from: c, reason: collision with root package name */
    public int f13873c;

    /* renamed from: d, reason: collision with root package name */
    public g5.b f13874d;

    /* renamed from: e, reason: collision with root package name */
    public g5.b f13875e;

    /* renamed from: f, reason: collision with root package name */
    public g5.b f13876f;

    public C1458n(View r22) {
        this.f13873c = -1;
        this.f13871a = r22;
        this.f13872b = C1466r.a();
    }

    public final void a() {
        View r02 = this.f13871a;
        Drawable r12 = r02.getBackground();
        if (r12 != null) goto L5;
        return;
    L5:
        if (this.f13874d != null) goto L7;
    L21:
        g5.b r22 = this.f13875e;
        if (r22 == null) goto L24;
        C1466r.d(r12, r22, r02.getDrawableState());
        return;
    L24:
        g5.b r23 = this.f13874d;
        if (r23 == null) goto L30;
        C1466r.d(r12, r23, r02.getDrawableState());
        return;
    L30:
        return;
    L7:
        if (this.f13876f != null) goto L9;
        this.f13876f = new g5.b();
    L9:
        g5.b r24 = this.f13876f;
        r24.f12156c = null;
        r24.f12155b = false;
        r24.f12157d = null;
        r24.f12154a = false;
        WeakHashMap r32 = r1.N.f15274a;
        ColorStateList r33 = r1.D.g(r02);
        if (r33 == null) goto L12;
        r24.f12155b = true;
        r24.f12156c = r33;
    L12:
        PorterDuff.Mode r34 = r1.D.h(r02);
        if (r34 == null) goto L16;
        r24.f12154a = true;
        r24.f12157d = r34;
    L16:
        if (r24.f12155b == false) goto L18;
    L19:
        C1466r.d(r12, r24, r02.getDrawableState());
        return;
    L18:
        if (r24.f12154a == false) goto L21;
        goto L19
    }

    public final ColorStateList b() {
        g5.b r02 = this.f13875e;
        if (r02 != null) goto L7;
        return null;
    L7:
        return (ColorStateList) r02.f12156c;
    }

    public final PorterDuff.Mode c() {
        g5.b r02 = this.f13875e;
        if (r02 != null) goto L7;
        return null;
    L7:
        return (PorterDuff.Mode) r02.f12157d;
    }

    public final void d(AttributeSet r10, int r11) {
        View r02 = this.f13871a;
        Context r12 = r02.getContext();
        int[] r42 = AbstractC1133a.f12228z;
        C1278f r13 = C1278f.A(r12, r10, r42, r11);
        TypedArray r8 = (TypedArray) r13.f13046b;
        View r22 = this.f13871a;
        r1.N.g(r22, r22.getContext(), r42, r10, (TypedArray) r13.f13046b, r11);
    L12:
        th = move-exception;
        r13.G();
        throw th;
    L4:
        if (r8.hasValue(0) == false) goto L18;
        this.f13873c = r8.getResourceId(0, -1);     // Catch: Throwable -> L12
        C1466r r102 = this.f13872b;     // Catch: Throwable -> L12
        Context r112 = r02.getContext();     // Catch: Throwable -> L12
        int r32 = this.f13873c;     // Catch: Throwable -> L12
        monitor-enter(r102);     // Catch: Throwable -> L12
        ColorStateList r113 = r102.f13898a.i(r112, r32);     // Catch: Throwable -> L14
        monitor-exit(r102);     // Catch: Throwable -> L12
        if (r113 == null) goto L18;
        g(r113);     // Catch: Throwable -> L12
        goto L18
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L18:
        if (r8.hasValue(1) == false) goto L21;
        r1.D.q(r02, r13.p(1));     // Catch: Throwable -> L12
    L21:
        if (r8.hasValue(2) == false) goto L23;
        r1.D.r(r02, AbstractC1463p0.b(r8.getInt(2, -1), null));     // Catch: Throwable -> L12
    L23:
        r13.G();
    }

    public final void e() {
        this.f13873c = -1;
        g(null);
        a();
    }

    public final void f(int r42) {
        this.f13873c = r42;
        C1466r r02 = this.f13872b;
        if (r02 == null) goto L12;
        Context r12 = this.f13871a.getContext();
        monitor-enter(r02);
        ColorStateList r43 = r02.f13898a.i(r12, r42);     // Catch: Throwable -> L9
        monitor-exit(r02);
    L13:
        g(r43);
        a();
        return;
    L9:
        th = move-exception;
        throw th;
    L12:
        r43 = null;
        goto L13
    }

    public final void g(ColorStateList r22) {
        if (r22 != null) goto L4;
        this.f13874d = null;
    L8:
        a();
        return;
    L4:
        if (this.f13874d != null) goto L6;
        this.f13874d = new g5.b();
    L6:
        g5.b r02 = this.f13874d;
        r02.f12156c = r22;
        r02.f12155b = true;
        goto L8
    }

    public final void h(ColorStateList r22) {
        if (this.f13875e != null) goto L5;
        this.f13875e = new g5.b();
    L5:
        g5.b r02 = this.f13875e;
        r02.f12156c = r22;
        r02.f12155b = true;
        a();
    }

    public final void i(PorterDuff.Mode r22) {
        if (this.f13875e != null) goto L5;
        this.f13875e = new g5.b();
    L5:
        g5.b r02 = this.f13875e;
        r02.f12157d = r22;
        r02.f12154a = true;
        a();
    }
}
