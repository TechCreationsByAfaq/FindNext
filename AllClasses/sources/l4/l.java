package l4;

import android.view.MotionEvent;

/* loaded from: classes.dex */
public final class l implements m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f13168a;

    public l(n r12) {
        this.f13168a = r12;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent r32) {
        n r12 = this.f13168a;
        if (r12.b(10) == true) goto L5;
    L7:
        return false;
    L5:
        if (((m) r12.f13124h).onDoubleTap(r32) == false) goto L7;
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent r32) {
        n r12 = this.f13168a;
        if (r12.b(11) == true) goto L5;
    L7:
        return false;
    L5:
        if (((m) r12.f13124h).onDoubleTapEvent(r32) == false) goto L7;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent r32) {
        n r12 = this.f13168a;
        if (r12.b(9) == true) goto L5;
    L7:
        return false;
    L5:
        if (((m) r12.f13124h).onDown(r32) == false) goto L7;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent r32, MotionEvent r42, float r52, float r6) {
        n r12 = this.f13168a;
        if (r12.b(7) == true) goto L5;
    L7:
        return false;
    L5:
        if (((m) r12.f13124h).onFling(r32, r42, r52, r6) == false) goto L7;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent r32) {
        n r12 = this.f13168a;
        if (r12.b(6) == false) goto L6;
        ((m) r12.f13124h).onLongPress(r32);
        return;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent r42, MotionEvent r52, float r6, float r7) {
        n r02 = this.f13168a;
        if (r02.b(0) == true) goto L5;
        return false;
    L5:
        if (((m) r02.f13124h).onScroll(r42, r52, r6, r7) == false) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent r32) {
        n r12 = this.f13168a;
        if (r12.b(8) == false) goto L6;
        ((m) r12.f13124h).onShowPress(r32);
        return;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent r32) {
        n r12 = this.f13168a;
        if (r12.b(12) == true) goto L5;
    L7:
        return false;
    L5:
        if (((m) r12.f13124h).onSingleTapConfirmed(r32) == false) goto L7;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent r32) {
        n r12 = this.f13168a;
        if (r12.b(5) == true) goto L5;
    L7:
        return false;
    L5:
        if (((m) r12.f13124h).onSingleTapUp(r32) == false) goto L7;
        return true;
    }
}
