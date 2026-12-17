package D0;

import S.InterfaceC0476j;
import S.InterfaceC0496t0;
import android.content.Context;
import android.os.Build;
import android.os.Trace;
import com.neartrack.familygps.R;
import e0.AbstractC1005p;
import e0.InterfaceC1004o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import l4.AbstractC1302a;
import l4.AbstractC1306e;
import l4.C1304c;
import l4.C1307f;
import p5.AbstractC1546l;
import r.C1584B;
import r.C1585C;
import r.C1608q;

/* loaded from: classes.dex */
public final class Y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1200a;

    /* renamed from: b, reason: collision with root package name */
    public Object f1201b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1202c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1203d;

    /* renamed from: e, reason: collision with root package name */
    public Object f1204e;

    /* renamed from: f, reason: collision with root package name */
    public Object f1205f;
    public Object g;

    /* renamed from: h, reason: collision with root package name */
    public Object f1206h;

    /* renamed from: i, reason: collision with root package name */
    public Object f1207i;

    public /* synthetic */ Y() {
        this.f1200a = 2;
    }

    public static final void a(Y r12, AbstractC1005p r22, d0 r32) {
        r12.getClass();
        AbstractC1005p r23 = r22.f11172e;
    L3:
        if (r23 == null) goto L19;
        if (r23 == a0.f1208a) goto L6;
        if ((r23.f11170c & 2) != 0) goto L20;
        r23.t0(r32);
        r23 = r23.f11172e;
        goto L3
    L20:
        return;
    L6:
        F r24 = ((F) r12.f1201b).s();
        if (r24 == null) goto L9;
        C0138u r25 = (C0138u) r24.f1052B.f1202c;
    L10:
        r32.f1244s = r25;
        r12.f1203d = r32;
        return;
    L9:
        r25 = null;
        goto L10
    }

    public static AbstractC1005p b(InterfaceC1004o r22, AbstractC1005p r32) {
        if ((r22 instanceof V) == false) goto L5;
        AbstractC1005p r23 = ((V) r22).j();
        r23.f11170c = e0.g(r23);
    L7:
        if (r23.f11180r == true) goto L13;
        r23.f11176n = true;
        AbstractC1005p r02 = r32.f11173f;
        if (r02 == null) goto L11;
        r02.f11172e = r23;
        r23.f11173f = r02;
    L11:
        r32.f11173f = r23;
        r23.f11172e = r32;
        return r23;
    L13:
        D5.b.P("A ModifierNodeElement cannot return an already attached node from create() ");
        throw null;
    L5:
        C0121c r03 = new C0121c();
        r03.f11170c = e0.e(r22);
        r03.f1218s = r22;
        r03.f1220u = new HashSet();
        r23 = r03;
        goto L7
    }

    public static AbstractC1005p c(AbstractC1005p r32) {
        boolean r02 = r32.f11180r;
        if (r02 == false) goto L9;
        r.w r22 = e0.f1266a;
        if (r02 == false) goto L7;
        e0.b(r32, -1, 2);
        r32.r0();
        r32.l0();
        goto L9
    L7:
        D5.b.P("autoInvalidateRemovedNode called on unattached node");
        throw null;
    L9:
        AbstractC1005p r03 = r32.f11173f;
        AbstractC1005p r23 = r32.f11172e;
        if (r03 == null) goto L12;
        r03.f11172e = r23;
        r32.f11173f = null;
    L12:
        if (r23 == null) goto L14;
        r23.f11173f = r03;
        r32.f11172e = null;
    L14:
        kotlin.jvm.internal.l.d(r23);
        return r23;
    }

    public static void l(InterfaceC1004o r22, InterfaceC1004o r32, AbstractC1005p r42) {
        if ((r22 instanceof V) == false) goto L11;
        if ((r32 instanceof V) == false) goto L11;
        Z r23 = a0.f1208a;
        kotlin.jvm.internal.l.e(r42, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
        ((V) r32).k(r42);
        if (r42.f11180r == false) goto L9;
        e0.d(r42);
        return;
    L9:
        r42.f11177o = true;
        return;
    L11:
        if ((r42 instanceof C0121c) == false) goto L24;
        C0121c r24 = (C0121c) r42;
        if (r24.f11180r == false) goto L15;
        r24.v0();
    L15:
        r24.f1218s = r32;
        r24.f11170c = e0.e(r32);
        if (r24.f11180r == false) goto L19;
        r24.u0(false);
    L19:
        if (r42.f11180r == false) goto L21;
        e0.d(r42);
        return;
    L21:
        r42.f11177o = true;
        return;
    L24:
        throw new IllegalStateException("Unknown Modifier.Node type");
    }

    public void d() {
        C1584B r02 = (C1584B) this.f1201b;
        if (r02.isEmpty() == true) goto L15;
        Trace.beginSection("Compose:abandons");
        Iterator r03 = r02.iterator();     // Catch: Throwable -> L10
    L6:
        J5.h r12 = (J5.h) r03;     // Catch: Throwable -> L10
        if (r12.hasNext() == false) goto L12;
        InterfaceC0496t0 r22 = (InterfaceC0496t0) r12.next();     // Catch: Throwable -> L10
        r12.remove();     // Catch: Throwable -> L10
        r22.b();     // Catch: Throwable -> L10
        goto L6
    L12:
        Trace.endSection();
        return;
    L10:
        th = move-exception;
        Trace.endSection();
        throw th;
    }

    public void e() {
        g(Integer.MIN_VALUE);
        ArrayList r02 = (ArrayList) this.f1203d;
        boolean r12 = r02.isEmpty();
        C1584B r22 = (C1584B) this.f1201b;
        if (r12 == true) goto L24;
        Trace.beginSection("Compose:onForgotten");
        C1585C r13 = (C1585C) this.f1205f;     // Catch: Throwable -> L11
        int r32 = r02.size();     // Catch: Throwable -> L11
    L6:
        r32 = r32 - 1;
        if ((-1) >= r32) goto L21;
        Object r42 = r02.get(r32);     // Catch: Throwable -> L11
        if ((r42 instanceof InterfaceC0496t0) == false) goto L14;
        r22.remove(r42);     // Catch: Throwable -> L11
        ((InterfaceC0496t0) r42).c();     // Catch: Throwable -> L11
    L14:
        if ((r42 instanceof InterfaceC0476j) == false) goto L6;
        if (r13 != null) goto L17;
    L19:
        ((InterfaceC0476j) r42).h();     // Catch: Throwable -> L11
        goto L6
    L17:
        if (r13.c(r42) == false) goto L19;
        ((InterfaceC0476j) r42).g();     // Catch: Throwable -> L11
        goto L6
    L21:
        Trace.endSection();
    L11:
        th = move-exception;
        Trace.endSection();
        throw th;
    L24:
        ArrayList r03 = (ArrayList) this.f1202c;
        if (r03.isEmpty() == true) goto L36;
        Trace.beginSection("Compose:onRemembered");
        int r14 = r03.size();     // Catch: Throwable -> L31
        int r33 = 0;
    L28:
        if (r33 >= r14) goto L33;
        InterfaceC0496t0 r43 = (InterfaceC0496t0) r03.get(r33);     // Catch: Throwable -> L31
        r22.remove(r43);     // Catch: Throwable -> L31
        r43.a();     // Catch: Throwable -> L31
        r33 = r33 + 1;
        goto L28
    L33:
        Trace.endSection();
        return;
    L31:
        th = move-exception;
        Trace.endSection();
        throw th;
    }

    public boolean f(int r22) {
        if ((r22 & ((AbstractC1005p) this.f1205f).f11171d) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void g(int r12) {
        int r02 = 0;
        ArrayList r22 = (ArrayList) this.g;
        if (r22.isEmpty() == true) goto L43;
        ArrayList r32 = null;
        int r6 = 0;
        C1608q r42 = null;
        C1608q r52 = null;
    L5:
        C1608q r7 = (C1608q) this.f1207i;
        if (r6 >= r7.f15048b) goto L14;
        if (r12 <= r7.c(r6)) goto L9;
        r6 = r6 + 1;
        goto L5
    L9:
        Object r8 = r22.remove(r6);
        int r72 = r7.d(r6);
        int r10 = ((C1608q) this.f1206h).d(r6);
        if (r32 == null) goto L11;
        kotlin.jvm.internal.l.e(r42, "null cannot be cast to non-null type androidx.collection.MutableIntList");
        kotlin.jvm.internal.l.e(r52, "null cannot be cast to non-null type androidx.collection.MutableIntList");
        r32.add(r8);
        r52.a(r72);
        r42.a(r10);
        goto L5
    L11:
        r32 = AbstractC1546l.f0(new Object[]{r8});
        r52 = new C1608q();
        r52.a(r72);
        r42 = new C1608q();
        r42.a(r10);
        goto L5
    L14:
        if (r32 == null) goto L44;
        kotlin.jvm.internal.l.e(r42, "null cannot be cast to non-null type androidx.collection.MutableIntList");
        kotlin.jvm.internal.l.e(r52, "null cannot be cast to non-null type androidx.collection.MutableIntList");
        int r122 = r32.size() - 1;
    L16:
        if (r02 >= r122) goto L27;
        int r23 = r02 + 1;
        int r62 = r32.size();
        int r73 = r23;
    L18:
        if (r73 >= r62) goto L26;
        int r82 = r52.c(r02);
        int r9 = r52.c(r73);
        if (r82 < r9) goto L24;
        if (r9 != r82) goto L25;
        if (r42.c(r02) < r42.c(r73)) goto L24;
    L25:
        r73 = r73 + 1;
    L24:
        Object r83 = r32.get(r02);
        r32.set(r02, r32.get(r73));
        r32.set(r73, r83);
        int r84 = r42.c(r02);
        r42.e(r02, r42.c(r73));
        r42.e(r73, r84);
        int r85 = r52.c(r02);
        r52.e(r02, r52.c(r73));
        r52.e(r73, r85);
        goto L25
    L26:
        r02 = r23;
        goto L16
    L27:
        ((ArrayList) this.f1203d).addAll(r32);
        return;
    L44:
        return;
    }

    public void h(Object r12, int r22, int r32, int r42) {
        g(r22);
        if (r42 < 0) goto L6;
        if (r42 >= r22) goto L6;
        ((ArrayList) this.g).add(r12);
        ((C1608q) this.f1206h).a(r32);
        ((C1608q) this.f1207i).a(r42);
        return;
    L6:
        ((ArrayList) this.f1203d).add(r12);
    }

    public void i() {
        AbstractC1005p r02 = (AbstractC1005p) this.f1205f;
    L3:
        if (r02 == null) goto L11;
        r02.q0();
        if (r02.f11176n == false) goto L8;
        e0.a(r02);
    L8:
        if (r02.f11177o == false) goto L10;
        e0.d(r02);
    L10:
        r02.f11176n = false;
        r02.f11177o = false;
        r02 = r02.f11173f;
        goto L3
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v13 ??, still in use, count: 1, list:
          (r11v13 ?? I:java.lang.Object) from 0x0020: IPUT (r11v13 ?? I:java.lang.Object), (r29v0 'this' ?? I:D0.Y A[IMMUTABLE_TYPE, THIS]) (LINE:33) D0.Y.i java.lang.Object
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public void j(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v13 ??, still in use, count: 1, list:
          (r11v13 ?? I:java.lang.Object) from 0x0020: IPUT (r11v13 ?? I:java.lang.Object), (r29v0 'this' ?? I:D0.Y A[IMMUTABLE_TYPE, THIS]) (LINE:33) D0.Y.i java.lang.Object
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r30v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:405)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public void k() {
        AbstractC1005p r02 = ((r0) this.f1204e).f11172e;
        d0 r12 = (C0138u) this.f1202c;
        AbstractC1005p r03 = r02;
    L3:
        F r22 = (F) this.f1201b;
        if (r03 == null) goto L18;
        InterfaceC0142y r32 = AbstractC0124f.g(r03);
        if (r32 == null) goto L16;
        d0 r42 = r03.f11175m;
        if (r42 == null) goto L14;
        A r43 = (A) r42;
        InterfaceC0142y r23 = r43.f1044O;
        r43.a1(r32);
        A r44 = r43;
        if (r23 == r03) goto L15;
        i0 r24 = r43.f1241I;
        r44 = r43;
        if (r24 == null) goto L15;
        r24.invalidate();
        r44 = r43;
    L15:
        r12.f1244s = r44;
        r44.f1243r = r12;
        r12 = r44;
    L17:
        r03 = r03.f11172e;
        goto L3
    L14:
        A r45 = new A(r22, r32);
        r03.t0(r45);
        r44 = r45;
        goto L15
    L16:
        r03.t0(r12);
        goto L17
    L18:
        F r04 = r22.s();
        if (r04 == null) goto L21;
        C0138u r05 = (C0138u) r04.f1052B.f1202c;
    L22:
        r12.f1244s = r05;
        this.f1203d = r12;
        return;
    L21:
        r05 = null;
        goto L22
    }

    public String toString() {
        switch(this.f1200a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        StringBuilder r02 = new StringBuilder("[");
        AbstractC1005p r12 = (AbstractC1005p) this.f1205f;
        r0 r22 = (r0) this.f1204e;
        if (r12 != r22) goto L9;
        r02.append("]");
    L15:
        String r03 = r02.toString();
        kotlin.jvm.internal.l.f(r03, "StringBuilder().apply(builderAction).toString()");
        return r03;
    L9:
        if (r12 == null) goto L15;
        if (r12 == r22) goto L15;
        r02.append(String.valueOf(r12));
        if (r12.f11173f == r22) goto L13;
        r02.append(",");
        r12 = r12.f11173f;
        goto L9
    L13:
        r02.append("]");
        goto L15
    L5:
        return super.toString();
    }

    public Y(F r22) {
        this.f1200a = 0;
        this.f1201b = r22;
        C0138u r02 = new C0138u(r22);
        this.f1202c = r02;
        this.f1203d = r02;
        r0 r23 = r02.f1318O;
        this.f1204e = r23;
        this.f1205f = r23;
    }

    public Y(Context r11) {
        this.f1200a = 3;
        ArrayList r22 = new ArrayList();
        ArrayList r32 = new ArrayList();
        this.f1201b = r32;
        r32.addAll(r22);
        l4.i r23 = new l4.i(r11, this);
        this.f1205f = r23;
        l4.p r33 = new l4.p(r11, this);
        this.f1204e = r33;
        l4.j r42 = new l4.j(r11, this);
        this.g = r42;
        l4.k r52 = new l4.k(r11, this);
        C1307f r6 = new C1307f(r11, this);
        this.f1206h = r6;
        C1304c r7 = new C1304c(r11, this);
        this.f1207i = r7;
        l4.n r8 = new l4.n(r11, this);
        this.f1203d = r8;
        CopyOnWriteArrayList r112 = new CopyOnWriteArrayList(Arrays.asList(new AbstractC1302a[]{r23, r33, r42, r52, r6, r7, r8}));
        this.f1202c = r112;
        Iterator r113 = r112.iterator();
    L4:
        if (r113.hasNext() == false) goto L26;
        AbstractC1302a r02 = (AbstractC1302a) r113.next();
        if ((r02 instanceof AbstractC1306e) == false) goto L12;
        if (Build.VERSION.SDK_INT >= 24) goto L10;
        AbstractC1306e r12 = (AbstractC1306e) r02;
        r12.j = r12.f13118a.getResources().getDimension(R.dimen.mapbox_internalMinSpan23);
        goto L12
    L10:
        AbstractC1306e r13 = (AbstractC1306e) r02;
        r13.j = r13.f13118a.getResources().getDimension(R.dimen.mapbox_internalMinSpan24);
    L12:
        if ((r02 instanceof l4.p) == false) goto L15;
        l4.p r14 = (l4.p) r02;
        r14.f13176E = r14.f13118a.getResources().getDimension(R.dimen.mapbox_defaultScaleSpanSinceStartThreshold);
    L15:
        if ((r02 instanceof l4.j) == false) goto L18;
        l4.j r15 = (l4.j) r02;
        r15.f13162w = r15.f13118a.getResources().getDimension(R.dimen.mapbox_defaultShovePixelThreshold);
        r15.f13161v = 20.0f;
    L18:
        if ((r02 instanceof l4.k) == false) goto L21;
        l4.k r16 = (l4.k) r02;
        r16.f13166w = r16.f13118a.getResources().getDimension(R.dimen.mapbox_defaultShovePixelThreshold);
        r16.f13165v = 20.0f;
    L21:
        if ((r02 instanceof C1307f) == false) goto L24;
        C1307f r17 = (C1307f) r02;
        r17.f13146q = r17.f13118a.getResources().getDimension(R.dimen.mapbox_defaultMultiTapMovementThreshold);
        r17.f13145p = 150;
    L24:
        if ((r02 instanceof l4.i) == false) goto L4;
        ((l4.i) r02).f13157v = 15.3f;
        goto L4
    }

    public Y(C1584B r22) {
        this.f1200a = 1;
        this.f1201b = r22;
        this.f1202c = new ArrayList();
        this.f1203d = new ArrayList();
        this.f1204e = new ArrayList();
        this.g = new ArrayList();
        this.f1206h = new C1608q();
        this.f1207i = new C1608q();
    }
}
