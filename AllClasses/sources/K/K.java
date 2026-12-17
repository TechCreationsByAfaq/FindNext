package K;

import android.os.Bundle;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.EnumC0699o;
import c5.AbstractC0816d;
import c5.InterfaceC0809C;
import c5.j0;
import c5.p0;
import c5.q0;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.FirebaseFirestore;
import e5.C1066o0;
import e5.C1077s0;
import e5.RunnableC1060m0;
import e5.RunnableC1072q0;
import e5.Y0;
import j0.AbstractC1215d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import l0.C1278f;
import m3.AbstractC1368c;
import m3.C1369d;
import m3.C1370e;
import q.C1564d;
import q.C1566f;
import r.AbstractC1588F;
import r.C1604m;
import t3.C1718f;
import t3.C1736x;
import u.AbstractC1756i;
import x0.C1926o;
import y3.C1963b;
import y3.C1969h;
import y3.C1971j;
import y3.C1972k;
import y3.C1973l;

/* loaded from: classes.dex */
public final class K implements Y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3185a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3186b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3187c;

    /* renamed from: d, reason: collision with root package name */
    public Object f3188d;

    public K(C1604m r22, p0 r32) {
        this.f3185a = 7;
        this.f3187c = r22;
        this.f3188d = r32;
    }

    public static final void a(K r42) {
        ((r.z) r42.f3187c).a();
        int r02 = 0;
        r42.f3186b = false;
        U.d r43 = (U.d) r42.f3188d;
        int r12 = r43.f6956c;
        if (r12 <= 0) goto L7;
        Object[] r22 = r43.f6954a;
    L5:
        ((B5.a) r22[r02]).invoke();
        r02 = r02 + 1;
        if (r02 < r12) goto L5;
    L7:
        r43.h();
    }

    public static final void b(K r15) {
        r.z r02 = (r.z) r15.f3187c;
        Object[] r12 = r02.f15090b;
        long[] r22 = r02.f15089a;
        int r32 = r22.length - 2;
        if (r32 < 0) goto L20;
        int r52 = 0;
    L5:
        long r6 = r22[r52];
        if (((((~r6) << 7) & r6) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L18;
        int r8 = 8 - ((~(r52 - r32)) >>> 31);
        int r10 = 0;
    L8:
        if (r10 >= r8) goto L17;
        if ((255 & r6) >= 128) goto L16;
        j0.r r11 = (j0.r) r12[(r52 << 3) + r10];
        r11.getClass();
        j0.q r122 = (j0.q) ((r.z) AbstractC1215d.F(r11).f3187c).e(r11);
        if (r122 == null) goto L14;
        r11.f12662u = r122;
        goto L16
    L14:
        D5.b.Q("committing a node that was not updated in the current transaction");
        throw null;
    L16:
        r6 = r6 >> 8;
        r10 = r10 + 1;
        goto L8
    L17:
        if (r8 != 8) goto L20;
    L18:
        if (r52 == r32) goto L20;
        r52 = r52 + 1;
    L20:
        r02.a();
        r15.f3186b = false;
        ((U.d) r15.f3188d).h();
    }

    public static C1370e e(v3.u r42, AbstractC1368c r52) {
        C1370e r02 = new C1370e(Collections.emptyList(), new E0.M(r42.c()));
        Iterator r53 = r52.iterator();
    L4:
        if (r53.hasNext() == false) goto L8;
        C1972k r12 = (C1972k) ((Map.Entry) r53.next()).getValue();
        if (r42.d(r12) == false) goto L4;
        r02 = r02.a(r12);
        goto L4
    L8:
        return r02;
    }

    public boolean c(long r8) {
        ArrayList r02 = (ArrayList) ((p0) this.f3188d).f10032b;
        int r12 = r02.size();
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L8;
        Object r42 = r02.get(r32);
        if (C1926o.a(((x0.r) r42).f16762a, r8) == true) goto L9;
        r32 = r32 + 1;
    L9:
        x0.r r43 = (x0.r) r42;
        if (r43 != null) goto L12;
        return false;
    L12:
        return r43.f16768h;
    L8:
        r42 = null;
        goto L9
    }

    public AbstractC1368c d(C1370e r32, v3.u r42, C1963b r52) {
        AbstractC1368c r43 = ((C1278f) this.f3187c).s(r42, r52, null);
        Iterator r33 = r32.iterator();
    L3:
        C1369d r53 = (C1369d) r33;
        if (((Iterator) r53.f13415b).hasNext() == false) goto L6;
        C1972k r54 = (C1972k) r53.next();
        r43 = r43.k(r54.f17077a, r54);
        goto L3
    L6:
        return r43;
    }

    public Task f() {
        if (this.f3186b == true) goto L17;
        this.f3186b = true;
        if (((ArrayList) this.f3188d).isEmpty() == true) goto L15;
        C1278f r02 = ((FirebaseFirestore) this.f3187c).f10688i;
        monitor-enter(r02);
        r02.m();     // Catch: Throwable -> L11
        v3.o r12 = (v3.o) r02.f13046b;     // Catch: Throwable -> L11
        ArrayList r22 = (ArrayList) this.f3188d;     // Catch: Throwable -> L11
        r12.c();     // Catch: Throwable -> L11
        TaskCompletionSource r32 = new TaskCompletionSource();     // Catch: Throwable -> L11
        C3.a r42 = new C3.a(r12, r22, r32, 4);     // Catch: Throwable -> L11
        r12.f16227d.b(r42);     // Catch: Throwable -> L11
        Task r13 = r32.getTask();     // Catch: Throwable -> L11
        monitor-exit(r02);
        return r13;
    L11:
        th = move-exception;
        throw th;
    L15:
        return Tasks.forResult(null);
    L17:
        throw new IllegalStateException("A write batch can no longer be used after commit() has been called.");
    }

    public IllegalArgumentException g(String r42) {
        C1971j r02 = (C1971j) this.f3188d;
        if (r02 != null) goto L5;
    L8:
        String r03 = "";
    L10:
        return new IllegalArgumentException(f5.f.s("Invalid data. ", r42, r03));
    L5:
        if (r02.h() == true) goto L8;
        r03 = " (found in field " + r02.c() + ")";
        goto L10
    }

    public void h(C1718f r42) {
        ((FirebaseFirestore) this.f3187c).d(r42);
        if (this.f3186b == true) goto L7;
        ArrayList r02 = (ArrayList) this.f3188d;
        z3.m r22 = z3.m.f17155c;
        r02.add(new z3.e(r42.f15547a, r22));
        return;
    L7:
        throw new IllegalStateException("A write batch can no longer be used after commit() has been called.");
    }

    public int i() {
        C0272m r02 = (C0272m) this.f3188d;
        int r12 = r02.f3276b;
        int r03 = r02.f3277c;
        if (r12 >= r03) goto L5;
        return 2;
    L5:
        if (r12 <= r03) goto L7;
        return 1;
    L7:
        return 3;
    }

    public boolean j() {
        B.K r6 = (B.K) this.f3187c;
        int r7 = AbstractC1756i.e(r6.f294b);
        if (r7 == 0) goto L25;
        if (r7 == 1) goto L25;
        if (r7 == 2) goto L25;
        if (r7 == 3) goto L24;
        if (r7 == 4) goto L24;
        int r62 = r6.f294b;
        if (r62 == 1) goto L21;
        if (r62 == 2) goto L20;
        if (r62 == 3) goto L19;
        if (r62 != 4) goto L15;
        String r22 = "Argument";
    L22:
        D5.b.r("Unexpected case for UserDataSource: %s", new Object[]{r22});
        throw null;
    L15:
        if (r62 != 5) goto L17;
        r22 = "ArrayArgument";
        goto L22
    L17:
        throw null;
    L19:
        r22 = "Update";
        goto L22
    L20:
        r22 = "MergeSet";
        goto L22
    L21:
        r22 = "Set";
    L24:
        return false;
    L25:
        return true;
    }

    public void k() {
        V1.e r02 = (V1.e) this.f3187c;
        C0705v r12 = r02.h();
        if (r12.f9412c != EnumC0699o.f9402b) goto L11;
        r12.a(new V1.a(r02, 0));
        V1.d r03 = (V1.d) this.f3188d;
        r03.getClass();
        if (r03.f7084a == true) goto L9;
        r12.a(new P4.c(r03, 1));
        r03.f7084a = true;
        this.f3186b = true;
        return;
    L9:
        throw new IllegalStateException("SavedStateRegistry was already attached.");
    L11:
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    public void l(Bundle r42) {
        if (this.f3186b == true) goto L5;
        k();
    L5:
        C0705v r02 = ((V1.e) this.f3187c).h();
        if (r02.f9412c.compareTo(EnumC0699o.f9404d) >= 0) goto L21;
        V1.d r03 = (V1.d) this.f3188d;
        if (r03.f7084a == false) goto L19;
        if (r03.f7085b == true) goto L17;
        if (r42 == null) goto L13;
        Bundle r43 = r42.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
    L14:
        r03.f7088e = r43;
        r03.f7085b = true;
        return;
    L13:
        r43 = null;
        goto L14
    L17:
        throw new IllegalStateException("SavedStateRegistry was already restored.");
    L19:
        throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
    L21:
        throw new IllegalStateException(("performRestore cannot be called when owner is " + r02.f9412c).toString());
    }

    public void m(Bundle r52) {
        V1.d r02 = (V1.d) this.f3188d;
        r02.getClass();
        Bundle r12 = new Bundle();
        Bundle r22 = (Bundle) r02.f7088e;
        if (r22 == null) goto L5;
        r12.putAll(r22);
    L5:
        C1566f r03 = (C1566f) r02.f7087d;
        r03.getClass();
        C1564d r23 = new C1564d(r03);
        r03.f14936c.put(r23, Boolean.FALSE);
    L7:
        if (r23.hasNext() == false) goto L10;
        Map.Entry r04 = (Map.Entry) r23.next();
        r12.putBundle((String) r04.getKey(), ((V1.c) r04.getValue()).a());
        goto L7
    L10:
        if (r12.isEmpty() == true) goto L14;
        r52.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", r12);
        return;
    }

    public void n(C1718f r8, Map r9) {
        FirebaseFirestore r02 = (FirebaseFirestore) this.f3187c;
        r02.d(r8);
        C1736x r22 = C1736x.f15583b;
        T3.A.p(r22, "Provided options must not be null.");
        if (this.f3186b == true) goto L15;
        x2.i r03 = r02.g;
        if (r22.f15584a == false) goto L7;
        C1278f r92 = r03.E(r9);
    L8:
        ArrayList r04 = (ArrayList) this.f3188d;
        z3.m r52 = z3.m.f17155c;
        C1969h r23 = r8.f15547a;
        C1973l r32 = (C1973l) r92.f13045a;
        z3.f r42 = (z3.f) r92.f13046b;
        if (r42 == null) goto L11;
        Object r82 = new z3.l(r23, r32, r42, r52, (List) r92.f13047c);
    L12:
        r04.add(r82);
        return;
    L11:
        r82 = new z3.o(r23, r32, r52, (List) r92.f13047c);
        goto L12
    L7:
        B.K r12 = new B.K(1);
        Map r93 = r9;
        Object r24 = null;
        r92 = new C1278f(r03.w(r93, new K(r12, C1971j.f17076c, false)), r24, Collections.unmodifiableList((ArrayList) r12.f296d));
        goto L8
    L15:
        throw new IllegalStateException("A write batch can no longer be used after commit() has been called.");
    }

    public void o(ScheduledFuture r32) {
        Object r02 = this.f3187c;
        monitor-enter(r02);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.f3186b == true) goto L7;
        this.f3188d = r32;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r02);     // Catch: Throwable -> L9
    }

    public void p(boolean r42) {
        C1066o0 r02 = (C1066o0) this.f3187c;
        C1077s0 r12 = (C1077s0) this.f3188d;
        r12.getClass();
        RunnableC1060m0 r22 = new RunnableC1060m0(r12, r02, r42);
        r12.f11797k.execute(r22);
    }

    public void q(j0 r9) {
        C1077s0 r22 = (C1077s0) this.f3188d;
        r22.f11796i.n(2, "{0} SHUTDOWN with {1}", new Object[]{((C1066o0) this.f3187c).b(), C1077s0.j(r9)});
        this.f3186b = true;
        r22.f11797k.execute(new e5.D(15, this, r9));
    }

    public void r() {
        int r12 = 1;
        v0.c.z("transportShutdown() must be called before transportTerminated().", this.f3186b);
        C1077s0 r22 = (C1077s0) this.f3188d;
        AbstractC0816d r32 = r22.f11796i;
        C1066o0 r42 = (C1066o0) this.f3187c;
        r32.n(2, "{0} Terminated", new Object[]{r42.b()});
        InterfaceC0809C r33 = (InterfaceC0809C) r22.g.f9874c.remove(Long.valueOf(r42.b().f9879c));
        RunnableC1060m0 r34 = new RunnableC1060m0(r22, r42, false);
        q0 r02 = r22.f11797k;
        r02.execute(r34);
        Iterator r23 = r22.j.iterator();
        if (r23.hasNext() == true) goto L7;
        r02.execute(new RunnableC1072q0(this, r12));
        return;
    L7:
        if (r23.next() != null) goto L11;
        r42.e();
        throw null;
    L11:
        throw new ClassCastException();
    }

    public String toString() {
        switch(this.f3185a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        StringBuilder r02 = new StringBuilder("SingleSelectionLayout(isStartHandle=");
        r02.append(this.f3186b);
        r02.append(", crossed=");
        int r12 = i();
        if (r12 != 1) goto L9;
        String r13 = "CROSSED";
    L16:
        r02.append(r13);
        r02.append(", info=\n\t");
        r02.append((C0272m) this.f3188d);
        r02.append(')');
        return r02.toString();
    L9:
        if (r12 != 2) goto L11;
        r13 = "NOT_CROSSED";
        goto L16
    L11:
        if (r12 == 3) goto L13;
        r13 = "null";
        goto L16
    L13:
        r13 = "COLLAPSED";
        goto L16
    L5:
        return super.toString();
    }

    public K(V1.e r22) {
        this.f3185a = 1;
        this.f3187c = r22;
        this.f3188d = new V1.d();
    }

    public K(int r22) {
        this.f3185a = r22;
        switch(r22) {
            case 8: goto L7;
            default: goto L4;
        };
    L4:
        long[] r23 = AbstractC1588F.f15003a;
        this.f3187c = new r.z();
        this.f3188d = new U.d(new B5.a[16]);
        return;
    }

    public K(FirebaseFirestore r22) {
        this.f3185a = 5;
        this.f3188d = new ArrayList();
        this.f3186b = false;
        r22.getClass();
        this.f3187c = r22;
    }

    public K(B.K r22, C1971j r32, boolean r42) {
        this.f3185a = 6;
        this.f3187c = r22;
        this.f3188d = r32;
        this.f3186b = r42;
    }

    public K(boolean r22, C0274o r32, C0272m r42) {
        this.f3185a = 0;
        this.f3186b = r22;
        this.f3187c = r32;
        this.f3188d = r42;
    }

    public K(C1077s0 r22, C1066o0 r32) {
        this.f3185a = 2;
        this.f3188d = r22;
        this.f3186b = false;
        this.f3187c = r32;
    }

    public K(Object r22) {
        this.f3185a = 3;
        this.f3187c = r22;
    }
}
