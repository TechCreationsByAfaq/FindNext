package M1;

import B.O;
import B3.RunnableC0078c;
import a.AbstractC0552a;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.EnumC0699o;
import androidx.lifecycle.b0;
import c.C0741G;
import c.C0755k;
import c.InterfaceC0742H;
import c.InterfaceC0747c;
import com.neartrack.familygps.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: A, reason: collision with root package name */
    public boolean f4011A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f4012B;

    /* renamed from: C, reason: collision with root package name */
    public ArrayList f4013C;

    /* renamed from: D, reason: collision with root package name */
    public ArrayList f4014D;

    /* renamed from: E, reason: collision with root package name */
    public ArrayList f4015E;

    /* renamed from: F, reason: collision with root package name */
    public B f4016F;

    /* renamed from: G, reason: collision with root package name */
    public final RunnableC0078c f4017G;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4018a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f4019b;

    /* renamed from: c, reason: collision with root package name */
    public final O f4020c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f4021d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f4022e;

    /* renamed from: f, reason: collision with root package name */
    public final r f4023f;
    public C0741G g;

    /* renamed from: h, reason: collision with root package name */
    public final s f4024h;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicInteger f4025i;
    public final Map j;

    /* renamed from: k, reason: collision with root package name */
    public final I.v f4026k;

    /* renamed from: l, reason: collision with root package name */
    public final CopyOnWriteArrayList f4027l;

    /* renamed from: m, reason: collision with root package name */
    public int f4028m;

    /* renamed from: n, reason: collision with root package name */
    public o f4029n;

    /* renamed from: o, reason: collision with root package name */
    public AbstractC0552a f4030o;

    /* renamed from: p, reason: collision with root package name */
    public l f4031p;

    /* renamed from: q, reason: collision with root package name */
    public l f4032q;

    /* renamed from: r, reason: collision with root package name */
    public final t f4033r;

    /* renamed from: s, reason: collision with root package name */
    public final W3.a f4034s;

    /* renamed from: t, reason: collision with root package name */
    public f.h f4035t;

    /* renamed from: u, reason: collision with root package name */
    public f.h f4036u;

    /* renamed from: v, reason: collision with root package name */
    public f.h f4037v;

    /* renamed from: w, reason: collision with root package name */
    public ArrayDeque f4038w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f4039x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f4040y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f4041z;

    public z() {
        this.f4018a = new ArrayList();
        this.f4020c = new O(5);
        this.f4023f = new r(this);
        this.f4024h = new s(this);
        this.f4025i = new AtomicInteger();
        this.j = Collections.synchronizedMap(new HashMap());
        Collections.synchronizedMap(new HashMap());
        Collections.synchronizedMap(new HashMap());
        this.f4026k = new I.v(this);
        this.f4027l = new CopyOnWriteArrayList();
        this.f4028m = -1;
        this.f4033r = new t(this);
        this.f4034s = new W3.a();
        this.f4038w = new ArrayDeque();
        this.f4017G = new RunnableC0078c(this, 3);
    }

    public static boolean A(l r32) {
        r32.getClass();
        O r33 = r32.f3981y.f4020c;
        r33.getClass();
        ArrayList r02 = new ArrayList();
        Iterator r34 = ((HashMap) r33.f319c).values().iterator();
    L4:
        if (r34.hasNext() == false) goto L9;
        E r12 = (E) r34.next();
        if (r12 != null) goto L7;
        r02.add(null);
        goto L4
    L7:
        r02.add(r12.f3871c);
        goto L4
    L9:
        Iterator r35 = r02.iterator();
        boolean r13 = false;
    L11:
        if (r35.hasNext() == false) goto L29;
        l r22 = (l) r35.next();
        if (r22 == null) goto L15;
        r13 = A(r22);
    L15:
        if (r13 == false) goto L11;
        return true;
    L29:
        return false;
    }

    public static boolean B(l r22) {
        if (r22 != null) goto L6;
        return true;
    L6:
        if (r22.f3952G == true) goto L8;
    L12:
        return false;
    L8:
        if (r22.f3979w != null) goto L10;
        return true;
    L10:
        if (B(r22.f3982z) == false) goto L12;
        return true;
    }

    public static boolean C(l r32) {
        if (r32 != null) goto L5;
        return true;
    L5:
        z r12 = r32.f3979w;
        if (r32.equals(r12.f4032q) == true) goto L8;
    L10:
        return false;
    L8:
        if (C(r12.f4031p) == false) goto L10;
        return true;
    }

    public static void Q(l r32) {
        if (Log.isLoggable("FragmentManager", 2) == false) goto L6;
        Log.v("FragmentManager", "show: " + r32);
    L6:
        if (r32.f3949D == false) goto L9;
        r32.f3949D = false;
        r32.M = !r32.M;
        return;
    }

    public final void D(int r42, boolean r52) {
        if (this.f4029n == null) goto L5;
    L9:
        if (r52 == false) goto L11;
    L13:
        this.f4028m = r42;
        O r43 = this.f4020c;
        Iterator r53 = ((ArrayList) r43.f318b).iterator();
    L14:
        boolean r02 = r53.hasNext();
        HashMap r12 = (HashMap) r43.f319c;
        if (r02 == false) goto L19;
        E r03 = (E) r12.get(((l) r53.next()).f3966e);
        if (r03 == null) goto L14;
        r03.j();
        goto L14
    L19:
        Iterator r54 = r12.values().iterator();
    L21:
        if (r54.hasNext() == false) goto L30;
        E r04 = (E) r54.next();
        if (r04 == null) goto L21;
        r04.j();
        l r13 = r04.f3871c;
        if (r13.f3973q == false) goto L21;
        if (r13.f3978v > 0) goto L21;
        r43.F(r04);
        goto L21
    L30:
        R();
        if (this.f4039x == false) goto L52;
        o r44 = this.f4029n;
        if (r44 != null) goto L35;
        return;
    L35:
        if (this.f4028m != 7) goto L54;
        r44.f3986A.invalidateOptionsMenu();
        this.f4039x = false;
        return;
    L54:
        return;
    L52:
        return;
    L11:
        if (r42 != this.f4028m) goto L13;
        return;
    L5:
        if (r42 == (-1)) goto L9;
        throw new IllegalStateException("No activity");
    }

    public final void E() {
        if (this.f4029n != null) goto L5;
        return;
    L5:
        this.f4040y = false;
        this.f4041z = false;
        this.f4016F.g = false;
        Iterator r02 = this.f4020c.t().iterator();
    L7:
        if (r02.hasNext() == false) goto L11;
        l r12 = (l) r02.next();
        if (r12 == null) goto L7;
        r12.f3981y.E();
        goto L7
    }

    public final boolean F() {
        s(false);
        r(true);
        l r22 = this.f4032q;
        if (r22 != null) goto L5;
    L7:
        boolean r23 = G(this.f4013C, this.f4014D, -1, 0);
        if (r23 == false) goto L15;
        this.f4019b = true;
        I(this.f4013C, this.f4014D);     // Catch: Throwable -> L12
        d();
    L12:
        th = move-exception;
        d();
        throw th;
    L15:
        S();
        if (this.f4012B == false) goto L18;
        this.f4012B = false;
        R();
    L18:
        ((HashMap) this.f4020c.f319c).values().removeAll(Collections.singleton(null));
        return r23;
    L5:
        if (r22.l().F() == false) goto L7;
        return true;
    }

    public final boolean G(ArrayList r52, ArrayList r6, int r7, int r8) {
        ArrayList r02 = this.f4021d;
        if (r02 != null) goto L6;
        return false;
    L6:
        if (r7 < 0) goto L8;
    L13:
        if (r7 < 0) goto L33;
        int r03 = r02.size() - 1;
    L15:
        if (r03 < 0) goto L22;
        C0334a r32 = (C0334a) this.f4021d.get(r03);
        if (r7 < 0) goto L21;
        if (r7 == r32.f3898r) goto L22;
    L21:
        r03 = r03 - 1;
    L22:
        if (r03 >= 0) goto L25;
        return false;
    L25:
        if ((r8 & 1) == 0) goto L35;
    L26:
        r03 = r03 - 1;
        if (r03 < 0) goto L35;
        C0334a r82 = (C0334a) this.f4021d.get(r03);
        if (r7 < 0) goto L35;
        if (r7 == r82.f3898r) goto L26;
    L35:
        if (r03 != (this.f4021d.size() - 1)) goto L37;
        return false;
    L37:
        int r72 = this.f4021d.size() - 1;
    L38:
        if (r72 <= r03) goto L40;
        r52.add(this.f4021d.remove(r72));
        r6.add(Boolean.TRUE);
        r72 = r72 - 1;
    L40:
        return true;
    L33:
        r03 = -1;
        goto L35
    L8:
        if ((r8 & 1) != 0) goto L13;
        int r73 = r02.size() - 1;
        if (r73 >= 0) goto L12;
        return false;
    L12:
        r52.add(this.f4021d.remove(r73));
        r6.add(Boolean.TRUE);
        goto L40
    }

    public final void H(l r52) {
        if (Log.isLoggable("FragmentManager", 2) == false) goto L6;
        Log.v("FragmentManager", "remove: " + r52 + " nesting=" + r52.f3978v);
    L6:
        if (r52.f3978v <= 0) goto L8;
        boolean r02 = true;
    L10:
        if (r52.f3950E == false) goto L12;
        if (r02 == false) goto L12;
        return;
    L12:
        O r03 = this.f4020c;
        ArrayList r32 = (ArrayList) r03.f318b;
        monitor-enter(r32);
        ((ArrayList) r03.f318b).remove(r52);     // Catch: Throwable -> L21
        monitor-exit(r32);     // Catch: Throwable -> L21
        r52.f3972p = false;
        if (A(r52) == false) goto L19;
        this.f4039x = true;
    L19:
        r52.f3973q = true;
        P(r52);
        return;
    L21:
        th = move-exception;
        throw th;
    L8:
        r02 = false;
        goto L10
    }

    public final void I(ArrayList r52, ArrayList r6) {
        if (r52.isEmpty() == false) goto L6;
        return;
    L6:
        if (r52.size() != r6.size()) goto L27;
        int r02 = r52.size();
        int r12 = 0;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L23;
        if (((C0334a) r52.get(r12)).f3895o == true) goto L22;
        if (r22 == r12) goto L13;
        t(r52, r6, r22, r12);
    L13:
        r22 = r12 + 1;
        if (((Boolean) r6.get(r12)).booleanValue() == false) goto L21;
    L15:
        if (r22 >= r02) goto L21;
        if (((Boolean) r6.get(r22)).booleanValue() == false) goto L21;
        if (((C0334a) r52.get(r22)).f3895o == true) goto L21;
        r22 = r22 + 1;
    L21:
        t(r52, r6, r12, r22);
        r12 = r22 - 1;
    L22:
        r12 = r12 + 1;
        goto L8
    L23:
        if (r22 == r02) goto L34;
        t(r52, r6, r22, r02);
        return;
    L34:
        return;
    L27:
        throw new IllegalStateException("Internal error with the back stack records");
    }

    public final void J(Parcelable r19) {
        if (r19 != null) goto L5;
        return;
    L5:
        A r12 = (A) r19;
        if (r12.f3842a != null) goto L8;
        return;
    L8:
        O r22 = this.f4020c;
        ((HashMap) r22.f319c).clear();
        Iterator r32 = r12.f3842a.iterator();
    L9:
        boolean r42 = r32.hasNext();
        int r52 = 2;
        I.v r6 = this.f4026k;
        if (r42 == false) goto L24;
        D r14 = (D) r32.next();
        if (r14 == null) goto L9;
        l r43 = (l) this.f4016F.f3851b.get(r14.f3857b);
        if (r43 != null) goto L16;
        E r9 = new E(this.f4026k, this.f4020c, this.f4029n.f3988x.getClassLoader(), x(), r14);
    L20:
        l r44 = r9.f3871c;
        r44.f3979w = this;
        if (Log.isLoggable("FragmentManager", 2) == false) goto L23;
        Log.v("FragmentManager", "restoreSaveState: active (" + r44.f3966e + "): " + r44);
    L23:
        r9.l(this.f4029n.f3988x.getClassLoader());
        r22.E(r9);
        r9.f3873e = this.f4028m;
        goto L9
    L16:
        if (Log.isLoggable("FragmentManager", 2) == false) goto L18;
        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + r43);
    L18:
        r9 = new E(r6, r22, r43, r14);
        goto L20
    L24:
        B r33 = this.f4016F;
        r33.getClass();
        Iterator r34 = new ArrayList(r33.f3851b.values()).iterator();
    L26:
        if (r34.hasNext() == false) goto L36;
        l r45 = (l) r34.next();
        if (((HashMap) r22.f319c).get(r45.f3966e) == null) goto L30;
        boolean r92 = true;
    L31:
        if (r92 == true) goto L26;
        if (Log.isLoggable("FragmentManager", 2) == false) goto L35;
        Log.v("FragmentManager", "Discarding retained Fragment " + r45 + " that was not found in the set of active Fragments " + r12.f3842a);
    L35:
        this.f4016F.c(r45);
        r45.f3979w = this;
        E r93 = new E(r6, r22, r45);
        r93.f3873e = 1;
        r93.j();
        r45.f3973q = true;
        r93.j();
        goto L26
    L30:
        r92 = false;
        goto L31
    L36:
        ArrayList r35 = r12.f3843b;
        ((ArrayList) r22.f318b).clear();
        if (r35 == null) goto L49;
        Iterator r36 = r35.iterator();
    L40:
        if (r36.hasNext() == false) goto L49;
        String r46 = (String) r36.next();
        l r62 = r22.p(r46);
        if (r62 == null) goto L48;
        if (Log.isLoggable("FragmentManager", 2) == false) goto L46;
        Log.v("FragmentManager", "restoreSaveState: added (" + r46 + "): " + r62);
    L46:
        r22.f(r62);
        goto L40
    L48:
        throw new IllegalStateException(f5.f.s("No instantiated fragment for (", r46, ")"));
    L49:
        l r47 = null;
        if (r12.f3844c == null) goto L71;
        this.f4021d = new ArrayList(r12.f3844c.length);
        int r37 = 0;
    L52:
        C0335b[] r63 = r12.f3844c;
        if (r37 >= r63.length) goto L70;
        C0335b r64 = r63[r37];
        r64.getClass();
        C0334a r11 = new C0334a(this);
        int r122 = 0;
        int r13 = 0;
    L55:
        int[] r142 = r64.f3899a;
        if (r122 >= r142.length) goto L65;
        F r15 = new F();
        int r16 = r122 + 1;
        r15.f3874a = r142[r122];
        if (Log.isLoggable("FragmentManager", r52) == false) goto L60;
        Log.v("FragmentManager", "Instantiate " + r11 + " op #" + r13 + " base fragment #" + r142[r16]);
    L60:
        String r53 = (String) r64.f3900b.get(r13);
        if (r53 == null) goto L63;
        r15.f3875b = r22.p(r53);
    L64:
        r15.g = EnumC0699o.values()[r64.f3901c[r13]];
        r15.f3880h = EnumC0699o.values()[r64.f3902d[r13]];
        int r94 = r142[r16];
        r15.f3876c = r94;
        int r54 = r142[r122 + 2];
        r15.f3877d = r54;
        int r17 = r122 + 4;
        int r48 = r142[r122 + 3];
        r15.f3878e = r48;
        r122 = r122 + 5;
        int r143 = r142[r17];
        r15.f3879f = r143;
        r11.f3884b = r94;
        r11.f3885c = r54;
        r11.f3886d = r48;
        r11.f3887e = r143;
        r11.b(r15);
        r13 = r13 + 1;
        r47 = null;
        r52 = 2;
        goto L55
    L63:
        r15.f3875b = r47;
        goto L64
    L65:
        r11.f3888f = r64.f3903e;
        r11.f3889h = r64.f3904f;
        r11.f3898r = r64.f3905l;
        r11.g = true;
        r11.f3890i = r64.f3906m;
        r11.j = r64.f3907n;
        r11.f3891k = r64.f3908o;
        r11.f3892l = r64.f3909p;
        r11.f3893m = r64.f3910q;
        r11.f3894n = r64.f3911r;
        r11.f3895o = r64.f3912s;
        r11.c(1);
        if (Log.isLoggable("FragmentManager", 2) == false) goto L69;
        StringBuilder r55 = f5.f.u("restoreAllState: back stack #", r37, " (index ");
        r55.append(r11.f3898r);
        r55.append("): ");
        r55.append(r11);
        Log.v("FragmentManager", r55.toString());
        PrintWriter r65 = new PrintWriter(new H());
        r11.f("  ", r65, false);
        r65.close();
    L69:
        this.f4021d.add(r11);
        r37 = r37 + 1;
        r52 = 2;
        r47 = null;
        goto L52
    L70:
        int r95 = 0;
    L72:
        this.f4025i.set(r12.f3845d);
        String r38 = r12.f3846e;
        if (r38 == null) goto L75;
        l r23 = r22.p(r38);
        this.f4032q = r23;
        m(r23);
    L75:
        ArrayList r24 = r12.f3847f;
        if (r24 != null) goto L78;
    L80:
        this.f4038w = new ArrayDeque(r12.f3849m);
        return;
    L78:
        if (r95 >= r24.size()) goto L80;
        Bundle r39 = (Bundle) r12.f3848l.get(r95);
        r39.setClassLoader(this.f4029n.f3988x.getClassLoader());
        this.j.put(r24.get(r95), r39);
        r95 = r95 + 1;
        goto L78
    L71:
        r95 = 0;
        this.f4021d = null;
        goto L72
    }

    public final A K() {
        Iterator r02 = e().iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        C0338e r12 = (C0338e) r02.next();
        if (r12.f3917e == false) goto L4;
        r12.f3917e = false;
        r12.b();
        goto L4
    L8:
        Iterator r03 = e().iterator();
    L10:
        if (r03.hasNext() == false) goto L12;
        ((C0338e) r03.next()).c();
        goto L10
    L12:
        s(true);
        this.f4040y = true;
        this.f4016F.g = true;
        O r04 = this.f4020c;
        r04.getClass();
        HashMap r05 = (HashMap) r04.f319c;
        ArrayList r13 = new ArrayList(r05.size());
        Iterator r06 = r05.values().iterator();
    L13:
        int r32 = 0;
        Bundle r52 = null;
        if (r06.hasNext() == false) goto L55;
        E r22 = (E) r06.next();
        if (r22 == null) goto L13;
        l r7 = r22.f3871c;
        D r6 = new D(r7);
        if (r7.f3962a > (-1)) goto L20;
    L50:
        r6.f3868r = r7.f3963b;
    L51:
        r13.add(r6);
        if (Log.isLoggable("FragmentManager", 2) == false) goto L13;
        Log.v("FragmentManager", "Saved state of " + r7 + ": " + r6.f3868r);
        goto L13
    L20:
        if (r6.f3868r != null) goto L50;
        Bundle r8 = new Bundle();
        r7.w(r8);
        r7.f3960R.m(r8);
        A r9 = r7.f3981y.K();
        if (r9 == null) goto L24;
        r8.putParcelable("android:support:fragments", r9);
    L24:
        r22.f3869a.D(false);
        if (r8.isEmpty() == true) goto L29;
        r52 = r8;
    L29:
        if (r7.f3964c == null) goto L34;
        if (r52 != null) goto L32;
        r52 = new Bundle();
    L32:
        r52.putSparseParcelableArray("android:view_state", r7.f3964c);
    L34:
        if (r7.f3965d == null) goto L39;
        if (r52 != null) goto L37;
        r52 = new Bundle();
    L37:
        r52.putBundle("android:view_registry_state", r7.f3965d);
    L39:
        if (r7.f3956K == true) goto L43;
        if (r52 != null) goto L42;
        r52 = new Bundle();
    L42:
        r52.putBoolean("android:user_visible_hint", r7.f3956K);
    L43:
        r6.f3868r = r52;
        if (r7.f3969m == null) goto L51;
        if (r52 != null) goto L47;
        r6.f3868r = new Bundle();
    L47:
        r6.f3868r.putString("android:target_state", r7.f3969m);
        int r23 = r7.f3970n;
        if (r23 == 0) goto L51;
        r6.f3868r.putInt("android:target_req_state", r23);
        goto L51
    L55:
        if (r13.isEmpty() == true) goto L57;
        O r07 = this.f4020c;
        ArrayList r24 = (ArrayList) r07.f318b;
        monitor-enter(r24);
    L66:
        th = move-exception;
        throw th;
    L63:
        if (((ArrayList) r07.f318b).isEmpty() == false) goto L68;
        monitor-exit(r24);     // Catch: Throwable -> L66
        ArrayList r62 = null;
    L75:
        ArrayList r08 = this.f4021d;
        if (r08 == null) goto L85;
        int r09 = r08.size();
        if (r09 <= 0) goto L85;
        C0335b[] r25 = new C0335b[r09];
    L80:
        if (r32 >= r09) goto L86;
        r25[r32] = new C0335b((C0334a) this.f4021d.get(r32));
        if (Log.isLoggable("FragmentManager", 2) == false) goto L84;
        StringBuilder r82 = f5.f.u("saveAllState: adding back stack #", r32, ": ");
        r82.append(this.f4021d.get(r32));
        Log.v("FragmentManager", r82.toString());
    L84:
        r32 = r32 + 1;
    L86:
        A r010 = new A();
        r010.f3846e = null;
        ArrayList r33 = new ArrayList();
        r010.f3847f = r33;
        ArrayList r42 = new ArrayList();
        r010.f3848l = r42;
        r010.f3842a = r13;
        r010.f3843b = r62;
        r010.f3844c = r25;
        r010.f3845d = this.f4025i.get();
        l r14 = this.f4032q;
        if (r14 == null) goto L89;
        r010.f3846e = r14.f3966e;
    L89:
        r33.addAll(this.j.keySet());
        r42.addAll(this.j.values());
        r010.f3849m = new ArrayList(this.f4038w);
        return r010;
    L85:
        r25 = null;
        goto L86
    L68:
        r62 = new ArrayList(((ArrayList) r07.f318b).size());     // Catch: Throwable -> L66
        Iterator r011 = ((ArrayList) r07.f318b).iterator();     // Catch: Throwable -> L66
    L70:
        if (r011.hasNext() == false) goto L74;
        l r72 = (l) r011.next();     // Catch: Throwable -> L66
        r62.add(r72.f3966e);     // Catch: Throwable -> L66
        if (Log.isLoggable("FragmentManager", 2) == false) goto L70;
        Log.v("FragmentManager", "saveAllState: adding fragment (" + r72.f3966e + "): " + r72);     // Catch: Throwable -> L66
        goto L70
    L74:
        monitor-exit(r24);     // Catch: Throwable -> L66
        goto L75
    L57:
        if (Log.isLoggable("FragmentManager", 2) == false) goto L59;
        Log.v("FragmentManager", "saveAllState: no fragments!");
    L59:
        return null;
    }

    public final void L() {
        ArrayList r02 = this.f4018a;
        monitor-enter(r02);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.f4018a.size() != 1) goto L9;
        this.f4029n.f3989y.removeCallbacks(this.f4017G);     // Catch: Throwable -> L7
        this.f4029n.f3989y.post(this.f4017G);     // Catch: Throwable -> L7
        S();     // Catch: Throwable -> L7
    L9:
        monitor-exit(r02);     // Catch: Throwable -> L7
    }

    public final void M(l r22, boolean r32) {
        ViewGroup r23 = w(r22);
        if (r23 != null) goto L5;
        return;
    L5:
        if ((r23 instanceof q) == false) goto L9;
        ((q) r23).setDrawDisappearingViewsLast(!r32);
        return;
    }

    public final void N(l r32, EnumC0699o r42) {
        if (r32.equals(this.f4020c.p(r32.f3966e)) == false) goto L11;
        if (r32.f3980x != null) goto L7;
    L8:
        r32.f3957O = r42;
        return;
    L7:
        if (r32.f3979w == this) goto L8;
    L11:
        throw new IllegalArgumentException("Fragment " + r32 + " is not an active fragment of FragmentManager " + this);
    }

    public final void O(l r42) {
        if (r42 != null) goto L4;
    L12:
        l r02 = this.f4032q;
        this.f4032q = r42;
        m(r02);
        m(this.f4032q);
        return;
    L4:
        if (r42.equals(this.f4020c.p(r42.f3966e)) == false) goto L11;
        if (r42.f3980x == null) goto L12;
        if (r42.f3979w == this) goto L12;
    L11:
        throw new IllegalArgumentException("Fragment " + r42 + " is not an active fragment of FragmentManager " + this);
    }

    public final void P(l r6) {
        ViewGroup r02 = w(r6);
        if (r02 == null) goto L33;
        k r12 = r6.L;
        boolean r22 = false;
        if (r12 != null) goto L7;
        int r32 = 0;
    L8:
        if (r12 != null) goto L10;
        int r42 = 0;
    L11:
        int r43 = r42 + r32;
        if (r12 != null) goto L14;
        int r33 = 0;
    L15:
        int r34 = r33 + r43;
        if (r12 != null) goto L18;
        int r13 = 0;
    L20:
        if ((r13 + r34) > 0) goto L22;
        return;
    L22:
        if (r02.getTag(R.id.visible_removing_fragment_view_tag) != null) goto L24;
        r02.setTag(R.id.visible_removing_fragment_view_tag, r6);
    L24:
        l r03 = (l) r02.getTag(R.id.visible_removing_fragment_view_tag);
        k r62 = r6.L;
        if (r62 == null) goto L29;
        r22 = r62.f3937a;
    L29:
        if (r03.L == null) goto L35;
        r03.k().f3937a = r22;
        return;
    L35:
        return;
    L18:
        r13 = r12.f3941e;
        goto L20
    L14:
        r33 = r12.f3940d;
        goto L15
    L10:
        r42 = r12.f3939c;
        goto L11
    L7:
        r32 = r12.f3938b;
        goto L8
    }

    public final void R() {
        Iterator r02 = this.f4020c.r().iterator();
    L4:
        if (r02.hasNext() == false) goto L11;
        E r12 = (E) r02.next();
        l r22 = r12.f3871c;
        if (r22.f3955J == false) goto L4;
        if (this.f4019b == true) goto L9;
        r22.f3955J = false;
        r12.j();
        goto L4
    L9:
        this.f4012B = true;
        goto L4
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [B5.a, kotlin.jvm.internal.j] */
    /* JADX WARN: Type inference failed for: r1v10, types: [B5.a, kotlin.jvm.internal.j] */
    public final void S() {
        ArrayList r02 = this.f4018a;
        monitor-enter(r02);
        boolean r22 = true;
        if (this.f4018a.isEmpty() == true) goto L13;
        s r12 = this.f4024h;     // Catch: Throwable -> L11
        r12.f9631a = true;     // Catch: Throwable -> L11
        ?? r13 = r12.f9633c;     // Catch: Throwable -> L11
        if (r13 == 0) goto L9;
        r13.invoke();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r02);     // Catch: Throwable -> L11
        return;
    L13:
        monitor-exit(r02);     // Catch: Throwable -> L11
        s r03 = this.f4024h;
        ArrayList r14 = this.f4021d;
        if (r14 == null) goto L17;
        int r15 = r14.size();
    L18:
        if (r15 > 0) goto L20;
    L22:
        r22 = false;
    L23:
        r03.f9631a = r22;
        ?? r04 = r03.f9633c;
        if (r04 == 0) goto L30;
        r04.invoke();
        return;
    L30:
        return;
    L20:
        if (C(this.f4031p) == false) goto L22;
    L17:
        r15 = 0;
    L11:
        th = move-exception;
        throw th;
    }

    public final E a(l r42) {
        if (Log.isLoggable("FragmentManager", 2) == false) goto L5;
        Log.v("FragmentManager", "add: " + r42);
    L5:
        E r02 = f(r42);
        r42.f3979w = this;
        O r12 = this.f4020c;
        r12.E(r02);
        if (r42.f3950E == true) goto L10;
        r12.f(r42);
        r42.f3973q = false;
        r42.M = false;
        if (A(r42) == false) goto L10;
        this.f4039x = true;
    L10:
        return r02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(o r42, AbstractC0552a r52, l r6) {
        if (this.f4029n != null) goto L44;
        this.f4029n = r42;
        this.f4030o = r52;
        this.f4031p = r6;
        CopyOnWriteArrayList r53 = this.f4027l;
        if (r6 == 0) goto L8;
        r53.add(new u(r6));
    L11:
        if (this.f4031p == null) goto L14;
        S();
    L14:
        if ((r42 instanceof InterfaceC0742H) == false) goto L20;
        C0741G r54 = r42.f3986A.a();
        this.g = r54;
        if (r6 == 0) goto L18;
        o r02 = r6;
    L19:
        r54.a(r02, this.f4024h);
        goto L20
    L18:
        r02 = r42;
    L20:
        boolean r55 = false;
        if (r6 == 0) goto L27;
        B r43 = r6.f3979w.f4016F;
        HashMap r03 = r43.f3852c;
        B r12 = (B) r03.get(r6.f3966e);
        if (r12 != null) goto L25;
        r12 = new B(r43.f3854e);
        r03.put(r6.f3966e, r12);
    L25:
        this.f4016F = r12;
    L30:
        B r44 = this.f4016F;
        if (this.f4040y == false) goto L33;
    L34:
        r55 = true;
    L35:
        r44.g = r55;
        this.f4020c.f320d = r44;
        o r45 = this.f4029n;
        if ((r45 instanceof f.i) == false) goto L45;
        p r46 = r45.f3986A;
        if (r6 == 0) goto L40;
        String r56 = S0.r.u(new StringBuilder(), r6.f3966e, ":");
    L41:
        String r57 = f5.f.r("FragmentManager:", r56);
        String r62 = S0.r.q(r57, "StartActivityForResult");
        v r04 = new v(4);
        x2.i r13 = new x2.i(this, 6);
        C0755k r47 = r46.f9605n;
        this.f4035t = r47.c(r62, r04, r13);
        this.f4036u = r47.c(S0.r.q(r57, "StartIntentSenderForResult"), new v(0), new C.y(this, 5));
        this.f4037v = r47.c(S0.r.q(r57, "RequestPermissions"), new v(2), new C2.f(this, 4));
        return;
    L40:
        r56 = "";
        goto L41
    L45:
        return;
    L33:
        if (this.f4041z == false) goto L35;
    L27:
        if ((r42 instanceof b0) == false) goto L29;
        this.f4016F = (B) new x2.i(r42.f3986A.g(), B.f3850h).A(B.class);
        goto L30
    L29:
        this.f4016F = new B(false);
        goto L30
    L8:
        if ((r42 instanceof C) == false) goto L11;
        r53.add(r42);
        goto L11
    L44:
        throw new IllegalStateException("Already attached");
    }

    public final void c(l r52) {
        if (Log.isLoggable("FragmentManager", 2) == false) goto L6;
        Log.v("FragmentManager", "attach: " + r52);
    L6:
        if (r52.f3950E == false) goto L16;
        r52.f3950E = false;
        if (r52.f3972p == true) goto L17;
        this.f4020c.f(r52);
        if (Log.isLoggable("FragmentManager", 2) == false) goto L13;
        Log.v("FragmentManager", "add from attach: " + r52);
    L13:
        if (A(r52) == false) goto L18;
        this.f4039x = true;
        return;
    L18:
        return;
    L17:
        return;
    }

    public final void d() {
        this.f4019b = false;
        this.f4014D.clear();
        this.f4013C.clear();
    }

    public final HashSet e() {
        HashSet r02 = new HashSet();
        Iterator r12 = this.f4020c.r().iterator();
    L4:
        if (r12.hasNext() == false) goto L8;
        ViewGroup r22 = ((E) r12.next()).f3871c.f3954I;
        if (r22 == null) goto L4;
        r02.add(C0338e.d(r22, y()));
        goto L4
    L8:
        return r02;
    }

    public final E f(l r42) {
        String r02 = r42.f3966e;
        O r12 = this.f4020c;
        E r03 = (E) ((HashMap) r12.f319c).get(r02);
        if (r03 == null) goto L5;
        return r03;
    L5:
        E r04 = new E(this.f4026k, r12, r42);
        r04.l(this.f4029n.f3988x.getClassLoader());
        r04.f3873e = this.f4028m;
        return r04;
    }

    public final void g(l r52) {
        if (Log.isLoggable("FragmentManager", 2) == false) goto L6;
        Log.v("FragmentManager", "detach: " + r52);
    L6:
        if (r52.f3950E == true) goto L23;
        r52.f3950E = true;
        if (r52.f3972p == true) goto L10;
        return;
    L10:
        if (Log.isLoggable("FragmentManager", 2) == false) goto L12;
        Log.v("FragmentManager", "remove from detach: " + r52);
    L12:
        O r02 = this.f4020c;
        ArrayList r12 = (ArrayList) r02.f318b;
        monitor-enter(r12);
        ((ArrayList) r02.f318b).remove(r52);     // Catch: Throwable -> L20
        monitor-exit(r12);     // Catch: Throwable -> L20
        r52.f3972p = false;
        if (A(r52) == false) goto L19;
        this.f4039x = true;
    L19:
        P(r52);
        return;
    L20:
        th = move-exception;
        throw th;
    }

    public final boolean h() {
        if (this.f4028m >= 1) goto L5;
        return false;
    L5:
        Iterator r02 = this.f4020c.t().iterator();
    L7:
        if (r02.hasNext() == false) goto L16;
        l r32 = (l) r02.next();
        if (r32 == null) goto L7;
        if (r32.f3949D == true) goto L13;
        boolean r33 = r32.f3981y.h();
    L14:
        if (r33 == false) goto L7;
        return true;
    L13:
        r33 = false;
        goto L14
    L16:
        return false;
    }

    public final boolean i() {
        int r12 = 0;
        if (this.f4028m >= 1) goto L5;
        return false;
    L5:
        Iterator r02 = this.f4020c.t().iterator();
        ArrayList r32 = null;
        boolean r42 = false;
    L7:
        if (r02.hasNext() == false) goto L21;
        l r52 = (l) r02.next();
        if (r52 == null) goto L7;
        if (B(r52) == false) goto L7;
        if (r52.f3949D == true) goto L15;
        boolean r6 = r52.f3981y.i();
    L16:
        if (r6 == false) goto L7;
        if (r32 != null) goto L19;
        r32 = new ArrayList();
    L19:
        r32.add(r52);
        r42 = true;
        goto L7
    L15:
        r6 = false;
        goto L16
    L21:
        if (this.f4022e != null) goto L23;
    L30:
        this.f4022e = r32;
        return r42;
    L23:
        if (r12 >= this.f4022e.size()) goto L30;
        l r03 = (l) this.f4022e.get(r12);
        if (r32 != null) goto L27;
    L28:
        r03.getClass();
    L29:
        r12 = r12 + 1;
        goto L23
    L27:
        if (r32.contains(r03) == true) goto L29;
        goto L28
    }

    public final void j() {
        this.f4011A = true;
        s(true);
        Iterator r02 = e().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((C0338e) r02.next()).c();
        goto L4
    L6:
        o(-1);
        this.f4029n = null;
        this.f4030o = null;
        this.f4031p = null;
        if (this.g == null) goto L13;
        Iterator r12 = this.f4024h.f9632b.iterator();
    L10:
        if (r12.hasNext() == false) goto L12;
        ((InterfaceC0747c) r12.next()).cancel();
        goto L10
    L12:
        this.g = null;
    L13:
        f.h r03 = this.f4035t;
        if (r03 == null) goto L19;
        r03.b();
        this.f4036u.b();
        this.f4037v.b();
        return;
    }

    public final boolean k() {
        if (this.f4028m >= 1) goto L5;
        return false;
    L5:
        Iterator r02 = this.f4020c.t().iterator();
    L7:
        if (r02.hasNext() == false) goto L16;
        l r32 = (l) r02.next();
        if (r32 == null) goto L7;
        if (r32.f3949D == true) goto L13;
        boolean r33 = r32.f3981y.k();
    L14:
        if (r33 == false) goto L7;
        return true;
    L13:
        r33 = false;
        goto L14
    L16:
        return false;
    }

    public final void l() {
        if (this.f4028m >= 1) goto L5;
        return;
    L5:
        Iterator r02 = this.f4020c.t().iterator();
    L7:
        if (r02.hasNext() == false) goto L13;
        l r12 = (l) r02.next();
        if (r12 == null) goto L7;
        if (r12.f3949D == true) goto L7;
        r12.f3981y.l();
        goto L7
    }

    public final void m(l r32) {
        if (r32 == null) goto L11;
        String r02 = r32.f3966e;
        if (r32.equals(this.f4020c.p(r02)) == false) goto L12;
        r32.f3979w.getClass();
        boolean r03 = C(r32);
        Boolean r12 = r32.f3971o;
        if (r12 != null) goto L8;
    L9:
        r32.f3971o = Boolean.valueOf(r03);
        z r33 = r32.f3981y;
        r33.S();
        r33.m(r33.f4032q);
        return;
    L8:
        if (r12.booleanValue() != r03) goto L9;
        return;
    L12:
        return;
    }

    public final boolean n() {
        boolean r12 = false;
        if (this.f4028m >= 1) goto L5;
        return false;
    L5:
        Iterator r02 = this.f4020c.t().iterator();
    L7:
        if (r02.hasNext() == false) goto L18;
        l r32 = (l) r02.next();
        if (r32 == null) goto L7;
        if (B(r32) == false) goto L7;
        if (r32.f3949D == true) goto L15;
        boolean r33 = r32.f3981y.n();
    L16:
        if (r33 == false) goto L7;
        r12 = true;
        goto L7
    L15:
        r33 = false;
        goto L16
    L18:
        return r12;
    }

    public final void o(int r52) {
        this.f4019b = true;     // Catch: Throwable -> L14
        Iterator r22 = ((HashMap) this.f4020c.f319c).values().iterator();     // Catch: Throwable -> L14
    L5:
        if (r22.hasNext() == false) goto L9;
        E r32 = (E) r22.next();     // Catch: Throwable -> L14
        if (r32 == null) goto L5;
        r32.f3873e = r52;     // Catch: Throwable -> L14
        goto L5
    L9:
        D(r52, false);     // Catch: Throwable -> L14
        Iterator r53 = e().iterator();     // Catch: Throwable -> L14
    L10:
        if (r53.hasNext() == false) goto L16;
        ((C0338e) r53.next()).c();     // Catch: Throwable -> L14
        goto L10
    L16:
        this.f4019b = false;
        s(true);
        return;
    L14:
        th = move-exception;
        this.f4019b = false;
        throw th;
    }

    public final void p(String r6, FileDescriptor r7, PrintWriter r8, String[] r9) {
        String r02 = S0.r.q(r6, "    ");
        O r12 = this.f4020c;
        r12.getClass();
        String r22 = r6 + "    ";
        HashMap r32 = (HashMap) r12.f319c;
        if (r32.isEmpty() == true) goto L11;
        r8.print(r6);
        r8.println("Active Fragments:");
        Iterator r33 = r32.values().iterator();
    L6:
        if (r33.hasNext() == false) goto L11;
        E r42 = (E) r33.next();
        r8.print(r6);
        if (r42 != null) goto L9;
        r8.println("null");
        goto L6
    L9:
        l r43 = r42.f3871c;
        r8.println(r43);
        r43.j(r22, r7, r8, r9);
    L11:
        ArrayList r72 = (ArrayList) r12.f318b;
        int r92 = r72.size();
        int r13 = 0;
        if (r92 <= 0) goto L16;
        r8.print(r6);
        r8.println("Added Fragments:");
        int r23 = 0;
    L14:
        if (r23 >= r92) goto L16;
        l r34 = (l) r72.get(r23);
        r8.print(r6);
        r8.print("  #");
        r8.print(r23);
        r8.print(": ");
        r8.println(r34.toString());
        r23 = r23 + 1;
    L16:
        ArrayList r73 = this.f4022e;
        if (r73 == null) goto L23;
        int r74 = r73.size();
        if (r74 <= 0) goto L23;
        r8.print(r6);
        r8.println("Fragments Created Menus:");
        int r93 = 0;
    L21:
        if (r93 >= r74) goto L23;
        l r24 = (l) this.f4022e.get(r93);
        r8.print(r6);
        r8.print("  #");
        r8.print(r93);
        r8.print(": ");
        r8.println(r24.toString());
        r93 = r93 + 1;
    L23:
        ArrayList r75 = this.f4021d;
        if (r75 == null) goto L30;
        int r76 = r75.size();
        if (r76 <= 0) goto L30;
        r8.print(r6);
        r8.println("Back Stack:");
        int r94 = 0;
    L28:
        if (r94 >= r76) goto L30;
        C0334a r25 = (C0334a) this.f4021d.get(r94);
        r8.print(r6);
        r8.print("  #");
        r8.print(r94);
        r8.print(": ");
        r8.println(r25.toString());
        r25.f(r02, r8, true);
        r94 = r94 + 1;
    L30:
        r8.print(r6);
        r8.println("Back Stack Index: " + this.f4025i.get());
        ArrayList r77 = this.f4018a;
        monitor-enter(r77);
        int r95 = this.f4018a.size();     // Catch: Throwable -> L37
        if (r95 <= 0) goto L39;
        r8.print(r6);     // Catch: Throwable -> L37
        r8.println("Pending Actions:");     // Catch: Throwable -> L37
    L35:
        if (r13 >= r95) goto L39;
        Object r03 = (x) this.f4018a.get(r13);     // Catch: Throwable -> L37
        r8.print(r6);     // Catch: Throwable -> L37
        r8.print("  #");     // Catch: Throwable -> L37
        r8.print(r13);     // Catch: Throwable -> L37
        r8.print(": ");     // Catch: Throwable -> L37
        r8.println(r03);     // Catch: Throwable -> L37
        r13 = r13 + 1;     // Catch: Throwable -> L37
    L39:
        monitor-exit(r77);     // Catch: Throwable -> L37
        r8.print(r6);
        r8.println("FragmentManager misc state:");
        r8.print(r6);
        r8.print("  mHost=");
        r8.println(this.f4029n);
        r8.print(r6);
        r8.print("  mContainer=");
        r8.println(this.f4030o);
        if (this.f4031p == null) goto L43;
        r8.print(r6);
        r8.print("  mParent=");
        r8.println(this.f4031p);
    L43:
        r8.print(r6);
        r8.print("  mCurState=");
        r8.print(this.f4028m);
        r8.print(" mStateSaved=");
        r8.print(this.f4040y);
        r8.print(" mStopped=");
        r8.print(this.f4041z);
        r8.print(" mDestroyed=");
        r8.println(this.f4011A);
        if (this.f4039x == false) goto L61;
        r8.print(r6);
        r8.print("  mNeedMenuInvalidate=");
        r8.println(this.f4039x);
        return;
    L61:
        return;
    L37:
        th = move-exception;
        throw th;
    }

    public final void q(x r32, boolean r42) {
        if (r42 == false) goto L4;
    L18:
        ArrayList r02 = this.f4018a;
        monitor-enter(r02);
    L25:
        th = move-exception;
        throw th;
    L21:
        if (this.f4029n != null) goto L29;
        if (r42 == false) goto L28;
        monitor-exit(r02);     // Catch: Throwable -> L25
        return;
    L28:
        throw new IllegalStateException("Activity has been destroyed");     // Catch: Throwable -> L25
    L29:
        this.f4018a.add(r32);     // Catch: Throwable -> L25
        L();     // Catch: Throwable -> L25
        monitor-exit(r02);     // Catch: Throwable -> L25
        return;
    L4:
        if (this.f4029n != null) goto L12;
        if (this.f4011A == false) goto L10;
        throw new IllegalStateException("FragmentManager has been destroyed");
    L10:
        throw new IllegalStateException("FragmentManager has not been attached to a host.");
    L12:
        if (this.f4040y == true) goto L17;
        if (this.f4041z == false) goto L18;
    L17:
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }

    public final void r(boolean r32) {
        if (this.f4019b == true) goto L30;
        if (this.f4029n != null) goto L13;
        if (this.f4011A == false) goto L11;
        throw new IllegalStateException("FragmentManager has been destroyed");
    L11:
        throw new IllegalStateException("FragmentManager has not been attached to a host.");
    L13:
        if (Looper.myLooper() != this.f4029n.f3989y.getLooper()) goto L28;
        if (r32 == true) goto L23;
        if (this.f4040y == true) goto L21;
        if (this.f4041z == false) goto L23;
    L21:
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    L23:
        if (this.f4013C != null) goto L25;
        this.f4013C = new ArrayList();
        this.f4014D = new ArrayList();
    L25:
        this.f4019b = false;
        return;
    L28:
        throw new IllegalStateException("Must be called from main thread of fragment host");
    L30:
        throw new IllegalStateException("FragmentManager is already executing transactions");
    }

    public final boolean s(boolean r9) {
        r(r9);
        boolean r02 = false;
    L3:
        ArrayList r12 = this.f4013C;
        ArrayList r22 = this.f4014D;
        ArrayList r32 = this.f4018a;
        monitor-enter(r32);
        if (this.f4018a.isEmpty() == false) goto L11;
        monitor-exit(r32);     // Catch: Throwable -> L9
        boolean r6 = false;
    L16:
        if (r6 == false) goto L23;
        r02 = true;
        this.f4019b = true;
        I(this.f4013C, this.f4014D);     // Catch: Throwable -> L20
        d();
    L20:
        th = move-exception;
        d();
        throw th;
    L23:
        S();
        if (this.f4012B == false) goto L26;
        this.f4012B = false;
        R();
    L26:
        ((HashMap) this.f4020c.f319c).values().removeAll(Collections.singleton(null));
        return r02;
    L11:
        int r42 = this.f4018a.size();     // Catch: Throwable -> L9
        int r52 = 0;
        r6 = false;
    L12:
        if (r52 >= r42) goto L14;
        r6 = r6 | ((x) this.f4018a.get(r52)).a(r12, r22);     // Catch: Throwable -> L9
        r52 = r52 + 1;     // Catch: Throwable -> L9
        goto L12
    L14:
        this.f4018a.clear();     // Catch: Throwable -> L9
        this.f4029n.f3989y.removeCallbacks(this.f4017G);     // Catch: Throwable -> L9
        monitor-exit(r32);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public final void t(ArrayList r21, ArrayList r22, int r23, int r24) {
        ArrayList r02 = r21;
        ArrayList r25 = r22;
        boolean r52 = ((C0334a) r02.get(r23)).f3895o;
        ArrayList r6 = this.f4015E;
        if (r6 != null) goto L5;
        this.f4015E = new ArrayList();
    L6:
        ArrayList r62 = this.f4015E;
        O r7 = this.f4020c;
        r62.addAll(r7.t());
        l r63 = this.f4032q;
        int r9 = r23;
        boolean r10 = false;
    L7:
        int r11 = 1;
        if (r9 >= r24) goto L74;
        C0334a r12 = (C0334a) r02.get(r9);
        if (((Boolean) r25.get(r9)).booleanValue() == true) goto L52;
        ArrayList r13 = this.f4015E;
        int r8 = 0;
    L12:
        ArrayList r15 = r12.f3883a;
        if (r8 >= r15.size()) goto L51;
        F r14 = (F) r15.get(r8);
        int r32 = r14.f3874a;
        if (r32 != r11) goto L17;
        O r19 = r7;
        int r03 = r11;
    L49:
        r13.add(r14.f3875b);
    L50:
        r8 = r8 + r03;
        r11 = r03;
        r7 = r19;
        goto L12
    L17:
        if (r32 != 2) goto L19;
        l r33 = r14.f3875b;
        int r112 = r33.f3947B;
        int r26 = r13.size() - 1;
        boolean r17 = false;
    L34:
        if (r26 < 0) goto L44;
        O r192 = r7;
        l r72 = (l) r13.get(r26);
        if (r72.f3947B != r112) goto L43;
        if (r72 != r33) goto L39;
        r17 = true;
        goto L43
    L39:
        if (r72 != r63) goto L41;
        r15.add(r8, new F(9, r72));
        r8 = r8 + 1;
        r63 = null;
    L41:
        F r04 = new F(3, r72);
        r04.f3876c = r14.f3876c;
        r04.f3878e = r14.f3878e;
        r04.f3877d = r14.f3877d;
        r04.f3879f = r14.f3879f;
        r15.add(r8, r04);
        r13.remove(r72);
        r8 = r8 + 1;
        r63 = r63;
    L43:
        r26 = r26 - 1;
        r7 = r192;
        goto L34
    L44:
        r19 = r7;
        r03 = 1;
        if (r17 == false) goto L47;
        r15.remove(r8);
        r8 = r8 - 1;
        goto L50
    L47:
        r14.f3874a = 1;
        r13.add(r33);
        goto L50
    L19:
        if (r32 != 3) goto L21;
    L30:
        r13.remove(r14.f3875b);
        l r34 = r14.f3875b;
        if (r34 == r63) goto L32;
    L28:
        r19 = r7;
        r03 = 1;
        goto L50
    L32:
        r15.add(r8, new F(9, r34));
        r8 = r8 + 1;
        r19 = r7;
        r03 = 1;
        r63 = null;
        goto L50
    L21:
        if (r32 == 6) goto L30;
        if (r32 != 7) goto L25;
        r19 = r7;
        r03 = 1;
        goto L49
    L25:
        if (r32 != 8) goto L28;
        r15.add(r8, new F(9, r63));
        r8 = r8 + 1;
        r63 = r14.f3875b;
        goto L28
    L51:
        O r193 = r7;
    L67:
        if (r10 == false) goto L69;
    L72:
        r10 = true;
    L73:
        r9 = r9 + 1;
        r02 = r21;
        r25 = r22;
        r7 = r193;
        goto L7
    L69:
        if (r12.g == true) goto L72;
        r10 = false;
        goto L73
    L52:
        r193 = r7;
        int r05 = 1;
        ArrayList r27 = this.f4015E;
        ArrayList r35 = r12.f3883a;
        int r73 = r35.size() - 1;
    L53:
        if (r73 < 0) goto L67;
        F r82 = (F) r35.get(r73);
        int r113 = r82.f3874a;
        if (r113 == r05) goto L65;
        if (r113 == 3) goto L63;
        switch(r113) {
            case 6: goto L63;
            case 7: goto L65;
            case 8: goto L62;
            case 9: goto L61;
            case 10: goto L60;
            default: goto L66;
        };
    L60:
        r82.f3880h = r82.g;
        goto L66
    L61:
        r63 = r82.f3875b;
        goto L66
    L62:
        r63 = null;
    L66:
        r73 = r73 - 1;
        r05 = 1;
    L63:
        r27.add(r82.f3875b);
    L65:
        r27.remove(r82.f3875b);
        goto L66
    L74:
        O r194 = r7;
        this.f4015E.clear();
        if (r52 == false) goto L77;
    L91:
        int r06 = r23;
    L93:
        if (r06 >= r24) goto L161;
        C0334a r53 = (C0334a) r21.get(r06);
        if (((Boolean) r22.get(r06)).booleanValue() == false) goto L132;
        r53.c(-1);
        ArrayList r36 = r53.f3883a;
        int r74 = r36.size() - 1;
    L97:
        if (r74 < 0) goto L160;
        F r92 = (F) r36.get(r74);
        l r102 = r92.f3875b;
        if (r102 != null) goto L101;
    L118:
        int r114 = r92.f3874a;
        z r122 = r53.f3896p;
        switch(r114) {
            case 1: goto L130;
            case 2: goto L121;
            case 3: goto L129;
            case 4: goto L128;
            case 5: goto L127;
            case 6: goto L126;
            case 7: goto L125;
            case 8: goto L124;
            case 9: goto L123;
            case 10: goto L122;
            default: goto L121;
        };
    L122:
        r122.N(r102, r92.g);
    L131:
        r74 = r74 - 1;
        goto L97
    L123:
        r122.O(r102);
        goto L131
    L124:
        r122.O(null);
        goto L131
    L125:
        r102.F(r92.f3876c, r92.f3877d, r92.f3878e, r92.f3879f);
        r122.M(r102, true);
        r122.g(r102);
        goto L131
    L126:
        r102.F(r92.f3876c, r92.f3877d, r92.f3878e, r92.f3879f);
        r122.c(r102);
        goto L131
    L127:
        r102.F(r92.f3876c, r92.f3877d, r92.f3878e, r92.f3879f);
        r122.M(r102, true);
        r122.z(r102);
        goto L131
    L128:
        r102.F(r92.f3876c, r92.f3877d, r92.f3878e, r92.f3879f);
        r122.getClass();
        Q(r102);
        goto L131
    L129:
        r102.F(r92.f3876c, r92.f3877d, r92.f3878e, r92.f3879f);
        r122.a(r102);
        goto L131
    L130:
        r102.F(r92.f3876c, r92.f3877d, r92.f3878e, r92.f3879f);
        r122.M(r102, true);
        r122.H(r102);
        goto L131
    L121:
        throw new IllegalArgumentException("Unknown cmd: " + r92.f3874a);
    L101:
        if (r102.L == null) goto L104;
        r102.k().f3937a = true;
    L104:
        int r115 = r53.f3888f;
        char r123 = 8194;
        if (r115 == 4097) goto L113;
        if (r115 == 4099) goto L111;
        if (r115 == 8194) goto L110;
        r123 = 0;
        goto L113
    L110:
        r123 = 4097;
        goto L113
    L111:
        r123 = 4099;
    L113:
        if (r102.L != null) goto L116;
        if (r123 != 0) goto L116;
    L117:
        r102.k();
        r102.L.getClass();
    L116:
        r102.k();
        r102.L.getClass();
    L160:
        r06 = r06 + 1;
        goto L93
    L132:
        r53.c(1);
        ArrayList r37 = r53.f3883a;
        int r75 = r37.size();
        int r93 = 0;
    L133:
        if (r93 >= r75) goto L160;
        F r103 = (F) r37.get(r93);
        l r116 = r103.f3875b;
        if (r116 != null) goto L137;
    L146:
        int r124 = r103.f3874a;
        z r132 = r53.f3896p;
        switch(r124) {
            case 1: goto L158;
            case 2: goto L149;
            case 3: goto L157;
            case 4: goto L156;
            case 5: goto L155;
            case 6: goto L154;
            case 7: goto L153;
            case 8: goto L152;
            case 9: goto L151;
            case 10: goto L150;
            default: goto L149;
        };
    L150:
        r132.N(r116, r103.f3880h);
    L159:
        r93 = r93 + 1;
        goto L133
    L151:
        r132.O(null);
        goto L159
    L152:
        r132.O(r116);
        goto L159
    L153:
        r116.F(r103.f3876c, r103.f3877d, r103.f3878e, r103.f3879f);
        r132.M(r116, false);
        r132.c(r116);
        goto L159
    L154:
        r116.F(r103.f3876c, r103.f3877d, r103.f3878e, r103.f3879f);
        r132.g(r116);
        goto L159
    L155:
        r116.F(r103.f3876c, r103.f3877d, r103.f3878e, r103.f3879f);
        r132.M(r116, false);
        Q(r116);
        goto L159
    L156:
        r116.F(r103.f3876c, r103.f3877d, r103.f3878e, r103.f3879f);
        r132.z(r116);
        goto L159
    L157:
        r116.F(r103.f3876c, r103.f3877d, r103.f3878e, r103.f3879f);
        r132.H(r116);
        goto L159
    L158:
        r116.F(r103.f3876c, r103.f3877d, r103.f3878e, r103.f3879f);
        r132.M(r116, false);
        r132.a(r116);
        goto L159
    L149:
        throw new IllegalArgumentException("Unknown cmd: " + r103.f3874a);
    L137:
        if (r116.L == null) goto L140;
        r116.k().f3937a = false;
    L140:
        int r125 = r53.f3888f;
        if (r116.L != null) goto L144;
        if (r125 != 0) goto L144;
    L145:
        r116.k();
        r116.L.getClass();
    L144:
        r116.k();
        r116.L.getClass();
        goto L145
    L161:
        boolean r07 = ((Boolean) r22.get(r24 - 1)).booleanValue();
        int r54 = r23;
    L162:
        if (r54 >= r24) goto L178;
        C0334a r76 = (C0334a) r21.get(r54);
        if (r07 == false) goto L171;
        int r83 = r76.f3883a.size() - 1;
    L166:
        if (r83 < 0) goto L177;
        l r94 = ((F) r76.f3883a.get(r83)).f3875b;
        if (r94 == null) goto L170;
        f(r94).j();
    L170:
        r83 = r83 - 1;
    L177:
        r54 = r54 + 1;
        goto L162
    L171:
        Iterator r77 = r76.f3883a.iterator();
    L173:
        if (r77.hasNext() == false) goto L177;
        l r84 = ((F) r77.next()).f3875b;
        if (r84 == null) goto L173;
        f(r84).j();
        goto L173
    L178:
        D(this.f4028m, true);
        HashSet r55 = new HashSet();
        int r78 = r23;
    L179:
        if (r78 >= r24) goto L189;
        Iterator r85 = ((C0334a) r21.get(r78)).f3883a.iterator();
    L182:
        if (r85.hasNext() == false) goto L188;
        l r95 = ((F) r85.next()).f3875b;
        if (r95 == null) goto L182;
        ViewGroup r96 = r95.f3954I;
        if (r96 == null) goto L182;
        r55.add(C0338e.d(r96, y()));
        goto L182
    L188:
        r78 = r78 + 1;
        goto L179
    L189:
        Iterator r56 = r55.iterator();
    L191:
        if (r56.hasNext() == false) goto L204;
        C0338e r79 = (C0338e) r56.next();
        r79.f3916d = r07;
        ArrayList r86 = r79.f3914b;
        monitor-enter(r86);
        r79.e();     // Catch: Throwable -> L198
        r79.f3917e = false;     // Catch: Throwable -> L198
        int r97 = r79.f3914b.size() - 1;
        if (r97 >= 0) goto L200;
        monitor-exit(r86);     // Catch: Throwable -> L198
        r79.b();
        goto L191
    L200:
        ((I) r79.f3914b.get(r97)).getClass();     // Catch: Throwable -> L198
        throw null;     // Catch: Throwable -> L198
    L198:
        th = move-exception;
        throw th;
    L204:
        int r08 = r23;
    L205:
        if (r08 >= r24) goto L212;
        C0334a r57 = (C0334a) r21.get(r08);
        if (((Boolean) r22.get(r08)).booleanValue() == false) goto L211;
        if (r57.f3898r < 0) goto L211;
        r57.f3898r = -1;
    L211:
        r57.getClass();
        r08 = r08 + 1;
        goto L205
    L212:
        return;
    L77:
        if (this.f4028m < 1) goto L91;
        int r09 = r23;
    L79:
        if (r09 >= r24) goto L91;
        Iterator r38 = ((C0334a) r21.get(r09)).f3883a.iterator();
    L82:
        if (r38.hasNext() == false) goto L90;
        l r58 = ((F) r38.next()).f3875b;
        if (r58 != null) goto L86;
    L88:
        O r64 = r194;
    L89:
        r194 = r64;
        goto L82
    L86:
        if (r58.f3979w == null) goto L88;
        r64 = r194;
        r64.E(f(r58));
        goto L89
    L90:
        r09 = r09 + 1;
        goto L79
    L5:
        r6.clear();
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder(128);
        r02.append("FragmentManager{");
        r02.append(Integer.toHexString(System.identityHashCode(this)));
        r02.append(" in ");
        l r12 = this.f4031p;
        if (r12 == null) goto L5;
        r02.append(r12.getClass().getSimpleName());
        r02.append("{");
        r02.append(Integer.toHexString(System.identityHashCode(this.f4031p)));
        r02.append("}");
    L9:
        r02.append("}}");
        return r02.toString();
    L5:
        o r13 = this.f4029n;
        if (r13 == null) goto L8;
        r02.append(r13.getClass().getSimpleName());
        r02.append("{");
        r02.append(Integer.toHexString(System.identityHashCode(this.f4029n)));
        r02.append("}");
        goto L9
    L8:
        r02.append("null");
        goto L9
    }

    public final l u(int r6) {
        O r02 = this.f4020c;
        ArrayList r12 = (ArrayList) r02.f318b;
        int r22 = r12.size() - 1;
    L3:
        if (r22 < 0) goto L10;
        l r32 = (l) r12.get(r22);
        if (r32 == null) goto L9;
        if (r32.f3946A != r6) goto L9;
        return r32;
    L9:
        r22 = r22 - 1;
        goto L3
    L10:
        Iterator r03 = ((HashMap) r02.f319c).values().iterator();
    L12:
        if (r03.hasNext() == false) goto L18;
        E r13 = (E) r03.next();
        if (r13 == null) goto L12;
        l r33 = r13.f3871c;
        if (r33.f3946A != r6) goto L12;
        return r33;
    L18:
        return null;
    }

    public final l v(String r6) {
        O r02 = this.f4020c;
        ArrayList r12 = (ArrayList) r02.f318b;
        int r22 = r12.size() - 1;
    L3:
        if (r22 < 0) goto L10;
        l r32 = (l) r12.get(r22);
        if (r32 == null) goto L9;
        if (r6.equals(r32.f3948C) == false) goto L9;
        return r32;
    L9:
        r22 = r22 - 1;
        goto L3
    L10:
        Iterator r03 = ((HashMap) r02.f319c).values().iterator();
    L12:
        if (r03.hasNext() == false) goto L18;
        E r13 = (E) r03.next();
        if (r13 == null) goto L12;
        l r33 = r13.f3871c;
        if (r6.equals(r33.f3948C) == false) goto L12;
        return r33;
    L18:
        return null;
    }

    public final ViewGroup w(l r32) {
        ViewGroup r02 = r32.f3954I;
        if (r02 == null) goto L6;
        return r02;
    L6:
        if (r32.f3947B > 0) goto L9;
        return null;
    L9:
        if (this.f4030o.R() == false) goto L14;
        View r33 = this.f4030o.Q(r32.f3947B);
        if ((r33 instanceof ViewGroup) == false) goto L14;
        return (ViewGroup) r33;
    L14:
        return null;
    }

    public final t x() {
        l r02 = this.f4031p;
        if (r02 == null) goto L7;
        return r02.f3979w.x();
    L7:
        return this.f4033r;
    }

    public final W3.a y() {
        l r02 = this.f4031p;
        if (r02 == null) goto L7;
        return r02.f3979w.y();
    L7:
        return this.f4034s;
    }

    public final void z(l r42) {
        if (Log.isLoggable("FragmentManager", 2) == false) goto L6;
        Log.v("FragmentManager", "hide: " + r42);
    L6:
        if (r42.f3949D == true) goto L9;
        r42.f3949D = true;
        r42.M = true ^ r42.M;
        P(r42);
        return;
    }
}
