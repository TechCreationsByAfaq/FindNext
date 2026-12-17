package o;

import android.content.Context;
import android.view.View;
import com.neartrack.familygps.R;

/* renamed from: o.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1440e extends n.w {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f13778l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C1448i f13779m;

    public C1440e(C1448i r8, Context r9, n.l r10, View r11) {
        this.f13778l = 1;
        this.f13779m = r8;
        super(R.attr.actionOverflowMenuStyle, r9, r11, r10, true);
        this.f13589f = 8388613;
        C2.f r82 = r8.f13819B;
        this.f13590h = r82;
        n.t r92 = this.f13591i;
        if (r92 == null) goto L6;
        r92.j(r82);
        return;
    }

    @Override // n.w
    public final void c() {
        switch(this.f13778l) {
            case 0: goto L9;
            default: goto L4;
        };
    L4:
        C1448i r02 = this.f13779m;
        n.l r12 = r02.f13822c;
        if (r12 == null) goto L7;
        r12.c(true);
    L7:
        r02.f13838x = null;
        super.c();
        return;
    L9:
        C1448i r13 = this.f13779m;
        r13.f13839y = null;
        r13.getClass();
        super.c();
    }

    public C1440e(C1448i r8, Context r9, n.E r10, View r11) {
        this.f13778l = 0;
        this.f13779m = r8;
        super(R.attr.actionOverflowMenuStyle, r9, r11, r10, false);
        if (r10.f13457A.f() == true) goto L8;
        View r92 = r8.f13828n;
        if (r92 != null) goto L7;
        r92 = (View) r8.f13827m;
    L7:
        this.f13588e = r92;
    L8:
        C2.f r82 = r8.f13819B;
        this.f13590h = r82;
        n.t r93 = this.f13591i;
        if (r93 == null) goto L12;
        r93.j(r82);
        return;
    }
}
