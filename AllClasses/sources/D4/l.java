package D4;

import android.animation.ValueAnimator;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.threading.AnimationThreadController;
import java.util.ArrayList;
import java.util.HashSet;
import o5.C1514n;
import q.C1566f;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1618a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f1619b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1620c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1621d;

    public l(boolean r22, V1.d r32, String r42) {
        this.f1618a = 1;
        this.f1619b = r22;
        this.f1620c = r32;
        this.f1621d = r42;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f1618a) {
            case 0: goto L9;
            default: goto L5;
        };
    L9:
        ValueAnimator[] r02 = (ValueAnimator[]) this.f1620c;
        int r12 = r02.length;
        int r22 = 0;
        int r32 = 0;
    L10:
        if (r32 >= r12) goto L15;
        ValueAnimator r42 = r02[r32];
        if ((r42 instanceof E4.d) == false) goto L14;
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new k(this.f1619b, (E4.d) r42));
        r32 = r32 + 1;
        goto L10
    L14:
        MapboxLogger.logE("Mbgl-CameraManager", "All animators must be CameraAnimator's to be unregistered!");
    L20:
        return C1514n.f14137a;
    L15:
        HashSet r13 = ((m) this.f1621d).f1626a;
        ArrayList r33 = new ArrayList(r02.length);
        int r43 = r02.length;
    L16:
        if (r22 >= r43) goto L18;
        ValueAnimator r52 = r02[r22];
        kotlin.jvm.internal.l.e(r52, "null cannot be cast to non-null type com.mapbox.maps.plugin.animation.animator.CameraAnimator<*>");
        r33.add((E4.d) r52);
        r22 = r22 + 1;
        goto L16
    L18:
        r13.removeAll(r33);
        goto L20
    L5:
        if (this.f1619b == false) goto L8;
        V1.d r03 = (V1.d) this.f1620c;
        r03.getClass();
        String r14 = (String) this.f1621d;
        kotlin.jvm.internal.l.g(r14, "key");
        ((C1566f) r03.f7087d).c(r14);
    L8:
        return C1514n.f14137a;
    }

    public l(ValueAnimator[] r22, m r32, boolean r42) {
        this.f1618a = 0;
        this.f1620c = r22;
        this.f1621d = r32;
        this.f1619b = r42;
        super(0);
    }
}
