package v;

import android.view.View;
import android.widget.Magnifier;

/* loaded from: classes.dex */
public final class q0 implements o0 {

    /* renamed from: b, reason: collision with root package name */
    public static final q0 f16067b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final q0 f16068c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16069a;

    static {
        f16067b = new q0(0);
        f16068c = new q0(1);
    }

    public /* synthetic */ q0(int r12) {
        this.f16069a = r12;
    }

    @Override // v.o0
    public final boolean a() {
        switch(this.f16069a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        return true;
    L6:
        return false;
    }

    @Override // v.o0
    public final n0 b(View r22, Y0.b r32) {
        switch(this.f16069a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return new r0(new Magnifier(r22));
    L7:
        return new p0(new Magnifier(r22));
    }
}
