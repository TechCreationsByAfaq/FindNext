package N0;

import android.graphics.RectF;
import android.text.SegmentFinder;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f4071a = null;

    static {
        f4071a = new b();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [N0.a] */
    public final int[] a(y r52, RectF r6, int r7, final B5.e r8) {
        if (r7 != 1) goto L5;
        int r32 = 18;
        SegmentFinder r72 = O0.b.f4457a.a(new I.v(r32, r52.f4111e.getText(), r52.j()));
    L7:
        return I.q.o(r52.f4111e, r6, r72, new a(r8));
    L5:
        I.q.m();
        r72 = I.q.h(I.q.g(r52.f4111e.getText(), r52.f4107a));
        goto L7
    }
}
