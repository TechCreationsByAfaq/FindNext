package H4;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import com.neartrack.familygps.R;
import i1.AbstractC1192i;
import i1.AbstractC1196m;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class f extends m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final f f2813b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final f f2814c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2815a;

    static {
        f2813b = new f(1, 0);
        f2814c = new f(1, 1);
    }

    public /* synthetic */ f(int r12, int r22) {
        this.f2815a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r52) {
        switch(this.f2815a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        l.g((I4.b) r52, "$this$AttributionSettings");
        return C1514n.f14137a;
    L6:
        Context r53 = (Context) r52;
        l.g(r53, "it");
        i r02 = new i(r53, null, 0);
        Resources r22 = r02.getResources();
        ThreadLocal r32 = AbstractC1196m.f12518a;
        Drawable r12 = AbstractC1192i.a(r22, R.drawable.mapbox_attribution_selector, null);
        if (r12 == null) goto L9;
        r02.setImageDrawable(r12);
    L9:
        r02.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        r02.setContentDescription(r53.getString(R.string.mapbox_attributionsDialogTitle));
        return r02;
    }
}
