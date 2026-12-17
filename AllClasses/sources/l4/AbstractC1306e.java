package l4;

import D0.Y;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: l4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1306e extends AbstractC1302a {

    /* renamed from: i, reason: collision with root package name */
    public final float f13139i;
    public float j;

    /* renamed from: k, reason: collision with root package name */
    public final W3.a f13140k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f13141l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap f13142m;

    /* renamed from: n, reason: collision with root package name */
    public PointF f13143n;

    /* renamed from: o, reason: collision with root package name */
    public DisplayMetrics f13144o;

    public AbstractC1306e(Context r12, Y r22) {
        super(r12, r22);
        this.f13140k = new W3.a();
        this.f13141l = new ArrayList();
        this.f13142m = new HashMap();
        this.f13143n = new PointF();
        this.f13139i = ViewConfiguration.get(r12).getScaledEdgeSlop();
        f();
    }

    @Override // l4.AbstractC1302a
    public boolean a(MotionEvent r20) {
        int r22 = r20.getActionMasked();
        if (r22 != 0) goto L5;
        f();
    L5:
        int r32 = r20.getPointerCount();
        ArrayList r42 = this.f13141l;
        int r52 = r42.size();
        this.f13140k.getClass();
        if (r52 != 0) goto L9;
        long r12 = 0;
    L19:
        long r14 = r22;
        if (r14 != r12) goto L23;
    L26:
        if (r22 != 2) goto L33;
        Iterator r33 = r42.iterator();
    L29:
        if (r33.hasNext() == false) goto L33;
        if (r20.findPointerIndex(((Integer) r33.next()).intValue()) != (-1)) goto L29;
    L35:
        boolean r34 = true;
    L36:
        HashMap r7 = this.f13142m;
        if (r34 == true) goto L39;
    L44:
        if (r34 == false) goto L46;
        if (r22 == 0) goto L46;
    L56:
        int r8 = r20.getPointerCount();
        float r9 = 0.0f;
        float r10 = 0.0f;
        int r11 = 0;
    L57:
        if (r11 >= r8) goto L59;
        r9 = r9 + r20.getX(r11);
        r10 = r10 + r20.getY(r11);
        r11 = r11 + 1;
        goto L57
    L59:
        float r82 = r8;
        this.f13143n = new PointF(r9 / r82, r10 / r82);
        if (r34 == false) goto L63;
        Log.w("MultiFingerGesture", "Some MotionEvents were not passed to the library or events from different view trees are merged.");
        return false;
    L63:
        if (r22 == 2) goto L65;
    L80:
        return false;
    L65:
        if (r42.size() < d()) goto L80;
        if ((this.f13121d.getPressure() / this.f13122e.getPressure()) <= 0.67f) goto L80;
        r7.clear();
        int r13 = 0;
    L70:
        if (r13 >= (r42.size() - 1)) goto L77;
        int r23 = r13 + 1;
        int r35 = r23;
    L73:
        if (r35 >= r42.size()) goto L75;
        Integer r53 = (Integer) r42.get(r13);
        int r83 = r53.intValue();
        Integer r92 = (Integer) r42.get(r35);
        int r102 = r92.intValue();
        MotionEvent r112 = this.f13122e;
        float r113 = r112.getX(r112.findPointerIndex(r83));
        MotionEvent r122 = this.f13122e;
        float r123 = r122.getY(r122.findPointerIndex(r83));
        MotionEvent r132 = this.f13122e;
        float r133 = r132.getX(r132.findPointerIndex(r102));
        MotionEvent r142 = this.f13122e;
        float r134 = r133 - r113;
        float r143 = r142.getY(r142.findPointerIndex(r102)) - r123;
        MotionEvent r114 = this.f13121d;
        float r115 = r114.getX(r114.findPointerIndex(r83));
        MotionEvent r124 = this.f13121d;
        float r84 = r124.getY(r124.findPointerIndex(r83));
        MotionEvent r125 = this.f13121d;
        float r126 = r125.getX(r125.findPointerIndex(r102));
        MotionEvent r15 = this.f13121d;
        r7.put(new C1308g(r53, r92), new C1305d(r134, r143, r126 - r115, r15.getY(r15.findPointerIndex(r102)) - r84));
        r35 = r35 + 1;
        goto L73
    L75:
        r13 = r23;
        goto L70
    L77:
        if (e() == true) goto L80;
        return c();
    L46:
        int r85 = r20.getActionMasked();
        if (r85 != 0) goto L49;
    L55:
        r42.add(Integer.valueOf(r20.getPointerId(r20.getActionIndex())));
        goto L56
    L49:
        if (r85 == 5) goto L55;
        if (r85 != 1) goto L53;
    L54:
        r42.remove(Integer.valueOf(r20.getPointerId(r20.getActionIndex())));
        goto L56
    L53:
        if (r85 != 6) goto L56;
    L39:
        if ((this instanceof h) == false) goto L43;
        h r86 = (h) this;
        if (r86.f13151q == false) goto L43;
        r86.i();
    L43:
        r42.clear();
        r7.clear();
    L33:
        r34 = false;
    L23:
        if (r12 == 0) goto L35;
        if (r14 == (r12 & 255)) goto L26;
        r12 = r12 >> 8;
        goto L23
    L9:
        if (Math.abs(r32 - r52) <= 1) goto L11;
    L10:
        r12 = 255;
        goto L19
    L11:
        if (r32 <= r52) goto L13;
        r12 = 5;
        goto L19
    L13:
        if (r32 < r52) goto L10;
        if (r32 != 1) goto L17;
        long r127 = 1;
    L18:
        r12 = (r127 << 8) + 2;
        goto L19
    L17:
        r127 = 6;
        goto L18
    }

    @Override // l4.AbstractC1302a
    public boolean b(int r12) {
        if (super.b(r12) == true) goto L5;
    L7:
        return false;
    L5:
        if (e() == true) goto L7;
        return true;
    }

    public boolean c() {
        return false;
    }

    public int d() {
        return 2;
    }

    public boolean e() {
        float r12 = this.f13144o.widthPixels;
        float r22 = this.f13139i;
        float r13 = r12 - r22;
        float r02 = r0.heightPixels - r22;
        Iterator r32 = this.f13141l.iterator();
    L4:
        if (r32.hasNext() == false) goto L21;
        int r42 = this.f13121d.findPointerIndex(((Integer) r32.next()).intValue());
        MotionEvent r6 = this.f13121d;
        float r7 = r6.getRawX() - r6.getX();
        float r9 = 0.0f;
        if (r42 >= r6.getPointerCount()) goto L8;
        float r62 = r6.getX(r42) + r7;
    L9:
        MotionEvent r72 = this.f13121d;
        float r8 = r72.getRawY() - r72.getY();
        if (r42 >= r72.getPointerCount()) goto L13;
        r9 = r72.getY(r42) + r8;
    L13:
        if (r62 < r22) goto L20;
        if (r9 < r22) goto L20;
        if (r62 > r13) goto L20;
        if (r9 <= r02) goto L4;
    L20:
        return true;
    L8:
        r62 = 0.0f;
        goto L9
    L21:
        Iterator r03 = this.f13142m.values().iterator();
    L23:
        if (r03.hasNext() == false) goto L27;
        if (((C1305d) r03.next()).f13138e >= this.j) goto L23;
        return true;
    L27:
        return false;
    }

    public final void f() {
        WindowManager r02 = this.f13119b;
        if (r02 == null) goto L5;
        this.f13144o = new DisplayMetrics();
        r02.getDefaultDisplay().getRealMetrics(this.f13144o);
        return;
    L5:
        this.f13144o = this.f13118a.getResources().getDisplayMetrics();
    }

    public abstract void g();
}
