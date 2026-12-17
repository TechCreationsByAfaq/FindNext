package l4;

import D0.Y;
import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class h extends AbstractC1306e {

    /* renamed from: p, reason: collision with root package name */
    public final Set f13150p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f13151q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f13152r;

    /* renamed from: s, reason: collision with root package name */
    public VelocityTracker f13153s;

    /* renamed from: t, reason: collision with root package name */
    public float f13154t;

    /* renamed from: u, reason: collision with root package name */
    public float f13155u;

    public h(Context r12, Y r22) {
        super(r12, r22);
        this.f13150p = j();
    }

    @Override // l4.AbstractC1306e, l4.AbstractC1302a
    public boolean a(MotionEvent r6) {
        int r02 = r6.getActionMasked();
        if (r02 != 0) goto L5;
    L8:
        g();
    L10:
        if (this.f13152r == false) goto L12;
        this.f13152r = false;
        g();
        i();
    L12:
        VelocityTracker r32 = this.f13153s;
        if (r32 == null) goto L15;
        r32.addMovement(this.f13121d);
    L15:
        boolean r62 = super.a(r6);
        if (r02 == 1) goto L25;
        if (r02 == 6) goto L25;
        if (r02 == 3) goto L21;
    L30:
        return r62;
    L21:
        if (this.f13151q == false) goto L30;
        i();
        return true;
    L25:
        if (this.f13141l.size() >= d()) goto L30;
        if (this.f13151q == false) goto L30;
        i();
        return true;
    L5:
        if (r02 == 5) goto L8;
        if (r02 == 6) goto L8;
        if (r02 != 3) goto L10;
        goto L8
    }

    public final void h() {
        this.f13151q = true;
        if (this.f13153s != null) goto L6;
        this.f13153s = VelocityTracker.obtain();
        return;
    }

    public void i() {
        this.f13151q = false;
        VelocityTracker r02 = this.f13153s;
        if (r02 == null) goto L5;
        r02.computeCurrentVelocity(1000);
        this.f13154t = this.f13153s.getXVelocity();
        this.f13155u = this.f13153s.getYVelocity();
        this.f13153s.recycle();
        this.f13153s = null;
    L5:
        g();
    }

    public abstract HashSet j();
}
