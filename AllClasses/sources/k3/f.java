package k3;

import B3.RunnableC0081f;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import s3.InterfaceC1682a;
import s3.InterfaceC1683b;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class f implements c {

    /* renamed from: m, reason: collision with root package name */
    public static final M3.h f12928m = null;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f12929a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f12930b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f12931c;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f12932d;

    /* renamed from: e, reason: collision with root package name */
    public final k f12933e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicReference f12934f;

    /* renamed from: l, reason: collision with root package name */
    public final e f12935l;

    static {
        f12928m = new M3.h(1);
    }

    public f(Executor r8, ArrayList r9, ArrayList r10, e r11) {
        int r12 = 1;
        this.f12929a = new HashMap();
        this.f12930b = new HashMap();
        this.f12931c = new HashMap();
        this.f12932d = new HashSet();
        this.f12934f = new AtomicReference();
        k r22 = new k(r8);
        this.f12933e = r22;
        this.f12935l = r11;
        ArrayList r82 = new ArrayList();
        r82.add(b.b(r22, k.class, new Class[]{InterfaceC1683b.class, InterfaceC1682a.class}));
        r82.add(b.b(this, f.class, new Class[0]));
        Iterator r102 = r10.iterator();
    L4:
        if (r102.hasNext() == false) goto L8;
        b r112 = (b) r102.next();
        if (r112 == null) goto L4;
        r82.add(r112);
        goto L4
    L8:
        ArrayList r103 = new ArrayList();
        Iterator r92 = r9.iterator();
    L10:
        if (r92.hasNext() == false) goto L12;
        r103.add(r92.next());
        goto L10
    L12:
        ArrayList r93 = new ArrayList();
        monitor-enter(this);
        Iterator r104 = r103.iterator();     // Catch: Throwable -> L22
    L16:
        if (r104.hasNext() == false) goto L26;
        ComponentRegistrar r113 = (ComponentRegistrar) ((E3.b) r104.next()).get();     // Catch: Throwable -> L22 l -> L24
    L19:
        if (r113 == null) goto L16;
        r82.addAll(this.f12935l.a(r113));     // Catch: Throwable -> L22 l -> L24
        r104.remove();     // Catch: Throwable -> L22 l -> L24
    L24:
        e = move-exception;
        r104.remove();     // Catch: Throwable -> L22
        Log.w("ComponentDiscovery", "Invalid component registrar.", e);     // Catch: Throwable -> L22
        goto L16
    L26:
        Iterator r105 = r82.iterator();     // Catch: Throwable -> L22
    L28:
        if (r105.hasNext() == false) goto L39;
        Object[] r114 = ((b) r105.next()).f12922b.toArray();     // Catch: Throwable -> L22
        int r23 = r114.length;     // Catch: Throwable -> L22
        int r32 = 0;
    L30:
        if (r32 >= r23) goto L28;
        Object r42 = r114[r32];     // Catch: Throwable -> L22
        if (r42.toString().contains("kotlinx.coroutines.CoroutineDispatcher") == false) goto L37;
        if (this.f12932d.contains(r42.toString()) == true) goto L35;
        this.f12932d.add(r42.toString());     // Catch: Throwable -> L22
        goto L37
    L35:
        r105.remove();     // Catch: Throwable -> L22
    L37:
        r32 = r32 + 1;     // Catch: Throwable -> L22
        goto L30
    L39:
        if (this.f12929a.isEmpty() == false) goto L41;
        AbstractC1693g.w(r82);     // Catch: Throwable -> L22
    L42:
        Iterator r106 = r82.iterator();     // Catch: Throwable -> L22
    L44:
        if (r106.hasNext() == false) goto L46;
        b r115 = (b) r106.next();     // Catch: Throwable -> L22
        this.f12929a.put(r115, new m(new D3.c(r12, this, r115)));     // Catch: Throwable -> L22
        goto L44
    L46:
        r93.addAll(j(r82));     // Catch: Throwable -> L22
        r93.addAll(l());     // Catch: Throwable -> L22
        e();     // Catch: Throwable -> L22
        monitor-exit(this);     // Catch: Throwable -> L22
        Iterator r83 = r93.iterator();
    L50:
        if (r83.hasNext() == false) goto L52;
        ((Runnable) r83.next()).run();
        goto L50
    L52:
        Boolean r84 = (Boolean) this.f12934f.get();
        if (r84 == null) goto L84;
        a(this.f12929a, r84.booleanValue());
        return;
    L84:
        return;
    L41:
        ArrayList r107 = new ArrayList(this.f12929a.keySet());     // Catch: Throwable -> L22
        r107.addAll(r82);     // Catch: Throwable -> L22
        AbstractC1693g.w(r107);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    }

    public final void a(HashMap r42, boolean r52) {
        Iterator r43 = r42.entrySet().iterator();
    L4:
        if (r43.hasNext() == false) goto L12;
        Map.Entry r02 = (Map.Entry) r43.next();
        b r12 = (b) r02.getKey();
        E3.b r03 = (E3.b) r02.getValue();
        int r13 = r12.f12924d;
        if (r13 == 1) goto L11;
        if (r13 != 2) goto L4;
        if (r52 == false) goto L4;
    L11:
        r03.get();
        goto L4
    L12:
        k r44 = this.f12933e;
        monitor-enter(r44);
        ArrayDeque r53 = r44.f12944a;     // Catch: Throwable -> L26
        if (r53 == null) goto L17;
        r44.f12944a = null;     // Catch: Throwable -> L26
    L18:
        monitor-exit(r44);     // Catch: Throwable -> L26
        if (r53 == null) goto L25;
        Iterator r45 = r53.iterator();
        if (r45.hasNext() == true) goto L24;
        return;
    L24:
        throw S0.r.o(r45);
    L25:
        return;
    L17:
        r53 = null;
    L26:
        th = move-exception;
        throw th;
    }

    @Override // k3.c
    public final Object b(Class r12) {
        return g(r.a(r12));
    }

    public final void c(boolean r42) {
        AtomicReference r02 = this.f12934f;
        Boolean r12 = Boolean.valueOf(r42);
    L4:
        if (r02.compareAndSet(null, r12) == true) goto L5;
        if (r02.get() == null) goto L4;
        return;
    L5:
        monitor-enter(this);
        HashMap r03 = new HashMap(this.f12929a);     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        a(r03, r42);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // k3.c
    public final synchronized E3.b d(r r22) {
        monitor-enter(this);
        v0.c.u(r22, "Null interface requested.");     // Catch: Throwable -> L6
        E3.b r23 = (E3.b) this.f12930b.get(r22);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r23;
    L6:
        th = move-exception;
        throw th;
    }

    public final void e() {
        Iterator r02 = this.f12929a.keySet().iterator();
    L4:
        if (r02.hasNext() == false) goto L26;
        b r12 = (b) r02.next();
        Iterator r22 = r12.f12923c.iterator();
    L7:
        if (r22.hasNext() == false) goto L4;
        i r32 = (i) r22.next();
        if (r32.f12942b != 2) goto L11;
        boolean r42 = true;
    L12:
        r r7 = r32.f12941a;
        if (r42 == false) goto L17;
        HashMap r43 = this.f12931c;
        if (r43.containsKey(r7) == true) goto L17;
        Set r33 = Collections.emptySet();
        n r52 = new n();
        r52.f12950b = null;
        r52.f12949a = Collections.newSetFromMap(new ConcurrentHashMap());
        r52.f12949a.addAll(r33);
        r43.put(r7, r52);
    L17:
        HashMap r44 = this.f12930b;
        if (r44.containsKey(r7) == true) goto L7;
        int r34 = r32.f12942b;
        if (r34 == 1) goto L25;
        if (r34 == 2) goto L7;
        r44.put(r7, new p(p.f12952c, p.f12953d));
        goto L7
    L25:
        throw new j("Unsatisfied dependency for component " + r12 + ": " + r7);
    L11:
        r42 = false;
        goto L12
    }

    @Override // k3.c
    public final p f(r r32) {
        E3.b r33 = d(r32);
        if (r33 != null) goto L7;
        return new p(p.f12952c, p.f12953d);
    L7:
        if ((r33 instanceof p) == false) goto L11;
        return (p) r33;
    L11:
        return new p(null, r33);
    }

    @Override // k3.c
    public final Object g(r r12) {
        E3.b r13 = d(r12);
        if (r13 != null) goto L6;
        return null;
    L6:
        return r13.get();
    }

    @Override // k3.c
    public final E3.b h(Class r12) {
        return d(r.a(r12));
    }

    @Override // k3.c
    public final p i(Class r12) {
        return f(r.a(r12));
    }

    public final ArrayList j(ArrayList r7) {
        ArrayList r02 = new ArrayList();
        Iterator r72 = r7.iterator();
    L4:
        if (r72.hasNext() == false) goto L14;
        b r12 = (b) r72.next();
        if (r12.f12925e != 0) goto L4;
        E3.b r22 = (E3.b) this.f12929a.get(r12);
        Iterator r13 = r12.f12922b.iterator();
    L9:
        if (r13.hasNext() == false) goto L4;
        r r32 = (r) r13.next();
        HashMap r42 = this.f12930b;
        if (r42.containsKey(r32) == false) goto L12;
        int r52 = 18;
        r02.add(new RunnableC0081f(r52, (p) ((E3.b) r42.get(r32)), r22));
        goto L9
    L12:
        r42.put(r32, r22);
        goto L9
    L14:
        return r02;
    }

    @Override // k3.c
    public final Set k(r r22) {
        monitor-enter(this);
        E3.b r23 = (n) this.f12931c.get(r22);     // Catch: Throwable -> L11
        if (r23 == null) goto L7;
        monitor-exit(this);
    L10:
        return (Set) r23.get();
    L7:
        r23 = f12928m;     // Catch: Throwable -> L11
        monitor-exit(this);
    L11:
        th = move-exception;
        throw th;
    }

    public final ArrayList l() {
        ArrayList r02 = new ArrayList();
        HashMap r12 = new HashMap();
        Iterator r22 = this.f12929a.entrySet().iterator();
    L4:
        if (r22.hasNext() == false) goto L15;
        Map.Entry r32 = (Map.Entry) r22.next();
        b r42 = (b) r32.getKey();
        if (r42.f12925e == 0) goto L4;
        E3.b r33 = (E3.b) r32.getValue();
        Iterator r43 = r42.f12922b.iterator();
    L10:
        if (r43.hasNext() == false) goto L4;
        r r52 = (r) r43.next();
        if (r12.containsKey(r52) == true) goto L14;
        r12.put(r52, new HashSet());
    L14:
        ((Set) r12.get(r52)).add(r33);
        goto L10
    L15:
        Iterator r13 = r12.entrySet().iterator();
    L17:
        if (r13.hasNext() == false) goto L25;
        Map.Entry r23 = (Map.Entry) r13.next();
        Object r34 = r23.getKey();
        HashMap r44 = this.f12931c;
        if (r44.containsKey(r34) == false) goto L20;
        n r35 = (n) r44.get(r23.getKey());
        Iterator r24 = ((Set) r23.getValue()).iterator();
    L23:
        if (r24.hasNext() == false) goto L17;
        int r6 = 19;
        r02.add(new RunnableC0081f(r6, r35, (E3.b) r24.next()));
        goto L23
    L20:
        r r36 = (r) r23.getKey();
        Set r25 = (Set) ((Collection) r23.getValue());
        n r53 = new n();
        r53.f12950b = null;
        r53.f12949a = Collections.newSetFromMap(new ConcurrentHashMap());
        r53.f12949a.addAll(r25);
        r44.put(r36, r53);
        goto L17
    L25:
        return r02;
    }
}
