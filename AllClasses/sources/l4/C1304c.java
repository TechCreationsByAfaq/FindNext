package l4;

import D0.Y;
import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import com.mapbox.maps.PlatformEventInfo;
import com.mapbox.maps.PlatformEventType;
import com.mapbox.maps.ScreenCoordinate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: l4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1304c extends h {

    /* renamed from: y, reason: collision with root package name */
    public static final HashSet f13130y = null;

    /* renamed from: v, reason: collision with root package name */
    public PointF f13131v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f13132w;

    /* renamed from: x, reason: collision with root package name */
    public final HashMap f13133x;

    static {
        HashSet r02 = new HashSet();
        f13130y = r02;
        r02.add(13);
    }

    public C1304c(Context r12, Y r22) {
        super(r12, r22);
        this.f13133x = new HashMap();
    }

    @Override // l4.h, l4.AbstractC1306e, l4.AbstractC1302a
    public final boolean a(MotionEvent r6) {
        int r02 = r6.getActionMasked();
        HashMap r12 = this.f13133x;
        if (r02 == 0) goto L15;
        if (r02 != 1) goto L6;
        r12.clear();
    L17:
        return super.a(r6);
    L6:
        if (r02 != 3) goto L8;
        r12.clear();
        goto L17
    L8:
        if (r02 == 5) goto L15;
        if (r02 != 6) goto L17;
        this.f13132w = true;
        r12.remove(Integer.valueOf(r6.getPointerId(r6.getActionIndex())));
    L15:
        this.f13132w = true;
        float r03 = r6.getX(r6.getActionIndex());
        float r22 = r6.getY(r6.getActionIndex());
        r12.put(Integer.valueOf(r6.getPointerId(r6.getActionIndex())), new C1303b(r03, r22));
        goto L17
    }

    @Override // l4.AbstractC1306e, l4.AbstractC1302a
    public final boolean b(int r32) {
        if (super.b(13) == false) goto L11;
        Iterator r33 = this.f13133x.values().iterator();
        if (r33.hasNext() == false) goto L11;
        C1303b r34 = (C1303b) r33.next();
        if (Math.abs(r34.f13128d) < 0.0f) goto L9;
    L10:
        return true;
    L9:
        if (Math.abs(r34.f13129e) >= 0.0f) goto L10;
    L11:
        return false;
    }

    @Override // l4.AbstractC1306e
    public final boolean c() {
        Iterator r02 = this.f13141l.iterator();
    L4:
        if (r02.hasNext() == false) goto L7;
        Integer r12 = (Integer) r02.next();
        int r22 = r12.intValue();
        C1303b r13 = (C1303b) this.f13133x.get(r12);
        MotionEvent r32 = this.f13121d;
        float r33 = r32.getX(r32.findPointerIndex(r22));
        MotionEvent r42 = this.f13121d;
        float r23 = r42.getY(r42.findPointerIndex(r22));
        float r43 = r13.f13127c;
        r13.f13127c = r33;
        r13.f13128d = r13.f13125a - r33;
        r13.f13129e = r13.f13126b - r23;
        goto L4
    L7:
        if (this.f13151q == false) goto L15;
        PointF r03 = this.f13143n;
        PointF r24 = this.f13131v;
        float r34 = r24.x - r03.x;
        float r25 = r24.y - r03.y;
        this.f13131v = r03;
        if (this.f13132w == false) goto L12;
        this.f13132w = false;
        ((N4.e) this.f13124h).a(this, 0.0f, 0.0f);
        return false;
    L12:
        ((N4.e) this.f13124h).a(this, r34, r25);
        return false;
    L15:
        if (b(13) == false) goto L25;
        N4.e r04 = (N4.e) this.f13124h;
        r04.getClass();
        C1304c r26 = r04.f4229a;
        if (r26 == null) goto L19;
        if (r26 != this) goto L19;
    L20:
        N4.o r05 = r04.f4230b;
        if (r05.f4272Z.f4612c == false) goto L25;
        L4.c r06 = r05.k();
        PlatformEventType r35 = PlatformEventType.DRAG_BEGIN;
        PointF r52 = this.f13143n;
        r06.dispatch(new PlatformEventInfo(r35, new ScreenCoordinate(r52.x, r52.y)));
        h();
        this.f13131v = this.f13143n;
        this.f13132w = false;
        return true;
    L19:
        r04.f4229a = this;
    L25:
        return false;
    }

    @Override // l4.AbstractC1306e
    public final int d() {
        return 1;
    }

    @Override // l4.h
    public final void i() {
        super.i();
        N4.e r02 = (N4.e) this.f13124h;
        r02.getClass();
        L4.c r03 = r02.f4230b.k();
        PlatformEventType r22 = PlatformEventType.DRAG_END;
        PointF r42 = this.f13143n;
        r03.dispatch(new PlatformEventInfo(r22, new ScreenCoordinate(r42.x, r42.y)));
    }

    @Override // l4.h
    public final HashSet j() {
        return f13130y;
    }

    @Override // l4.AbstractC1306e
    public final void g() {
    }
}
