package k;

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;
import s5.AbstractC1693g;

/* renamed from: k.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1238c extends AbstractC1693g {

    /* renamed from: f, reason: collision with root package name */
    public final ObjectAnimator f12843f;
    public final boolean g;

    public C1238c(AnimationDrawable r10, boolean r11, boolean r12) {
        int r02 = r10.getNumberOfFrames();
        int r13 = 0;
        if (r11 == false) goto L5;
        int r22 = r02 - 1;
    L7:
        if (r11 == false) goto L9;
        int r03 = 0;
    L10:
        C1239d r42 = new C1239d();
        int r52 = r10.getNumberOfFrames();
        r42.f12845b = r52;
        int[] r6 = r42.f12844a;
        if (r6 != null) goto L13;
    L14:
        r42.f12844a = new int[r52];
    L15:
        int[] r62 = r42.f12844a;
        int r7 = 0;
    L16:
        if (r13 >= r52) goto L21;
        if (r11 == false) goto L19;
        int r8 = (r52 - r13) - 1;
    L20:
        int r82 = r10.getDuration(r8);
        r62[r13] = r82;
        r7 = r7 + r82;
        r13 = r13 + 1;
        goto L16
    L19:
        r8 = r13;
        goto L20
    L21:
        r42.f12846c = r7;
        ObjectAnimator r102 = ObjectAnimator.ofInt(r10, "currentIndex", new int[]{r22, r03});
        l.a.a(r102, true);
        r102.setDuration(r42.f12846c);
        r102.setInterpolator(r42);
        this.g = r12;
        this.f12843f = r102;
        return;
    L13:
        if (r6.length >= r52) goto L15;
    L9:
        r03 = r02 - 1;
        goto L10
    L5:
        r22 = 0;
        goto L7
    }

    @Override // s5.AbstractC1693g
    public final void O() {
        this.f12843f.reverse();
    }

    @Override // s5.AbstractC1693g
    public final void Q() {
        this.f12843f.start();
    }

    @Override // s5.AbstractC1693g
    public final void R() {
        this.f12843f.cancel();
    }

    @Override // s5.AbstractC1693g
    public final boolean m() {
        return this.g;
    }
}
