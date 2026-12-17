package o;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.neartrack.familygps.R;
import java.util.ArrayList;

/* renamed from: o.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1448i implements n.y {

    /* renamed from: A, reason: collision with root package name */
    public C1442f f13818A;

    /* renamed from: B, reason: collision with root package name */
    public final C2.f f13819B;

    /* renamed from: a, reason: collision with root package name */
    public final Context f13820a;

    /* renamed from: b, reason: collision with root package name */
    public Context f13821b;

    /* renamed from: c, reason: collision with root package name */
    public n.l f13822c;

    /* renamed from: d, reason: collision with root package name */
    public final LayoutInflater f13823d;

    /* renamed from: e, reason: collision with root package name */
    public n.x f13824e;

    /* renamed from: f, reason: collision with root package name */
    public final int f13825f;

    /* renamed from: l, reason: collision with root package name */
    public final int f13826l;

    /* renamed from: m, reason: collision with root package name */
    public n.A f13827m;

    /* renamed from: n, reason: collision with root package name */
    public C1446h f13828n;

    /* renamed from: o, reason: collision with root package name */
    public Drawable f13829o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f13830p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f13831q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f13832r;

    /* renamed from: s, reason: collision with root package name */
    public int f13833s;

    /* renamed from: t, reason: collision with root package name */
    public int f13834t;

    /* renamed from: u, reason: collision with root package name */
    public int f13835u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f13836v;

    /* renamed from: w, reason: collision with root package name */
    public final SparseBooleanArray f13837w;

    /* renamed from: x, reason: collision with root package name */
    public C1440e f13838x;

    /* renamed from: y, reason: collision with root package name */
    public C1440e f13839y;

    /* renamed from: z, reason: collision with root package name */
    public RunnableC1444g f13840z;

    public C1448i(Context r22) {
        this.f13820a = r22;
        this.f13823d = LayoutInflater.from(r22);
        this.f13825f = R.layout.abc_action_menu_layout;
        this.f13826l = R.layout.abc_action_menu_item_layout;
        this.f13837w = new SparseBooleanArray();
        this.f13819B = new C2.f(this, 20);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [n.z] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final View a(n.n r42, View r52, ViewGroup r6) {
        View r02 = r42.getActionView();
        int r12 = 0;
        if (r02 == null) goto L7;
        if (r42.e() == true) goto L7;
    L15:
        if (r42.f13547C == false) goto L17;
        r12 = 8;
    L17:
        r02.setVisibility(r12);
        ViewGroup.LayoutParams r43 = r02.getLayoutParams();
        ((ActionMenuView) r6).getClass();
        if ((r43 instanceof C1452k) == true) goto L20;
        r02.setLayoutParams(ActionMenuView.l(r43));
    L20:
        return r02;
    L7:
        if ((r52 instanceof n.z) == false) goto L9;
        ActionMenuItemView r53 = (n.z) r52;
    L10:
        r53.a(r42);
        ActionMenuItemView r22 = r53;
        r22.setItemInvoker((ActionMenuView) this.f13827m);
        if (this.f13818A != null) goto L13;
        this.f13818A = new C1442f(this);
    L13:
        r22.setPopupCallback(this.f13818A);
        r02 = r53;
        goto L15
    L9:
        int r54 = this.f13826l;
        r53 = (n.z) this.f13823d.inflate(r54, r6, false);
        goto L10
    }

    @Override // n.y
    public final void b(n.l r32, boolean r42) {
        c();
        C1440e r02 = this.f13839y;
        if (r02 != null) goto L5;
    L7:
        n.x r03 = this.f13824e;
        if (r03 == null) goto L11;
        r03.b(r32, r42);
        return;
    L11:
        return;
    L5:
        if (r02.b() == false) goto L7;
        r02.f13591i.dismiss();
        goto L7
    }

    public final boolean c() {
        RunnableC1444g r02 = this.f13840z;
        if (r02 == null) goto L8;
        Object r22 = this.f13827m;
        if (r22 == null) goto L8;
        ((View) r22).removeCallbacks(r02);
        this.f13840z = null;
        return true;
    L8:
        C1440e r03 = this.f13838x;
        if (r03 != null) goto L11;
        return false;
    L11:
        if (r03.b() == false) goto L13;
        r03.f13591i.dismiss();
    L13:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // n.y
    public final void d() {
        ViewGroup r02 = (ViewGroup) this.f13827m;
        ArrayList r12 = null;
        boolean r22 = false;
        if (r02 == null) goto L32;
        n.l r32 = this.f13822c;
        if (r32 == null) goto L25;
        r32.i();
        ArrayList r33 = this.f13822c.l();
        int r42 = r33.size();
        int r52 = 0;
        int r6 = 0;
    L8:
        if (r52 >= r42) goto L27;
        n.n r7 = (n.n) r33.get(r52);
        if (r7.f() == false) goto L24;
        View r8 = r02.getChildAt(r6);
        if ((r8 instanceof n.z) == false) goto L14;
        n.n r9 = ((n.z) r8).getItemData();
    L15:
        View r10 = a(r7, r8, r02);
        if (r7 == r9) goto L18;
        r10.setPressed(false);
        r10.jumpDrawablesToCurrentState();
    L18:
        if (r10 == r8) goto L23;
        ViewGroup r72 = (ViewGroup) r10.getParent();
        if (r72 == null) goto L22;
        r72.removeView(r10);
    L22:
        ((ViewGroup) this.f13827m).addView(r10, r6);
    L23:
        r6 = r6 + 1;
        goto L24
    L14:
        r9 = null;
    L24:
        r52 = r52 + 1;
    L27:
        if (r6 >= r02.getChildCount()) goto L32;
        if (r02.getChildAt(r6) == this.f13828n) goto L30;
        r02.removeViewAt(r6);
        goto L27
    L30:
        r6 = r6 + 1;
        goto L27
    L25:
        r6 = 0;
    L32:
        ((View) this.f13827m).requestLayout();
        n.l r03 = this.f13822c;
        if (r03 == null) goto L37;
        r03.i();
        ArrayList r04 = r03.f13527i;
        int r34 = r04.size();
        int r43 = 0;
    L35:
        if (r43 >= r34) goto L37;
        n.o r53 = ((n.n) r04.get(r43)).f13545A;
        r43 = r43 + 1;
    L37:
        n.l r05 = this.f13822c;
        if (r05 == null) goto L41;
        r05.i();
        r12 = r05.j;
    L41:
        if (this.f13831q == false) goto L48;
        if (r12 == null) goto L48;
        int r06 = r12.size();
        if (r06 != 1) goto L46;
        r22 = !((n.n) r12.get(0)).f13547C;
        goto L48
    L46:
        if (r06 <= 0) goto L48;
        r22 = true;
    L48:
        if (r22 == true) goto L50;
        C1446h r07 = this.f13828n;
        if (r07 == null) goto L62;
        Object r08 = r07.getParent();
        Object r13 = this.f13827m;
        if (r08 != r13) goto L62;
        ((ViewGroup) r13).removeView(this.f13828n);
    L62:
        ((ActionMenuView) this.f13827m).setOverflowReserved(this.f13831q);
        return;
    L50:
        if (this.f13828n != null) goto L52;
        this.f13828n = new C1446h(this, this.f13820a);
    L52:
        ViewGroup r09 = (ViewGroup) this.f13828n.getParent();
        if (r09 == this.f13827m) goto L62;
        if (r09 == null) goto L56;
        r09.removeView(this.f13828n);
    L56:
        ActionMenuView r010 = (ActionMenuView) this.f13827m;
        C1446h r14 = this.f13828n;
        r010.getClass();
        C1452k r23 = ActionMenuView.k();
        r23.f13842a = true;
        r010.addView(r14, r23);
        goto L62
    }

    public final boolean e() {
        C1440e r02 = this.f13838x;
        if (r02 != null) goto L5;
    L7:
        return false;
    L5:
        if (r02.b() == false) goto L7;
        return true;
    }

    @Override // n.y
    public final boolean f(n.n r12) {
        return false;
    }

    @Override // n.y
    public final void g(Context r52, n.l r6) {
        this.f13821b = r52;
        LayoutInflater.from(r52);
        this.f13822c = r6;
        Resources r62 = r52.getResources();
        if (this.f13832r == true) goto L5;
        this.f13831q = true;
    L5:
        int r12 = 2;
        this.f13833s = r52.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration r53 = r52.getResources().getConfiguration();
        int r02 = r53.screenWidthDp;
        int r22 = r53.screenHeightDp;
        if (r53.smallestScreenWidthDp > 600) goto L26;
        if (r02 > 600) goto L26;
        if (r02 <= 960) goto L11;
        if (r22 > 720) goto L26;
    L11:
        if (r02 <= 720) goto L15;
        if (r22 > 960) goto L26;
    L15:
        if (r02 < 500) goto L17;
    L25:
        r12 = 4;
    L27:
        this.f13835u = r12;
        int r54 = this.f13833s;
        if (this.f13831q == true) goto L30;
        this.f13828n = null;
    L37:
        this.f13834t = r54;
        float r55 = r62.getDisplayMetrics().density;
        return;
    L30:
        if (this.f13828n != null) goto L35;
        C1446h r03 = new C1446h(this, this.f13820a);
        this.f13828n = r03;
        if (this.f13830p == false) goto L34;
        r03.setImageDrawable(this.f13829o);
        this.f13829o = null;
        this.f13830p = false;
    L34:
        int r04 = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f13828n.measure(r04, r04);
    L35:
        r54 = r54 - this.f13828n.getMeasuredWidth();
        goto L37
    L17:
        if (r02 <= 640) goto L19;
        if (r22 > 480) goto L25;
    L19:
        if (r02 <= 480) goto L23;
        if (r22 > 640) goto L25;
    L23:
        if (r02 < 360) goto L27;
        r12 = 3;
    L26:
        r12 = 5;
        goto L27
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // n.y
    public final boolean h(n.E r10) {
        if (r10.hasVisibleItems() == true) goto L5;
        return false;
    L5:
        n.E r02 = r10;
    L6:
        n.l r22 = r02.f13458z;
        if (r22 == this.f13822c) goto L9;
        r02 = (n.E) r22;
        goto L6
    L9:
        ViewGroup r23 = (ViewGroup) this.f13827m;
        View r32 = null;
        if (r23 == null) goto L20;
        int r42 = r23.getChildCount();
        int r52 = 0;
    L13:
        if (r52 >= r42) goto L20;
        View r6 = r23.getChildAt(r52);
        if ((r6 instanceof n.z) == false) goto L19;
        if (((n.z) r6).getItemData() != r02.f13457A) goto L19;
        r32 = r6;
    L19:
        r52 = r52 + 1;
    L20:
        if (r32 != null) goto L22;
        return false;
    L22:
        r10.f13457A.getClass();
        int r03 = r10.f13525f.size();
        int r24 = 0;
    L24:
        if (r24 >= r03) goto L31;
        MenuItem r53 = r10.getItem(r24);
        if (r53.isVisible() == false) goto L30;
        if (r53.getIcon() == null) goto L30;
        boolean r04 = true;
    L32:
        C1440e r25 = new C1440e(this, this.f13821b, r10, r32);
        this.f13839y = r25;
        r25.g = r04;
        n.t r26 = r25.f13591i;
        if (r26 == null) goto L35;
        r26.o(r04);
    L35:
        C1440e r05 = this.f13839y;
        if (r05.b() == false) goto L39;
    L41:
        n.x r06 = this.f13824e;
        if (r06 == null) goto L44;
        r06.i(r10);
    L44:
        return true;
    L39:
        if (r05.f13588e == null) goto L46;
        r05.d(0, 0, false, false);
        goto L41
    L46:
        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
    L30:
        r24 = r24 + 1;
        goto L24
    L31:
        r04 = false;
        goto L32
    }

    @Override // n.y
    public final boolean i() {
        n.l r12 = this.f13822c;
        if (r12 == null) goto L5;
        ArrayList r13 = r12.l();
        int r42 = r13.size();
    L6:
        int r52 = this.f13835u;
        int r6 = this.f13834t;
        int r7 = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup r8 = (ViewGroup) this.f13827m;
        int r9 = 0;
        boolean r10 = false;
        int r11 = 0;
        int r122 = 0;
    L7:
        int r132 = 2;
        boolean r14 = true;
        if (r9 >= r42) goto L23;
        n.n r15 = (n.n) r13.get(r9);
        int r32 = r15.f13570y;
        if ((r32 & 2) != 2) goto L13;
        r11 = r11 + 1;
    L17:
        if (this.f13836v == false) goto L21;
        if (r15.f13547C == false) goto L21;
        r52 = 0;
    L21:
        r9 = r9 + 1;
        goto L7
    L13:
        if ((r32 & 1) != 1) goto L15;
        r122 = r122 + 1;
        goto L17
    L15:
        r10 = true;
        goto L17
    L23:
        if (this.f13831q == false) goto L28;
        if (r10 == false) goto L26;
    L27:
        r52 = r52 - 1;
        goto L28
    L26:
        if ((r122 + r11) > r52) goto L27;
    L28:
        int r53 = r52 - r11;
        SparseBooleanArray r22 = this.f13837w;
        r22.clear();
        int r33 = 0;
        int r92 = 0;
    L29:
        if (r33 >= r42) goto L80;
        n.n r102 = (n.n) r13.get(r33);
        int r112 = r102.f13570y;
        if ((r112 & 2) != r132) goto L33;
        boolean r123 = r14;
    L34:
        int r152 = r102.f13549b;
        if (r123 == false) goto L44;
        View r113 = a(r102, null, r8);
        r113.measure(r7, r7);
        int r114 = r113.getMeasuredWidth();
        r6 = r6 - r114;
        if (r92 != 0) goto L39;
        r92 = r114;
    L39:
        if (r152 == 0) goto L41;
        r22.put(r152, r14);
    L41:
        r102.g(r14);
    L78:
        r33 = r33 + 1;
        r132 = 2;
        r14 = true;
        goto L29
    L44:
        if ((r112 & 1) != r14) goto L77;
        boolean r115 = r22.get(r152);
        if (r53 > 0) goto L48;
        if (r115 == true) goto L48;
    L50:
        boolean r124 = false;
    L52:
        if (r124 == false) goto L61;
        View r142 = a(r102, null, r8);
        r142.measure(r7, r7);
        int r143 = r142.getMeasuredWidth();
        r6 = r6 - r143;
        if (r92 != 0) goto L57;
        r92 = r143;
    L57:
        if ((r6 + r92) <= 0) goto L59;
        boolean r144 = true;
    L60:
        r124 = r124 & r144;
        goto L61
    L59:
        r144 = false;
    L61:
        if (r124 == false) goto L64;
        if (r152 == 0) goto L64;
        r22.put(r152, true);
    L74:
        if (r124 == false) goto L76;
        r53 = r53 - 1;
    L76:
        r102.g(r124);
    L64:
        if (r115 == false) goto L74;
        r22.put(r152, false);
        int r116 = 0;
    L66:
        if (r116 >= r33) goto L74;
        n.n r145 = (n.n) r13.get(r116);
        if (r145.f13549b != r152) goto L73;
        if (r145.f() == false) goto L72;
        r53 = r53 + 1;
    L72:
        r145.g(false);
    L73:
        r116 = r116 + 1;
    L48:
        if (r6 <= 0) goto L50;
        r124 = r14;
        goto L52
    L77:
        r102.g(false);
        goto L78
    L33:
        r123 = false;
        goto L34
    L80:
        return r14;
    L5:
        r42 = 0;
        r13 = null;
        goto L6
    }

    @Override // n.y
    public final void j(n.x r12) {
        throw null;
    }

    @Override // n.y
    public final boolean k(n.n r12) {
        return false;
    }

    public final boolean l() {
        if (this.f13831q == true) goto L5;
        return false;
    L5:
        if (e() == true) goto L18;
        n.l r02 = this.f13822c;
        if (r02 != null) goto L9;
        return false;
    L9:
        if (this.f13827m != null) goto L11;
        return false;
    L11:
        if (this.f13840z != null) goto L21;
        r02.i();
        if (r02.j.isEmpty() == true) goto L22;
        RunnableC1444g r12 = new RunnableC1444g(this, new C1440e(this, this.f13821b, this.f13822c, this.f13828n));
        this.f13840z = r12;
        ((View) this.f13827m).post(r12);
        return true;
    L22:
        return false;
    L21:
        return false;
    L18:
        return false;
    }
}
