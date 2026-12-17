package c;

import android.window.BackEvent;

/* renamed from: c.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0745a {
    public static float a(BackEvent r02) {
        return r02.getProgress();
    }

    public static int b(BackEvent r02) {
        return r02.getSwipeEdge();
    }

    public static float c(BackEvent r02) {
        return r02.getTouchX();
    }

    public static float d(BackEvent r02) {
        return r02.getTouchY();
    }
}
