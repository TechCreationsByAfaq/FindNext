package l4;

import D0.Y;
import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* loaded from: classes.dex */
public final class n extends AbstractC1302a {

    /* renamed from: i, reason: collision with root package name */
    public final GestureDetector f13169i;

    public n(Context r22, Y r32) {
        super(r22, r32);
        this.f13169i = new GestureDetector(r22, new l(this));
    }

    @Override // l4.AbstractC1302a
    public final boolean a(MotionEvent r22) {
        return this.f13169i.onTouchEvent(r22);
    }
}
