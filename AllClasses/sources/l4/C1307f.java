package l4;

import android.graphics.PointF;
import android.view.MotionEvent;
import com.mapbox.maps.ScreenCoordinate;
import java.util.Iterator;
import p5.AbstractC1545k;

/* renamed from: l4.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1307f extends AbstractC1306e {

    /* renamed from: p, reason: collision with root package name */
    public long f13145p;

    /* renamed from: q, reason: collision with root package name */
    public float f13146q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f13147r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f13148s;

    /* renamed from: t, reason: collision with root package name */
    public int f13149t;

    @Override // l4.AbstractC1306e, l4.AbstractC1302a
    public final boolean a(MotionEvent r9) {
        super.a(r9);
        int r92 = r9.getActionMasked();
        boolean r02 = false;
        boolean r22 = true;
        if (r92 == 1) goto L35;
        if (r92 == 2) goto L16;
        if (r92 == 5) goto L12;
        if (r92 != 6) goto L33;
        this.f13148s = true;
    L33:
        return false;
    L12:
        if (this.f13148s == false) goto L14;
        this.f13147r = true;
    L14:
        this.f13149t = this.f13141l.size();
        goto L33
    L16:
        if (this.f13147r == true) goto L33;
        Iterator r93 = this.f13142m.values().iterator();
    L20:
        if (r93.hasNext() == false) goto L31;
        C1305d r12 = (C1305d) r93.next();
        float r32 = Math.abs(r12.f13136c - r12.f13134a);
        float r13 = Math.abs(r12.f13137d - r12.f13135b);
        float r42 = this.f13146q;
        if (r32 <= r42) goto L24;
    L27:
        boolean r14 = true;
    L28:
        this.f13147r = r14;
        if (r14 == false) goto L20;
    L32:
        this.f13147r = r22;
        goto L33
    L24:
        if (r13 > r42) goto L27;
        r14 = false;
        goto L28
    L31:
        r22 = false;
        goto L32
    L35:
        if (b(4) == false) goto L49;
        N4.j r94 = (N4.j) this.f13124h;
        int r33 = this.f13149t;
        r94.getClass();
        N4.o r95 = r94.f4236a;
        if (r95.f4272Z.f4617m == false) goto L49;
        if (r33 != 2) goto L49;
        D4.a r15 = r95.f4283p;
        if (r15 == null) goto L47;
        ((D4.m) r15).a(AbstractC1545k.J0(r95.f4284q));
        ScreenCoordinate r16 = r95.f4272Z.f4619o;
        if (r16 == null) goto L46;
        r95.l(false, r16);
    L45:
        r02 = true;
        goto L49
    L46:
        PointF r17 = this.f13143n;
        r95.l(false, new ScreenCoordinate(r17.x, r17.y));
        goto L45
    L47:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L49:
        g();
        return r02;
    }

    @Override // l4.AbstractC1306e, l4.AbstractC1302a
    public final boolean b(int r6) {
        if (this.f13149t > 1) goto L5;
    L11:
        return false;
    L5:
        if (this.f13147r == true) goto L11;
        if (this.f13123f >= this.f13145p) goto L11;
        if (super.b(4) == false) goto L11;
        return true;
    }

    @Override // l4.AbstractC1306e
    public final void g() {
        this.f13149t = 0;
        this.f13147r = false;
        this.f13148s = false;
    }
}
