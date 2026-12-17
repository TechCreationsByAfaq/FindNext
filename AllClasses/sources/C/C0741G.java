package c;

import E0.C0206p;
import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.EnumC0699o;
import androidx.lifecycle.InterfaceC0703t;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import p5.C1543i;

/* renamed from: c.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0741G {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f9562a;

    /* renamed from: b, reason: collision with root package name */
    public final C1543i f9563b;

    /* renamed from: c, reason: collision with root package name */
    public AbstractC0770z f9564c;

    /* renamed from: d, reason: collision with root package name */
    public final OnBackInvokedCallback f9565d;

    /* renamed from: e, reason: collision with root package name */
    public OnBackInvokedDispatcher f9566e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9567f;
    public boolean g;

    public C0741G(Runnable r52) {
        this.f9562a = r52;
        this.f9563b = new C1543i();
        int r53 = Build.VERSION.SDK_INT;
        if (r53 >= 33) goto L5;
        return;
    L5:
        if (r53 < 34) goto L7;
        OnBackInvokedCallback r32 = new C0738D(new C0735A(this, 0), new C0735A(this, 1), new C0736B(this, 0), new C0736B(this, 1));
    L8:
        this.f9565d = r32;
        return;
    L7:
        r32 = new C0737C(new C0736B(this, 2), 0);
        goto L8
    }

    public final void a(InterfaceC0703t r10, AbstractC0770z r11) {
        kotlin.jvm.internal.l.g(r10, "owner");
        kotlin.jvm.internal.l.g(r11, "onBackPressedCallback");
        C0705v r102 = r10.h();
        if (r102.f9412c != EnumC0699o.f9401a) goto L5;
        return;
    L5:
        C0739E r02 = new C0739E(this, r102, r11);
        r11.f9632b.add(r02);
        e();
        int r22 = 0;
        r11.f9633c = new C0206p(r22, this, C0741G.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 4);
    }

    public final void b() {
        if (this.f9564c != null) goto L12;
        C1543i r02 = this.f9563b;
        ListIterator<E> r03 = r02.listIterator(r02.size());
    L6:
        if (r03.hasPrevious() == false) goto L10;
        Object r22 = r03.previous();
        if (((AbstractC0770z) r22).f9631a == false) goto L6;
    L11:
        AbstractC0770z r23 = (AbstractC0770z) r22;
        goto L12
    L10:
        r22 = null;
    L12:
        this.f9564c = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void c() {
        AbstractC0770z r02 = this.f9564c;
        if (r02 != null) goto L12;
        C1543i r03 = this.f9563b;
        ListIterator r04 = r03.listIterator(r03.c());
    L6:
        if (r04.hasPrevious() == false) goto L10;
        AbstractC0770z r22 = r04.previous();
        if (((AbstractC0770z) r22).f9631a == false) goto L6;
    L11:
        r02 = r22;
        goto L12
    L10:
        r22 = 0;
    L12:
        this.f9564c = null;
        if (r02 == null) goto L16;
        r02.a();
        return;
    L16:
        this.f9562a.run();
    }

    public final void d(boolean r42) {
        OnBackInvokedDispatcher r02 = this.f9566e;
        OnBackInvokedCallback r12 = this.f9565d;
        if (r02 == null) goto L14;
        if (r12 == null) goto L15;
        if (r42 == true) goto L7;
    L9:
        if (r42 == false) goto L11;
        return;
    L11:
        if (this.f9567f == false) goto L18;
        AbstractC0752h.c(r02, r12);
        this.f9567f = false;
        return;
    L18:
        return;
    L7:
        if (this.f9567f == true) goto L9;
        AbstractC0752h.b(r02, r12);
        this.f9567f = true;
        return;
    L15:
        return;
    }

    public final void e() {
        boolean r02 = this.g;
        C1543i r12 = this.f9563b;
        boolean r32 = false;
        if ((r12 instanceof Collection) == true) goto L5;
    L7:
        Iterator r13 = r12.iterator();
    L9:
        if (r13.hasNext() == false) goto L13;
        if (((AbstractC0770z) r13.next()).f9631a == false) goto L9;
        r32 = true;
    L13:
        this.g = r32;
        if (r32 != r02) goto L16;
        return;
    L16:
        if (Build.VERSION.SDK_INT < 33) goto L23;
        d(r32);
        return;
    L23:
        return;
    L5:
        if (r12.isEmpty() == false) goto L7;
        goto L7
    }
}
