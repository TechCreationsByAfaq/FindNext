package androidx.compose.foundation.lazy.layout;

import A.C0023q;
import B.A;
import B.C0047p;
import B.C0049s;
import B.RunnableC0033b;
import B.S;
import B.r;
import B.z;
import B0.W;
import B0.Z;
import B5.c;
import B5.e;
import B5.f;
import I.v;
import S.C0480l;
import S.C0488p;
import S.D;
import S.Q;
import S.X;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b0.InterfaceC0715c;
import e0.InterfaceC1006q;
import java.util.Arrays;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class a extends m implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f9000a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1006q f9001b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f9002c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X f9003d;

    public a(z r12, InterfaceC1006q r22, e r32, X r42) {
        this.f9000a = r12;
        this.f9001b = r22;
        this.f9002c = r32;
        this.f9003d = r42;
        super(3);
    }

    @Override // B5.f
    public final Object invoke(Object r18, Object r19, Object r20) {
        InterfaceC0715c r52 = (InterfaceC0715c) r18;
        C0488p r6 = (C0488p) r19;
        ((Number) r20).intValue();
        Object r7 = r6.I();
        Q r8 = C0480l.f6456a;
        if (r7 != r8) goto L5;
        r7 = new C0047p(r52, new C0049s(this.f9003d, 0));
        r6.c0(r7);
    L5:
        C0047p r72 = (C0047p) r7;
        Object r53 = r6.I();
        if (r53 != r8) goto L8;
        r53 = new Z(new v(r72));
        r6.c0(r53);
    L8:
        Z r54 = (Z) r53;
        z r15 = this.f9000a;
        if (r15 == null) goto L34;
        r6.T(205264983);
        r6.T(6622915);
        B.Q r9 = S.f323a;
        if (r9 == null) goto L13;
        r6.T(1213893039);
        r6.p(false);
        B.Q r13 = r9;
    L18:
        r6.p(false);
        Object[] r14 = {r15, r72, r54, r13};
        boolean r92 = ((r6.f(r15) | r6.h(r72)) | r6.h(r54)) | r6.h(r13);
        Object r10 = r6.I();
        if (r92 == true) goto L23;
        if (r10 == r8) goto L23;
        Object[] r42 = r14;
    L24:
        c r102 = (c) r10;
        Object[] r12 = Arrays.copyOf(r42, 4);
        int r32 = r12.length;
        int r43 = 0;
        boolean r93 = false;
    L25:
        if (r43 >= r32) goto L27;
        r93 = r93 | r6.f(r12[r43]);
        r43 = r43 + 1;
        goto L25
    L27:
        Object r16 = r6.I();
        if (r93 == true) goto L32;
        if (r16 == r8) goto L32;
    L33:
        r6.p(false);
    L35:
        int r17 = A.f266a;
        InterfaceC1006q r110 = this.f9001b;
        if (r15 == null) goto L41;
        InterfaceC1006q r22 = r110.e(new TraversablePrefetchStateModifierElement(r15));
        if (r22 == null) goto L41;
        r110 = r22;
    L41:
        boolean r23 = r6.f(r72);
        e r33 = this.f9002c;
        boolean r24 = r23 | r6.f(r33);
        Object r44 = r6.I();
        if (r24 == true) goto L44;
        if (r44 == r8) goto L44;
    L45:
        W.b(r54, r110, (e) r44, r6, 8);
        return C1514n.f14137a;
    L44:
        r44 = new C0023q(3, r72, r33);
        r6.c0(r44);
    L32:
        r6.c0(new D(r102));
    L23:
        r42 = r14;
        r r122 = new r(r15, r72, r54, r13, 0);
        r6.c0(r122);
        r10 = r122;
        goto L24
    L13:
        r6.T(1213931944);
        View r94 = (View) r6.k(AndroidCompositionLocals_androidKt.f9095f);
        boolean r103 = r6.f(r94);
        Object r11 = r6.I();
        if (r103 == true) goto L16;
        if (r11 == r8) goto L16;
    L17:
        r6.p(false);
        r13 = (RunnableC0033b) r11;
    L16:
        r11 = new RunnableC0033b(r94);
        r6.c0(r11);
        goto L17
    L34:
        r6.T(205858881);
        r6.p(false);
        goto L35
    }
}
