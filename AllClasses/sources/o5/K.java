package O5;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import f5.C1117d;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import l0.AbstractC1280h;
import l0.C1284l;
import l0.X;
import s5.InterfaceC1696j;
import t3.InterfaceC1720h;

/* loaded from: classes.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public int f4657a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4658b;

    /* renamed from: c, reason: collision with root package name */
    public Object f4659c;

    /* renamed from: d, reason: collision with root package name */
    public Object f4660d;

    public K(Paint r12) {
        this.f4658b = r12;
        this.f4657a = 3;
    }

    public void a(boolean r7, f5.w r8, Y5.g r9, boolean r10) {
        v0.c.t(r9, "source");
        int r02 = Math.min(r8.f12106c, ((f5.w) r8.g.f4660d).f12106c);
        Y5.g r12 = r8.f12104a;
        if (r12.f7555b <= 0) goto L5;
        boolean r22 = true;
    L6:
        int r42 = (int) r9.f7555b;
        if (r22 == true) goto L10;
        if (r02 < r42) goto L10;
        r8.b(r42, r9, r7);
    L14:
        if (r10 == true) goto L21;
        return;
    L21:
        ((C1117d) this.f4659c).flush();     // Catch: IOException -> L17
        return;
    L17:
        e = move-exception;
        throw new RuntimeException(e);
    L10:
        if (r22 == true) goto L13;
        if (r02 <= 0) goto L13;
        r8.b(r02, r9, false);
    L13:
        r12.i((int) r9.f7555b, r9);
        r8.f12109f = r7 | r8.f12109f;
        goto L14
    L5:
        r22 = false;
        goto L6
    }

    public int b() {
        Paint.Cap r02 = ((Paint) this.f4658b).getStrokeCap();
        if (r02 != null) goto L5;
        int r03 = -1;
    L7:
        if (r03 != 1) goto L9;
        return 0;
    L9:
        if (r03 == 2) goto L15;
        if (r03 == 3) goto L17;
        return 0;
    L17:
        return 2;
    L15:
        return 1;
    L5:
        r03 = AbstractC1280h.f13049a[r02.ordinal()];
        goto L7
    }

    public int c() {
        Paint.Join r02 = ((Paint) this.f4658b).getStrokeJoin();
        if (r02 != null) goto L5;
        int r03 = -1;
    L7:
        if (r03 != 1) goto L9;
        return 0;
    L9:
        if (r03 == 2) goto L15;
        if (r03 == 3) goto L17;
        return 0;
    L17:
        return 1;
    L15:
        return 2;
    L5:
        r03 = AbstractC1280h.f13050b[r02.ordinal()];
        goto L7
    }

    public void d(List r6) {
        Iterator r62 = r6.iterator();
        boolean r02 = false;
    L4:
        if (r62.hasNext() == false) goto L14;
        v3.F r12 = (v3.F) r62.next();
        v3.u r22 = r12.f16168a;
        v3.h r23 = (v3.h) ((HashMap) this.f4659c).get(r22);
        if (r23 == null) goto L4;
        Iterator r32 = r23.f16195a.iterator();
    L9:
        if (r32.hasNext() == false) goto L13;
        if (((v3.v) r32.next()).b(r12) == false) goto L9;
        r02 = true;
        goto L9
    L13:
        r23.f16196b = r12;
        goto L4
    L14:
        if (r02 == false) goto L27;
        e();
        return;
    }

    public void e() {
        Iterator r02 = ((HashSet) this.f4660d).iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((InterfaceC1720h) r02.next()).a(null, null);
        goto L4
    }

    public void f(float r32) {
        ((Paint) this.f4658b).setAlpha((int) Math.rint(r32 * 255.0f));
    }

    public void g(int r42) {
        if (l0.M.p(this.f4657a, r42) == true) goto L9;
        this.f4657a = r42;
        int r02 = Build.VERSION.SDK_INT;
        Paint r12 = (Paint) this.f4658b;
        if (r02 < 29) goto L7;
        X.f13038a.a(r12, r42);
        return;
    L7:
        r12.setXfermode(new PorterDuffXfermode(l0.M.G(r42)));
        return;
    }

    public void h(long r12) {
        int r13 = l0.M.D(r12);
        ((Paint) this.f4658b).setColor(r13);
    }

    public void i(C1284l r22) {
        this.f4660d = r22;
        if (r22 == null) goto L5;
        ColorFilter r23 = r22.f13055a;
    L6:
        ((Paint) this.f4658b).setColorFilter(r23);
        return;
    L5:
        r23 = null;
        goto L6
    }

    public void j(int r22) {
        ((Paint) this.f4658b).setFilterBitmap(!l0.M.q(r22, 0));
    }

    public void k(Shader r22) {
        this.f4659c = r22;
        ((Paint) this.f4658b).setShader(r22);
    }

    public void l(int r22) {
        if (l0.M.r(r22, 2) == false) goto L6;
        Paint.Cap r23 = Paint.Cap.SQUARE;
    L12:
        ((Paint) this.f4658b).setStrokeCap(r23);
        return;
    L6:
        if (l0.M.r(r22, 1) == false) goto L9;
        r23 = Paint.Cap.ROUND;
        goto L12
    L9:
        if (l0.M.r(r22, 0) == false) goto L11;
        r23 = Paint.Cap.BUTT;
        goto L12
    L11:
        r23 = Paint.Cap.BUTT;
        goto L12
    }

    public void m(int r22) {
        if (l0.M.s(r22, 0) == false) goto L6;
        Paint.Join r23 = Paint.Join.MITER;
    L12:
        ((Paint) this.f4658b).setStrokeJoin(r23);
        return;
    L6:
        if (l0.M.s(r22, 2) == false) goto L9;
        r23 = Paint.Join.BEVEL;
        goto L12
    L9:
        if (l0.M.s(r22, 1) == false) goto L11;
        r23 = Paint.Join.ROUND;
        goto L12
    L11:
        r23 = Paint.Join.MITER;
        goto L12
    }

    public void n(float r22) {
        ((Paint) this.f4658b).setStrokeWidth(r22);
    }

    public void o(int r22) {
        if (r22 != 1) goto L5;
        Paint.Style r23 = Paint.Style.STROKE;
    L6:
        ((Paint) this.f4658b).setStyle(r23);
        return;
    L5:
        r23 = Paint.Style.FILL;
        goto L6
    }

    public void p(f5.w r32, int r42) {
        if (r32 != null) goto L4;
        ((f5.w) this.f4660d).a(r42);
        q();
        return;
    L4:
        r32.a(r42);
        K2.k r43 = new K2.k();
        r32.c(Math.min(r32.f12106c, ((f5.w) r32.g.f4660d).f12106c), r43);
        if (r43.f3472a <= 0) goto L14;
        ((C1117d) this.f4659c).flush();     // Catch: IOException -> L8
        return;
    L8:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public void q() {
        f5.n r02 = (f5.n) this.f4658b;
        f5.w[] r12 = r02.k();
        Collections.shuffle(Arrays.asList(r12));
        int r22 = ((f5.w) this.f4660d).f12106c;
        int r32 = r12.length;
    L4:
        if (r32 <= 0) goto L17;
        if (r22 <= 0) goto L17;
        int r52 = (int) Math.ceil(r22 / r32);
        int r6 = 0;
        int r7 = 0;
    L7:
        if (r7 >= r32) goto L16;
        if (r22 <= 0) goto L16;
        f5.w r8 = r12[r7];
        int r9 = r8.f12106c;
        Y5.g r10 = r8.f12104a;
        int r92 = Math.min(r22, Math.min(Math.max(0, Math.min(r9, (int) r10.f7555b)) - r8.f12107d, r52));
        if (r92 <= 0) goto L13;
        r8.f12107d += r92;
        r22 = r22 - r92;
    L13:
        if ((Math.max(0, Math.min(r8.f12106c, (int) r10.f7555b)) - r8.f12107d) <= 0) goto L15;
        r12[r6] = r8;
        r6 = r6 + 1;
    L15:
        r7 = r7 + 1;
    L16:
        r32 = r6;
    L17:
        K2.k r13 = new K2.k();
        f5.w[] r03 = r02.k();
        int r23 = r03.length;
        int r33 = 0;
    L18:
        if (r33 >= r23) goto L21;
        f5.w r53 = r03[r33];
        r53.c(r53.f12107d, r13);
        r53.f12107d = 0;
        r33 = r33 + 1;
        goto L18
    L21:
        if (r13.f3472a > 0) goto L28;
        return;
    L28:
        ((C1117d) this.f4659c).flush();     // Catch: IOException -> L24
        return;
    L24:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public K(f5.n r32, C1117d r42) {
        this.f4658b = r32;
        this.f4659c = r42;
        this.f4657a = 65535;
        this.f4660d = new f5.w(this, 0, 65535, null);
    }

    public K(v3.z r22) {
        this.f4660d = new HashSet();
        this.f4657a = 1;
        this.f4658b = r22;
        this.f4659c = new HashMap();
        r22.f16274m = this;
    }

    public K(int r12, N5.a r22, InterfaceC0382h r32, InterfaceC1696j r42) {
        this.f4658b = r32;
        this.f4657a = r12;
        this.f4659c = r22;
        this.f4660d = r42;
    }
}
