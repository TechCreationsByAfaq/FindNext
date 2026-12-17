package k;

import android.graphics.drawable.Animatable;
import s5.AbstractC1693g;

/* renamed from: k.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1236a extends AbstractC1693g {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f12808f;
    public final Animatable g;

    public /* synthetic */ C1236a(Animatable r12, int r22) {
        this.f12808f = r22;
        this.g = r12;
    }

    @Override // s5.AbstractC1693g
    public final void Q() {
        switch(this.f12808f) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((Y1.e) this.g).start();
        return;
    L6:
        this.g.start();
    }

    @Override // s5.AbstractC1693g
    public final void R() {
        switch(this.f12808f) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((Y1.e) this.g).stop();
        return;
    L6:
        this.g.stop();
    }
}
