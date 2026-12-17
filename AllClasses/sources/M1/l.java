package M1;

import K.K;
import a.AbstractC0552a;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.EnumC0699o;
import androidx.lifecycle.InterfaceC0694j;
import androidx.lifecycle.InterfaceC0703t;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import g1.AbstractC1126h;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class l implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC0703t, b0, InterfaceC0694j, V1.e {

    /* renamed from: T, reason: collision with root package name */
    public static final Object f3945T = null;

    /* renamed from: A, reason: collision with root package name */
    public int f3946A;

    /* renamed from: B, reason: collision with root package name */
    public int f3947B;

    /* renamed from: C, reason: collision with root package name */
    public String f3948C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f3949D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f3950E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f3951F;

    /* renamed from: G, reason: collision with root package name */
    public final boolean f3952G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f3953H;

    /* renamed from: I, reason: collision with root package name */
    public ViewGroup f3954I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f3955J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f3956K;
    public k L;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public EnumC0699o f3957O;

    /* renamed from: P, reason: collision with root package name */
    public C0705v f3958P;

    /* renamed from: Q, reason: collision with root package name */
    public final androidx.lifecycle.A f3959Q;

    /* renamed from: R, reason: collision with root package name */
    public K f3960R;

    /* renamed from: S, reason: collision with root package name */
    public final ArrayList f3961S;

    /* renamed from: a, reason: collision with root package name */
    public int f3962a;

    /* renamed from: b, reason: collision with root package name */
    public Bundle f3963b;

    /* renamed from: c, reason: collision with root package name */
    public SparseArray f3964c;

    /* renamed from: d, reason: collision with root package name */
    public Bundle f3965d;

    /* renamed from: e, reason: collision with root package name */
    public String f3966e;

    /* renamed from: f, reason: collision with root package name */
    public Bundle f3967f;

    /* renamed from: l, reason: collision with root package name */
    public l f3968l;

    /* renamed from: m, reason: collision with root package name */
    public String f3969m;

    /* renamed from: n, reason: collision with root package name */
    public int f3970n;

    /* renamed from: o, reason: collision with root package name */
    public Boolean f3971o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f3972p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f3973q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f3974r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f3975s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3976t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f3977u;

    /* renamed from: v, reason: collision with root package name */
    public int f3978v;

    /* renamed from: w, reason: collision with root package name */
    public z f3979w;

    /* renamed from: x, reason: collision with root package name */
    public o f3980x;

    /* renamed from: y, reason: collision with root package name */
    public z f3981y;

    /* renamed from: z, reason: collision with root package name */
    public l f3982z;

    static {
        f3945T = new Object();
    }

    public l() {
        this.f3962a = -1;
        this.f3966e = UUID.randomUUID().toString();
        this.f3969m = null;
        this.f3971o = null;
        this.f3981y = new z();
        this.f3952G = true;
        this.f3956K = true;
        this.f3957O = EnumC0699o.f9405e;
        this.f3959Q = new androidx.lifecycle.A();
        new AtomicInteger();
        this.f3961S = new ArrayList();
        this.f3958P = new C0705v(this);
        this.f3960R = new K(this);
    }

    public void A(LayoutInflater r12, ViewGroup r22, Bundle r32) {
        this.f3981y.E();
        this.f3977u = true;
        g();
    }

    public final void B() {
        this.f3953H = true;
        Iterator r02 = this.f3981y.f4020c.t().iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        l r12 = (l) r02.next();
        if (r12 == null) goto L4;
        r12.B();
        goto L4
    }

    public final void C() {
        Iterator r02 = this.f3981y.f4020c.t().iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        l r12 = (l) r02.next();
        if (r12 == null) goto L4;
        r12.C();
        goto L4
    }

    public final void D() {
        Iterator r02 = this.f3981y.f4020c.t().iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        l r12 = (l) r02.next();
        if (r12 == null) goto L4;
        r12.D();
        goto L4
    }

    public final Context E() {
        o r02 = this.f3980x;
        if (r02 != null) goto L5;
        p r03 = null;
    L6:
        if (r03 == null) goto L9;
        return r03;
    L9:
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    L5:
        r03 = r02.f3988x;
        goto L6
    }

    public final void F(int r22, int r32, int r42, int r52) {
        if (this.L != null) goto L9;
        if (r22 != 0) goto L9;
        if (r32 != 0) goto L9;
        if (r42 != 0) goto L9;
        if (r52 != 0) goto L9;
        return;
    L9:
        k().f3938b = r22;
        k().f3939c = r32;
        k().f3940d = r42;
        k().f3941e = r52;
    }

    @Override // V1.e
    public final V1.d b() {
        return (V1.d) this.f3960R.f3188d;
    }

    @Override // androidx.lifecycle.InterfaceC0694j
    public final P1.b d() {
        return P1.a.f5566c;
    }

    @Override // androidx.lifecycle.b0
    public final a0 g() {
        if (this.f3979w == null) goto L13;
        if (m() == 1) goto L11;
        HashMap r02 = this.f3979w.f4016F.f3853d;
        a0 r12 = (a0) r02.get(this.f3966e);
        if (r12 != null) goto L14;
        a0 r13 = new a0();
        r02.put(this.f3966e, r13);
        return r13;
    L14:
        return r12;
    L11:
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    L13:
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @Override // androidx.lifecycle.InterfaceC0703t
    public final C0705v h() {
        return this.f3958P;
    }

    public AbstractC0552a i() {
        return new C0343j(this);
    }

    public void j(String r52, FileDescriptor r6, PrintWriter r7, String[] r8) {
        r7.print(r52);
        r7.print("mFragmentId=#");
        r7.print(Integer.toHexString(this.f3946A));
        r7.print(" mContainerId=#");
        r7.print(Integer.toHexString(this.f3947B));
        r7.print(" mTag=");
        r7.println(this.f3948C);
        r7.print(r52);
        r7.print("mState=");
        r7.print(this.f3962a);
        r7.print(" mWho=");
        r7.print(this.f3966e);
        r7.print(" mBackStackNesting=");
        r7.println(this.f3978v);
        r7.print(r52);
        r7.print("mAdded=");
        r7.print(this.f3972p);
        r7.print(" mRemoving=");
        r7.print(this.f3973q);
        r7.print(" mFromLayout=");
        r7.print(this.f3974r);
        r7.print(" mInLayout=");
        r7.println(this.f3975s);
        r7.print(r52);
        r7.print("mHidden=");
        r7.print(this.f3949D);
        r7.print(" mDetached=");
        r7.print(this.f3950E);
        r7.print(" mMenuVisible=");
        r7.print(this.f3952G);
        r7.print(" mHasMenu=");
        int r02 = 0;
        r7.println(false);
        r7.print(r52);
        r7.print("mRetainInstance=");
        r7.print(this.f3951F);
        r7.print(" mUserVisibleHint=");
        r7.println(this.f3956K);
        if (this.f3979w == null) goto L6;
        r7.print(r52);
        r7.print("mFragmentManager=");
        r7.println(this.f3979w);
    L6:
        if (this.f3980x == null) goto L9;
        r7.print(r52);
        r7.print("mHost=");
        r7.println(this.f3980x);
    L9:
        if (this.f3982z == null) goto L12;
        r7.print(r52);
        r7.print("mParentFragment=");
        r7.println(this.f3982z);
    L12:
        if (this.f3967f == null) goto L15;
        r7.print(r52);
        r7.print("mArguments=");
        r7.println(this.f3967f);
    L15:
        if (this.f3963b == null) goto L18;
        r7.print(r52);
        r7.print("mSavedFragmentState=");
        r7.println(this.f3963b);
    L18:
        if (this.f3964c == null) goto L21;
        r7.print(r52);
        r7.print("mSavedViewState=");
        r7.println(this.f3964c);
    L21:
        if (this.f3965d == null) goto L23;
        r7.print(r52);
        r7.print("mSavedViewRegistryState=");
        r7.println(this.f3965d);
    L23:
        l r12 = this.f3968l;
        p r22 = null;
        if (r12 != null) goto L32;
        z r13 = this.f3979w;
        if (r13 == null) goto L31;
        String r32 = this.f3969m;
        if (r32 == null) goto L31;
        r12 = r13.f4020c.p(r32);
    L31:
        r12 = null;
    L32:
        if (r12 == null) goto L34;
        r7.print(r52);
        r7.print("mTarget=");
        r7.print(r12);
        r7.print(" mTargetRequestCode=");
        r7.println(this.f3970n);
    L34:
        r7.print(r52);
        r7.print("mPopDirection=");
        k r14 = this.L;
        if (r14 != null) goto L37;
        boolean r15 = false;
    L38:
        r7.println(r15);
        k r16 = this.L;
        if (r16 != null) goto L41;
        int r17 = 0;
    L42:
        if (r17 == 0) goto L48;
        r7.print(r52);
        r7.print("getEnterAnim=");
        k r18 = this.L;
        if (r18 != null) goto L46;
        int r19 = 0;
    L47:
        r7.println(r19);
        goto L48
    L46:
        r19 = r18.f3938b;
    L48:
        k r110 = this.L;
        if (r110 != null) goto L51;
        int r111 = 0;
    L52:
        if (r111 == 0) goto L58;
        r7.print(r52);
        r7.print("getExitAnim=");
        k r112 = this.L;
        if (r112 != null) goto L56;
        int r113 = 0;
    L57:
        r7.println(r113);
        goto L58
    L56:
        r113 = r112.f3939c;
    L58:
        k r114 = this.L;
        if (r114 != null) goto L61;
        int r115 = 0;
    L62:
        if (r115 == 0) goto L68;
        r7.print(r52);
        r7.print("getPopEnterAnim=");
        k r116 = this.L;
        if (r116 != null) goto L66;
        int r117 = 0;
    L67:
        r7.println(r117);
        goto L68
    L66:
        r117 = r116.f3940d;
    L68:
        k r118 = this.L;
        if (r118 != null) goto L71;
        int r119 = 0;
    L72:
        if (r119 == 0) goto L79;
        r7.print(r52);
        r7.print("getPopExitAnim=");
        k r120 = this.L;
        if (r120 == null) goto L77;
        r02 = r120.f3941e;
    L77:
        r7.println(r02);
    L79:
        if (this.f3954I == null) goto L81;
        r7.print(r52);
        r7.print("mContainer=");
        r7.println(this.f3954I);
    L81:
        o r03 = this.f3980x;
        if (r03 == null) goto L85;
        r22 = r03.f3988x;
    L85:
        if (r22 == null) goto L87;
        new I.v(this, g()).H(r52, r7);
    L87:
        r7.print(r52);
        r7.println("Child " + this.f3981y + ":");
        this.f3981y.p(S0.r.q(r52, "  "), r6, r7, r8);
        return;
    L71:
        r119 = r118.f3941e;
        goto L72
    L61:
        r115 = r114.f3940d;
        goto L62
    L51:
        r111 = r110.f3939c;
        goto L52
    L41:
        r17 = r16.f3938b;
        goto L42
    L37:
        r15 = r14.f3937a;
        goto L38
    }

    public final k k() {
        if (this.L != null) goto L6;
        k r02 = new k();
        Object r12 = f3945T;
        r02.f3942f = r12;
        r02.g = r12;
        r02.f3943h = r12;
        r02.f3944i = null;
        this.L = r02;
    L6:
        return this.L;
    }

    public final z l() {
        if (this.f3980x == null) goto L7;
        return this.f3981y;
    L7:
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public final int m() {
        EnumC0699o r02 = this.f3957O;
        if (r02 == EnumC0699o.f9402b) goto L10;
        if (this.f3982z == null) goto L10;
        return Math.min(r02.ordinal(), this.f3982z.m());
    L10:
        return r02.ordinal();
    }

    public final z n() {
        z r02 = this.f3979w;
        if (r02 == null) goto L6;
        return r02;
    L6:
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public void o(int r42, int r52, Intent r6) {
        if (Log.isLoggable("FragmentManager", 2) == false) goto L6;
        Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + r42 + " resultCode: " + r52 + " data: " + r6);
        return;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration r12) {
        this.f3953H = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu r22, View r32, ContextMenu.ContextMenuInfo r42) {
        o r02 = this.f3980x;
        if (r02 != null) goto L5;
        p r03 = null;
    L6:
        if (r03 == null) goto L10;
        r03.onCreateContextMenu(r22, r32, r42);
        return;
    L10:
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    L5:
        r03 = r02.f3987w;
        goto L6
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f3953H = true;
    }

    public void p(p r22) {
        this.f3953H = true;
        o r02 = this.f3980x;
        if (r02 != null) goto L5;
        p r03 = null;
    L6:
        if (r03 == null) goto L9;
        this.f3953H = true;
        return;
    L9:
        return;
    L5:
        r03 = r02.f3987w;
        goto L6
    }

    public void q(Bundle r42) {
        this.f3953H = true;
        if (r42 == null) goto L7;
        Parcelable r43 = r42.getParcelable("android:support:fragments");
        if (r43 == null) goto L7;
        this.f3981y.J(r43);
        z r44 = this.f3981y;
        r44.f4040y = false;
        r44.f4041z = false;
        r44.f4016F.g = false;
        r44.o(1);
    L7:
        z r45 = this.f3981y;
        if (r45.f4028m >= 1) goto L12;
        r45.f4040y = false;
        r45.f4041z = false;
        r45.f4016F.g = false;
        r45.o(1);
        return;
    }

    public void r() {
        this.f3953H = true;
    }

    public void s() {
        this.f3953H = true;
    }

    public final void startActivityForResult(Intent r42, int r52) {
        if (this.f3980x == null) goto L14;
        z r02 = n();
        if (r02.f4035t == null) goto L7;
        String r22 = this.f3966e;
        w r12 = new w();
        r12.f4007a = r22;
        r12.f4008b = r52;
        r02.f4038w.addLast(r12);
        r02.f4035t.a(r42);
        return;
    L7:
        o r03 = r02.f4029n;
        if (r52 != (-1)) goto L11;
        AbstractC1126h.startActivity(r03.f3988x, r42, null);
        return;
    L11:
        r03.getClass();
        throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
    L14:
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public void t() {
        this.f3953H = true;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder(128);
        r02.append(getClass().getSimpleName());
        r02.append("{");
        r02.append(Integer.toHexString(System.identityHashCode(this)));
        r02.append("} (");
        r02.append(this.f3966e);
        if (this.f3946A == 0) goto L6;
        r02.append(" id=0x");
        r02.append(Integer.toHexString(this.f3946A));
    L6:
        if (this.f3948C == null) goto L8;
        r02.append(" tag=");
        r02.append(this.f3948C);
    L8:
        r02.append(")");
        return r02.toString();
    }

    public LayoutInflater u(Bundle r22) {
        o r23 = this.f3980x;
        if (r23 == null) goto L7;
        p r24 = r23.f3986A;
        LayoutInflater r25 = r24.getLayoutInflater().cloneInContext(r24);
        r25.setFactory2(this.f3981y.f4023f);
        return r25;
    L7:
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    public void v() {
        this.f3953H = true;
    }

    public abstract void w(Bundle r12);

    public abstract void x();

    public abstract void y();

    public final void z() {
        this.f3953H = true;
        Iterator r02 = this.f3981y.f4020c.t().iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        l r12 = (l) r02.next();
        if (r12 == null) goto L4;
        r12.z();
        goto L4
    }
}
