package o;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.neartrack.familygps.R;
import n.ViewTreeObserverOnGlobalLayoutListenerC1384d;

/* renamed from: o.N, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1420N extends H0 implements InterfaceC1422P {

    /* renamed from: H, reason: collision with root package name */
    public CharSequence f13716H;

    /* renamed from: I, reason: collision with root package name */
    public C1417K f13717I;

    /* renamed from: J, reason: collision with root package name */
    public final Rect f13718J;

    /* renamed from: K, reason: collision with root package name */
    public int f13719K;
    public final /* synthetic */ C1423Q L;

    public C1420N(C1423Q r22, Context r32, AttributeSet r42) {
        this.L = r22;
        super(r32, r42, R.attr.spinnerStyle);
        this.f13718J = new Rect();
        this.f13695t = r22;
        this.f13679C = true;
        this.f13680D.setFocusable(true);
        this.f13696u = new C1418L(this, 0);
    }

    @Override // o.InterfaceC1422P
    public final void f(CharSequence r12) {
        this.f13716H = r12;
    }

    @Override // o.InterfaceC1422P
    public final void j(int r12) {
        this.f13719K = r12;
    }

    @Override // o.InterfaceC1422P
    public final void l(int r52, int r6) {
        C1480y r02 = this.f13680D;
        boolean r12 = r02.isShowing();
        s();
        this.f13680D.setInputMethodMode(2);
        a();
        C1475v0 r22 = this.f13683c;
        r22.setChoiceMode(1);
        AbstractC1414H.d(r22, r52);
        AbstractC1414H.c(r22, r6);
        C1423Q r53 = this.L;
        int r62 = r53.getSelectedItemPosition();
        C1475v0 r23 = this.f13683c;
        if (r02.isShowing() == false) goto L8;
        if (r23 == null) goto L8;
        r23.setListSelectionHidden(false);
        r23.setSelection(r62);
        if (r23.getChoiceMode() == 0) goto L8;
        r23.setItemChecked(r62, true);
    L8:
        if (r12 == false) goto L10;
        return;
    L10:
        ViewTreeObserver r54 = r53.getViewTreeObserver();
        if (r54 == null) goto L14;
        ViewTreeObserverOnGlobalLayoutListenerC1384d r63 = new ViewTreeObserverOnGlobalLayoutListenerC1384d(this, 3);
        r54.addOnGlobalLayoutListener(r63);
        C1419M r55 = new C1419M(this, r63);
        this.f13680D.setOnDismissListener(r55);
        return;
    }

    @Override // o.InterfaceC1422P
    public final CharSequence n() {
        return this.f13716H;
    }

    @Override // o.H0, o.InterfaceC1422P
    public final void o(ListAdapter r12) {
        super.o(r12);
        this.f13717I = (C1417K) r12;
    }

    public final void s() {
        C1480y r02 = this.f13680D;
        Drawable r12 = r02.getBackground();
        C1423Q r22 = this.L;
        if (r12 == null) goto L8;
        r12.getPadding(r22.f13732m);
        boolean r13 = y1.a(r22);
        Rect r32 = r22.f13732m;
        if (r13 == false) goto L7;
        int r14 = r32.right;
    L9:
        int r33 = r22.getPaddingLeft();
        int r42 = r22.getPaddingRight();
        int r52 = r22.getWidth();
        int r6 = r22.f13731l;
        if (r6 != (-2)) goto L16;
        int r03 = r22.a(this.f13717I, r02.getBackground());
        int r62 = r22.getContext().getResources().getDisplayMetrics().widthPixels;
        Rect r7 = r22.f13732m;
        int r63 = (r62 - r7.left) - r7.right;
        if (r03 <= r63) goto L14;
        r03 = r63;
    L14:
        q(Math.max(r03, (r52 - r33) - r42));
    L20:
        if (y1.a(r22) == false) goto L22;
        int r53 = (((r52 - r42) - this.f13685e) - this.f13719K) + r14;
    L23:
        this.f13686f = r53;
        return;
    L22:
        r53 = (r33 + this.f13719K) + r14;
        goto L23
    L16:
        if (r6 != (-1)) goto L18;
        q((r52 - r33) - r42);
        goto L20
    L18:
        q(r6);
        goto L20
    L7:
        r14 = -r32.left;
        goto L9
    L8:
        Rect r15 = r22.f13732m;
        r15.right = 0;
        r15.left = 0;
        r14 = 0;
        goto L9
    }
}
