package T3;

import A.AbstractC0005b;
import B3.C0091p;
import B3.C0092q;
import B3.C0098x;
import E0.i1;
import K.C0262c;
import K.C0263d;
import K.C0264e;
import K.C0265f;
import K.C0268i;
import K.C0270k;
import K.InterfaceC0271l;
import L5.C0309n;
import L5.C0318w;
import P.E0;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.C0500w;
import S.P0;
import a.AbstractC0552a;
import a2.AbstractC0590j;
import a2.AbstractC0633u;
import a2.AbstractC0639v1;
import a2.C0571e0;
import a2.C0575f0;
import a2.C0598l;
import a2.C0602m;
import a2.C0628s2;
import a2.C0636u2;
import a2.D0;
import a2.G0;
import a2.N1;
import a2.O0;
import a2.O1;
import a2.P1;
import a2.Q1;
import a2.T1;
import a2.U1;
import a2.V1;
import a2.W1;
import a2.c3;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.android.gms.internal.p002firebaseauthapi.zzahy;
import com.google.android.gms.internal.p002firebaseauthapi.zzaiz;
import d.AbstractC0964f;
import d.C0959a;
import d.C0960b;
import d.C0966h;
import e0.AbstractC0990a;
import e0.C0995f;
import e0.InterfaceC0993d;
import e0.InterfaceC1006q;
import i0.C1181d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import k0.AbstractC1241a;
import k0.C1245e;
import k3.C1266a;
import l0.C1275c;
import l0.C1279g;
import l0.C1292u;
import n0.C1386a;
import n0.C1387b;
import o5.C1514n;
import p5.AbstractC1545k;
import p5.AbstractC1547m;
import p5.AbstractC1557w;
import r0.AbstractC1619G;
import r0.C1627e;
import r0.C1628f;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public abstract class A implements x1.j {

    /* renamed from: a, reason: collision with root package name */
    public static volatile C.G f6873a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile C.G f6874b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile C.G f6875c;

    /* renamed from: d, reason: collision with root package name */
    public static volatile C.G f6876d;

    /* renamed from: e, reason: collision with root package name */
    public static C1628f f6877e;

    /* renamed from: f, reason: collision with root package name */
    public static C1628f f6878f;
    public static C1628f g;

    public static final Object A(K0.j r02, K0.u r12) {
        Object r03 = r02.f3366a.get(r12);
        if (r03 != null) goto L6;
        return null;
    L6:
        return r03;
    }

    public static final C1628f B() {
        C1628f r02 = g;
        if (r02 == null) goto L5;
        return r02;
    L5:
        C1627e r03 = new C1627e("Rounded.PhoneAndroid", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r12 = AbstractC1619G.f15121a;
        l0.U r13 = new l0.U(C1292u.f13066b);
        P0 r22 = new P0(4);
        r22.j(16.0f, 1.0f);
        r22.h(8.0f, 1.0f);
        r22.d(6.34f, 1.0f, 5.0f, 2.34f, 5.0f, 4.0f);
        r22.n(16.0f);
        r22.e(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        r22.g(8.0f);
        r22.e(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        r22.h(19.0f, 4.0f);
        r22.e(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        r22.c();
        r22.j(13.5f, 21.0f);
        r22.g(-3.0f);
        r22.e(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r22.l(0.22f, -0.5f, 0.5f, -0.5f);
        r22.g(3.0f);
        r22.e(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r22.l(-0.22f, 0.5f, -0.5f, 0.5f);
        r22.c();
        r22.j(17.0f, 18.0f);
        r22.h(7.0f, 18.0f);
        r22.h(7.0f, 4.0f);
        r22.g(10.0f);
        r22.n(14.0f);
        r22.c();
        C1627e.a(r03, r22.f6391b, r13);
        C1628f r04 = r03.b();
        g = r04;
        return r04;
    }

    public static final C1628f C() {
        C1628f r02 = f6878f;
        if (r02 == null) goto L5;
        return r02;
    L5:
        C1627e r03 = new C1627e("Outlined.QrCodeScanner", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r12 = AbstractC1619G.f15121a;
        l0.U r13 = new l0.U(C1292u.f13066b);
        P0 r22 = new P0(4);
        r22.j(9.5f, 6.5f);
        r22.n(3.0f);
        r22.g(-3.0f);
        r22.n(-3.0f);
        r22.f(9.5f);
        r22.j(11.0f, 5.0f);
        r22.f(5.0f);
        r22.n(6.0f);
        r22.g(6.0f);
        r22.m(5.0f);
        r22.h(11.0f, 5.0f);
        r22.c();
        r22.j(9.5f, 14.5f);
        r22.n(3.0f);
        r22.g(-3.0f);
        r22.n(-3.0f);
        r22.f(9.5f);
        r22.j(11.0f, 13.0f);
        r22.f(5.0f);
        r22.n(6.0f);
        r22.g(6.0f);
        r22.m(13.0f);
        r22.h(11.0f, 13.0f);
        r22.c();
        r22.j(17.5f, 6.5f);
        r22.n(3.0f);
        r22.g(-3.0f);
        r22.n(-3.0f);
        r22.f(17.5f);
        r22.j(19.0f, 5.0f);
        r22.g(-6.0f);
        r22.n(6.0f);
        r22.g(6.0f);
        r22.m(5.0f);
        r22.h(19.0f, 5.0f);
        r22.c();
        r22.j(13.0f, 13.0f);
        r22.g(1.5f);
        r22.n(1.5f);
        r22.f(13.0f);
        r22.m(13.0f);
        r22.c();
        r22.j(14.5f, 14.5f);
        r22.f(16.0f);
        r22.m(16.0f);
        r22.g(-1.5f);
        r22.m(14.5f);
        r22.c();
        r22.j(16.0f, 13.0f);
        r22.g(1.5f);
        r22.n(1.5f);
        r22.f(16.0f);
        r22.m(13.0f);
        r22.c();
        r22.j(13.0f, 16.0f);
        r22.g(1.5f);
        r22.n(1.5f);
        r22.f(13.0f);
        r22.m(16.0f);
        r22.c();
        r22.j(14.5f, 17.5f);
        r22.f(16.0f);
        r22.m(19.0f);
        r22.g(-1.5f);
        r22.m(17.5f);
        r22.c();
        r22.j(16.0f, 16.0f);
        r22.g(1.5f);
        r22.n(1.5f);
        r22.f(16.0f);
        r22.m(16.0f);
        r22.c();
        r22.j(17.5f, 14.5f);
        r22.f(19.0f);
        r22.m(16.0f);
        r22.g(-1.5f);
        r22.m(14.5f);
        r22.c();
        r22.j(17.5f, 17.5f);
        r22.f(19.0f);
        r22.m(19.0f);
        r22.g(-1.5f);
        r22.m(17.5f);
        r22.c();
        r22.j(22.0f, 7.0f);
        r22.g(-2.0f);
        r22.m(4.0f);
        r22.g(-3.0f);
        r22.m(2.0f);
        r22.g(5.0f);
        r22.m(7.0f);
        r22.c();
        r22.j(22.0f, 22.0f);
        r22.n(-5.0f);
        r22.g(-2.0f);
        r22.n(3.0f);
        r22.g(-3.0f);
        r22.n(2.0f);
        r22.f(22.0f);
        r22.c();
        r22.j(2.0f, 22.0f);
        r22.g(5.0f);
        r22.n(-2.0f);
        r22.f(4.0f);
        r22.n(-3.0f);
        r22.f(2.0f);
        r22.m(22.0f);
        r22.c();
        r22.j(2.0f, 2.0f);
        r22.n(5.0f);
        r22.g(2.0f);
        r22.m(4.0f);
        r22.g(3.0f);
        r22.m(2.0f);
        r22.f(2.0f);
        r22.c();
        C1627e.a(r03, r22.f6391b, r13);
        C1628f r04 = r03.b();
        f6878f = r04;
        return r04;
    }

    public static final boolean D(C1245e r6) {
        float r02 = AbstractC1241a.b(r6.f12883e);
        long r12 = r6.f12883e;
        if (r02 != AbstractC1241a.c(r12)) goto L17;
        float r03 = AbstractC1241a.b(r12);
        long r32 = r6.f12884f;
        if (r03 != AbstractC1241a.b(r32)) goto L17;
        if (AbstractC1241a.b(r12) != AbstractC1241a.c(r32)) goto L17;
        float r04 = AbstractC1241a.b(r12);
        long r33 = r6.g;
        if (r04 != AbstractC1241a.b(r33)) goto L17;
        if (AbstractC1241a.b(r12) != AbstractC1241a.c(r33)) goto L17;
        float r05 = AbstractC1241a.b(r12);
        long r34 = r6.f12885h;
        if (r05 != AbstractC1241a.b(r34)) goto L17;
        if (AbstractC1241a.b(r12) != AbstractC1241a.c(r34)) goto L17;
        return true;
    L17:
        return false;
    }

    public static final C0966h G(AbstractC1693g r12, B5.c r13, C0488p r14, int r15) {
        C0464d.P(r12, r14);
        Object r52 = C0464d.P(r13, r14);
        String r152 = (String) H(new Object[0], null, C0960b.f11012b, r14, 3072, 6);
        f.i r02 = (f.i) r14.k(AbstractC0964f.f11020a);
        if (r02 != null) goto L14;
        r14.T(1006590171);
        Object r03 = (Context) r14.k(AndroidCompositionLocals_androidKt.f9091b);
    L6:
        if ((r03 instanceof ContextWrapper) == false) goto L11;
        if ((r03 instanceof f.i) == true) goto L12;
        r03 = ((ContextWrapper) r03).getBaseContext();
    L12:
        r02 = (f.i) r03;
    L13:
        r14.p(false);
        if (r02 == null) goto L29;
        Object r132 = r02.e();
        Object r04 = r14.I();
        Object r16 = C0480l.f6456a;
        if (r04 != r16) goto L19;
        r04 = new C0959a();
        r14.c0(r04);
    L19:
        C0959a r22 = (C0959a) r04;
        Object r05 = r14.I();
        if (r05 != r16) goto L22;
        r05 = new C0966h(r22);
        r14.c0(r05);
    L22:
        C0966h r7 = (C0966h) r05;
        boolean r06 = (((r14.h(r22) | r14.h(r132)) | r14.f(r152)) | r14.h(r12)) | r14.f(r52);
        Object r32 = r14.I();
        if (r06 == true) goto L25;
        if (r32 == r16) goto L25;
    L26:
        C0464d.e(r132, r152, r12, (B5.c) r32, r14);
        return r7;
    L25:
        Object r8 = new G.h0(r22, r132, r152, r12, r52, 3);
        r14.c0(r8);
        r32 = r8;
        goto L26
    L29:
        throw new IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
    L11:
        r03 = null;
        goto L12
    L14:
        r14.T(1006589303);
        goto L13
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v0 ??, still in use, count: 1, list:
          (r8v0 ?? I:java.lang.Object) from 0x004f: INVOKE (r12v0 ?? I:S.p), (r8v0 ?? I:java.lang.Object) VIRTUAL call: S.p.c0(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:80)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final java.lang.Object H(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v0 ??, still in use, count: 1, list:
          (r8v0 ?? I:java.lang.Object) from 0x004f: INVOKE (r12v0 ?? I:S.p), (r8v0 ?? I:java.lang.Object) VIRTUAL call: S.p.c0(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:80)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v0 ??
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

    public static final Object I(Q5.q r12, Q5.q r22, B5.e r32) {
        kotlin.jvm.internal.A.d(2, r32);     // Catch: Throwable -> L5
        Object r23 = r32.invoke(r22, r12);     // Catch: Throwable -> L5
    L7:
        EnumC1740a r33 = EnumC1740a.f15587a;
        if (r23 == r33) goto L21;
        Object r24 = r12.K(r23);
        if (r24 == L5.F.f3545e) goto L22;
        r12.a0();
        if ((r24 instanceof C0318w) == true) goto L18;
        return L5.F.E(r24);
    L18:
        throw ((C0318w) r24).f3650a;
    L22:
        return r33;
    L21:
        return r33;
    L5:
        th = move-exception;
        r23 = new C0318w(th, false);
        goto L7
    }

    public static final double J(long r42) {
        return ((r42 >>> 11) * 2048) + (r42 & 2047);
    }

    public static i3.q K(zzahy r8) {
        if (r8 != null) goto L6;
        return null;
    L6:
        if (TextUtils.isEmpty(r8.zze()) == true) goto L10;
        String r32 = r8.zzd();
        String r42 = r8.zzc();
        long r52 = r8.zza();
        String r7 = r8.zze();
        com.google.android.gms.common.internal.I.e(r7);
        return new i3.v(r32, r42, r52, r7);
    L10:
        if (r8.zzb() == null) goto L13;
        String r33 = r8.zzd();
        String r43 = r8.zzc();
        long r53 = r8.zza();
        zzaiz r72 = r8.zzb();
        com.google.android.gms.common.internal.I.h(r72, "totpInfo cannot be null.");
        return new i3.y(r33, r43, r53, r72);
    L13:
        return null;
    }

    public static ArrayList L(List r22) {
        if (r22 == null) goto L14;
        if (r22.isEmpty() == true) goto L14;
        ArrayList r02 = new ArrayList();
        Iterator r23 = r22.iterator();
    L8:
        if (r23.hasNext() == false) goto L12;
        i3.q r12 = K((zzahy) r23.next());
        if (r12 == null) goto L8;
        r02.add(r12);
        goto L8
    L12:
        return r02;
    L14:
        return new ArrayList();
    }

    public static final Y0.d a(Context r32) {
        float r02 = r32.getResources().getConfiguration().fontScale;
        float r33 = r32.getResources().getDisplayMetrics().density;
        Z0.a r22 = Z0.b.a(r02);
        if (r22 != null) goto L6;
        r22 = new Y0.l(r02);
    L6:
        return new Y0.d(r33, r02, r22);
    }

    public static final void b(InterfaceC0271l r12, InterfaceC0993d r13, a0.a r14, C0488p r15, int r16) {
        r15.U(476043083);
        if ((r16 & 6) == 0) goto L5;
        int r32 = r16;
    L14:
        if ((r16 & 48) != 0) goto L21;
        if (r15.f(r13) == false) goto L18;
        int r52 = 32;
    L19:
        r32 = r32 | r52;
        goto L21
    L18:
        r52 = 16;
    L21:
        if ((r16 & 384) != 0) goto L28;
        if (r15.h(r14) == false) goto L25;
        int r53 = 256;
    L26:
        r32 = r32 | r53;
        goto L28
    L25:
        r53 = 128;
    L28:
        if ((r32 & 147) != 146) goto L34;
        if (r15.z() == false) goto L34;
        r15.N();
    L52:
        C0481l0 r6 = r15.s();
        if (r6 == null) goto L56;
        r6.f6460d = new B.H(r12, r13, r14, r16, 2);
        return;
    L56:
        return;
    L34:
        if ((r32 & 112) != 32) goto L36;
        boolean r54 = true;
    L38:
        if ((r32 & 14) != 4) goto L40;
    L45:
        boolean r42 = true;
    L46:
        boolean r43 = r42 | r54;
        Object r55 = r15.I();
        if (r43 == false) goto L49;
    L50:
        r55 = new C0270k(r13, r12);
        r15.c0(r55);
    L51:
        c1.j.a((C0270k) r55, null, new c1.w(1, false, false), r14, r15, ((r32 << 3) & 7168) | 384, 2);
        goto L52
    L49:
        if (r55 != C0480l.f6456a) goto L51;
    L40:
        if ((r32 & 8) != 0) goto L42;
    L44:
        r42 = false;
        goto L46
    L42:
        if (r15.f(r12) == false) goto L44;
    L36:
        r54 = false;
        goto L38
    L5:
        if ((r16 & 8) != 0) goto L7;
        boolean r33 = r15.f(r12);
    L8:
        if (r33 == false) goto L10;
        int r34 = 4;
    L11:
        r32 = r34 | r16;
        goto L14
    L10:
        r34 = 2;
        goto L11
    L7:
        r33 = r15.h(r12);
        goto L8
    }

    public static final void c(final c3 r65, final B5.c r66, final N1 r67, final C0602m r68, final String r69, final String r70, final C0575f0 r71, final boolean r72, final boolean r73, final String r74, final B5.c r75, final B5.c r76, final B5.a r77, final String r78, final B5.a r79, C0488p r80, final int r81, final int r82) {
        N1 r15 = r67;
        C0602m r14 = r68;
        Object r13 = r69;
        C0575f0 r12 = r71;
        kotlin.jvm.internal.l.g(r65, "tab");
        kotlin.jvm.internal.l.g(r66, "chooseTab");
        kotlin.jvm.internal.l.g(r75, "changeSharing");
        kotlin.jvm.internal.l.g(r76, "refresh");
        kotlin.jvm.internal.l.g(r77, "edit");
        kotlin.jvm.internal.l.g(r79, "requestFamily");
        r80.U(1213582567);
        if (r80.f(r65) == false) goto L5;
        int r22 = 4;
    L6:
        int r23 = r22 | r81;
        if ((r81 & 48) == 0) goto L9;
    L13:
        int r232 = 128;
        if (r80.f(r15) == false) goto L16;
        int r20 = 256;
    L17:
        int r24 = r23 | r20;
        int r25 = 1024;
        if ((r81 & 3072) == 0) goto L20;
    L24:
        int r27 = 8192;
        if ((r81 & 24576) != 0) goto L32;
        if (r80.f(r13) == false) goto L29;
        int r32 = 16384;
    L30:
        r24 = r24 | r32;
        goto L32
    L29:
        r32 = 8192;
    L32:
        if (r80.f(r70) == false) goto L34;
        int r28 = 131072;
    L35:
        int r26 = r24 | r28;
        if ((r81 & 1572864) != 0) goto L43;
        if (r80.h(r12) == false) goto L40;
        int r282 = 1048576;
    L41:
        r26 = r26 | r282;
        goto L43
    L40:
        r282 = 524288;
    L43:
        if ((r81 & 12582912) != 0) goto L50;
        if (r80.g(r72) == false) goto L47;
        int r283 = 8388608;
    L48:
        r26 = r26 | r283;
        goto L50
    L47:
        r283 = 4194304;
    L50:
        if ((r81 & 100663296) != 0) goto L57;
        if (r80.g(r73) == false) goto L54;
        int r284 = 67108864;
    L55:
        r26 = r26 | r284;
        goto L57
    L54:
        r284 = 33554432;
    L57:
        if ((r81 & 805306368) == 0) goto L59;
    L63:
        int r37 = r26;
        if (r80.h(r75) == false) goto L66;
        int r29 = 4;
    L67:
        int r210 = r29 | r82;
        if ((r82 & 48) != 0) goto L75;
        if (r80.h(r76) == false) goto L72;
        int r285 = 32;
    L73:
        r210 = r210 | r285;
        goto L75
    L72:
        r285 = 16;
    L75:
        if ((r82 & 384) != 0) goto L81;
        if (r80.h(r77) == false) goto L79;
        r232 = 256;
    L79:
        r210 = r210 | r232;
    L81:
        if ((r82 & 3072) != 0) goto L88;
        if (r80.f(r78) == false) goto L85;
        r25 = 2048;
    L85:
        r210 = r210 | r25;
    L88:
        if ((r82 & 24576) == 0) goto L90;
    L93:
        int r42 = r210;
        if ((r37 & 306783379) == 306783378) goto L96;
    L101:
        Context r02 = (Context) r80.k(AndroidCompositionLocals_androidKt.f9091b);
        r80.T(510123165);
        Object r211 = r80.I();
        Object r6 = C0480l.f6456a;
        if (r211 != r6) goto L104;
        boolean r33 = false;
        r211 = r02.getSharedPreferences("findnext", 0);
        r80.c0(r211);
    L105:
        SharedPreferences r30 = (SharedPreferences) r211;
        r80.p(r33);
        Object r212 = r80.I();
        if (r212 != r6) goto L108;
        Object r34 = new C0500w(C0464d.A(r80));
        r80.c0(r34);
        r212 = r34;
    L108:
        Q5.c r35 = ((C0500w) r212).f6594a;
        int r213 = r65.ordinal();
        if (r213 != 1) goto L111;
        P1 r214 = P1.f7939b;
    L113:
        P1 r36 = r214;
        Object[] r43 = {r65};
        r80.T(510132802);
        boolean r215 = r80.f(r36);
        Object r52 = r80.I();
        if (r215 == true) goto L121;
        if (r52 == r6) goto L121;
        int r216 = 1;
    L122:
        r80.p(false);
        S.X r7 = (S.X) H(r43, null, (B5.a) r52, r80, 0, 6);
        P1 r62 = (P1) AbstractC1545k.A0((List) r7.getValue());
        Object[] r217 = new Object[0];
        r80.T(510135960);
        Object r38 = r80.I();
        if (r38 != r6) goto L125;
        r38 = new G0(9);
        r80.c0(r38);
    L125:
        r80.p(false);
        S.X r45 = (S.X) H(r217, null, (B5.a) r38, r80, 3072, 6);
        Object[] r218 = new Object[0];
        r80.T(510137752);
        Object r39 = r80.I();
        if (r39 != r6) goto L128;
        r39 = new G0(10);
        r80.c0(r39);
    L128:
        r80.p(false);
        boolean r03 = false;
        S.X r322 = (S.X) H(r218, null, (B5.a) r39, r80, 3072, 6);
        r80.T(510139012);
        Object r219 = r80.I();
        S.Q r310 = S.Q.f6396f;
        if (r219 != r6) goto L131;
        r219 = C0464d.M(Boolean.FALSE, r310);
        r80.c0(r219);
    L131:
        S.X r47 = (S.X) r219;
        r80.p(false);
        r80.T(510140737);
        Object r220 = r80.I();
        if (r220 != r6) goto L134;
        r220 = C0464d.M("", r310);
        r80.c0(r220);
    L134:
        S.X r202 = (S.X) r220;
        r80.p(false);
        Object[] r221 = new Object[0];
        r80.T(510142906);
        Object r311 = r80.I();
        if (r311 != r6) goto L137;
        r311 = new G0(11);
        r80.c0(r311);
    L137:
        r80.p(false);
        S.X r522 = (S.X) H(r221, null, (B5.a) r311, r80, 3072, 6);
        Object[] r222 = new Object[0];
        r80.T(510144824);
        Object r312 = r80.I();
        if (r312 != r6) goto L140;
        r312 = new G0(12);
        r80.c0(r312);
    L140:
        r80.p(false);
        S.X r50 = (S.X) H(r222, null, (B5.a) r312, r80, 3072, 6);
        Iterator r223 = AbstractC0639v1.f8639a.iterator();
    L142:
        if (r223.hasNext() == false) goto L281;
        O1 r710 = (O1) r223.next();
        if (r710.f7927a.equals((String) r522.getValue()) == true) goto L145;
        r15 = r67;
        r14 = r68;
        r13 = r69;
        r12 = r71;
        r03 = r03;
        goto L142
    L145:
        String r63 = r710.c((String) r50.getValue());
        ArrayList r53 = new ArrayList();
        Iterator r224 = r14.f8426d.iterator();
    L147:
        if (r224.hasNext() == false) goto L151;
        Object r313 = r224.next();
        if (((C0598l) r313).f8398a.equals(r13) == true) goto L147;
        r53.add(r313);
        goto L147
    L151:
        List r225 = r12.f8280a;
        int r44 = AbstractC1557w.X(AbstractC1547m.i0(r225));
        if (r44 >= 16) goto L154;
        r44 = 16;
    L154:
        LinkedHashMap r314 = new LinkedHashMap(r44);
        Iterator r226 = r225.iterator();
    L156:
        if (r226.hasNext() == false) goto L158;
        Object r46 = r226.next();
        r314.put(((C0571e0) r46).f8250a, r46);
        goto L156
    L158:
        Iterator r04 = r53.iterator();
    L160:
        if (r04.hasNext() == false) goto L165;
        Object r227 = r04.next();
        Iterator r18 = r04;
        if (((C0598l) r227).f8398a.equals((String) r45.getValue()) == true) goto L166;
        r04 = r18;
    L166:
        C0598l r05 = (C0598l) r227;
        if (r05 == null) goto L177;
        C0571e0 r228 = (C0571e0) r314.get(r05.f8398a);
        if (r228 == null) goto L177;
        O1 r17 = r710;
        P1 r711 = r62;
        if (r711 == P1.f7953u) goto L173;
    L176:
        C0571e0 r48 = r228;
    L178:
        String r49 = r14.f8425c;
        if (r49 == null) goto L184;
        LinkedHashMap r16 = r314;
        P1 r182 = r711;
        SharedPreferences r712 = r30;
        if (kotlin.jvm.internal.l.c(r712.getString("createdCircle", null), r49) == true) goto L185;
        String r40 = "My Family";
        String r203 = r63;
    L186:
        int r229 = r53.size() + 1;
        if (r229 != 1) goto L190;
        String r230 = "1 member";
    L189:
        String r432 = r230;
        if (r49 == null) goto L193;
        boolean r54 = true;
        int r231 = 0;
    L194:
        Object[] r315 = new Object[r231];
        r80.T(510217531);
        Object r233 = r80.I();
        SharedPreferences r21 = r712;
        if (r233 != r6) goto L197;
        Object r532 = r6;
        r233 = new G0(13);
        r80.c0(r233);
    L198:
        r80.p(false);
        LinkedHashMap r442 = r16;
        c3 r55 = null;
        String r57 = r203;
        O1 r59 = r17;
        P1 r58 = r182;
        Object r152 = r532;
        S.X r713 = (S.X) H(r315, null, (B5.a) r233, r80, 3072, 6);
        if (r13 != null) goto L201;
    L203:
        boolean r60 = false;
    L204:
        r80.T(510221175);
        if (((Boolean) r713.getValue()).booleanValue() == false) goto L215;
        if (r05 == null) goto L215;
        if (r60 == false) goto L215;
        if (r49 == null) goto L215;
        r80.T(510223900);
        boolean r234 = r80.f(r713);
        Object r316 = r80.I();
        if (r234 == true) goto L212;
        if (r316 == r152) goto L212;
    L213:
        r80.p(false);
        S.X r142 = r713;
        E0.a((B5.a) r316, a0.f.b(1710924532, new T1(r66, r35, r713, r45, r7, r202, r47, r05, r68, r36), r80), null, a0.f.b(522131958, new U1(r142, 0), r80), a0.f.b(-666660616, new O0(r05, 2), r80), AbstractC0633u.f8614c, null, 0, 0, 0, 0, 0.0f, null, r80, 1772592, 16276);
    L216:
        r80.p(false);
        r80.T(510260070);
        boolean r235 = r80.f(r58);
        if ((r42 & 57344) != 16384) goto L219;
        boolean r317 = true;
    L220:
        boolean r236 = ((((r235 | r317) | r80.h(r35)) | r80.h(r02)) | r80.f(r322)) | r80.f(r7);
        Object r318 = r80.I();
        if (r236 == true) goto L225;
        if (r318 == r152) goto L225;
        S.X r422 = r7;
        S.X r323 = r322;
        Context r31 = r02;
        Q5.c r292 = r35;
    L226:
        r80.p(false);
        C0464d.f((B5.e) r318, r80, r58);
        if (((List) r422.getValue()).size() > 1) goto L232;
        C0488p r122 = r80;
        if (r65 != c3.f8215b) goto L233;
        boolean r10 = false;
    L234:
        r122.T(510265804);
        S.X r11 = r422;
        boolean r237 = (r122.f(r58) | r122.f(r11)) | r122.f(r36);
        int r714 = r37 & 112;
        if (r714 != 32) goto L237;
        boolean r319 = true;
    L238:
        boolean r238 = r237 | r319;
        Object r320 = r80.I();
        if (r238 == true) goto L243;
        if (r320 == r152) goto L243;
        P1 r19 = r36;
        S.X r162 = r142;
        int r143 = r714;
    L244:
        r122.p(false);
        AbstractC0552a.j(r10, (B5.a) r320, r122, 0);
        int r239 = r58.ordinal();
        if (r239 == 0) goto L263;
        boolean r410 = true;
        if (r239 != 1) goto L249;
    L262:
        c3 r240 = c3.f8216c;
    L260:
        r55 = r240;
    L264:
        r122.T(510275656);
        boolean r241 = r122.f(r11) | r122.f(r19);
        if (r143 != 32) goto L267;
        boolean r321 = r410;
    L268:
        boolean r242 = r241 | r321;
        Object r324 = r80.I();
        if (r242 == true) goto L273;
        if (r324 == r152) goto L273;
        S.X r144 = r202;
    L274:
        r122.p(false);
        C0488p r06 = r122;
        AbstractC0590j.a(r55, (B5.c) ((I5.e) r324), a0.f.b(-1172476941, new C0628s2(r58, r67, r11, r19, r66, r40, r53, r05, r59, r50, r442, r57, r45, r522, r70, r72, r47, r144, r432, r54, r60, r68, r77, r78, r79, r69, r292, r21, r31, r323, r73, r74, r75, r48, r162, r76, 1), r06), r06, 384);
    L275:
        C0481l0 r153 = r80.s();
        if (r153 == null) goto L292;
        r153.f6460d = new Q1(r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r81, r82);
        return;
    L292:
        return;
    L273:
        r144 = r202;
        r324 = new W1(r19, r66, r144, r11);
        r122.c0(r324);
        goto L274
    L267:
        r321 = false;
        goto L268
    L249:
        if (r239 == 2) goto L262;
        if (r239 != 13) goto L253;
    L261:
        r240 = c3.f8219f;
        goto L260
    L253:
        if (r239 == 15) goto L261;
        switch(r239) {
            case 9: goto L257;
            case 10: goto L261;
            case 11: goto L262;
            default: goto L264;
        };
    L257:
        if (r53.isEmpty() == true) goto L264;
        r240 = c3.f8219f;
        goto L260
    L263:
        r410 = true;
        r240 = c3.f8215b;
    L243:
        r162 = r142;
        r143 = r714;
        r19 = r36;
        Object r56 = new D0(r58, r47, r202, r36, r66, r11);
        r122.c0(r56);
        r320 = r56;
        goto L244
    L237:
        r319 = false;
    L233:
        r10 = true;
        goto L234
    L232:
        r122 = r80;
    L225:
        r422 = r7;
        r323 = r322;
        r31 = r02;
        r292 = r35;
        Object r715 = new V1(r58, r79, r02, r202, r322, r7, r35, r47, null);
        r80.c0(r715);
        r318 = r715;
        goto L226
    L219:
        r317 = false;
    L212:
        r316 = new a2.A0(r713, 6);
        r80.c0(r316);
    L215:
        r142 = r713;
        goto L216
    L201:
        if (r13.equals(r14.f8424b) == false) goto L203;
        r60 = true;
        goto L204
    L197:
        r532 = r6;
        goto L198
    L193:
        r231 = 0;
        r54 = false;
        goto L194
    L190:
        r230 = r229 + " members";
    L185:
        r203 = r63;
        r40 = S0.r.u(new StringBuilder(), r15.f7916a, "’s Family");
        goto L186
    L184:
        r16 = r314;
        r182 = r711;
        r712 = r30;
        goto L185
    L173:
        if (kotlin.jvm.internal.l.c(r228.f8254e, r63) == true) goto L176;
    L175:
        r48 = null;
    L177:
        r17 = r710;
        r711 = r62;
        goto L175
    L165:
        r227 = null;
        goto L166
    L281:
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    L121:
        r216 = 1;
        r52 = new J5.n(r36, r216);
        r80.c0(r52);
        goto L122
    L111:
        if (r213 == 4) goto L114;
        r214 = P1.f7938a;
        goto L113
    L114:
        r214 = P1.f7951s;
        goto L113
    L104:
        r33 = false;
        goto L105
    L96:
        if ((r42 & 9363) != 9362) goto L101;
        if (r80.z() == false) goto L101;
        r80.N();
        goto L275
    L90:
        if (r80.h(r79) == false) goto L92;
        r27 = 16384;
    L92:
        r210 = r210 | r27;
        goto L93
    L66:
        r29 = 2;
        goto L67
    L59:
        if (r80.f(r74) == false) goto L61;
        int r286 = 536870912;
    L62:
        r26 = r26 | r286;
        goto L63
    L61:
        r286 = 268435456;
        goto L62
    L34:
        r28 = 65536;
        goto L35
    L20:
        if (r80.h(r14) == false) goto L22;
        int r325 = 2048;
    L23:
        r24 = r24 | r325;
        goto L24
    L22:
        r325 = 1024;
        goto L23
    L16:
        r20 = 128;
        goto L17
    L9:
        if (r80.h(r66) == false) goto L11;
        int r204 = 32;
    L12:
        r23 = r23 | r204;
        goto L13
    L11:
        r204 = 16;
        goto L12
    L5:
        r22 = 2;
        goto L6
    }

    public static final void d(P1 r02, S.X r12, S.X r22, P1 r32, B5.c r42, S.X r52) {
        if (g(r12) == false) goto L5;
        return;
    L5:
        r22.setValue("");
        if (r02 != P1.f7946n) goto L8;
    L17:
        f(r32, r42, r22, r52, c3.f8215b);
        return;
    L8:
        if (r02 == P1.f7945m) goto L17;
        if (r02 != P1.f7955w) goto L14;
        f(r32, r42, r22, r52, c3.f8219f);
        return;
    L14:
        if (((List) r52.getValue()).size() <= 1) goto L16;
        r52.setValue(AbstractC1545k.s0((List) r52.getValue()));
        return;
    L16:
        f(r32, r42, r22, r52, c3.f8215b);
    }

    public static final void e(S.X r12, S.X r22, P1 r32) {
        r12.setValue("");
        r22.setValue(AbstractC1545k.D0((List) r22.getValue(), r32));
    }

    public static final void f(P1 r12, B5.c r22, S.X r32, S.X r42, c3 r52) {
        r32.setValue("");
        r42.setValue(v0.c.W(r12));
        r22.invoke(r52);
    }

    public static final boolean g(S.X r02) {
        return ((Boolean) r02.getValue()).booleanValue();
    }

    public static final void h(L5.D r7, S.X r8, S.X r9, String r10, B5.c r11) {
        if (g(r8) == false) goto L5;
        return;
    L5:
        r8.setValue(Boolean.TRUE);
        r9.setValue("");
        L5.F.x(r7, null, new C0636u2(r11, r10, r9, r8, null), 3);
    }

    public static final void i(InterfaceC0271l r17, boolean r18, X0.h r19, boolean r20, long r21, SuspendPointerInputElement r23, C0488p r24, int r25) {
        boolean r02 = true;
        r24.U(-843755800);
        if ((r25 & 6) == 0) goto L5;
        int r12 = r25;
    L14:
        if ((r25 & 48) != 0) goto L21;
        if (r24.g(r18) == false) goto L18;
        int r32 = 32;
    L19:
        r12 = r12 | r32;
        goto L21
    L18:
        r32 = 16;
    L21:
        if ((r25 & 384) != 0) goto L28;
        if (r24.f(r19) == false) goto L25;
        int r33 = 256;
    L26:
        r12 = r12 | r33;
        goto L28
    L25:
        r33 = 128;
    L28:
        if ((r25 & 3072) != 0) goto L35;
        if (r24.g(r20) == false) goto L32;
        int r34 = 2048;
    L33:
        r12 = r12 | r34;
        goto L35
    L32:
        r34 = 1024;
    L35:
        if ((r25 & 24576) != 0) goto L38;
        r12 = r12 | 8192;
    L38:
        if ((196608 & r25) != 0) goto L45;
        if (r24.f(r23) == false) goto L42;
        int r35 = 131072;
    L43:
        r12 = r12 | r35;
        goto L45
    L42:
        r35 = 65536;
    L45:
        if ((74899 & r12) == 74898) goto L47;
    L50:
        r24.P();
        if ((r25 & 1) != 0) goto L53;
    L56:
        int r13 = r12 & (-57345);
        long r14 = 9205357640488583168L;
    L57:
        r24.q();
        X0.h r36 = X0.h.f7270b;
        X0.h r52 = X0.h.f7269a;
        if (r18 == false) goto L67;
        float r16 = K.A.f3157a;
        if (r19 != r52) goto L62;
        if (r20 == true) goto L62;
    L64:
        boolean r37 = true;
    L66:
        boolean r53 = r37;
    L77:
        if (r53 == false) goto L79;
        C0995f r38 = AbstractC0990a.f11136b;
    L80:
        int r6 = r13 & 14;
        if (r6 != 4) goto L83;
    L88:
        boolean r22 = true;
    L90:
        if ((r13 & 112) == 32) goto L93;
        r02 = false;
    L93:
        boolean r03 = (r02 | r22) | r24.g(r53);
        Object r15 = r24.I();
        if (r03 == false) goto L96;
    L97:
        r15 = new C0264e(r17, r18, r53);
        r24.c0(r15);
    L98:
        b(r17, r38, a0.f.b(280174801, new C0262c((i1) r24.k(E0.A0.f1715q), r14, r53, K0.k.a(r23, false, (B5.c) r15), r17), r24), r24, r6 | 384);
        long r54 = r14;
    L99:
        C0481l0 r9 = r24.s();
        if (r9 == null) goto L103;
        r9.f6460d = new C0263d(r17, r18, r19, r20, r54, r23, r25);
        return;
    L103:
        return;
    L96:
        if (r15 != C0480l.f6456a) goto L98;
    L83:
        if ((r13 & 8) != 0) goto L85;
    L87:
        r22 = false;
        goto L90
    L85:
        if (r24.h(r17) == false) goto L87;
    L79:
        r38 = AbstractC0990a.f11135a;
    L62:
        if (r19 != r36) goto L65;
        if (r20 == true) goto L64;
    L65:
        r37 = false;
        goto L66
    L67:
        float r162 = K.A.f3157a;
        if (r19 != r52) goto L70;
        if (r20 == true) goto L70;
    L72:
        boolean r39 = true;
    L74:
        if (r39 == true) goto L76;
        r53 = true;
        goto L77
    L76:
        r53 = false;
    L70:
        if (r19 != r36) goto L73;
        if (r20 == true) goto L72;
    L73:
        r39 = false;
        goto L74
    L53:
        if (r24.x() == true) goto L56;
        r24.N();
        r13 = r12 & (-57345);
        r14 = r21;
        goto L57
    L47:
        if (r24.z() == false) goto L50;
        r24.N();
        r54 = r21;
        goto L99
    L5:
        if ((r25 & 8) != 0) goto L7;
        boolean r110 = r24.f(r17);
    L8:
        if (r110 == false) goto L10;
        int r111 = 4;
    L11:
        r12 = r111 | r25;
        goto L14
    L10:
        r111 = 2;
        goto L11
    L7:
        r110 = r24.h(r17);
        goto L8
    }

    public static final void j(InterfaceC1006q r22, B5.a r32, boolean r42, C0488p r52, int r6) {
        r52.U(2111672474);
        if ((r6 & 6) == 0) goto L5;
        int r02 = r6;
    L11:
        if (r52.h(r32) == false) goto L13;
        int r12 = 32;
    L14:
        int r03 = r02 | r12;
        if (r52.g(r42) == false) goto L17;
        int r13 = 256;
    L19:
        if (((r03 | r13) & 147) == 146) goto L21;
    L24:
        AbstractC0005b.b(r52, AbstractC0990a.b(androidx.compose.foundation.layout.c.j(r22, K.A.f3157a, K.A.f3158b), new C0268i(r32, r42)));
    L25:
        C0481l0 r53 = r52.s();
        if (r53 == null) goto L29;
        r53.f6460d = new C0265f(r22, r32, r42, r6);
        return;
    L29:
        return;
    L21:
        if (r52.z() == false) goto L24;
        r52.N();
        goto L25
    L17:
        r13 = 128;
        goto L19
    L13:
        r12 = 16;
        goto L14
    L5:
        if (r52.f(r22) == false) goto L7;
        int r04 = 4;
    L8:
        r02 = r04 | r6;
        goto L11
    L7:
        r04 = 2;
        goto L8
    }

    public static final long k(float r42, float r52) {
        long r02 = Float.floatToRawIntBits(r42);
        return (Float.floatToRawIntBits(r52) & 4294967295L) | (r02 << 32);
    }

    public static final ArrayList l(ArrayList r6) {
        ArrayList r02 = new ArrayList();
        Iterator r62 = r6.iterator();
    L4:
        if (r62.hasNext() == false) goto L6;
        V2.m r12 = (V2.m) r62.next();
        Bundle r22 = new Bundle();
        r22.putInt("event_type", r12.f7123a);
        r22.putLong("event_timestamp", r12.f7124b);
        r02.add(r22);
        goto L4
    L6:
        return r02;
    }

    public static final void m(S.X r12, S.X r22) {
        e(r12, r22, P1.f7941d);
    }

    public static final Object n(N5.s r42, B5.a r52, InterfaceC1690d r6) {
        if ((r6 instanceof N5.p) == false) goto L7;
        N5.p r02 = (N5.p) r6;
        int r12 = r02.f4345c;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f4345c = r12 - Integer.MIN_VALUE;
    L8:
        Object r62 = r02.f4344b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f4345c;
        if (r22 == 0) goto L18;
        if (r22 != 1) goto L17;
        r52 = r02.f4343a;
        K2.h.R(r62);     // Catch: Throwable -> L14
    L23:
        r52.invoke();
        return C1514n.f14137a;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        K2.h.R(r62);
        if (r02.getContext().get(L5.A.f3530b) != r42) goto L28;
        r02.f4343a = r52;     // Catch: Throwable -> L14
        r02.f4345c = 1;     // Catch: Throwable -> L14
        C0309n r63 = new C0309n(1, AbstractC1693g.H(r02));     // Catch: Throwable -> L14
        r63.s();     // Catch: Throwable -> L14
        N5.r r43 = (N5.r) r42;     // Catch: Throwable -> L14
        r43.a0(new N5.q(r63, 0));     // Catch: Throwable -> L14
        if (r63.r() != r13) goto L23;
        return r13;
    L28:
        throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
    L14:
        th = move-exception;
        r52.invoke();
        throw th;
    L7:
        r02 = new N5.p(r6);
        goto L8
    }

    public static void o(String r02, boolean r12) {
        if (r12 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r02);
    }

    public static void p(Object r02, String r12) {
        if (r02 == null) goto L5;
        return;
    L5:
        throw new NullPointerException(r12);
    }

    public static void q(Object r02, String r12) {
        if (r02 == null) goto L5;
        return;
    L5:
        throw new NullPointerException(r12);
    }

    public static k3.b r(String r22, String r32) {
        L3.a r02 = new L3.a(r22, r32);
        C1266a r23 = k3.b.a(L3.a.class);
        r23.f12919e = 1;
        r23.f12920f = new C0091p(r02, 19);
        return r23.b();
    }

    public static Handler s(Looper r7) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        return (Handler) Handler.class.getDeclaredConstructor(new Class[]{Looper.class, Handler.Callback.class, Boolean.TYPE}).newInstance(new Object[]{r7, null, Boolean.TRUE});
    L14:
        e = e;
    L26:
        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
        return new Handler(r7);
    L12:
        e = e;
    L10:
        e = e;
    L8:
        e = move-exception;
        Throwable r72 = e.getCause();
        if ((r72 instanceof RuntimeException) == true) goto L25;
        if ((r72 instanceof Error) == false) goto L23;
        throw ((Error) r72);
    L23:
        throw new RuntimeException(r72);
    L25:
        throw ((RuntimeException) r72);
    L5:
        return n1.f.a(r7);
    }

    public static final C1279g t(C1181d r20, float r21) {
        int r12 = ((int) Math.ceil(r21)) * 2;
        C1279g r22 = AbstractC0552a.f7626a;
        C1275c r42 = AbstractC0552a.f7627b;
        C1387b r52 = AbstractC0552a.f7628c;
        if (r22 == null) goto L11;
        if (r42 == null) goto L11;
        Bitmap r6 = r22.f13048a;
        if (r12 > r6.getWidth()) goto L11;
        if (r12 > r6.getHeight()) goto L11;
    L10:
        C1279g r8 = r22;
        C1275c r9 = r42;
        if (r52 != null) goto L14;
        C1387b r13 = new C1387b();
        AbstractC0552a.f7628c = r13;
    L15:
        Y0.k r23 = r20.f12479a.getLayoutDirection();
        Bitmap r43 = r8.f13048a;
        long r44 = AbstractC0552a.r(r43.getWidth(), r43.getHeight());
        C1386a r7 = r13.f13597a;
        Y0.b r62 = r7.f13593a;
        Y0.k r15 = r7.f13594b;
        l0.r r132 = r7.f13595c;
        long r11 = r7.f13596d;
        r7.f13593a = r20;
        r7.f13594b = r23;
        r7.f13595c = r9;
        r7.f13596d = r44;
        r9.p();
        C1387b r10 = r13;
        f5.f.k(r10, C1292u.f13066b, r13.f13598b.z(), 58);
        f5.f.k(r10, l0.M.d(4278190080L), AbstractC0552a.r(r21, r21), 120);
        f5.f.f(r13, l0.M.d(4278190080L), r21, I2.b.j(r21, r21), null, 120);
        r9.m();
        r7.f13593a = r62;
        r7.f13594b = r15;
        r7.f13595c = r132;
        r7.f13596d = r11;
        return r8;
    L14:
        r13 = r52;
    L11:
        r22 = l0.M.f(r12, r12, 1);
        AbstractC0552a.f7626a = r22;
        r42 = l0.M.a(r22);
        AbstractC0552a.f7627b = r42;
        goto L10
    }

    public static final boolean u(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static k3.b v(String r32, C0098x r42) {
        C1266a r02 = k3.b.a(L3.a.class);
        r02.f12919e = 1;
        r02.a(k3.i.b(Context.class));
        r02.f12920f = new B3.D(1, r32, r42);
        return r02.b();
    }

    public static final String w(Object r12) {
        return r12 + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static H0.a x(View r22) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return null;
    L5:
        return new H0.a(H0.f.a(r22));
    }

    public static final Class y(kotlin.jvm.internal.e r12) {
        Class r13 = r12.a();
        kotlin.jvm.internal.l.e(r13, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return r13;
    }

    public static final Class z(I5.c r22) {
        kotlin.jvm.internal.l.g(r22, "<this>");
        Class r23 = ((kotlin.jvm.internal.d) r22).a();
        if (r23.isPrimitive() == true) goto L5;
        return r23;
    L5:
        String r02 = r23.getName();
        switch(r02.hashCode()) {
            case -1325958191: goto L41;
            case 104431: goto L37;
            case 3039496: goto L33;
            case 3052374: goto L29;
            case 3327612: goto L25;
            case 3625364: goto L21;
            case 64711720: goto L17;
            case 97526364: goto L13;
            case 109413500: goto L9;
            default: goto L53;
        };
    L53:
        return r23;
    L9:
        if (r02.equals("short") == false) goto L54;
        return Short.class;
    L54:
        return r23;
    L13:
        if (r02.equals("float") == false) goto L55;
        return Float.class;
    L55:
        return r23;
    L17:
        if (r02.equals("boolean") == false) goto L56;
        return Boolean.class;
    L56:
        return r23;
    L21:
        if (r02.equals("void") == false) goto L57;
        return Void.class;
    L57:
        return r23;
    L25:
        if (r02.equals("long") == false) goto L58;
        return Long.class;
    L58:
        return r23;
    L29:
        if (r02.equals("char") == false) goto L59;
        return Character.class;
    L59:
        return r23;
    L33:
        if (r02.equals("byte") == false) goto L60;
        return Byte.class;
    L60:
        return r23;
    L37:
        if (r02.equals("int") == false) goto L61;
        return Integer.class;
    L61:
        return r23;
    L41:
        if (r02.equals("double") == false) goto L62;
        return Double.class;
    L62:
        return r23;
    }

    public abstract void E(Throwable r12);

    public abstract void F(C0092q r12);
}
