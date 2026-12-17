package T4;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.neartrack.familygps.R;
import i1.AbstractC1192i;
import i1.AbstractC1196m;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class c extends m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final c f6941b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final c f6942c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6943a;

    static {
        f6941b = new c(1, 0);
        f6942c = new c(1, 1);
    }

    public /* synthetic */ c(int r12, int r22) {
        this.f6943a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r42) {
        switch(this.f6943a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        l.g((U4.a) r42, "$this$LogoSettings");
        return C1514n.f14137a;
    L6:
        Context r43 = (Context) r42;
        l.g(r43, "it");
        b r02 = new b(r43);
        Resources r44 = r02.getResources();
        ThreadLocal r12 = AbstractC1196m.f12518a;
        Drawable r45 = AbstractC1192i.a(r44, R.drawable.mapbox_logo_icon, null);
        if (r45 == null) goto L9;
        r02.setImageDrawable(r45);
    L9:
        float r46 = r02.getContext().getResources().getDisplayMetrics().density;
        r02.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        r02.setLogoGravity(8388691);
        int r47 = (int) (4 * r46);
        ViewGroup.LayoutParams r13 = r02.getLayoutParams();
        l.e(r13, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r14 = (FrameLayout.LayoutParams) r13;
        r14.setMargins(r47, r47, r47, r47);
        r14.setMarginStart(r47);
        r14.setMarginEnd(r47);
        return r02;
    }
}
