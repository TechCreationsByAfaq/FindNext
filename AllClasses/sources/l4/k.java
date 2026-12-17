package l4;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class k extends h {

    /* renamed from: y, reason: collision with root package name */
    public static final HashSet f13164y = null;

    /* renamed from: v, reason: collision with root package name */
    public float f13165v;

    /* renamed from: w, reason: collision with root package name */
    public float f13166w;

    /* renamed from: x, reason: collision with root package name */
    public float f13167x;

    static {
        HashSet r02 = new HashSet();
        f13164y = r02;
        r02.add(14);
    }

    @Override // l4.AbstractC1306e, l4.AbstractC1302a
    public final boolean b(int r22) {
        if (Math.abs(this.f13167x) >= this.f13166w) goto L5;
    L7:
        return false;
    L5:
        if (super.b(14) == false) goto L7;
        return true;
    }

    @Override // l4.AbstractC1306e
    public final boolean c() {
        MotionEvent r02 = this.f13122e;
        ArrayList r12 = this.f13141l;
        float r03 = r02.getX(r02.findPointerIndex(((Integer) r12.get(0)).intValue()));
        MotionEvent r32 = this.f13122e;
        float r33 = (r32.getX(r32.findPointerIndex(((Integer) r12.get(1)).intValue())) + r03) / 2.0f;
        MotionEvent r52 = this.f13121d;
        float r53 = r52.getX(r52.findPointerIndex(((Integer) r12.get(0)).intValue()));
        MotionEvent r6 = this.f13121d;
        float r13 = ((r6.getX(r6.findPointerIndex(((Integer) r12.get(1)).intValue())) + r53) / 2.0f) - r33;
        this.f13167x += r13;
        if (this.f13151q == false) goto L10;
        if (r13 == 0.0f) goto L10;
        throw AbstractC1756i.d(this.f13124h);
    L10:
        if (b(14) == true) goto L13;
        return false;
    L13:
        throw AbstractC1756i.d(this.f13124h);
    }

    @Override // l4.AbstractC1306e
    public final boolean e() {
        if (super.e() == true) goto L8;
        HashMap r02 = this.f13142m;
        ArrayList r32 = this.f13141l;
        C1305d r03 = (C1305d) r02.get(new C1308g((Integer) r32.get(0), (Integer) r32.get(1)));
        if (Math.abs(Math.toDegrees(Math.abs(Math.atan2(r03.f13137d, r03.f13136c))) - 90.0d) <= this.f13165v) goto L7;
        return true;
    L7:
        return false;
    L8:
        return true;
    }

    @Override // l4.AbstractC1306e
    public final void g() {
        this.f13167x = 0.0f;
    }

    @Override // l4.h
    public final void i() {
        super.i();
        throw AbstractC1756i.d(this.f13124h);
    }

    @Override // l4.h
    public final HashSet j() {
        return f13164y;
    }
}
