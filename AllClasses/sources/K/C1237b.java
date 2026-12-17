package k;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.StateSet;
import k1.AbstractC1247a;
import k1.AbstractC1248b;
import r.AbstractC1605n;
import r.C1591I;
import r.C1604m;
import s.AbstractC1670a;

/* renamed from: k.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1237b extends Drawable.ConstantState {

    /* renamed from: A, reason: collision with root package name */
    public boolean f12809A;

    /* renamed from: B, reason: collision with root package name */
    public ColorFilter f12810B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f12811C;

    /* renamed from: D, reason: collision with root package name */
    public ColorStateList f12812D;

    /* renamed from: E, reason: collision with root package name */
    public PorterDuff.Mode f12813E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f12814F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f12815G;

    /* renamed from: H, reason: collision with root package name */
    public int[][] f12816H;

    /* renamed from: I, reason: collision with root package name */
    public C1604m f12817I;

    /* renamed from: J, reason: collision with root package name */
    public C1591I f12818J;

    /* renamed from: a, reason: collision with root package name */
    public final C1240e f12819a;

    /* renamed from: b, reason: collision with root package name */
    public Resources f12820b;

    /* renamed from: c, reason: collision with root package name */
    public int f12821c;

    /* renamed from: d, reason: collision with root package name */
    public int f12822d;

    /* renamed from: e, reason: collision with root package name */
    public int f12823e;

    /* renamed from: f, reason: collision with root package name */
    public SparseArray f12824f;
    public Drawable[] g;

    /* renamed from: h, reason: collision with root package name */
    public int f12825h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f12826i;
    public boolean j;

    /* renamed from: k, reason: collision with root package name */
    public Rect f12827k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f12828l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12829m;

    /* renamed from: n, reason: collision with root package name */
    public int f12830n;

    /* renamed from: o, reason: collision with root package name */
    public int f12831o;

    /* renamed from: p, reason: collision with root package name */
    public int f12832p;

    /* renamed from: q, reason: collision with root package name */
    public int f12833q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f12834r;

    /* renamed from: s, reason: collision with root package name */
    public int f12835s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12836t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f12837u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f12838v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f12839w;

    /* renamed from: x, reason: collision with root package name */
    public int f12840x;

    /* renamed from: y, reason: collision with root package name */
    public int f12841y;

    /* renamed from: z, reason: collision with root package name */
    public int f12842z;

    public C1237b(C1237b r7, C1240e r8, Resources r9) {
        this.f12826i = false;
        this.f12828l = false;
        this.f12839w = true;
        this.f12841y = 0;
        this.f12842z = 0;
        this.f12819a = r8;
        if (r9 == null) goto L5;
        Resources r82 = r9;
    L8:
        this.f12820b = r82;
        if (r7 == null) goto L11;
        int r83 = r7.f12821c;
    L12:
        int r32 = C1240e.f12847y;
        if (r9 == null) goto L16;
        r83 = r9.getDisplayMetrics().densityDpi;
    L16:
        if (r83 != 0) goto L18;
        r83 = 160;
    L18:
        this.f12821c = r83;
        if (r7 == null) goto L51;
        this.f12822d = r7.f12822d;
        this.f12823e = r7.f12823e;
        this.f12837u = true;
        this.f12838v = true;
        this.f12826i = r7.f12826i;
        this.f12828l = r7.f12828l;
        this.f12839w = r7.f12839w;
        this.f12840x = r7.f12840x;
        this.f12841y = r7.f12841y;
        this.f12842z = r7.f12842z;
        this.f12809A = r7.f12809A;
        this.f12810B = r7.f12810B;
        this.f12811C = r7.f12811C;
        this.f12812D = r7.f12812D;
        this.f12813E = r7.f12813E;
        this.f12814F = r7.f12814F;
        this.f12815G = r7.f12815G;
        if (r7.f12821c != r83) goto L33;
        if (r7.j == false) goto L30;
        if (r7.f12827k == null) goto L27;
        Rect r84 = new Rect(r7.f12827k);
    L28:
        this.f12827k = r84;
        this.j = true;
        goto L30
    L27:
        r84 = null;
    L30:
        if (r7.f12829m == false) goto L33;
        this.f12830n = r7.f12830n;
        this.f12831o = r7.f12831o;
        this.f12832p = r7.f12832p;
        this.f12833q = r7.f12833q;
        this.f12829m = true;
    L33:
        if (r7.f12834r == false) goto L36;
        this.f12835s = r7.f12835s;
        this.f12834r = true;
    L36:
        if (r7.f12836t == false) goto L38;
        this.f12836t = true;
    L38:
        Drawable[] r85 = r7.g;
        this.g = new Drawable[r85.length];
        this.f12825h = r7.f12825h;
        SparseArray r92 = r7.f12824f;
        if (r92 == null) goto L41;
        this.f12824f = r92.clone();
    L42:
        int r93 = this.f12825h;
        int r33 = 0;
    L43:
        if (r33 >= r93) goto L52;
        Drawable r42 = r85[r33];
        if (r42 == null) goto L50;
        Drawable.ConstantState r43 = r42.getConstantState();
        if (r43 == null) goto L49;
        this.f12824f.put(r33, r43);
        goto L50
    L49:
        this.g[r33] = r85[r33];
    L50:
        r33 = r33 + 1;
    L52:
        if (r7 == null) goto L54;
        this.f12816H = r7.f12816H;
    L55:
        if (r7 == null) goto L57;
        this.f12817I = r7.f12817I;
        this.f12818J = r7.f12818J;
        return;
    L57:
        this.f12817I = new C1604m(null);
        this.f12818J = new C1591I(0);
        return;
    L54:
        this.f12816H = new int[this.g.length][];
        goto L55
    L41:
        this.f12824f = new SparseArray(this.f12825h);
        goto L42
    L51:
        this.g = new Drawable[10];
        this.f12825h = 0;
        goto L52
    L11:
        r83 = 0;
        goto L12
    L5:
        if (r7 == null) goto L7;
        r82 = r7.f12820b;
        goto L8
    L7:
        r82 = null;
        goto L8
    }

    public final int a(Drawable r6) {
        int r02 = this.f12825h;
        if (r02 < this.g.length) goto L8;
        int r12 = r02 + 10;
        Drawable[] r32 = new Drawable[r12];
        Drawable[] r42 = this.g;
        if (r42 == null) goto L7;
        System.arraycopy(r42, 0, r32, 0, r02);
    L7:
        this.g = r32;
        int[][] r13 = new int[r12][];
        System.arraycopy(this.f12816H, 0, r13, 0, r02);
        this.f12816H = r13;
    L8:
        r6.mutate();
        r6.setVisible(false, true);
        r6.setCallback(this.f12819a);
        this.g[r02] = r6;
        this.f12825h++;
        this.f12823e = r6.getChangingConfigurations() | this.f12823e;
        this.f12834r = false;
        this.f12836t = false;
        this.f12827k = null;
        this.j = false;
        this.f12829m = false;
        this.f12837u = false;
        return r02;
    }

    public final void b() {
        this.f12829m = true;
        c();
        int r02 = this.f12825h;
        Drawable[] r12 = this.g;
        this.f12831o = -1;
        this.f12830n = -1;
        int r22 = 0;
        this.f12833q = 0;
        this.f12832p = 0;
    L3:
        if (r22 >= r02) goto L17;
        Drawable r32 = r12[r22];
        int r42 = r32.getIntrinsicWidth();
        if (r42 <= this.f12830n) goto L7;
        this.f12830n = r42;
    L7:
        int r43 = r32.getIntrinsicHeight();
        if (r43 <= this.f12831o) goto L10;
        this.f12831o = r43;
    L10:
        int r44 = r32.getMinimumWidth();
        if (r44 <= this.f12832p) goto L13;
        this.f12832p = r44;
    L13:
        int r33 = r32.getMinimumHeight();
        if (r33 <= this.f12833q) goto L16;
        this.f12833q = r33;
    L16:
        r22 = r22 + 1;
        goto L3
    }

    public final void c() {
        SparseArray r02 = this.f12824f;
        if (r02 == null) goto L10;
        int r03 = r02.size();
        int r12 = 0;
    L5:
        if (r12 >= r03) goto L7;
        int r22 = this.f12824f.keyAt(r12);
        Drawable.ConstantState r32 = (Drawable.ConstantState) this.f12824f.valueAt(r12);
        Drawable[] r42 = this.g;
        Drawable r33 = r32.newDrawable(this.f12820b);
        AbstractC1248b.b(r33, this.f12840x);
        Drawable r34 = r33.mutate();
        r34.setCallback(this.f12819a);
        r42[r22] = r34;
        r12 = r12 + 1;
        goto L5
    L7:
        this.f12824f = null;
        return;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        int r02 = this.f12825h;
        Drawable[] r12 = this.g;
        int r32 = 0;
    L3:
        if (r32 >= r02) goto L15;
        Drawable r42 = r12[r32];
        if (r42 != null) goto L7;
        Drawable.ConstantState r43 = (Drawable.ConstantState) this.f12824f.get(r32);
        if (r43 == null) goto L14;
        if (r43.canApplyTheme() == false) goto L14;
        return true;
    L14:
        r32 = r32 + 1;
        goto L3
    L7:
        if (AbstractC1247a.b(r42) == false) goto L14;
        return true;
    L15:
        return false;
    }

    public final Drawable d(int r52) {
        Drawable r02 = this.g[r52];
        if (r02 == null) goto L5;
        return r02;
    L5:
        SparseArray r03 = this.f12824f;
        if (r03 == null) goto L13;
        int r04 = r03.indexOfKey(r52);
        if (r04 < 0) goto L13;
        Drawable r22 = ((Drawable.ConstantState) this.f12824f.valueAt(r04)).newDrawable(this.f12820b);
        AbstractC1248b.b(r22, this.f12840x);
        Drawable r23 = r22.mutate();
        r23.setCallback(this.f12819a);
        this.g[r52] = r23;
        this.f12824f.removeAt(r04);
        if (this.f12824f.size() != 0) goto L12;
        this.f12824f = null;
    L12:
        return r23;
    L13:
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v2 */
    public final int e(int r52) {
        if (r52 < 0) goto L13;
        C1591I r12 = this.f12818J;
        int r02 = 0;
        int[] r22 = r12.f15008a;
        int r53 = AbstractC1670a.a(r12.f15010c, r52, r22);
        if (r53 < 0) goto L12;
        ?? r54 = r12.f15009b[r53];
        if (r54 == AbstractC1605n.f15040c) goto L12;
        r02 = r54;
    L12:
        return r02.intValue();
    L13:
        return 0;
    }

    public final int f(int[] r52) {
        int[][] r02 = this.f12816H;
        int r12 = this.f12825h;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L8;
        if (StateSet.stateSetMatches(r02[r22], r52) == true) goto L6;
        r22 = r22 + 1;
        goto L3
    L6:
        return r22;
    L8:
        return -1;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.f12822d | this.f12823e;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new C1240e(this, null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources r22) {
        return new C1240e(this, r22);
    }
}
