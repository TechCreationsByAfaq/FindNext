package P;

import A.AbstractC0014h;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0481l0;
import S.C0488p;
import S.InterfaceC0473h0;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C0997h;
import e0.C1003n;
import e0.InterfaceC1006q;

/* renamed from: P.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0406f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f5113a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public static final float f5114b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    public static final float f5115c = 0.0f;

    /* renamed from: d, reason: collision with root package name */
    public static final float f5116d = 0.0f;

    /* renamed from: e, reason: collision with root package name */
    public static final float f5117e = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    public static final float f5118f = 0.0f;

    static {
        float r02 = 48;
        f5113a = r02;
        f5114b = r02;
        f5115c = 12;
        f5116d = 8;
        f5117e = 112;
        f5118f = 280;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v6 ??, still in use, count: 1, list:
          (r1v6 ?? I:java.lang.Object) from 0x022e: INVOKE (r38v0 ?? I:S.p), (r1v6 ?? I:java.lang.Object) VIRTUAL call: S.p.c0(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:559)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final void a(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v6 ??, still in use, count: 1, list:
          (r1v6 ?? I:java.lang.Object) from 0x022e: INVOKE (r38v0 ?? I:S.p), (r1v6 ?? I:java.lang.Object) VIRTUAL call: S.p.c0(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:559)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r28v0 ??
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

    public static final void b(a0.a r16, B5.a r17, C1003n r18, boolean r19, C0402d0 r20, A.h0 r21, C0488p r22, int r23) {
        r22.U(-1564716777);
        if ((r23 & 6) == 0) goto L5;
        int r24 = r23;
    L11:
        if ((r23 & 48) != 0) goto L18;
        if (r22.h(r17) == false) goto L15;
        int r32 = 32;
    L16:
        r24 = r24 | r32;
        goto L18
    L15:
        r32 = 16;
    L18:
        if ((r23 & 384) != 0) goto L25;
        if (r22.f(r18) == false) goto L22;
        int r33 = 256;
    L23:
        r24 = r24 | r33;
        goto L25
    L22:
        r33 = 128;
    L25:
        if ((r23 & 3072) != 0) goto L32;
        if (r22.h(null) == false) goto L29;
        int r34 = 2048;
    L30:
        r24 = r24 | r34;
        goto L32
    L29:
        r34 = 1024;
    L32:
        if ((r23 & 24576) != 0) goto L39;
        if (r22.h(null) == false) goto L36;
        int r35 = 16384;
    L37:
        r24 = r24 | r35;
        goto L39
    L36:
        r35 = 8192;
    L39:
        if ((196608 & r23) != 0) goto L46;
        if (r22.g(r19) == false) goto L43;
        int r36 = 131072;
    L44:
        r24 = r24 | r36;
        goto L46
    L43:
        r36 = 65536;
    L46:
        if ((1572864 & r23) != 0) goto L53;
        if (r22.f(r20) == false) goto L50;
        int r37 = 1048576;
    L51:
        r24 = r24 | r37;
        goto L53
    L50:
        r37 = 524288;
    L53:
        if ((12582912 & r23) != 0) goto L60;
        if (r22.f(r21) == false) goto L57;
        int r38 = 8388608;
    L58:
        r24 = r24 | r38;
        goto L60
    L57:
        r38 = 4194304;
    L60:
        if ((100663296 & r23) != 0) goto L67;
        if (r22.f(null) == false) goto L64;
        int r39 = 67108864;
    L65:
        r24 = r24 | r39;
        goto L67
    L64:
        r39 = 33554432;
    L67:
        if ((r24 & 38347923) == 38347922) goto L69;
    L72:
        InterfaceC1006q r25 = androidx.compose.foundation.a.c(r18, null, F0.a(true, 0.0f, r22, 6, 6), r19, null, r17, 24).e(androidx.compose.foundation.layout.c.f8990a);
        float r310 = f5114b;
        float r42 = f5118f;
        InterfaceC1006q r26 = androidx.compose.foundation.layout.b.g(androidx.compose.foundation.layout.c.l(r25, f5117e, r310, r42, 8), r21);
        C0997h r311 = C0991b.f11150p;
        A.n0 r312 = A.l0.b(AbstractC0014h.f131a, r311, r22, 48);
        int r43 = r22.f6496P;
        InterfaceC0473h0 r6 = r22.m();
        InterfaceC1006q r27 = AbstractC0990a.d(r22, r26);
        InterfaceC0129k.g.getClass();
        C0127i r7 = C0128j.f1283b;
        r22.W();
        if (r22.f6495O == false) goto L75;
        r22.l(r7);
    L76:
        C0464d.T(C0128j.f1287f, r22, r312);
        C0464d.T(C0128j.f1286e, r22, r6);
        C0126h r313 = C0128j.g;
        if (r22.f6495O == false) goto L79;
    L80:
        f5.f.w(r43, r22, r43, r313);
    L81:
        C0464d.T(C0128j.f1285d, r22, r27);
        r1.a(((w1) r22.k(x1.f5513a)).f5498m, a0.f.b(1065051884, new C0404e0(r20, r19, r16), r22), r22, 48);
        r22.p(true);
    L82:
        C0481l0 r8 = r22.s();
        if (r8 == null) goto L86;
        r8.f6460d = new V(r16, r17, r18, r19, r20, r21, r23);
        return;
    L86:
        return;
    L79:
        if (kotlin.jvm.internal.l.c(r22.I(), Integer.valueOf(r43)) == true) goto L81;
    L75:
        r22.f0();
        goto L76
    L69:
        if (r22.z() == false) goto L72;
        r22.N();
        goto L82
    L5:
        if (r22.h(r16) == false) goto L7;
        int r28 = 4;
    L8:
        r24 = r28 | r23;
        goto L11
    L7:
        r28 = 2;
        goto L8
    }
}
