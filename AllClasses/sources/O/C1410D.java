package o;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.neartrack.familygps.R;

/* renamed from: o.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1410D extends SeekBar {

    /* renamed from: a, reason: collision with root package name */
    public final C1411E f13663a;

    public C1410D(Context r22, AttributeSet r32) {
        super(r22, r32, R.attr.seekBarStyle);
        h1.a(this, getContext());
        C1411E r23 = new C1411E(this);
        this.f13663a = r23;
        r23.b(r32, R.attr.seekBarStyle);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1411E r02 = this.f13663a;
        Drawable r12 = r02.f13665f;
        if (r12 != null) goto L5;
        return;
    L5:
        if (r12.isStateful() == false) goto L11;
        C1410D r03 = r02.f13664e;
        if (r12.setState(r03.getDrawableState()) == false) goto L12;
        r03.invalidateDrawable(r12);
        return;
    L12:
        return;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable r02 = this.f13663a.f13665f;
        if (r02 == null) goto L6;
        r02.jumpToCurrentState();
        return;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas r22) {
        monitor-enter(this);
        super.onDraw(r22);     // Catch: Throwable -> L6
        this.f13663a.g(r22);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
