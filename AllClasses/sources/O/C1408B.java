package o;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import com.neartrack.familygps.R;

/* renamed from: o.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1408B extends RatingBar {

    /* renamed from: a, reason: collision with root package name */
    public final C1482z f13660a;

    public C1408B(Context r22, AttributeSet r32) {
        super(r22, r32, R.attr.ratingBarStyle);
        h1.a(this, getContext());
        C1482z r23 = new C1482z(this);
        this.f13660a = r23;
        r23.b(r32, R.attr.ratingBarStyle);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int r22, int r32) {
        monitor-enter(this);
        super.onMeasure(r22, r32);     // Catch: Throwable -> L7
        Bitmap r33 = (Bitmap) this.f13660a.f13987c;     // Catch: Throwable -> L7
        if (r33 == null) goto L9;
        setMeasuredDimension(View.resolveSizeAndState(r33.getWidth() * getNumStars(), r22, 0), getMeasuredHeight());     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
