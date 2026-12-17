package i;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.widget.NestedScrollView;
import c.AbstractDialogC0757m;
import com.neartrack.familygps.R;
import d4.AbstractC0984a;
import java.util.WeakHashMap;
import o.InterfaceC1459n0;
import o.r1;
import r1.E;
import r1.N;

/* renamed from: i.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogInterfaceC1157f extends AbstractDialogC0757m implements DialogInterface {

    /* renamed from: d, reason: collision with root package name */
    public LayoutInflaterFactory2C1170s f12370d;

    /* renamed from: e, reason: collision with root package name */
    public final C1171t f12371e;

    /* renamed from: f, reason: collision with root package name */
    public final C1156e f12372f;

    /* JADX WARN: Type inference failed for: r2v2, types: [i.t] */
    public DialogInterfaceC1157f(ContextThemeWrapper r52, int r6) {
        int r62 = i(r52, r6);
        if (r62 != 0) goto L5;
        TypedValue r22 = new TypedValue();
        r52.getTheme().resolveAttribute(R.attr.dialogTheme, r22, true);
        int r23 = r22.resourceId;
    L6:
        super(r52, r23);
        this.f12371e = new C1171t(this);
        AbstractC1158g r24 = f();
        if (r62 != 0) goto L9;
        TypedValue r63 = new TypedValue();
        r52.getTheme().resolveAttribute(R.attr.dialogTheme, r63, true);
        r62 = r63.resourceId;
    L9:
        ((LayoutInflaterFactory2C1170s) r24).f12420R = r62;
        r24.a();
        this.f12372f = new C1156e(getContext(), this, getWindow());
        return;
    L5:
        r23 = r62;
        goto L6
    }

    public static int i(Context r22, int r32) {
        if (((r32 >>> 24) & 255) < 1) goto L5;
        return r32;
    L5:
        TypedValue r33 = new TypedValue();
        r22.getTheme().resolveAttribute(R.attr.alertDialogTheme, r33, true);
        return r33.resourceId;
    }

    @Override // c.AbstractDialogC0757m, android.app.Dialog
    public final void addContentView(View r42, ViewGroup.LayoutParams r52) {
        LayoutInflaterFactory2C1170s r02 = (LayoutInflaterFactory2C1170s) f();
        r02.k();
        ((ViewGroup) r02.f12450y.findViewById(android.R.id.content)).addView(r42, r52);
        r02.f12437l.a(r02.f12436f.getCallback());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        LayoutInflaterFactory2C1170s r02 = (LayoutInflaterFactory2C1170s) f();
        Dialog r12 = r02.f12432d;
        if (r02.f12425W == false) goto L5;
        r02.f12436f.getDecorView().removeCallbacks(r02.f12427Y);
    L5:
        r02.f12417O = true;
        if (r02.f12419Q == (-100)) goto L8;
        Dialog r13 = r02.f12432d;
    L8:
        LayoutInflaterFactory2C1170s.f12403f0.remove(r02.f12432d.getClass().getName());
        C1166o r14 = r02.f12423U;
        if (r14 == null) goto L11;
        r14.c();
    L11:
        C1166o r03 = r02.f12424V;
        if (r03 == null) goto L15;
        r03.c();
        return;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent r32) {
        View r02 = getWindow().getDecorView();
        return AbstractC0984a.A(this.f12371e, r02, this, r32);
    }

    public final AbstractC1158g f() {
        if (this.f12370d != null) goto L6;
        int r02 = AbstractC1158g.f12373a;
        this.f12370d = new LayoutInflaterFactory2C1170s(this, this);
    L6:
        return this.f12370d;
    }

    @Override // android.app.Dialog
    public final View findViewById(int r22) {
        LayoutInflaterFactory2C1170s r02 = (LayoutInflaterFactory2C1170s) f();
        r02.k();
        return r02.f12436f.findViewById(r22);
    }

    public final void g(Bundle r42) {
        LayoutInflaterFactory2C1170s r02 = (LayoutInflaterFactory2C1170s) f();
        LayoutInflater r12 = LayoutInflater.from(r02.f12434e);
        if (r12.getFactory() != null) goto L6;
        r12.setFactory2(r02);
    L8:
        super.onCreate(r42);
        f().a();
        return;
    L6:
        if ((r12.getFactory2() instanceof LayoutInflaterFactory2C1170s) == true) goto L8;
        Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        goto L8
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        LayoutInflaterFactory2C1170s r02 = (LayoutInflaterFactory2C1170s) f();
        if (r02.f12438m == null) goto L6;
        r02.r().getClass();
        r02.s(0);
        return;
    }

    public final void j(CharSequence r32) {
        super.setTitle(r32);
        LayoutInflaterFactory2C1170s r02 = (LayoutInflaterFactory2C1170s) f();
        r02.f12439n = r32;
        InterfaceC1459n0 r12 = r02.f12440o;
        if (r12 == null) goto L5;
        r12.setWindowTitle(r32);
        return;
    L5:
        C1151A r13 = r02.f12438m;
        if (r13 == null) goto L14;
        r1 r03 = (r1) r13.f12307k;
        if (r03.g == true) goto L19;
        r03.f13909h = r32;
        if ((r03.f13904b & 8) == 0) goto L20;
        Toolbar r14 = r03.f13903a;
        r14.setTitle(r32);
        if (r03.g == false) goto L21;
        N.i(r14.getRootView(), r32);
        return;
    L21:
        return;
    L20:
        return;
    L19:
        return;
    L14:
        TextView r04 = r02.f12451z;
        if (r04 == null) goto L23;
        r04.setText(r32);
        return;
    }

    public final boolean k(KeyEvent r12) {
        return super.dispatchKeyEvent(r12);
    }

    @Override // c.AbstractDialogC0757m, android.app.Dialog
    public final void onCreate(Bundle r17) {
        int r12 = 2;
        g(r17);
        C1156e r32 = this.f12372f;
        r32.f12347b.setContentView(r32.f12367x);
        Window r42 = r32.f12348c;
        View r52 = r42.findViewById(R.id.parentPanel);
        View r7 = r52.findViewById(R.id.topPanel);
        View r9 = r52.findViewById(R.id.contentPanel);
        View r11 = r52.findViewById(R.id.buttonPanel);
        ViewGroup r53 = (ViewGroup) r52.findViewById(R.id.customPanel);
        r42.setFlags(131072, 131072);
        r53.setVisibility(8);
        View r6 = r53.findViewById(R.id.topPanel);
        View r8 = r53.findViewById(R.id.contentPanel);
        View r10 = r53.findViewById(R.id.buttonPanel);
        ViewGroup r62 = C1156e.a(r6, r7);
        ViewGroup r72 = C1156e.a(r8, r9);
        ViewGroup r82 = C1156e.a(r10, r11);
        NestedScrollView r92 = (NestedScrollView) r42.findViewById(R.id.scrollView);
        r32.f12359p = r92;
        r92.setFocusable(false);
        r32.f12359p.setNestedScrollingEnabled(false);
        TextView r93 = (TextView) r72.findViewById(android.R.id.message);
        r32.f12363t = r93;
        if (r93 == null) goto L12;
        CharSequence r13 = r32.f12350e;
        if (r13 == null) goto L8;
        r93.setText(r13);
        goto L12
    L8:
        r93.setVisibility(8);
        r32.f12359p.removeView(r32.f12363t);
        if (r32.f12351f == null) goto L11;
        ViewGroup r94 = (ViewGroup) r32.f12359p.getParent();
        int r132 = r94.indexOfChild(r32.f12359p);
        r94.removeViewAt(r132);
        r94.addView(r32.f12351f, r132, new ViewGroup.LayoutParams(-1, -1));
        goto L12
    L11:
        r72.setVisibility(8);
    L12:
        Button r95 = (Button) r82.findViewById(android.R.id.button1);
        r32.g = r95;
        ViewOnClickListenerC1152a r133 = r32.f12345D;
        r95.setOnClickListener(r133);
        if (TextUtils.isEmpty(r32.f12352h) == false) goto L15;
        r32.g.setVisibility(8);
        int r96 = 0;
    L16:
        Button r15 = (Button) r82.findViewById(android.R.id.button2);
        r32.j = r15;
        r15.setOnClickListener(r133);
        if (TextUtils.isEmpty(r32.f12354k) == false) goto L19;
        r32.j.setVisibility(8);
    L20:
        Button r112 = (Button) r82.findViewById(android.R.id.button3);
        r32.f12356m = r112;
        r112.setOnClickListener(r133);
        if (TextUtils.isEmpty(r32.f12357n) == false) goto L23;
        r32.f12356m.setVisibility(8);
    L24:
        TypedValue r113 = new TypedValue();
        r32.f12346a.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, r113, true);
        if (r113.data != 0) goto L27;
    L33:
        if (r96 != 0) goto L37;
        r82.setVisibility(8);
    L37:
        if (r32.f12364u == null) goto L39;
        r62.addView(r32.f12364u, 0, new ViewGroup.LayoutParams(-1, -2));
        r42.findViewById(R.id.title_template).setVisibility(8);
    L49:
        if (r53.getVisibility() == 8) goto L51;
        boolean r02 = true;
    L52:
        if (r62 != null) goto L54;
    L56:
        int r54 = 0;
    L58:
        if (r82.getVisibility() == 8) goto L60;
        boolean r83 = true;
    L61:
        if (r83 == true) goto L65;
        View r97 = r72.findViewById(R.id.textSpacerNoButtons);
        if (r97 == null) goto L65;
        r97.setVisibility(0);
    L65:
        if (r54 == 0) goto L78;
        NestedScrollView r98 = r32.f12359p;
        if (r98 == null) goto L70;
        r98.setClipToPadding(true);
    L70:
        if (r32.f12350e == null) goto L72;
    L75:
        View r63 = r62.findViewById(R.id.titleDividerNoCustom);
    L76:
        if (r63 == null) goto L81;
        r63.setVisibility(0);
    L81:
        AlertController$RecycleListView r64 = r32.f12351f;
        if ((r64 instanceof AlertController$RecycleListView) == false) goto L95;
        r64.getClass();
        if (r83 == false) goto L86;
        if (r54 != 0) goto L95;
    L86:
        int r99 = r64.getPaddingLeft();
        if (r54 == 0) goto L89;
        int r114 = r64.getPaddingTop();
    L90:
        int r122 = r64.getPaddingRight();
        if (r83 == false) goto L93;
        int r134 = r64.getPaddingBottom();
    L94:
        r64.setPadding(r99, r114, r122, r134);
        goto L95
    L93:
        r134 = r64.f8721b;
        goto L94
    L89:
        r114 = r64.f8720a;
    L95:
        if (r02 == true) goto L109;
        View r03 = r32.f12351f;
        if (r03 != null) goto L100;
        r03 = r32.f12359p;
    L100:
        if (r03 == null) goto L109;
        if (r83 == true) goto L104;
        r12 = 0;
    L104:
        int r14 = r12 | r54;
        View r55 = r42.findViewById(R.id.scrollIndicatorUp);
        View r43 = r42.findViewById(R.id.scrollIndicatorDown);
        WeakHashMap r65 = N.f15274a;
        E.d(r03, r14, 3);
        if (r55 == null) goto L107;
        r72.removeView(r55);
    L107:
        if (r43 == null) goto L109;
        r72.removeView(r43);
    L109:
        AlertController$RecycleListView r04 = r32.f12351f;
        if (r04 == null) goto L117;
        ListAdapter r16 = r32.f12365v;
        if (r16 == null) goto L118;
        r04.setAdapter(r16);
        int r18 = r32.f12366w;
        if (r18 <= (-1)) goto L119;
        r04.setItemChecked(r18, true);
        r04.setSelection(r18);
        return;
    L119:
        return;
    L118:
        return;
    L117:
        return;
    L72:
        if (r32.f12351f != null) goto L75;
        r63 = null;
        goto L76
    L78:
        View r66 = r72.findViewById(R.id.textSpacerNoTitle);
        if (r66 == null) goto L81;
        r66.setVisibility(0);
        goto L81
    L60:
        r83 = false;
        goto L61
    L54:
        if (r62.getVisibility() == 8) goto L56;
        r54 = 1;
        goto L58
    L51:
        r02 = false;
        goto L52
    L39:
        r32.f12361r = (ImageView) r42.findViewById(android.R.id.icon);
        if (TextUtils.isEmpty(r32.f12349d) == false) goto L42;
    L47:
        r42.findViewById(R.id.title_template).setVisibility(8);
        r32.f12361r.setVisibility(8);
        r62.setVisibility(8);
        goto L49
    L42:
        if (r32.f12343B == false) goto L47;
        TextView r05 = (TextView) r42.findViewById(R.id.alertTitle);
        r32.f12362s = r05;
        r05.setText(r32.f12349d);
        Drawable r06 = r32.f12360q;
        if (r06 == null) goto L46;
        r32.f12361r.setImageDrawable(r06);
        goto L49
    L46:
        r32.f12362s.setPadding(r32.f12361r.getPaddingLeft(), r32.f12361r.getPaddingTop(), r32.f12361r.getPaddingRight(), r32.f12361r.getPaddingBottom());
        r32.f12361r.setVisibility(8);
        goto L49
    L27:
        if (r96 != 1) goto L29;
        Button r07 = r32.g;
        LinearLayout.LayoutParams r135 = (LinearLayout.LayoutParams) r07.getLayoutParams();
        r135.gravity = 1;
        r135.weight = 0.5f;
        r07.setLayoutParams(r135);
        goto L33
    L29:
        if (r96 != 2) goto L31;
        Button r08 = r32.j;
        LinearLayout.LayoutParams r136 = (LinearLayout.LayoutParams) r08.getLayoutParams();
        r136.gravity = 1;
        r136.weight = 0.5f;
        r08.setLayoutParams(r136);
        goto L33
    L31:
        if (r96 != 4) goto L33;
        Button r09 = r32.f12356m;
        LinearLayout.LayoutParams r137 = (LinearLayout.LayoutParams) r09.getLayoutParams();
        r137.gravity = 1;
        r137.weight = 0.5f;
        r09.setLayoutParams(r137);
        goto L33
    L23:
        r32.f12356m.setText(r32.f12357n);
        r32.f12356m.setVisibility(0);
        r96 = r96 | 4;
        goto L24
    L19:
        r32.j.setText(r32.f12354k);
        r32.j.setVisibility(0);
        r96 = r96 | 2;
        goto L20
    L15:
        r32.g.setText(r32.f12352h);
        r32.g.setVisibility(0);
        r96 = 1;
        goto L16
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int r22, KeyEvent r32) {
        NestedScrollView r02 = this.f12372f.f12359p;
        if (r02 == null) goto L9;
        if (r02.j(r32) == false) goto L9;
        return true;
    L9:
        return super.onKeyDown(r22, r32);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int r22, KeyEvent r32) {
        NestedScrollView r02 = this.f12372f.f12359p;
        if (r02 == null) goto L9;
        if (r02.j(r32) == false) goto L9;
        return true;
    L9:
        return super.onKeyUp(r22, r32);
    }

    @Override // c.AbstractDialogC0757m, android.app.Dialog
    public final void onStop() {
        super.onStop();
        C1151A r02 = ((LayoutInflaterFactory2C1170s) f()).r();
        if (r02 == null) goto L8;
        m.j r03 = r02.f12321y;
        if (r03 == null) goto L9;
        r03.a();
        return;
    L9:
        return;
    }

    @Override // c.AbstractDialogC0757m, android.app.Dialog
    public final void setContentView(int r42) {
        LayoutInflaterFactory2C1170s r02 = (LayoutInflaterFactory2C1170s) f();
        r02.k();
        ViewGroup r12 = (ViewGroup) r02.f12450y.findViewById(android.R.id.content);
        r12.removeAllViews();
        LayoutInflater.from(r02.f12434e).inflate(r42, r12);
        r02.f12437l.a(r02.f12436f.getCallback());
    }

    @Override // android.app.Dialog
    public final void setTitle(int r32) {
        super.setTitle(r32);
        AbstractC1158g r02 = f();
        String r33 = getContext().getString(r32);
        LayoutInflaterFactory2C1170s r03 = (LayoutInflaterFactory2C1170s) r02;
        r03.f12439n = r33;
        InterfaceC1459n0 r12 = r03.f12440o;
        if (r12 == null) goto L5;
        r12.setWindowTitle(r33);
        return;
    L5:
        C1151A r13 = r03.f12438m;
        if (r13 == null) goto L14;
        r1 r04 = (r1) r13.f12307k;
        if (r04.g == true) goto L19;
        r04.f13909h = r33;
        if ((r04.f13904b & 8) == 0) goto L20;
        Toolbar r14 = r04.f13903a;
        r14.setTitle(r33);
        if (r04.g == false) goto L21;
        N.i(r14.getRootView(), r33);
        return;
    L21:
        return;
    L20:
        return;
    L19:
        return;
    L14:
        TextView r05 = r03.f12451z;
        if (r05 == null) goto L23;
        r05.setText(r33);
        return;
    }

    @Override // c.AbstractDialogC0757m, android.app.Dialog
    public final void setContentView(View r42) {
        LayoutInflaterFactory2C1170s r02 = (LayoutInflaterFactory2C1170s) f();
        r02.k();
        ViewGroup r12 = (ViewGroup) r02.f12450y.findViewById(android.R.id.content);
        r12.removeAllViews();
        r12.addView(r42);
        r02.f12437l.a(r02.f12436f.getCallback());
    }

    @Override // c.AbstractDialogC0757m, android.app.Dialog
    public final void setContentView(View r42, ViewGroup.LayoutParams r52) {
        LayoutInflaterFactory2C1170s r02 = (LayoutInflaterFactory2C1170s) f();
        r02.k();
        ViewGroup r12 = (ViewGroup) r02.f12450y.findViewById(android.R.id.content);
        r12.removeAllViews();
        r12.addView(r42, r52);
        r02.f12437l.a(r02.f12436f.getCallback());
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence r22) {
        j(r22);
        C1156e r02 = this.f12372f;
        r02.f12349d = r22;
        TextView r03 = r02.f12362s;
        if (r03 == null) goto L6;
        r03.setText(r22);
        return;
    }
}
