package S0;

import A.e0;
import B.C0045n;
import B.O;
import B3.RunnableC0079d;
import G.C0248u;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import k0.C1244d;
import o5.EnumC1506f;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class F implements w {

    /* renamed from: a, reason: collision with root package name */
    public final View f6637a;

    /* renamed from: b, reason: collision with root package name */
    public final O f6638b;

    /* renamed from: c, reason: collision with root package name */
    public final G f6639c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6640d;

    /* renamed from: e, reason: collision with root package name */
    public kotlin.jvm.internal.m f6641e;

    /* renamed from: f, reason: collision with root package name */
    public kotlin.jvm.internal.m f6642f;
    public B g;

    /* renamed from: h, reason: collision with root package name */
    public m f6643h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f6644i;
    public final Object j;

    /* renamed from: k, reason: collision with root package name */
    public Rect f6645k;

    /* renamed from: l, reason: collision with root package name */
    public final C0508e f6646l;

    /* renamed from: m, reason: collision with root package name */
    public final U.d f6647m;

    /* renamed from: n, reason: collision with root package name */
    public RunnableC0079d f6648n;

    public F(View r6, E0.B r7) {
        O r02 = new O(r6);
        G r22 = new G(Choreographer.getInstance());
        this.f6637a = r6;
        this.f6638b = r02;
        this.f6639c = r22;
        this.f6641e = C0507d.f6661d;
        this.f6642f = C0507d.f6662e;
        this.g = new B("", M0.I.f3712b, 4);
        this.f6643h = m.g;
        this.f6644i = new ArrayList();
        EnumC1506f[] r62 = EnumC1506f.f14125a;
        this.j = I2.b.K(new E(this, 0));
        this.f6646l = new C0508e(r7, r02);
        this.f6647m = new U.d(new D[16]);
    }

    @Override // S0.w
    public final void a(B r22, m r32, e0 r42, C0248u r52) {
        this.f6640d = true;
        this.g = r22;
        this.f6643h = r32;
        this.f6641e = r42;
        this.f6642f = r52;
        i(D.f6630a);
    }

    @Override // S0.w
    public final void b() {
        i(D.f6630a);
    }

    /* JADX WARN: Type inference failed for: r12v14, types: [java.lang.Object, o5.e] */
    /* JADX WARN: Type inference failed for: r12v22, types: [java.lang.Object, o5.e] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Object, o5.e] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, o5.e] */
    @Override // S0.w
    public final void c(B r11, B r12) {
        int r13 = 0;
        if (M0.I.a(this.g.f6626b, r12.f6626b) == true) goto L5;
    L8:
        boolean r02 = true;
    L9:
        this.g = r12;
        int r22 = this.f6644i.size();
        int r32 = 0;
    L10:
        if (r32 >= r22) goto L16;
        x r42 = (x) ((WeakReference) this.f6644i.get(r32)).get();
        if (r42 == null) goto L15;
        r42.f6705d = r12;
    L15:
        r32 = r32 + 1;
        goto L10
    L16:
        C0508e r23 = this.f6646l;
        Object r33 = r23.f6668c;
        monitor-enter(r33);
        r23.j = null;     // Catch: Throwable -> L62
        r23.f6675l = null;     // Catch: Throwable -> L62
        r23.f6674k = null;     // Catch: Throwable -> L62
        r23.f6676m = C0507d.f6659b;     // Catch: Throwable -> L62
        r23.f6677n = null;     // Catch: Throwable -> L62
        r23.f6678o = null;     // Catch: Throwable -> L62
        monitor-exit(r33);
        int r34 = -1;
        if (kotlin.jvm.internal.l.c(r11, r12) == false) goto L33;
        if (r02 == false) goto L74;
        O r112 = this.f6638b;
        int r6 = M0.I.e(r12.f6626b);
        int r7 = M0.I.d(r12.f6626b);
        M0.I r122 = this.g.f6627c;
        if (r122 == null) goto L27;
        int r8 = M0.I.e(r122.f3714a);
    L28:
        M0.I r123 = this.g.f6627c;
        if (r123 == null) goto L31;
        r34 = M0.I.d(r123.f3714a);
    L31:
        ((InputMethodManager) r112.f319c.getValue()).updateSelection((View) r112.f318b, r6, r7, r8, r34);
        return;
    L27:
        r8 = -1;
        goto L28
    L74:
        return;
    L33:
        if (r11 != null) goto L35;
    L41:
        int r113 = this.f6644i.size();
    L42:
        if (r13 >= r113) goto L75;
        x r124 = (x) ((WeakReference) this.f6644i.get(r13)).get();
        if (r124 == null) goto L60;
        B r03 = this.g;
        O r24 = this.f6638b;
        if (r124.f6708h == false) goto L60;
        r124.f6705d = r03;
        if (r124.f6707f == false) goto L51;
        ((InputMethodManager) r24.f319c.getValue()).updateExtractedText((View) r24.f318b, r124.f6706e, AbstractC1693g.S(r03));
    L51:
        M0.I r125 = r03.f6627c;
        if (r125 == null) goto L54;
        int r82 = M0.I.e(r125.f3714a);
    L55:
        M0.I r126 = r03.f6627c;
        if (r126 == null) goto L58;
        int r9 = M0.I.d(r126.f3714a);
    L59:
        long r43 = r03.f6626b;
        ((InputMethodManager) r24.f319c.getValue()).updateSelection((View) r24.f318b, M0.I.e(r43), M0.I.d(r43), r82, r9);
        goto L60
    L58:
        r9 = -1;
        goto L59
    L54:
        r82 = -1;
    L60:
        r13 = r13 + 1;
        goto L42
    L75:
        return;
    L35:
        if (kotlin.jvm.internal.l.c(r11.f6625a.f3739a, r12.f6625a.f3739a) == true) goto L37;
    L40:
        O r114 = this.f6638b;
        ((InputMethodManager) r114.f319c.getValue()).restartInput((View) r114.f318b);
        return;
    L37:
        if (M0.I.a(r11.f6626b, r12.f6626b) == false) goto L41;
        if (kotlin.jvm.internal.l.c(r11.f6627c, r12.f6627c) == true) goto L41;
    L62:
        th = move-exception;
        throw th;
    L5:
        if (kotlin.jvm.internal.l.c(this.g.f6627c, r12.f6627c) == false) goto L8;
        r02 = false;
        goto L9
    }

    @Override // S0.w
    public final void d() {
        i(D.f6632c);
    }

    @Override // S0.w
    public final void e(C1244d r52) {
        this.f6645k = new Rect(D5.b.M(r52.f12875a), D5.b.M(r52.f12876b), D5.b.M(r52.f12877c), D5.b.M(r52.f12878d));
        if (this.f6644i.isEmpty() == false) goto L8;
        Rect r53 = this.f6645k;
        if (r53 == null) goto L9;
        Rect r02 = new Rect(r53);
        this.f6637a.requestRectangleOnScreen(r02);
        return;
    L9:
        return;
    }

    @Override // S0.w
    public final void f(B r32, v r42, M0.G r52, C0045n r6, C1244d r7, C1244d r8) {
        C0508e r02 = this.f6646l;
        Object r12 = r02.f6668c;
        monitor-enter(r12);
        r02.j = r32;     // Catch: Throwable -> L9
        r02.f6675l = r42;     // Catch: Throwable -> L9
        r02.f6674k = r52;     // Catch: Throwable -> L9
        r02.f6676m = r6;     // Catch: Throwable -> L9
        r02.f6677n = r7;     // Catch: Throwable -> L9
        r02.f6678o = r8;     // Catch: Throwable -> L9
        if (r02.f6670e == false) goto L7;
    L11:
        r02.a();     // Catch: Throwable -> L9
    L12:
        monitor-exit(r12);
        return;
    L7:
        if (r02.f6669d == false) goto L12;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // S0.w
    public final void g() {
        i(D.f6633d);
    }

    @Override // S0.w
    public final void h() {
        this.f6640d = false;
        this.f6641e = C0507d.f6663f;
        this.f6642f = C0507d.f6664l;
        this.f6645k = null;
        i(D.f6631b);
    }

    public final void i(D r22) {
        this.f6647m.b(r22);
        if (this.f6648n != null) goto L6;
        RunnableC0079d r23 = new RunnableC0079d(this, 10);
        this.f6639c.execute(r23);
        this.f6648n = r23;
        return;
    }
}
