package v;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.EdgeEffect;

/* renamed from: v.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1808n {

    /* renamed from: a, reason: collision with root package name */
    public static final C1808n f16047a = null;

    static {
        f16047a = new C1808n();
    }

    public final EdgeEffect a(Context r22, AttributeSet r32) {
        return new EdgeEffect(r22, r32);
    L5:
        return new EdgeEffect(r22);
    }

    public final float b(EdgeEffect r12) {
        return r12.getDistance();
    L4:
        return 0.0f;
    }

    public final float c(EdgeEffect r12, float r22, float r32) {
        return r12.onPullDistance(r22, r32);
    L4:
        r12.onPull(r22, r32);
        return 0.0f;
    }
}
