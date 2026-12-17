package N0;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f4073a = null;

    static {
        f4073a = new f();
    }

    public final boolean a(Canvas r12, Path r22) {
        return D3.i.z(r12, r22);
    }

    public final boolean b(Canvas r12, float r22, float r32, float r42, float r52) {
        return D3.i.x(r12, r22, r32, r42, r52);
    }

    public final boolean c(Canvas r12, int r22, int r32, int r42, int r52) {
        return D3.i.y(r12, r22, r32, r42, r52);
    }

    public final boolean d(Canvas r12, Rect r22) {
        return D3.i.A(r12, r22);
    }

    public final boolean e(Canvas r12, RectF r22) {
        return D3.i.B(r12, r22);
    }
}
