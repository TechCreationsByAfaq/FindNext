package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p.C1516a;
import q.C1561a;
import q.C1562b;
import q.C1563c;
import q.C1564d;

/* renamed from: androidx.lifecycle.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0705v {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f9410a;

    /* renamed from: b, reason: collision with root package name */
    public C1561a f9411b;

    /* renamed from: c, reason: collision with root package name */
    public EnumC0699o f9412c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f9413d;

    /* renamed from: e, reason: collision with root package name */
    public int f9414e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9415f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f9416h;

    /* renamed from: i, reason: collision with root package name */
    public final O5.S f9417i;

    public C0705v(InterfaceC0703t r32) {
        new AtomicReference(null);
        this.f9410a = true;
        this.f9411b = new C1561a();
        EnumC0699o r02 = EnumC0699o.f9402b;
        this.f9412c = r02;
        this.f9416h = new ArrayList();
        this.f9413d = new WeakReference(r32);
        this.f9417i = O5.H.b(r02);
    }

    public final void a(InterfaceC0702s r11) {
        ArrayList r02 = this.f9416h;
        int r12 = 2;
        Object r22 = null;
        kotlin.jvm.internal.l.g(r11, "observer");
        c("addObserver");
        EnumC0699o r42 = this.f9412c;
        EnumC0699o r52 = EnumC0699o.f9401a;
        if (r42 == r52) goto L6;
        r52 = EnumC0699o.f9402b;
    L6:
        C0704u r43 = new C0704u();
        HashMap r6 = AbstractC0706w.f9418a;
        boolean r62 = r11 instanceof r;
        boolean r7 = r11 instanceof InterfaceC0689e;
        boolean r8 = false;
        if (r62 == false) goto L10;
        if (r7 == false) goto L10;
        r r13 = new C0691g((InterfaceC0689e) r11, (r) r11);
    L26:
        r43.f9409b = r13;
        r43.f9408a = r52;
        C1561a r14 = this.f9411b;
        C1563c r53 = r14.a(r11);
        if (r53 == null) goto L29;
        r22 = r53.f14928b;
    L35:
        if (((C0704u) r22) == null) goto L37;
        return;
    L37:
        InterfaceC0703t r15 = (InterfaceC0703t) this.f9413d.get();
        if (r15 != null) goto L41;
        return;
    L41:
        if (this.f9414e == 0) goto L43;
    L44:
        r8 = true;
    L45:
        EnumC0699o r23 = b(r11);
        this.f9414e++;
    L47:
        if (r43.f9408a.compareTo(r23) >= 0) goto L55;
        if (this.f9411b.f14923e.containsKey(r11) == false) goto L55;
        r02.add(r43.f9408a);
        C0696l r24 = EnumC0698n.Companion;
        EnumC0699o r54 = r43.f9408a;
        r24.getClass();
        EnumC0698n r25 = C0696l.b(r54);
        if (r25 == null) goto L54;
        r43.a(r15, r25);
        r02.remove(r02.size() - 1);
        r23 = b(r11);
        goto L47
    L54:
        throw new IllegalStateException("no event up from " + r43.f9408a);
    L55:
        if (r8 == true) goto L57;
        h();
    L57:
        this.f9414e--;
        return;
    L43:
        if (this.f9415f == false) goto L45;
    L29:
        HashMap r55 = r14.f14923e;
        C1563c r63 = new C1563c(r11, r43);
        r14.f14937d++;
        C1563c r72 = r14.f14935b;
        if (r72 != null) goto L32;
        r14.f14934a = r63;
        r14.f14935b = r63;
    L33:
        r55.put(r11, r63);
        goto L35
    L32:
        r72.f14929c = r63;
        r63.f14930d = r72;
        r14.f14935b = r63;
    L10:
        if (r7 == false) goto L12;
        r13 = new C0691g((InterfaceC0689e) r11, null);
        goto L26
    L12:
        if (r62 == false) goto L14;
        r13 = (r) r11;
        goto L26
    L14:
        Class<?> r64 = r11.getClass();
        if (AbstractC0706w.b(r64) != 2) goto L25;
        Object r65 = AbstractC0706w.f9419b.get(r64);
        kotlin.jvm.internal.l.d(r65);
        List r66 = (List) r65;
        if (r66.size() == 1) goto L23;
        int r73 = r66.size();
        InterfaceC0693i[] r9 = new InterfaceC0693i[r73];
        if (r73 > 0) goto L21;
        r13 = new V1.a(r9, r12);
        goto L26
    L21:
        AbstractC0706w.a((Constructor) r66.get(0), r11);
        throw null;
    L23:
        AbstractC0706w.a((Constructor) r66.get(0), r11);
        throw null;
    L25:
        r13 = new C0691g(r11);
        goto L26
    }

    public final EnumC0699o b(InterfaceC0702s r42) {
        HashMap r02 = this.f9411b.f14923e;
        EnumC0699o r22 = null;
        if (r02.containsKey(r42) == false) goto L5;
        C1563c r43 = ((C1563c) r02.get(r42)).f14930d;
    L6:
        if (r43 == null) goto L10;
        C0704u r44 = (C0704u) r43.f14928b;
        if (r44 == null) goto L10;
        EnumC0699o r45 = r44.f9408a;
    L11:
        ArrayList r03 = this.f9416h;
        if (r03.isEmpty() == true) goto L14;
        r22 = (EnumC0699o) r03.get(r03.size() - 1);
    L14:
        EnumC0699o r04 = this.f9412c;
        kotlin.jvm.internal.l.g(r04, "state1");
        if (r45 != null) goto L17;
    L19:
        r45 = r04;
    L20:
        if (r22 == null) goto L25;
        if (r22.compareTo(r45) >= 0) goto L25;
        return r22;
    L25:
        return r45;
    L17:
        if (r45.compareTo(r04) >= 0) goto L19;
    L10:
        r45 = null;
        goto L11
    L5:
        r43 = null;
        goto L6
    }

    public final void c(String r32) {
        if (this.f9410a == false) goto L9;
        C1516a.a0().f14862w.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) goto L8;
        return;
    L8:
        throw new IllegalStateException(f5.f.s("Method ", r32, " must be called on the main thread").toString());
    }

    public final void d(EnumC0698n r22) {
        kotlin.jvm.internal.l.g(r22, "event");
        c("handleLifecycleEvent");
        e(r22.a());
    }

    public final void e(EnumC0699o r42) {
        EnumC0699o r02 = this.f9412c;
        if (r02 != r42) goto L5;
        return;
    L5:
        EnumC0699o r12 = EnumC0699o.f9402b;
        EnumC0699o r22 = EnumC0699o.f9401a;
        if (r02 != r12) goto L11;
        if (r42 != r22) goto L11;
        throw new IllegalStateException(("State must be at least CREATED to move to " + r42 + ", but was " + this.f9412c + " in component " + this.f9413d.get()).toString());
    L11:
        this.f9412c = r42;
        if (this.f9415f == false) goto L14;
    L20:
        this.g = true;
        return;
    L14:
        if (this.f9414e != 0) goto L20;
        this.f9415f = true;
        h();
        this.f9415f = false;
        if (this.f9412c != r22) goto L22;
        this.f9411b = new C1561a();
        return;
    }

    public final void f(InterfaceC0702s r22) {
        kotlin.jvm.internal.l.g(r22, "observer");
        c("removeObserver");
        this.f9411b.c(r22);
    }

    public final void g(EnumC0699o r22) {
        kotlin.jvm.internal.l.g(r22, "state");
        c("setCurrentState");
        e(r22);
    }

    public final void h() {
        InterfaceC0703t r02 = (InterfaceC0703t) this.f9413d.get();
        if (r02 == null) goto L55;
    L4:
        C1561a r12 = this.f9411b;
        if (r12.f14937d == 0) goto L11;
        C1563c r13 = r12.f14934a;
        kotlin.jvm.internal.l.d(r13);
        EnumC0699o r14 = ((C0704u) r13.f14928b).f9408a;
        C1563c r22 = this.f9411b.f14935b;
        kotlin.jvm.internal.l.d(r22);
        EnumC0699o r23 = ((C0704u) r22.f14928b).f9408a;
        if (r14 == r23) goto L10;
    L13:
        this.g = false;
        EnumC0699o r15 = this.f9412c;
        C1563c r24 = this.f9411b.f14934a;
        kotlin.jvm.internal.l.d(r24);
        if (r15.compareTo(((C0704u) r24.f14928b).f9408a) >= 0) goto L32;
        C1561a r16 = this.f9411b;
        C1562b r25 = new C1562b(r16.f14935b, r16.f14934a, 1);
        r16.f14936c.put(r25, Boolean.FALSE);
    L17:
        if (r25.hasNext() == false) goto L32;
        if (this.g == true) goto L32;
        Map.Entry r17 = (Map.Entry) r25.next();
        kotlin.jvm.internal.l.f(r17, "next()");
        InterfaceC0702s r32 = (InterfaceC0702s) r17.getKey();
        C0704u r18 = (C0704u) r17.getValue();
    L22:
        if (r18.f9408a.compareTo(this.f9412c) <= 0) goto L17;
        if (this.g == true) goto L17;
        if (this.f9411b.f14923e.containsKey(r32) == false) goto L17;
        C0696l r42 = EnumC0698n.Companion;
        EnumC0699o r52 = r18.f9408a;
        r42.getClass();
        EnumC0698n r43 = C0696l.a(r52);
        if (r43 == null) goto L31;
        this.f9416h.add(r43.a());
        r18.a(r02, r43);
        this.f9416h.remove(r4.size() - 1);
        goto L22
    L31:
        throw new IllegalStateException("no event down from " + r18.f9408a);
    L32:
        C1563c r19 = this.f9411b.f14935b;
        if (this.g == true) goto L4;
        if (r19 == null) goto L4;
        if (this.f9412c.compareTo(((C0704u) r19.f14928b).f9408a) <= 0) goto L4;
        C1561a r110 = this.f9411b;
        r110.getClass();
        C1564d r26 = new C1564d(r110);
        r110.f14936c.put(r26, Boolean.FALSE);
    L39:
        if (r26.hasNext() == false) goto L4;
        if (this.g == true) goto L4;
        Map.Entry r111 = (Map.Entry) r26.next();
        InterfaceC0702s r33 = (InterfaceC0702s) r111.getKey();
        C0704u r112 = (C0704u) r111.getValue();
    L44:
        if (r112.f9408a.compareTo(this.f9412c) >= 0) goto L39;
        if (this.g == true) goto L39;
        if (this.f9411b.f14923e.containsKey(r33) == false) goto L39;
        this.f9416h.add(r112.f9408a);
        C0696l r44 = EnumC0698n.Companion;
        EnumC0699o r53 = r112.f9408a;
        r44.getClass();
        EnumC0698n r45 = C0696l.b(r53);
        if (r45 == null) goto L53;
        r112.a(r02, r45);
        this.f9416h.remove(r4.size() - 1);
        goto L44
    L53:
        throw new IllegalStateException("no event up from " + r112.f9408a);
    L10:
        if (this.f9412c != r23) goto L13;
    L11:
        this.g = false;
        this.f9417i.g(this.f9412c);
        return;
    L55:
        throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
    }
}
