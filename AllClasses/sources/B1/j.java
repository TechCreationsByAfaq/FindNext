package b1;

import D0.AbstractC0124f;
import D0.C0138u;
import D0.F;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import e0.AbstractC1005p;
import j0.AbstractC1215d;
import j0.InterfaceC1218g;
import j0.r;
import k0.C1243c;
import k0.C1244d;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final W3.a f9511a = null;

    static {
        f9511a = new W3.a();
    }

    public static final boolean a(View r12, View r22) {
        ViewParent r23 = r22.getParent();
    L3:
        if (r23 == null) goto L8;
        if (r23 == r12.getParent()) goto L6;
        r23 = r23.getParent();
        goto L3
    L6:
        return true;
    L8:
        return false;
    }

    public static final Rect b(InterfaceC1218g r6, View r7, View r8) {
        int[] r12 = new int[2];
        r7.getLocationOnScreen(r12);
        int[] r72 = new int[2];
        r8.getLocationOnScreen(r72);
        r r62 = AbstractC1215d.g(((androidx.compose.ui.focus.b) r6).f9067f);
        if (r62 == null) goto L5;
        C1244d r63 = AbstractC1215d.j(r62);
    L6:
        if (r63 == null) goto L10;
        int r02 = (int) r63.f12875a;
        int r32 = r12[0];
        int r22 = r72[0];
        int r42 = (int) r63.f12876b;
        int r13 = r12[1];
        int r73 = r72[1];
        return new Rect((r02 + r32) - r22, (r42 + r13) - r73, (((int) r63.f12877c) + r32) - r22, (((int) r63.f12878d) + r13) - r73);
    L10:
        return null;
    L5:
        r63 = null;
        goto L6
    }

    public static final View c(AbstractC1005p r12) {
        o r13 = AbstractC0124f.v(r12.f11168a).f1071o;
        if (r13 == null) goto L5;
        View r14 = r13.getInteropView();
    L6:
        if (r14 == null) goto L9;
        return r14;
    L9:
        throw new IllegalStateException("Could not fetch interop view");
    L5:
        r14 = null;
        goto L6
    }

    public static final void d(o r32, F r42) {
        long r02 = ((C0138u) r42.f1052B.f1202c).P(0);
        int r43 = Math.round(C1243c.d(r02));
        int r03 = Math.round(C1243c.e(r02));
        r32.layout(r43, r03, r32.getMeasuredWidth() + r43, r32.getMeasuredHeight() + r03);
    }
}
