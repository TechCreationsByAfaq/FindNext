package P4;

import E0.E;
import android.view.View;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.EnumC0699o;
import androidx.lifecycle.InterfaceC0703t;
import androidx.lifecycle.Q;
import com.mapbox.maps.MapView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class d implements InterfaceC0703t {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f5596a;

    /* renamed from: b, reason: collision with root package name */
    public final C0705v f5597b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f5598c;

    /* renamed from: d, reason: collision with root package name */
    public InterfaceC0703t f5599d;

    /* renamed from: e, reason: collision with root package name */
    public final c f5600e;

    /* renamed from: f, reason: collision with root package name */
    public final E f5601f;

    public d(MapView r32) {
        l.g(r32, "view");
        this.f5596a = new WeakReference(r32);
        this.f5597b = new C0705v(this);
        this.f5600e = new c(this, 0);
        E r02 = new E(this, 3);
        this.f5601f = r02;
        r32.addOnAttachStateChangeListener(r02);
        if (r32.isAttachedToWindow() == false) goto L6;
        c(r32);
        return;
    }

    public final void c(View r42) {
        if (this.f5598c == false) goto L5;
        return;
    L5:
        InterfaceC0703t r02 = this.f5599d;
        c r12 = this.f5600e;
        if (r02 == null) goto L10;
        C0705v r03 = r02.h();
        if (r03 == null) goto L10;
        r03.f(r12);
    L10:
        InterfaceC0703t r43 = Q.d(r42);
        if (r43 == null) goto L15;
        EnumC0699o r04 = r43.h().f9412c;
        this.f5597b.g(r04);
        r43.h().a(r12);
        this.f5599d = r43;
        this.f5598c = true;
        return;
    L15:
        throw new IllegalStateException("Please ensure that the hosting activity/fragment is a valid LifecycleOwner");
    }

    @Override // androidx.lifecycle.InterfaceC0703t
    public final C0705v h() {
        return this.f5597b;
    }
}
