package T4;

import C4.k;
import C4.t;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.mapbox.maps.MapView;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class d implements t {

    /* renamed from: a, reason: collision with root package name */
    public final B5.c f6944a;

    /* renamed from: b, reason: collision with root package name */
    public a f6945b;

    /* renamed from: c, reason: collision with root package name */
    public U4.b f6946c;

    public d() {
        this.f6944a = c.f6941b;
        this.f6946c = D5.b.d(c.f6942c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // C4.t
    public final void c(View r22) {
        l.g(r22, "view");
        if ((r22 instanceof a) == false) goto L5;
        a r23 = (a) r22;
    L6:
        if (r23 == null) goto L10;
        this.f6945b = r23;
        return;
    L10:
        throw new IllegalArgumentException("The provided view needs to implement LogoContract.LogoView");
    L5:
        r23 = null;
        goto L6
    }

    @Override // C4.t
    public final View f(MapView r52, AttributeSet r6, float r7) {
        l.g(r52, "mapView");
        Context r02 = r52.getContext();
        l.f(r02, "mapView.context");
        TypedArray r62 = r02.obtainStyledAttributes(r6, e.f6947a, 0, 0);
        l.f(r62, "context.obtainStyledAttr…ble.mapbox_MapView, 0, 0)");
        U4.b r72 = D5.b.d(new I4.a(r62, r7, 2));     // Catch: Throwable -> L6
        r62.recycle();
        this.f6946c = r72;
        Context r53 = r52.getContext();
        l.f(r53, "mapView.context");
        Object r54 = this.f6944a.invoke(r53);
        ((b) r54).getClass();
        return (View) r54;
    L6:
        th = move-exception;
        r62.recycle();
        throw th;
    }

    @Override // C4.l
    public final void initialize() {
        a r02 = this.f6945b;
        if (r02 == null) goto L18;
        U4.b r32 = this.f6946c;
        int r42 = (int) r32.f7054c;
        int r52 = (int) r32.f7055d;
        int r6 = (int) r32.f7056e;
        int r33 = (int) r32.f7057f;
        ViewGroup.LayoutParams r03 = ((b) r02).getLayoutParams();
        l.e(r03, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r04 = (FrameLayout.LayoutParams) r03;
        r04.setMargins(r42, r52, r6, r33);
        r04.setMarginStart(r42);
        r04.setMarginEnd(r6);
        a r05 = this.f6945b;
        if (r05 == null) goto L16;
        b r06 = (b) r05;
        r06.setLogoGravity(this.f6946c.f7053b);
        a r07 = this.f6945b;
        if (r07 == null) goto L14;
        b r08 = (b) r07;
        r08.setLogoEnabled(this.f6946c.f7052a);
        a r09 = this.f6945b;
        if (r09 == null) goto L12;
        r09.requestLayout();
        return;
    L12:
        l.l("logoView");
        throw null;
    L14:
        l.l("logoView");
        throw null;
    L16:
        l.l("logoView");
        throw null;
    L18:
        l.l("logoView");
        throw null;
    }

    @Override // C4.l
    public final void g() {
    }

    @Override // C4.l
    public final void e(k r12) {
    }
}
