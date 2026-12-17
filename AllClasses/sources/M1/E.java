package M1;

import B.O;
import K.K;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.EnumC0698n;
import androidx.lifecycle.EnumC0699o;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import r.C1591I;

/* loaded from: classes.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public final I.v f3869a;

    /* renamed from: b, reason: collision with root package name */
    public final O f3870b;

    /* renamed from: c, reason: collision with root package name */
    public final l f3871c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3872d;

    /* renamed from: e, reason: collision with root package name */
    public int f3873e;

    public E(I.v r22, O r32, l r42) {
        this.f3872d = false;
        this.f3873e = -1;
        this.f3869a = r22;
        this.f3870b = r32;
        this.f3871c = r42;
    }

    public final void a() {
        boolean r22 = Log.isLoggable("FragmentManager", 3);
        l r32 = this.f3871c;
        if (r22 == false) goto L5;
        Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + r32);
    L5:
        Bundle r23 = r32.f3963b;
        r32.f3981y.E();
        r32.f3962a = 3;
        r32.f3953H = true;
        if (Log.isLoggable("FragmentManager", 3) == false) goto L8;
        Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + r32);
    L8:
        r32.f3963b = null;
        z r02 = r32.f3981y;
        r02.f4040y = false;
        r02.f4041z = false;
        r02.f4016F.g = false;
        r02.o(4);
        this.f3869a.u(false);
    }

    public final void b() {
        boolean r02 = Log.isLoggable("FragmentManager", 3);
        l r22 = this.f3871c;
        if (r02 == false) goto L5;
        Log.d("FragmentManager", "moveto ATTACHED: " + r22);
    L5:
        l r03 = r22.f3968l;
        O r42 = this.f3870b;
        E r52 = null;
        if (r03 == null) goto L12;
        E r04 = (E) ((HashMap) r42.f319c).get(r03.f3966e);
        if (r04 == null) goto L11;
        r22.f3969m = r22.f3968l.f3966e;
        r22.f3968l = null;
        r52 = r04;
    L19:
        if (r52 == null) goto L21;
        r52.j();
    L21:
        z r05 = r22.f3979w;
        r22.f3980x = r05.f4029n;
        r22.f3982z = r05.f4031p;
        I.v r06 = this.f3869a;
        r06.A(false);
        ArrayList r32 = r22.f3961S;
        Iterator r43 = r32.iterator();
        if (r43.hasNext() == true) goto L34;
        r32.clear();
        r22.f3981y.b(r22.f3980x, r22.i(), r22);
        r22.f3962a = 0;
        r22.f3953H = false;
        r22.p(r22.f3980x.f3988x);
        if (r22.f3953H == false) goto L32;
        Iterator r33 = r22.f3979w.f4027l.iterator();
    L27:
        if (r33.hasNext() == false) goto L29;
        ((C) r33.next()).f();
        goto L27
    L29:
        z r23 = r22.f3981y;
        r23.f4040y = false;
        r23.f4041z = false;
        r23.f4016F.g = false;
        r23.o(0);
        r06.v(false);
        return;
    L32:
        throw new J("Fragment " + r22 + " did not call through to super.onAttach()");
    L34:
        throw S0.r.o(r43);
    L11:
        throw new IllegalStateException("Fragment " + r22 + " declared target fragment " + r22.f3968l + " that does not belong to this FragmentManager!");
    L12:
        String r07 = r22.f3969m;
        if (r07 == null) goto L19;
        r52 = (E) ((HashMap) r42.f319c).get(r07);
        if (r52 != null) goto L19;
        StringBuilder r44 = new StringBuilder("Fragment ");
        r44.append(r22);
        r44.append(" declared target fragment ");
        throw new IllegalStateException(S0.r.u(r44, r22.f3969m, " that does not belong to this FragmentManager!"));
    }

    public final int c() {
        l r02 = this.f3871c;
        if (r02.f3979w == null) goto L5;
        int r12 = this.f3873e;
        int r22 = r02.f3957O.ordinal();
        if (r22 == 1) goto L15;
        if (r22 != 2) goto L10;
        r12 = Math.min(r12, 1);
    L17:
        if (r02.f3974r == false) goto L26;
        if (r02.f3975s == false) goto L22;
        r12 = Math.max(this.f3873e, 2);
        goto L26
    L22:
        if (this.f3873e >= 4) goto L24;
        r12 = Math.min(r12, r02.f3962a);
        goto L26
    L24:
        r12 = Math.min(r12, 1);
    L26:
        if (r02.f3972p == true) goto L28;
        r12 = Math.min(r12, 1);
    L28:
        ViewGroup r23 = r02.f3954I;
        if (r23 == null) goto L40;
        C0338e r24 = C0338e.d(r23, r02.n().y());
        r24.getClass();
        Iterator r8 = r24.f3914b.iterator();
        if (r8.hasNext() == true) goto L37;
        Iterator r25 = r24.f3915c.iterator();
        if (r25.hasNext() == false) goto L40;
        ((I) r25.next()).getClass();
        throw null;
    L37:
        ((I) r8.next()).getClass();
        throw null;
    L40:
        if (r02.f3973q == false) goto L46;
        if (r02.f3978v <= 0) goto L44;
        r12 = Math.min(r12, 1);
        goto L46
    L44:
        r12 = Math.min(r12, -1);
    L46:
        if (r02.f3955J == false) goto L51;
        if (r02.f3962a >= 5) goto L51;
        r12 = Math.min(r12, 4);
    L51:
        if (Log.isLoggable("FragmentManager", 2) == false) goto L53;
        Log.v("FragmentManager", "computeExpectedState() of " + r12 + " for " + r02);
    L53:
        return r12;
    L10:
        if (r22 == 3) goto L13;
        if (r22 == 4) goto L17;
        r12 = Math.min(r12, -1);
        goto L17
    L13:
        r12 = Math.min(r12, 5);
        goto L17
    L15:
        r12 = Math.min(r12, 0);
        goto L17
    L5:
        return r02.f3962a;
    }

    public final void d() {
        boolean r02 = Log.isLoggable("FragmentManager", 3);
        l r22 = this.f3871c;
        if (r02 == false) goto L6;
        Log.d("FragmentManager", "moveto CREATED: " + r22);
    L6:
        if (r22.N == true) goto L12;
        I.v r03 = this.f3869a;
        r03.B(false);
        Bundle r42 = r22.f3963b;
        r22.f3981y.E();
        r22.f3962a = 1;
        r22.f3953H = false;
        r22.f3958P.a(new V1.a(r22, 1));
        r22.f3960R.l(r42);
        r22.q(r42);
        r22.N = true;
        if (r22.f3953H == false) goto L11;
        r22.f3958P.d(EnumC0698n.ON_CREATE);
        r03.w(false);
        return;
    L11:
        throw new J("Fragment " + r22 + " did not call through to super.onCreate()");
    L12:
        Bundle r04 = r22.f3963b;
        if (r04 == null) goto L17;
        Parcelable r05 = r04.getParcelable("android:support:fragments");
        if (r05 == null) goto L17;
        r22.f3981y.J(r05);
        z r06 = r22.f3981y;
        r06.f4040y = false;
        r06.f4041z = false;
        r06.f4016F.g = false;
        r06.o(1);
    L17:
        r22.f3962a = 1;
    }

    public final void e() {
        l r02 = this.f3871c;
        if (r02.f3974r == false) goto L6;
        return;
    L6:
        if (Log.isLoggable("FragmentManager", 3) == false) goto L8;
        Log.d("FragmentManager", "moveto CREATE_VIEW: " + r02);
    L8:
        LayoutInflater r12 = r02.u(r02.f3963b);
        ViewGroup r22 = r02.f3954I;
        if (r22 != null) goto L28;
        int r23 = r02.f3947B;
        if (r23 != 0) goto L14;
        r22 = null;
        goto L28
    L14:
        if (r23 == (-1)) goto L26;
        r22 = (ViewGroup) r02.f3979w.f4030o.Q(r23);
        if (r22 != null) goto L28;
        if (r02.f3976t == true) goto L28;
        String r13 = r02.E().getResources().getResourceName(r02.f3947B);     // Catch: Resources.NotFoundException -> L22
    L24:
        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(r02.f3947B) + " (" + r13 + ") for fragment " + r02);
    L22:
        r13 = "unknown";
        goto L24
    L26:
        throw new IllegalArgumentException("Cannot create fragment " + r02 + " for a container view with no id");
    L28:
        r02.f3954I = r22;
        r02.A(r12, r22, r02.f3963b);
        r02.f3962a = 2;
    }

    public final void f() {
        boolean r22 = Log.isLoggable("FragmentManager", 3);
        l r32 = this.f3871c;
        if (r22 == false) goto L5;
        Log.d("FragmentManager", "movefrom CREATED: " + r32);
    L5:
        boolean r42 = true;
        if (r32.f3973q == true) goto L8;
    L11:
        boolean r23 = false;
    L12:
        O r6 = this.f3870b;
        if (r23 == true) goto L30;
        B r7 = (B) r6.f320d;
        if (r7.f3851b.containsKey(r32.f3966e) == true) goto L18;
    L16:
        boolean r72 = true;
    L20:
        if (r72 == true) goto L30;
        String r02 = r32.f3969m;
        if (r02 == null) goto L29;
        l r03 = r6.p(r02);
        if (r03 == null) goto L29;
        if (r03.f3951F == false) goto L29;
        r32.f3968l = r03;
    L29:
        r32.f3962a = 0;
        return;
    L18:
        if (r7.f3854e == false) goto L16;
        r72 = r7.f3855f;
    L30:
        o r73 = r32.f3980x;
        if ((r73 instanceof b0) == false) goto L33;
        r42 = ((B) r6.f320d).f3855f;
    L36:
        if (r23 == true) goto L38;
        if (r42 == true) goto L38;
    L47:
        r32.f3981y.j();
        r32.f3958P.d(EnumC0698n.ON_DESTROY);
        r32.f3962a = 0;
        r32.f3953H = false;
        r32.N = false;
        r32.r();
        if (r32.f3953H == false) goto L63;
        this.f3869a.x(false);
        Iterator r04 = r6.r().iterator();
    L51:
        if (r04.hasNext() == false) goto L57;
        E r12 = (E) r04.next();
        if (r12 == null) goto L51;
        String r24 = r32.f3966e;
        l r13 = r12.f3871c;
        if (r24.equals(r13.f3969m) == false) goto L51;
        r13.f3968l = r32;
        r13.f3969m = null;
        goto L51
    L57:
        String r05 = r32.f3969m;
        if (r05 == null) goto L60;
        r32.f3968l = r6.p(r05);
    L60:
        r6.F(this);
        return;
    L63:
        throw new J("Fragment " + r32 + " did not call through to super.onDestroy()");
    L38:
        B r25 = (B) r6.f320d;
        r25.getClass();
        if (Log.isLoggable("FragmentManager", 3) == false) goto L41;
        Log.d("FragmentManager", "Clearing non-config state for " + r32);
    L41:
        HashMap r06 = r25.f3852c;
        B r14 = (B) r06.get(r32.f3966e);
        if (r14 == null) goto L44;
        r14.b();
        r06.remove(r32.f3966e);
    L44:
        HashMap r07 = r25.f3853d;
        a0 r15 = (a0) r07.get(r32.f3966e);
        if (r15 == null) goto L47;
        r15.a();
        r07.remove(r32.f3966e);
        goto L47
    L33:
        p r74 = r73.f3988x;
        if ((r74 instanceof Activity) == false) goto L36;
        r42 = true ^ r74.isChangingConfigurations();
        goto L36
    L8:
        if (r32.f3978v > 0) goto L11;
        r23 = true;
        goto L12
    }

    public final void g() {
        boolean r02 = Log.isLoggable("FragmentManager", 3);
        l r22 = this.f3871c;
        if (r02 == false) goto L5;
        Log.d("FragmentManager", "movefrom CREATE_VIEW: " + r22);
    L5:
        ViewGroup r03 = r22.f3954I;
        r22.f3981y.o(1);
        r22.f3962a = 1;
        r22.f3953H = false;
        r22.s();
        if (r22.f3953H == false) goto L13;
        C1591I r12 = ((R1.c) new x2.i(r22.g(), R1.c.f6268d).A(R1.c.class)).f6269b;
        int r32 = r12.f15010c;
        int r42 = 0;
    L8:
        if (r42 >= r32) goto L10;
        ((R1.a) r12.f15009b[r42]).i();
        r42 = r42 + 1;
        goto L8
    L10:
        r22.f3977u = false;
        this.f3869a.G(false);
        r22.f3954I = null;
        r22.f3959Q.h(null);
        r22.f3975s = false;
        return;
    L13:
        throw new J("Fragment " + r22 + " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean r22 = Log.isLoggable("FragmentManager", 3);
        l r32 = this.f3871c;
        if (r22 == false) goto L5;
        Log.d("FragmentManager", "movefrom ATTACHED: " + r32);
    L5:
        r32.f3962a = -1;
        r32.f3953H = false;
        r32.t();
        if (r32.f3953H == false) goto L27;
        z r52 = r32.f3981y;
        if (r52.f4011A == true) goto L10;
        r52.j();
        r32.f3981y = new z();
    L10:
        this.f3869a.y(false);
        r32.f3962a = -1;
        r32.f3980x = null;
        r32.f3982z = null;
        r32.f3979w = null;
        if (r32.f3973q == true) goto L13;
    L14:
        B r53 = (B) this.f3870b.f320d;
        boolean r7 = true;
        if (r53.f3851b.containsKey(r32.f3966e) == true) goto L18;
    L20:
        if (r7 == true) goto L22;
        return;
    L22:
        if (Log.isLoggable("FragmentManager", 3) == false) goto L24;
        Log.d("FragmentManager", "initState called for fragment: " + r32);
    L24:
        r32.f3958P = new C0705v(r32);
        r32.f3960R = new K(r32);
        r32.f3966e = UUID.randomUUID().toString();
        r32.f3972p = false;
        r32.f3973q = false;
        r32.f3974r = false;
        r32.f3975s = false;
        r32.f3976t = false;
        r32.f3978v = 0;
        r32.f3979w = null;
        r32.f3981y = new z();
        r32.f3980x = null;
        r32.f3946A = 0;
        r32.f3947B = 0;
        r32.f3948C = null;
        r32.f3949D = false;
        r32.f3950E = false;
        return;
    L18:
        if (r53.f3854e == false) goto L20;
        r7 = r53.f3855f;
        goto L20
    L13:
        if (r32.f3978v <= 0) goto L22;
    L27:
        throw new J("Fragment " + r32 + " did not call through to super.onDetach()");
    }

    public final void i() {
        l r02 = this.f3871c;
        if (r02.f3974r == true) goto L5;
        return;
    L5:
        if (r02.f3975s == true) goto L7;
        return;
    L7:
        if (r02.f3977u == false) goto L9;
        return;
    L9:
        if (Log.isLoggable("FragmentManager", 3) == false) goto L11;
        Log.d("FragmentManager", "moveto CREATE_VIEW: " + r02);
    L11:
        r02.A(r02.u(r02.f3963b), null, r02.f3963b);
    }

    public final void j() {
        boolean r02 = this.f3872d;
        l r32 = this.f3871c;
        if (r02 == false) goto L54;
        if (Log.isLoggable("FragmentManager", 2) == false) goto L96;
        Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + r32);
        return;
    L96:
        return;
    L54:
        this.f3872d = true;     // Catch: Throwable -> L17
    L10:
        int r52 = c();     // Catch: Throwable -> L17
        int r6 = r32.f3962a;     // Catch: Throwable -> L17
        if (r52 == r6) goto L41;
        if (r52 > r6) goto L14;
        switch((r6 - 1)) {
            case -1: goto L39;
            case 0: goto L38;
            case 1: goto L37;
            case 2: goto L36;
            case 3: goto L33;
            case 4: goto L31;
            case 5: goto L30;
            case 6: goto L29;
            default: goto L10;
        };     // Catch: Throwable -> L17
    L29:
        k();     // Catch: Throwable -> L17
        goto L10
    L30:
        r32.f3962a = 5;     // Catch: Throwable -> L17
        goto L10
    L31:
        o();     // Catch: Throwable -> L17
        goto L10
    L33:
        if (Log.isLoggable("FragmentManager", 3) == false) goto L35;
        Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + r32);     // Catch: Throwable -> L17
    L35:
        r32.f3962a = 3;     // Catch: Throwable -> L17
        goto L10
    L36:
        r32.f3975s = false;     // Catch: Throwable -> L17
        r32.f3962a = 2;     // Catch: Throwable -> L17
        goto L10
    L37:
        g();     // Catch: Throwable -> L17
        r32.f3962a = 1;     // Catch: Throwable -> L17
        goto L10
    L38:
        f();     // Catch: Throwable -> L17
        goto L10
    L39:
        h();     // Catch: Throwable -> L17
        goto L10
    L14:
        switch((r6 + 1)) {
            case 0: goto L25;
            case 1: goto L24;
            case 2: goto L23;
            case 3: goto L22;
            case 4: goto L21;
            case 5: goto L20;
            case 6: goto L19;
            case 7: goto L16;
            default: goto L10;
        };     // Catch: Throwable -> L17
    L16:
        m();     // Catch: Throwable -> L17
        goto L10
    L19:
        r32.f3962a = 6;     // Catch: Throwable -> L17
        goto L10
    L20:
        n();     // Catch: Throwable -> L17
        goto L10
    L21:
        r32.f3962a = 4;     // Catch: Throwable -> L17
        goto L10
    L22:
        a();     // Catch: Throwable -> L17
        goto L10
    L23:
        i();     // Catch: Throwable -> L17
        e();     // Catch: Throwable -> L17
        goto L10
    L24:
        d();     // Catch: Throwable -> L17
        goto L10
    L25:
        b();     // Catch: Throwable -> L17
        goto L10
    L41:
        if (r32.M == false) goto L50;
        z r12 = r32.f3979w;     // Catch: Throwable -> L17
        if (r12 != null) goto L45;
    L49:
        r32.M = false;     // Catch: Throwable -> L17
        goto L50
    L45:
        if (r32.f3972p == false) goto L49;
        if (z.A(r32) == false) goto L49;
        r12.f4039x = true;     // Catch: Throwable -> L17
    L50:
        this.f3872d = false;
        return;
    L17:
        th = move-exception;
        this.f3872d = false;
        throw th;
    }

    public final void k() {
        boolean r02 = Log.isLoggable("FragmentManager", 3);
        l r22 = this.f3871c;
        if (r02 == false) goto L5;
        Log.d("FragmentManager", "movefrom RESUMED: " + r22);
    L5:
        r22.f3981y.o(5);
        r22.f3958P.d(EnumC0698n.ON_PAUSE);
        r22.f3962a = 6;
        r22.f3953H = true;
        this.f3869a.z(false);
    }

    public final void l(ClassLoader r42) {
        l r02 = this.f3871c;
        Bundle r12 = r02.f3963b;
        if (r12 != null) goto L5;
        return;
    L5:
        r12.setClassLoader(r42);
        r02.f3964c = r02.f3963b.getSparseParcelableArray("android:view_state");
        r02.f3965d = r02.f3963b.getBundle("android:view_registry_state");
        String r43 = r02.f3963b.getString("android:target_state");
        r02.f3969m = r43;
        if (r43 == null) goto L8;
        r02.f3970n = r02.f3963b.getInt("android:target_req_state", 0);
    L8:
        boolean r44 = r02.f3963b.getBoolean("android:user_visible_hint", true);
        r02.f3956K = r44;
        if (r44 == true) goto L12;
        r02.f3955J = true;
        return;
    }

    public final void m() {
        boolean r02 = Log.isLoggable("FragmentManager", 3);
        l r22 = this.f3871c;
        if (r02 == false) goto L5;
        Log.d("FragmentManager", "moveto RESUMED: " + r22);
    L5:
        k r03 = r22.L;
        if (r03 != null) goto L8;
        View r04 = null;
    L9:
        if (r04 == null) goto L13;
        ViewParent r05 = r04.getParent();
    L11:
        if (r05 == null) goto L13;
        r05 = r05.getParent();
    L13:
        r22.k().f3944i = null;
        r22.f3981y.E();
        r22.f3981y.s(true);
        r22.f3962a = 7;
        r22.f3953H = false;
        r22.v();
        if (r22.f3953H == false) goto L18;
        r22.f3958P.d(EnumC0698n.ON_RESUME);
        z r42 = r22.f3981y;
        r42.f4040y = false;
        r42.f4041z = false;
        r42.f4016F.g = false;
        r42.o(7);
        this.f3869a.C(false);
        r22.f3963b = null;
        r22.f3964c = null;
        r22.f3965d = null;
        return;
    L18:
        throw new J("Fragment " + r22 + " did not call through to super.onResume()");
    L8:
        r04 = r03.f3944i;
        goto L9
    }

    public final void n() {
        boolean r02 = Log.isLoggable("FragmentManager", 3);
        l r22 = this.f3871c;
        if (r02 == false) goto L5;
        Log.d("FragmentManager", "moveto STARTED: " + r22);
    L5:
        r22.f3981y.E();
        r22.f3981y.s(true);
        r22.f3962a = 5;
        r22.f3953H = false;
        r22.x();
        if (r22.f3953H == false) goto L10;
        r22.f3958P.d(EnumC0698n.ON_START);
        z r23 = r22.f3981y;
        r23.f4040y = false;
        r23.f4041z = false;
        r23.f4016F.g = false;
        r23.o(5);
        this.f3869a.E(false);
        return;
    L10:
        throw new J("Fragment " + r22 + " did not call through to super.onStart()");
    }

    public final void o() {
        boolean r02 = Log.isLoggable("FragmentManager", 3);
        l r22 = this.f3871c;
        if (r02 == false) goto L5;
        Log.d("FragmentManager", "movefrom STARTED: " + r22);
    L5:
        z r03 = r22.f3981y;
        r03.f4041z = true;
        r03.f4016F.g = true;
        r03.o(4);
        r22.f3958P.d(EnumC0698n.ON_STOP);
        r22.f3962a = 4;
        r22.f3953H = false;
        r22.y();
        if (r22.f3953H == false) goto L10;
        this.f3869a.F(false);
        return;
    L10:
        throw new J("Fragment " + r22 + " did not call through to super.onStop()");
    }

    public E(I.v r22, O r32, ClassLoader r42, t r52, D r6) {
        this.f3872d = false;
        this.f3873e = -1;
        this.f3869a = r22;
        this.f3870b = r32;
        l r23 = r52.a(r6.f3856a);
        this.f3871c = r23;
        Bundle r33 = r6.f3865o;
        if (r33 == null) goto L5;
        r33.setClassLoader(r42);
    L5:
        z r43 = r23.f3979w;
        if (r43 != null) goto L8;
    L14:
        r23.f3967f = r33;
        r23.f3966e = r6.f3857b;
        r23.f3974r = r6.f3858c;
        r23.f3976t = true;
        r23.f3946A = r6.f3859d;
        r23.f3947B = r6.f3860e;
        r23.f3948C = r6.f3861f;
        r23.f3951F = r6.f3862l;
        r23.f3973q = r6.f3863m;
        r23.f3950E = r6.f3864n;
        r23.f3949D = r6.f3866p;
        r23.f3957O = EnumC0699o.values()[r6.f3867q];
        Bundle r34 = r6.f3868r;
        if (r34 == null) goto L17;
        r23.f3963b = r34;
    L19:
        if (Log.isLoggable("FragmentManager", 2) == false) goto L22;
        Log.v("FragmentManager", "Instantiated fragment " + r23);
        return;
    L22:
        return;
    L17:
        r23.f3963b = new Bundle();
        goto L19
    L8:
        if (r43.f4040y == true) goto L13;
        if (r43.f4041z == false) goto L14;
    L13:
        throw new IllegalStateException("Fragment already added and state has been saved");
    }

    public E(I.v r32, O r42, l r52, D r6) {
        this.f3872d = false;
        this.f3873e = -1;
        this.f3869a = r32;
        this.f3870b = r42;
        this.f3871c = r52;
        r52.f3964c = null;
        r52.f3965d = null;
        r52.f3978v = 0;
        r52.f3975s = false;
        r52.f3972p = false;
        l r43 = r52.f3968l;
        if (r43 == null) goto L5;
        String r44 = r43.f3966e;
    L6:
        r52.f3969m = r44;
        r52.f3968l = null;
        Bundle r33 = r6.f3868r;
        if (r33 == null) goto L9;
        r52.f3963b = r33;
        return;
    L9:
        r52.f3963b = new Bundle();
        return;
    L5:
        r44 = null;
        goto L6
    }
}
