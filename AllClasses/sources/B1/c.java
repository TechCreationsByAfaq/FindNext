package b1;

import C.C0110l;
import D0.j0;
import E0.B;
import android.view.MotionEvent;
import o5.C1514n;

/* loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9471a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f9472b;

    public /* synthetic */ c(o r12, int r22) {
        this.f9471a = r22;
        this.f9472b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r42) {
        switch(this.f9471a) {
            case 0: goto L10;
            default: goto L4;
        };
    L4:
        MotionEvent r43 = (MotionEvent) r42;
        int r02 = r43.getActionMasked();
        o r12 = this.f9472b;
        switch(r02) {
            case 0: goto L7;
            case 1: goto L7;
            case 2: goto L7;
            case 3: goto L7;
            case 4: goto L7;
            case 5: goto L7;
            case 6: goto L7;
            default: goto L6;
        };
    L6:
        boolean r44 = r12.dispatchGenericMotionEvent(r43);
    L9:
        return Boolean.valueOf(r44);
    L7:
        r44 = r12.dispatchTouchEvent(r43);
        goto L9
    L10:
        j0 r45 = (j0) r42;
        if ((r45 instanceof B) == false) goto L13;
        B r46 = (B) r45;
    L14:
        o r03 = this.f9472b;
        if (r46 == null) goto L19;
        C0110l r13 = new C0110l(7, r46, r03);
        U.d r47 = r46.f1782v0;
        if (r47.i(r13) == true) goto L19;
        r47.b(r13);
    L19:
        r03.removeAllViewsInLayout();
        return C1514n.f14137a;
    L13:
        r46 = null;
        goto L14
    }
}
