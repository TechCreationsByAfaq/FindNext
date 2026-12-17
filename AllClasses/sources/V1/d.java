package V1;

import M1.m;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.lifecycle.C0695k;
import h.AbstractC1133a;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import k1.AbstractC1247a;
import kotlin.jvm.internal.l;
import l0.C1278f;
import o.AbstractC1463p0;
import o.C1464q;
import q.C1562b;
import q.C1563c;
import q.C1566f;
import r1.N;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public boolean f7084a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f7085b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7086c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f7087d;

    /* renamed from: e, reason: collision with root package name */
    public Parcelable f7088e;

    /* renamed from: f, reason: collision with root package name */
    public Object f7089f;

    public /* synthetic */ d(TextView r22) {
        this.f7088e = null;
        this.f7089f = null;
        this.f7084a = false;
        this.f7085b = false;
        this.f7087d = r22;
    }

    public void a() {
        CompoundButton r02 = (CompoundButton) this.f7087d;
        Drawable r12 = x1.c.a(r02);
        if (r12 != null) goto L5;
        return;
    L5:
        if (this.f7084a == false) goto L7;
    L8:
        Drawable r13 = r12.mutate();
        if (this.f7084a == false) goto L12;
        AbstractC1247a.h(r13, (ColorStateList) this.f7088e);
    L12:
        if (this.f7085b == false) goto L15;
        AbstractC1247a.i(r13, (PorterDuff.Mode) this.f7089f);
    L15:
        if (r13.isStateful() == false) goto L17;
        r13.setState(r02.getDrawableState());
    L17:
        r02.setButtonDrawable(r13);
        return;
    L7:
        if (this.f7085b == true) goto L8;
    }

    public void b() {
        C1464q r02 = (C1464q) this.f7087d;
        Drawable r12 = r02.getCheckMarkDrawable();
        if (r12 != null) goto L5;
        return;
    L5:
        if (this.f7084a == false) goto L7;
    L8:
        Drawable r13 = r12.mutate();
        if (this.f7084a == false) goto L12;
        AbstractC1247a.h(r13, (ColorStateList) this.f7088e);
    L12:
        if (this.f7085b == false) goto L15;
        AbstractC1247a.i(r13, (PorterDuff.Mode) this.f7089f);
    L15:
        if (r13.isStateful() == false) goto L17;
        r13.setState(r02.getDrawableState());
    L17:
        r02.setCheckMarkDrawable(r13);
        return;
    L7:
        if (this.f7085b == true) goto L8;
    }

    public Bundle c(String r42) {
        l.g(r42, "key");
        if (this.f7085b == false) goto L18;
        Bundle r02 = (Bundle) this.f7088e;
        if (r02 == null) goto L16;
        Bundle r03 = r02.getBundle(r42);
        Bundle r22 = (Bundle) this.f7088e;
        if (r22 == null) goto L9;
        r22.remove(r42);
    L9:
        Bundle r43 = (Bundle) this.f7088e;
        if (r43 != null) goto L12;
    L14:
        this.f7088e = null;
    L15:
        return r03;
    L12:
        if (r43.isEmpty() == true) goto L14;
    L16:
        return null;
    L18:
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
    }

    public c d() {
        Iterator r02 = ((C1566f) this.f7087d).iterator();
    L3:
        C1562b r12 = (C1562b) r02;
        if (r12.hasNext() == false) goto L8;
        Map.Entry r13 = (Map.Entry) r12.next();
        l.f(r13, "components");
        String r22 = (String) r13.getKey();
        c r14 = (c) r13.getValue();
        if (l.c(r22, "androidx.lifecycle.internal.SavedStateHandlesProvider") == false) goto L3;
        return r14;
    L8:
        return null;
    }

    public void e(AttributeSet r10, int r11) {
        CompoundButton r02 = (CompoundButton) this.f7087d;
        Context r12 = r02.getContext();
        int[] r32 = AbstractC1133a.f12215m;
        C1278f r7 = C1278f.A(r12, r10, r32, r11);
        TypedArray r8 = (TypedArray) r7.f13046b;
        N.g(r02, r02.getContext(), r32, r10, (TypedArray) r7.f13046b, r11);
    L9:
        th = move-exception;
        r7.G();
        throw th;
    L4:
        if (r8.hasValue(1) == false) goto L12;
        int r102 = r8.getResourceId(1, 0);     // Catch: Throwable -> L9
        if (r102 == 0) goto L12;
        r02.setButtonDrawable(AbstractC1693g.C(r02.getContext(), r102));     // Catch: Throwable -> L9 Resources.NotFoundException -> L26
    L17:
        if (r8.hasValue(2) == false) goto L20;
        x1.b.c(r02, r7.p(2));     // Catch: Throwable -> L9
    L20:
        if (r8.hasValue(3) == false) goto L22;
        x1.b.d(r02, AbstractC1463p0.b(r8.getInt(3, -1), null));     // Catch: Throwable -> L9
    L22:
        r7.G();
        return;
    L12:
        if (r8.hasValue(0) == false) goto L17;
        int r103 = r8.getResourceId(0, 0);     // Catch: Throwable -> L9
        if (r103 == 0) goto L17;
        r02.setButtonDrawable(AbstractC1693g.C(r02.getContext(), r103));     // Catch: Throwable -> L9
        goto L17
    }

    public void f(String r32, c r42) {
        l.g(r42, "provider");
        C1566f r02 = (C1566f) this.f7087d;
        C1563c r12 = r02.a(r32);
        if (r12 == null) goto L5;
        Object r33 = r12.f14928b;
    L11:
        if (((c) r33) != null) goto L14;
        return;
    L14:
        throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
    L5:
        C1563c r13 = new C1563c(r32, r42);
        r02.f14937d++;
        C1563c r34 = r02.f14935b;
        if (r34 != null) goto L8;
        r02.f14934a = r13;
        r02.f14935b = r13;
    L9:
        r33 = null;
        goto L11
    L8:
        r34.f14929c = r13;
        r13.f14930d = r34;
        r02.f14935b = r13;
        goto L9
    }

    public void g() {
        if (this.f7086c == false) goto L17;
        m r12 = (m) this.f7089f;
        if (r12 != null) goto L7;
        r12 = new m(this);
    L7:
        this.f7089f = r12;
        C0695k.class.getDeclaredConstructor(new Class[0]);     // Catch: NoSuchMethodException -> L13
        m r13 = (m) this.f7089f;
        if (r13 == null) goto L20;
        ((LinkedHashSet) r13.f3984b).add(C0695k.class.getName());
        return;
    L20:
        return;
    L13:
        e = move-exception;
        throw new IllegalArgumentException("Class " + C0695k.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
    L17:
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }

    public d() {
        this.f7087d = new C1566f();
        this.f7086c = true;
    }
}
