package J4;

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
public final class d extends m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final d f3115b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final d f3116c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3117a;

    static {
        f3115b = new d(1, 0);
        f3116c = new d(1, 1);
    }

    public /* synthetic */ d(int r12, int r22) {
        this.f3117a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r52) {
        switch(this.f3117a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        l.g((K4.a) r52, "$this$CompassSettings");
        return C1514n.f14137a;
    L6:
        Context r53 = (Context) r52;
        l.g(r53, "it");
        final c r02 = new c(r53, null, 0);
        Resources r12 = r02.getResources();
        ThreadLocal r32 = AbstractC1196m.f12518a;
        Drawable r13 = AbstractC1192i.a(r12, R.drawable.mapbox_compass_icon, null);
        if (r13 == null) goto L9;
        r02.setCompassImage(r13);
    L9:
        int r14 = r02.getResources().getDimensionPixelSize(R.dimen.compass_view_size);
        r02.setLayoutParams(new FrameLayout.LayoutParams(r14, r14));
        r02.setOnClickListener(new b(r02));
        r02.setContentDescription(r53.getString(R.string.mapbox_compassContentDescription));
        return r02;
    }
}
