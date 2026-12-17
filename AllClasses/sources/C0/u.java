package c0;

import B.C0045n;
import D0.C0123e;
import S.C0464d;
import S.C0486o;
import java.util.HashMap;
import r.C1585C;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final B5.c f9711a;

    /* renamed from: b, reason: collision with root package name */
    public Object f9712b;

    /* renamed from: c, reason: collision with root package name */
    public r.w f9713c;

    /* renamed from: d, reason: collision with root package name */
    public int f9714d;

    /* renamed from: e, reason: collision with root package name */
    public final C.y f9715e;

    /* renamed from: f, reason: collision with root package name */
    public final r.z f9716f;
    public final C1585C g;

    /* renamed from: h, reason: collision with root package name */
    public final U.d f9717h;

    /* renamed from: i, reason: collision with root package name */
    public final C0486o f9718i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public final C.y f9719k;

    /* renamed from: l, reason: collision with root package name */
    public final HashMap f9720l;

    public u(B5.c r22) {
        this.f9711a = r22;
        this.f9714d = -1;
        this.f9715e = new C.y(8);
        this.f9716f = new r.z();
        this.g = new C1585C();
        this.f9717h = new U.d(new S.C[16]);
        this.f9718i = new C0486o(this, 1);
        this.f9719k = new C.y(8);
        this.f9720l = new HashMap();
    }

    public final void a(Object r21, C0045n r22, B5.a r23) {
        Object r24 = this.f9712b;
        r.w r32 = this.f9713c;
        int r42 = this.f9714d;
        this.f9712b = r21;
        this.f9713c = (r.w) this.f9716f.e(r21);
        if (this.f9714d != (-1)) goto L5;
        this.f9714d = m.k().d();
    L5:
        C0486o r02 = this.f9718i;
        U.d r52 = C0464d.D();
        r52.b(r02);     // Catch: Throwable -> L37
        r.e(r22, r23);     // Catch: Throwable -> L37
        r52.o(r52.f6956c - 1);
        Object r03 = this.f9712b;
        kotlin.jvm.internal.l.d(r03);
        int r53 = this.f9714d;
        r.w r7 = this.f9713c;
        if (r7 == null) goto L35;
        long[] r8 = r7.f15077a;
        int r9 = r8.length - 2;
        if (r9 < 0) goto L35;
        int r11 = 0;
    L12:
        long r12 = r8[r11];
        if (((((~r12) << 7) & r12) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L32;
        int r15 = 8;
        int r14 = 8 - ((~(r11 - r9)) >>> 31);
        int r10 = 0;
    L15:
        if (r10 >= r14) goto L29;
        if ((r12 & 255) >= 128) goto L27;
        int r6 = (r11 << 3) + r10;
        Object r152 = r7.f15078b[r6];
        long[] r16 = r8;
        if (r7.f15079c[r6] == r53) goto L21;
        boolean r82 = true;
    L22:
        if (r82 == false) goto L24;
        d(r03, r152);
    L24:
        if (r82 == false) goto L26;
        r7.e(r6);
    L26:
        int r62 = 8;
    L28:
        r12 = r12 >> r62;
        r10 = r10 + 1;
        r15 = r62;
        r8 = r16;
        goto L15
    L21:
        r82 = false;
        goto L22
    L27:
        r16 = r8;
        r62 = r15;
        goto L28
    L29:
        long[] r162 = r8;
        if (r14 != r15) goto L35;
    L33:
        if (r11 == r9) goto L35;
        r11 = r11 + 1;
        r8 = r162;
        goto L12
    L32:
        r162 = r8;
    L35:
        this.f9712b = r24;
        this.f9713c = r32;
        this.f9714d = r42;
        return;
    L37:
        th = move-exception;
        r52.o(r52.f6956c - 1);
        throw th;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final boolean b(java.util.Set r46) {
        /*  JADX ERROR: Simple mode code generation failed
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0004: IGET (r2v0 ?? I:java.util.HashMap) = (r45v0 'this' c0.u A[IMMUTABLE_TYPE, THIS]) A[DECLARE_VAR] (LINE:5) c0.u.l java.util.HashMap in method: c0.u.b(java.util.Set):boolean, file: classes.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:355)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:323)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:286)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.ArgType.getPrimitiveType()" because "type" is null
            	at jadx.core.codegen.ClassGen.useType(ClassGen.java:554)
            	at jadx.core.codegen.InsnGen.useType(InsnGen.java:269)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:166)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:159)
            	at jadx.core.codegen.InsnGen.assignVar(InsnGen.java:152)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:299)
            	... 11 more
            */
        /*
            Method dump skipped, instructions count: 1856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c0.u.b(java.util.Set):boolean");
    }

    public final void c(Object r21, int r22, Object r23, r.w r24) {
        if (this.j <= 0) goto L5;
        return;
    L5:
        int r42 = r24.b(r21);
        if (r42 >= 0) goto L8;
        r42 = ~r42;
        int r6 = -1;
    L9:
        r24.f15078b[r42] = r21;
        r24.f15079c[r42] = r22;
        if ((r21 instanceof S.C) == false) goto L30;
        if (r6 == r22) goto L30;
        S.B r25 = ((S.C) r21).g();
        this.f9720l.put(r21, r25.f6320f);
        r.w r26 = r25.f6319e;
        C.y r32 = this.f9719k;
        r32.x(r21);
        Object[] r7 = r26.f15078b;
        long[] r27 = r26.f15077a;
        int r8 = r27.length - 2;
        if (r8 < 0) goto L30;
        int r10 = 0;
    L15:
        long r11 = r27[r10];
        if (((((~r11) << 7) & r11) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L27;
        int r13 = 8 - ((~(r10 - r8)) >>> 31);
        int r15 = 0;
    L18:
        if (r15 >= r13) goto L26;
        if ((r11 & 255) >= 128) goto L25;
        y r9 = (y) r7[(r10 << 3) + r15];
        if ((r9 instanceof z) == false) goto L24;
        ((z) r9).d(2);
    L24:
        r32.c(r9, r21);
    L25:
        r11 = r11 >> 8;
        r15 = r15 + 1;
        goto L18
    L26:
        if (r13 != 8) goto L30;
    L27:
        if (r10 == r8) goto L30;
        r10 = r10 + 1;
    L30:
        if (r6 == (-1)) goto L32;
        return;
    L32:
        if ((r21 instanceof z) == false) goto L34;
        ((z) r21).d(2);
    L34:
        this.f9715e.c(r21, r23);
        return;
    L8:
        r6 = r24.f15079c[r42];
        goto L9
    }

    public final void d(Object r22, Object r32) {
        C.y r02 = this.f9715e;
        r02.w(r32, r22);
        if ((r32 instanceof S.C) == true) goto L5;
        return;
    L5:
        if (((r.z) r02.f877b).b(r32) == true) goto L9;
        this.f9719k.x(r32);
        this.f9720l.remove(r32);
        return;
    }

    public final void e() {
        C0123e r12 = C0123e.f1257l;
        r.z r22 = this.f9716f;
        long[] r32 = r22.f15089a;
        int r42 = r32.length - 2;
        if (r42 < 0) goto L46;
        int r6 = 0;
    L5:
        long r7 = r32[r6];
        char r11 = 7;
        long r122 = -9187201950435737472L;
        if (((((~r7) << 7) & r7) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L43;
        int r10 = 8;
        int r9 = 8 - ((~(r6 - r42)) >>> 31);
        int r14 = 0;
    L8:
        if (r14 >= r9) goto L40;
        if ((r7 & 255) >= 128) goto L38;
        int r52 = (r6 << 3) + r14;
        Object r15 = r22.f15090b[r52];
        r.w r102 = (r.w) r22.f15091c[r52];
        Boolean r17 = (Boolean) r12.invoke(r15);
        if (r17.booleanValue() == false) goto L33;
        Object[] r123 = r102.f15078b;
        int[] r13 = r102.f15079c;
        long[] r103 = r102.f15077a;
        int r112 = r103.length - 2;
        C0123e r26 = r12;
        long[] r27 = r32;
        int r28 = r42;
        if (r112 < 0) goto L32;
        int r16 = 0;
    L16:
        long r33 = r103[r16];
        int r29 = r9;
        long[] r30 = r103;
        char r25 = 7;
        long r23 = -9187201950435737472L;
        if (((((~r33) << 7) & r33) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L29;
        int r92 = 8 - ((~(r16 - r112)) >>> 31);
        int r104 = 0;
    L19:
        if (r104 >= r92) goto L26;
        if ((r33 & 255) >= 128) goto L24;
        int r31 = (r16 << 3) + r104;
        int r322 = r6;
        Object r62 = r123[r31];
        int r312 = r13[r31];
        d(r15, r62);
    L25:
        r33 = r33 >> 8;
        r104 = r104 + 1;
        r6 = r322;
        goto L19
    L24:
        r322 = r6;
        goto L25
    L26:
        int r323 = r6;
        if (r92 != 8) goto L35;
    L30:
        if (r16 == r112) goto L35;
        r16 = r16 + 1;
        r9 = r29;
        r103 = r30;
        r6 = r323;
    L35:
        if (r17.booleanValue() == false) goto L37;
        r22.h(r52);
    L37:
        int r18 = 8;
    L39:
        r7 = r7 >> r18;
        r14 = r14 + 1;
        r10 = r18;
        r122 = r23;
        r11 = r25;
        r12 = r26;
        r32 = r27;
        r42 = r28;
        r9 = r29;
        r6 = r323;
        goto L8
    L29:
        r323 = r6;
        goto L30
    L32:
        r323 = r6;
        r29 = r9;
        r23 = -9187201950435737472L;
        r25 = 7;
        goto L35
    L33:
        r26 = r12;
        r27 = r32;
        r28 = r42;
        r323 = r6;
        r29 = r9;
        r25 = r11;
        r23 = r122;
        goto L35
    L38:
        r26 = r12;
        r27 = r32;
        r28 = r42;
        r323 = r6;
        r29 = r9;
        r25 = r11;
        r23 = r122;
        r18 = r10;
        goto L39
    L40:
        C0123e r262 = r12;
        long[] r272 = r32;
        int r282 = r42;
        int r324 = r6;
        if (r9 != r10) goto L55;
        r42 = r282;
        int r53 = r324;
    L44:
        if (r53 == r42) goto L56;
        r6 = r53 + 1;
        r12 = r262;
        r32 = r272;
        goto L5
    L56:
        return;
    L55:
        return;
    L43:
        r262 = r12;
        r272 = r32;
        r53 = r6;
        goto L44
    }
}
