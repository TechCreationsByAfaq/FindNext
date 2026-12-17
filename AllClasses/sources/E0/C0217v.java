package E0;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import j0.AbstractC1215d;
import j0.C1213b;
import j0.InterfaceC1218g;
import k0.C1244d;
import o5.C1514n;
import v0.C1820a;

/* renamed from: E0.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0217v extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2127a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f2128b;

    public /* synthetic */ C0217v(B r12, int r22) {
        this.f2127a = r22;
        this.f2128b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r11) {
        switch(this.f2127a) {
            case 0: goto L18;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        B r12 = this.f2128b;
        return new C0188g0(r12, r12.getTextInputService(), (L5.D) r11);
    L6:
        B5.a r112 = (B5.a) r11;
        B r02 = this.f2128b;
        Handler r13 = r02.getHandler();
        if (r13 == null) goto L9;
        Looper r14 = r13.getLooper();
    L11:
        if (r14 != Looper.myLooper()) goto L13;
        r112.invoke();
    L17:
        return C1514n.f14137a;
    L13:
        Handler r03 = r02.getHandler();
        if (r03 == null) goto L17;
        r03.post(new RunnableC0225z(r112, 0));
        goto L17
    L9:
        r14 = null;
        goto L11
    L18:
        KeyEvent r113 = ((v0.b) r11).f16122a;
        B r04 = this.f2128b;
        r04.getClass();
        long r15 = v0.c.O(r113);
        boolean r42 = true;
        if (C1820a.a(r15, C1820a.f16115h) == false) goto L26;
        if (r113.isShiftPressed() == false) goto L23;
        int r16 = 2;
    L24:
        C1213b r22 = new C1213b(r16);
    L59:
        if (r22 == null) goto L115;
        if (u4.c.o(v0.c.U(r113), 2) == false) goto L115;
        C1244d r114 = r04.A();
        InterfaceC1218g r17 = r04.getFocusOwner();
        C0215u r32 = new C0215u(r22, 1);
        int r7 = r22.f12625a;
        Boolean r18 = ((androidx.compose.ui.focus.b) r17).c(r7, r114, r32);
        if (r18 == null) goto L66;
        boolean r19 = r18.booleanValue();
    L67:
        if (r19 == false) goto L70;
        return Boolean.TRUE;
    L70:
        if (C1213b.a(r7, 1) == false) goto L72;
        boolean r110 = true;
    L73:
        if (r110 == false) goto L124;
        Integer r111 = AbstractC1215d.J(r7);
        if (r111 == null) goto L113;
        int r115 = r111.intValue();
        if (r114 == null) goto L80;
        Rect r116 = l0.M.B(r114);
    L81:
        if (r116 == null) goto L111;
        View r33 = r04;
    L83:
        if (r33 == null) goto L94;
        FocusFinder r52 = FocusFinder.getInstance();
        View r8 = r04.getRootView();
        kotlin.jvm.internal.l.e(r8, "null cannot be cast to non-null type android.view.ViewGroup");
        r33 = r52.findNextFocus((ViewGroup) r8, r33, r115);
        if (r33 == null) goto L83;
        if (r33.equals(r04) == true) goto L96;
        ViewParent r53 = r33.getParent();
    L90:
        if (r53 == null) goto L96;
        if (r53 == r04) goto L83;
        r53 = r53.getParent();
    L96:
        if (kotlin.jvm.internal.l.c(r33, r04) == false) goto L99;
        r33 = null;
    L99:
        if (r33 == null) goto L104;
        if (AbstractC1215d.E(r33, Integer.valueOf(r115), r116) == false) goto L104;
        return Boolean.TRUE;
    L104:
        if (((androidx.compose.ui.focus.b) r04.getFocusOwner()).a(r7, false, false) == false) goto L126;
        Boolean r117 = ((androidx.compose.ui.focus.b) r04.getFocusOwner()).c(r7, null, new C0215u(r22, 0));
        if (r117 == null) goto L127;
        r42 = r117.booleanValue();
    L127:
        return Boolean.valueOf(r42);
    L126:
        return Boolean.TRUE;
    L94:
        r33 = null;
        goto L96
    L111:
        throw new IllegalStateException("Invalid rect");
    L80:
        r116 = null;
        goto L81
    L113:
        throw new IllegalStateException("Invalid focus direction");
    L124:
        return Boolean.FALSE;
    L72:
        r110 = C1213b.a(r7, 2);
        goto L73
    L66:
        r19 = true;
    L115:
        return Boolean.FALSE;
    L23:
        r16 = 1;
        goto L24
    L26:
        if (C1820a.a(r15, C1820a.f16114f) == false) goto L29;
        r22 = new C1213b(4);
        goto L59
    L29:
        if (C1820a.a(r15, C1820a.f16113e) == false) goto L32;
        r22 = new C1213b(3);
        goto L59
    L32:
        if (C1820a.a(r15, C1820a.f16111c) == false) goto L34;
        boolean r34 = true;
    L35:
        if (r34 == false) goto L38;
        r22 = new C1213b(5);
        goto L59
    L38:
        if (C1820a.a(r15, C1820a.f16112d) == false) goto L40;
        boolean r35 = true;
    L41:
        if (r35 == false) goto L44;
        r22 = new C1213b(6);
        goto L59
    L44:
        if (C1820a.a(r15, C1820a.g) == false) goto L46;
        boolean r36 = true;
    L47:
        if (r36 == false) goto L49;
        boolean r37 = true;
    L50:
        if (r37 == false) goto L53;
        r22 = new C1213b(7);
        goto L59
    L53:
        if (C1820a.a(r15, C1820a.f16110b) == false) goto L55;
        boolean r118 = true;
    L56:
        if (r118 == false) goto L58;
        r22 = new C1213b(8);
        goto L59
    L58:
        r22 = null;
        goto L59
    L55:
        r118 = C1820a.a(r15, C1820a.j);
        goto L56
    L49:
        r37 = C1820a.a(r15, C1820a.f16119m);
        goto L50
    L46:
        r36 = C1820a.a(r15, C1820a.f16116i);
        goto L47
    L40:
        r35 = C1820a.a(r15, C1820a.f16118l);
        goto L41
    L34:
        r34 = C1820a.a(r15, C1820a.f16117k);
        goto L35
    }
}
