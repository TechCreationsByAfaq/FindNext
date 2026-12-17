package o;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes.dex */
public final class G0 implements View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0 f13673a;

    public G0(H0 r12) {
        this.f13673a = r12;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r42, MotionEvent r52) {
        int r43 = r52.getAction();
        int r02 = (int) r52.getX();
        int r53 = (int) r52.getY();
        H0 r12 = this.f13673a;
        if (r43 != 0) goto L16;
        C1480y r22 = r12.f13680D;
        if (r22 == null) goto L16;
        if (r22.isShowing() == false) goto L16;
        if (r02 < 0) goto L16;
        if (r02 >= r12.f13680D.getWidth()) goto L16;
        if (r53 < 0) goto L16;
        if (r53 >= r12.f13680D.getHeight()) goto L16;
        r12.f13701z.postDelayed(r12.f13697v, 250);
        return false;
    L16:
        if (r43 != 1) goto L21;
        r12.f13701z.removeCallbacks(r12.f13697v);
        return false;
    L21:
        return false;
    }
}
