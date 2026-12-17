package l4;

import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* loaded from: classes.dex */
public final class o extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f13170a;

    public o(p r12) {
        this.f13170a = r12;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent r52) {
        if (r52.getActionMasked() != 0) goto L5;
        p r02 = this.f13170a;
        r02.f13180w = true;
        r02.f13181x = new PointF(r52.getX(), r52.getY());
    L5:
        return true;
    }
}
