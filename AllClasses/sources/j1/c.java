package J1;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import r1.C1643a;
import r1.C1644b;
import r1.N;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public int f3107a;

    /* renamed from: b, reason: collision with root package name */
    public int f3108b;

    /* renamed from: c, reason: collision with root package name */
    public int f3109c;

    /* renamed from: d, reason: collision with root package name */
    public Object f3110d;

    public c() {
        if (Z3.a.f7622b != null) goto L6;
        Z3.a.f7622b = new Z3.a(2);
        return;
    }

    public int a(int r32) {
        if (r32 < this.f3109c) goto L7;
        return 0;
    L7:
        return ((ByteBuffer) this.f3110d).getShort(this.f3108b + r32);
    }

    public abstract Object b(View r12);

    public abstract void c(View r12, Object r22);

    public void d(View r32, Object r42) {
        if (Build.VERSION.SDK_INT < this.f3108b) goto L6;
        c(r32, r42);
        return;
    L6:
        if (Build.VERSION.SDK_INT < this.f3108b) goto L8;
        Object r02 = b(r32);
    L13:
        if (e(r02, r42) == false) goto L26;
        View.AccessibilityDelegate r03 = N.c(r32);
        if (r03 != null) goto L18;
        C1644b r04 = null;
    L21:
        if (r04 != null) goto L23;
        r04 = new C1644b();
    L23:
        N.h(r32, r04);
        r32.setTag(this.f3107a, r42);
        N.e(r32, this.f3109c);
        return;
    L18:
        if ((r03 instanceof C1643a) == false) goto L20;
        r04 = ((C1643a) r03).f15289a;
        goto L21
    L20:
        r04 = new C1644b(r03);
        goto L21
    L26:
        return;
    L8:
        r02 = r32.getTag(this.f3107a);
        if (((Class) this.f3110d).isInstance(r02) == true) goto L13;
        r02 = null;
        goto L13
    }

    public abstract boolean e(Object r12, Object r22);
}
