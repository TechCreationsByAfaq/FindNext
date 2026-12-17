package l0;

import android.graphics.Path;
import android.graphics.RectF;
import k0.C1244d;

/* renamed from: l0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1281i implements L {

    /* renamed from: a, reason: collision with root package name */
    public final Path f13051a;

    /* renamed from: b, reason: collision with root package name */
    public RectF f13052b;

    /* renamed from: c, reason: collision with root package name */
    public float[] f13053c;

    public C1281i(Path r12) {
        this.f13051a = r12;
    }

    public final C1244d a() {
        if (this.f13052b != null) goto L5;
        this.f13052b = new RectF();
    L5:
        RectF r02 = this.f13052b;
        kotlin.jvm.internal.l.d(r02);
        this.f13051a.computeBounds(r02, true);
        return new C1244d(r02.left, r02.top, r02.right, r02.bottom);
    }

    public final boolean b(L r32, L r42, int r52) {
        if (r52 != 0) goto L5;
        Path.Op r53 = Path.Op.DIFFERENCE;
    L15:
        if ((r32 instanceof C1281i) == false) goto L23;
        Path r33 = ((C1281i) r32).f13051a;
        if ((r42 instanceof C1281i) == false) goto L21;
        Path r43 = ((C1281i) r42).f13051a;
        return this.f13051a.op(r33, r43, r53);
    L21:
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    L23:
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    L5:
        if (r52 != 1) goto L8;
        r53 = Path.Op.INTERSECT;
        goto L15
    L8:
        if (r52 != 4) goto L11;
        r53 = Path.Op.REVERSE_DIFFERENCE;
        goto L15
    L11:
        if (r52 != 2) goto L13;
        r53 = Path.Op.UNION;
        goto L15
    L13:
        r53 = Path.Op.XOR;
        goto L15
    }

    public final void c() {
        this.f13051a.reset();
    }

    public final void d(int r22) {
        if (r22 != 1) goto L5;
        Path.FillType r23 = Path.FillType.EVEN_ODD;
    L6:
        this.f13051a.setFillType(r23);
        return;
    L5:
        r23 = Path.FillType.WINDING;
        goto L6
    }
}
