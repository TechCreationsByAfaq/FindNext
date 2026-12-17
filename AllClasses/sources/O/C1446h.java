package o;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.neartrack.familygps.R;
import k1.AbstractC1247a;
import n.C1382b;
import s5.AbstractC1693g;

/* renamed from: o.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1446h extends C1476w implements InterfaceC1450j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1448i f13811d;

    public C1446h(C1448i r22, Context r32) {
        this.f13811d = r22;
        super(r32, null, R.attr.actionOverflowButtonStyle);
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        AbstractC1693g.P(this, getContentDescription());
        setOnTouchListener(new C1382b(this, this));
    }

    @Override // o.InterfaceC1450j
    public final boolean b() {
        return false;
    }

    @Override // o.InterfaceC1450j
    public final boolean c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick() == false) goto L5;
        return true;
    L5:
        playSoundEffect(0);
        this.f13811d.l();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int r52, int r6, int r7, int r8) {
        boolean r53 = super.setFrame(r52, r6, r7, r8);
        Drawable r62 = getDrawable();
        Drawable r72 = getBackground();
        if (r62 == null) goto L6;
        if (r72 == null) goto L6;
        int r63 = getWidth();
        int r82 = getHeight();
        int r02 = Math.max(r63, r82) / 2;
        int r12 = getPaddingLeft() - getPaddingRight();
        int r64 = (r63 + r12) / 2;
        int r83 = (r82 + (getPaddingTop() - getPaddingBottom())) / 2;
        AbstractC1247a.f(r72, r64 - r02, r83 - r02, r64 + r02, r83 + r02);
    L6:
        return r53;
    }
}
