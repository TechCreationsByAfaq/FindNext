package O0;

import android.text.SegmentFinder;

/* loaded from: classes.dex */
public final class a extends SegmentFinder {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f4456a;

    public a(e r12) {
        this.f4456a = r12;
    }

    public final int nextEndBoundary(int r22) {
        return this.f4456a.d(r22);
    }

    public final int nextStartBoundary(int r22) {
        return this.f4456a.i(r22);
    }

    public final int previousEndBoundary(int r22) {
        return this.f4456a.m(r22);
    }

    public final int previousStartBoundary(int r22) {
        return this.f4456a.c(r22);
    }
}
