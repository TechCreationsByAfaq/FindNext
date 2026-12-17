package v3;

import B3.H;
import B3.RunnableC0081f;
import T3.t0;
import T3.w0;
import android.database.sqlite.SQLiteStatement;
import c3.C0803o;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.protobuf.A0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import l0.C1278f;
import v.U;
import x3.C1942c;
import x3.C1944e;
import y3.C1969h;
import y3.C1972k;
import y3.C1973l;
import y3.C1975n;

/* loaded from: classes.dex */
public final /* synthetic */ class m implements C3.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f16217a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f16218b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16219c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f16220d;

    public /* synthetic */ m(Object r12, Serializable r22, Object r32, Object r42) {
        this.f16217a = r12;
        this.f16218b = r22;
        this.f16219c = r32;
        this.f16220d = r42;
    }

    public void a(u3.e r52) {
        o r02 = (o) this.f16217a;
        r02.getClass();
        if (((AtomicBoolean) this.f16218b).compareAndSet(false, true) == false) goto L5;
        TaskCompletionSource r03 = (TaskCompletionSource) this.f16219c;
        D5.b.B(!r03.getTask().isComplete(), "Already fulfilled first user task", new Object[0]);
        r03.setResult(r52);
        return;
    L5:
        ((C3.g) this.f16220d).b(new RunnableC0081f(22, r02, r52));
    }

    @Override // C3.r
    public Object get() {
        C1944e r52 = (C1944e) this.f16217a;
        HashMap r6 = r52.f16900e.B((HashSet) this.f16218b);
        HashSet r7 = new HashSet();
        Iterator r8 = r6.entrySet().iterator();
    L4:
        if (r8.hasNext() == false) goto L8;
        Map.Entry r9 = (Map.Entry) r8.next();
        if (((C1972k) r9.getValue()).f() == true) goto L4;
        r7.add((C1969h) r9.getKey());
        goto L4
    L8:
        C1278f r82 = r52.f16901f;
        r82.getClass();
        HashMap r92 = new HashMap();
        r82.C(r92, r6.keySet());
        HashMap r62 = r82.j(r6, r92, new HashSet());
        ArrayList r83 = new ArrayList();
        ArrayList r93 = (ArrayList) this.f16219c;
        Iterator r10 = r93.iterator();
    L10:
        if (r10.hasNext() == false) goto L21;
        z3.h r11 = (z3.h) r10.next();
        C1972k r13 = ((x3.m) r62.get(r11.f17143a)).f16922a;
        Iterator r14 = r11.f17145c.iterator();
        C1973l r15 = null;
    L13:
        if (r14.hasNext() == false) goto L19;
        z3.g r12 = (z3.g) r14.next();
        t0 r22 = r12.f17142b.a(r13.f17081e.h(r12.f17141a));
        if (r22 == null) goto L13;
        if (r15 != null) goto L18;
        r15 = new C1973l();
    L18:
        r15.i(r22, r12.f17141a);
        goto L13
    L19:
        if (r15 == null) goto L10;
        r83.add(new z3.l(r11.f17143a, r15, C1973l.d(r15.b().N()), new z3.m(null, Boolean.TRUE)));
        goto L10
    L21:
        C r16 = r52.f16898c;
        C0803o r23 = (C0803o) this.f16220d;
        int r32 = r16.f16154a;
        r16.f16154a = r32 + 1;
        z3.i r102 = new z3.i(r32, r23, r83, r93);
        int r24 = r102.f17146a;
        C2.f r84 = (C2.f) r16.f16156c;
        r84.getClass();
        A3.j r112 = A3.k.F();
        r112.f();
        A3.k.v((A3.k) r112.f10708b, r24);
        H r85 = (H) r84.f898b;
        A0 r132 = H.m(r102.f17147b);
        r112.f();
        A3.k.y((A3.k) r112.f10708b, r132);
        Iterator r133 = r102.f17148c.iterator();
    L23:
        if (r133.hasNext() == false) goto L25;
        w0 r142 = r85.j((z3.h) r133.next());
        r112.f();
        A3.k.w((A3.k) r112.f10708b, r142);
        goto L23
    L25:
        Iterator r134 = r102.f17149d.iterator();
    L27:
        if (r134.hasNext() == false) goto L29;
        w0 r143 = r85.j((z3.h) r134.next());
        r112.f();
        A3.k.x((A3.k) r112.f10708b, r143);
        goto L27
    L29:
        A3.k r86 = (A3.k) r112.b();
        Integer r113 = Integer.valueOf(r32);
        byte[] r87 = r86.d();
        String r135 = (String) r16.f16158e;
        Object[] r152 = {r135, r113, r87};
        x3.y r114 = (x3.y) r16.f16155b;
        r114.b("INSERT INTO mutations (uid, batch_id, mutations) VALUES (?, ?, ?)", r152);
        HashSet r88 = new HashSet();
        SQLiteStatement r115 = r114.g.compileStatement("INSERT INTO document_mutations (uid, path, batch_id) VALUES (?, ?, ?)");
        Iterator r94 = r93.iterator();
    L31:
        if (r94.hasNext() == false) goto L36;
        C1969h r144 = ((z3.h) r94.next()).f17143a;
        if (r88.add(r144) == false) goto L31;
        Object[] r02 = {r135, U.e(r144.f17072a), Integer.valueOf(r32)};
        r115.clearBindings();
        x3.y.a(r115, r02);
        r115.executeUpdateDelete();
        ((x3.r) r16.f16157d).a(r144.d());
        goto L31
    L36:
        HashMap r03 = new HashMap();
        Iterator r17 = r102.b().iterator();
    L38:
        if (r17.hasNext() == false) goto L48;
        C1969h r33 = (C1969h) r17.next();
        C1972k r42 = ((x3.m) r62.get(r33)).f16922a;
        z3.f r89 = r102.a(r42, ((x3.m) r62.get(r33)).f16923b);
        if (r7.contains(r33) == false) goto L42;
        r89 = null;
    L42:
        z3.h r810 = z3.h.c(r42, r89);
        if (r810 == null) goto L46;
        r03.put(r33, r810);
    L46:
        if (r42.f() == true) goto L38;
        r42.b(C1975n.f17088b);
        goto L38
    L48:
        r52.f16899d.I(r24, r03);
        return C1942c.a(r24, r62);
    }
}
