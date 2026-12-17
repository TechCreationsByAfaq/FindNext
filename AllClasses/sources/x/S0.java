package x;

import C.C0109k;
import G.C0232d;
import S.C0464d;
import e0.C0991b;
import e0.InterfaceC1007r;
import l0.C1286n;
import o5.C1514n;
import t5.EnumC1740a;
import u.C1761n;
import u.InterfaceC1759l;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class S0 {

    /* renamed from: f, reason: collision with root package name */
    public static final C1761n f16494f = null;

    /* renamed from: a, reason: collision with root package name */
    public final u.o0 f16495a;

    /* renamed from: b, reason: collision with root package name */
    public long f16496b;

    /* renamed from: c, reason: collision with root package name */
    public C1761n f16497c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f16498d;

    /* renamed from: e, reason: collision with root package name */
    public float f16499e;

    static {
        f16494f = new C1761n(0.0f);
    }

    public S0(InterfaceC1759l r32) {
        this.f16495a = r32.a(u.n0.f15798a);
        this.f16496b = Long.MIN_VALUE;
        this.f16497c = f16494f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v4, types: [B5.a] */
    /* JADX WARN: Type inference failed for: r13v4, types: [B5.c] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2, types: [s5.d, x.R0] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [x.S0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b3 -> B:57:0x00b6). Please report as a decompilation issue!!! */
    public final Object a(A.e0 r18, C0109k r19, AbstractC1783c r20) {
        if ((r20 instanceof R0) == false) goto L7;
        R0 r22 = (R0) r20;
        int r32 = r22.f16489l;
        if ((r32 & Integer.MIN_VALUE) == 0) goto L7;
        r22.f16489l = r32 - Integer.MIN_VALUE;
        ?? r23 = r22;
    L8:
        Object r02 = r23.f16487e;
        EnumC1740a r33 = EnumC1740a.f15587a;
        int r42 = r23.f16489l;
        C1761n r52 = f16494f;
        if (r42 == 0) goto L24;
        if (r42 == 1) goto L19;
        if (r42 != 2) goto L18;
        B5.a r34 = (B5.a) r23.f16484b;
        S0 r24 = r23.f16483a;
        K2.h.R(r02);     // Catch: Throwable -> L15
        r23 = r24;
    L48:
        r34.invoke();     // Catch: Throwable -> L15
        S0 r25 = r23;
    L49:
        r25.f16496b = Long.MIN_VALUE;
        r25.f16497c = r52;
        r25.f16498d = false;
        return C1514n.f14137a;
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        float r43 = r23.f16486d;
        ?? r12 = r23.f16485c;
        ?? r13 = (B5.c) r23.f16484b;
        S0 r14 = r23.f16483a;
        K2.h.R(r02);     // Catch: Throwable -> L22
        A.e0 r03 = r13;
        float r132 = r43;
        S0 r44 = r14;
        R0 r122 = r23;
        C0109k r26 = r12;
    L57:
        r26.invoke();     // Catch: Throwable -> L51
        if (r132 != 0.0f) goto L32;
    L33:
        S0 r16 = r44;
        C0109k r45 = r26;
        S0 r27 = r16;
        if (Math.abs(r27.f16499e) != 0.0f) goto L44;
        r25 = r27;
        goto L49
    L44:
        C1286n r8 = new C1286n(11, r27, r03);     // Catch: Throwable -> L15
        r122.f16483a = r27;     // Catch: Throwable -> L15
        r122.f16484b = r45;     // Catch: Throwable -> L15
        r122.f16485c = null;     // Catch: Throwable -> L15
        r122.f16489l = 2;     // Catch: Throwable -> L15
        if (C0464d.H(r122.getContext()).b(r8, r122) != r33) goto L47;
        return r33;
    L47:
        r34 = r45;
        r23 = r27;
    L32:
        if (Math.abs(r44.f16499e) < 0.01f) goto L33;
        C0232d r142 = new C0232d(r44, r132, r03);     // Catch: Throwable -> L51
        r122.f16483a = r44;     // Catch: Throwable -> L51
        r122.f16484b = r03;     // Catch: Throwable -> L51
        r122.f16485c = r26;     // Catch: Throwable -> L51
        r122.f16486d = r132;     // Catch: Throwable -> L51
        r122.f16489l = 1;     // Catch: Throwable -> L51
        if (C0464d.H(r122.getContext()).b(r142, r122) != r33) goto L57;
        return r33;
    L51:
        th = th;
        r23 = r44;
    L53:
        r23.f16496b = Long.MIN_VALUE;
        r23.f16497c = r52;
        r23.f16498d = false;
        throw th;
    L22:
        th = th;
        r23 = r14;
        goto L53
    L24:
        K2.h.R(r02);
        if (this.f16498d == true) goto L56;
        InterfaceC1007r r04 = (InterfaceC1007r) r23.getContext().get(C0991b.f11155u);
        if (r04 == null) goto L29;
        float r05 = r04.h();
    L30:
        this.f16498d = true;
        r132 = r05;
        r44 = this;
        r122 = r23;
        r03 = r18;
        r26 = r19;
        goto L32
    L29:
        r05 = 1.0f;
        goto L30
    L56:
        throw new IllegalStateException("animateToZero called while previous animation is running");
    L15:
        th = th;
    L7:
        r23 = new R0(this, r20);
        goto L8
    }
}
