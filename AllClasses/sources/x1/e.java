package x1;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.EdgeEffect;

/* loaded from: classes.dex */
public abstract class e {
    public static EdgeEffect a(Context r12, AttributeSet r22) {
        return new EdgeEffect(r12, r22);
    L5:
        return new EdgeEffect(r12);
    }

    public static float b(EdgeEffect r02) {
        return r02.getDistance();
    L4:
        return 0.0f;
    }

    public static float c(EdgeEffect r02, float r12, float r22) {
        return r02.onPullDistance(r12, r22);
    L4:
        r02.onPull(r12, r22);
        return 0.0f;
    }
}
