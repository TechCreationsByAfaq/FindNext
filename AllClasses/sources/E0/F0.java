package E0;

import D0.AbstractC0124f;
import android.view.DragEvent;
import android.view.View;
import androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1;
import h0.C1137d;
import h0.C1138e;
import h0.InterfaceC1135b;
import r.C1592a;
import r.C1597f;

/* loaded from: classes.dex */
public final class F0 implements View.OnDragListener, InterfaceC1135b {

    /* renamed from: a, reason: collision with root package name */
    public final C1138e f1812a;

    /* renamed from: b, reason: collision with root package name */
    public final C1597f f1813b;

    /* renamed from: c, reason: collision with root package name */
    public final DragAndDropModifierOnDragListener$modifier$1 f1814c;

    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1] */
    public F0() {
        this.f1812a = new C1138e();
        this.f1813b = new C1597f(0);
        this.f1814c = new DragAndDropModifierOnDragListener$modifier$1(this);
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View r52, DragEvent r6) {
        x2.i r53 = new x2.i(r6, 17);
        int r62 = r6.getAction();
        C1138e r02 = this.f1812a;
        D0.s0 r12 = D0.s0.f1313a;
        switch(r62) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L25;
            case 4: goto L7;
            case 5: goto L6;
            case 6: goto L5;
            default: goto L27;
        };
    L5:
        r02.w0(r53);
        return false;
    L6:
        r02.v0(r53);
        return false;
    L7:
        F4.b r63 = new F4.b(r53, 2);
        if (r63.invoke(r02) != r12) goto L28;
        AbstractC0124f.z(r02, r63);
        return false;
    L28:
        return false;
    L12:
        r02.x0(r53);
        return false;
    L13:
        kotlin.jvm.internal.t r64 = new kotlin.jvm.internal.t();
        C1137d r22 = new C1137d(r53, r02, r64);
        if (r22.invoke(r02) != r12) goto L17;
        AbstractC0124f.z(r02, r22);
    L17:
        boolean r23 = r64.f12977a;
        C1597f r65 = this.f1813b;
        r65.getClass();
        C1592a r03 = new C1592a(r65);
    L19:
        if (r03.hasNext() == false) goto L29;
        ((C1138e) r03.next()).y0(r53);
        goto L19
    L29:
        return r23;
    L27:
        return false;
    L25:
        return r02.u0(r53);
    }
}
