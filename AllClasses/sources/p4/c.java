package P4;

import androidx.lifecycle.C0705v;
import androidx.lifecycle.EnumC0698n;
import androidx.lifecycle.EnumC0699o;
import androidx.lifecycle.InterfaceC0703t;
import androidx.lifecycle.r;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5594a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5595b;

    public /* synthetic */ c(Object r12, int r22) {
        this.f5594a = r22;
        this.f5595b = r12;
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC0703t r42, EnumC0698n r52) {
        switch(this.f5594a) {
            case 0: goto L11;
            default: goto L4;
        };
    L4:
        V1.d r43 = (V1.d) this.f5595b;
        l.g(r43, "this$0");
        if (r52 != EnumC0698n.ON_START) goto L8;
        r43.f7086c = true;
        return;
    L8:
        if (r52 != EnumC0698n.ON_STOP) goto L23;
        r43.f7086c = false;
        return;
    L23:
        return;
    L11:
        d r44 = (d) this.f5595b;
        l.g(r44, "this$0");
        C0705v r02 = r44.f5597b;
        if (r02.f9412c.compareTo(EnumC0699o.f9403c) < 0) goto L14;
        boolean r12 = true;
    L16:
        if (r44.f5598c == true) goto L20;
        if (r12 == true) goto L19;
        return;
    L19:
        if (r52 == EnumC0698n.ON_DESTROY) goto L20;
        return;
    L20:
        r02.d(r52);
        return;
    L14:
        r12 = false;
        goto L16
    }
}
