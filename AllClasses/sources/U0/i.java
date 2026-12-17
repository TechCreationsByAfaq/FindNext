package U0;

import M0.n;
import M0.p;
import android.text.TextPaint;
import java.util.ArrayList;
import l0.AbstractC1288p;
import l0.Q;
import l0.r;
import n0.AbstractC1390e;

/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final j f6992a = null;

    static {
        f6992a = new j(false);
    }

    public static final void a(n r11, r r12, AbstractC1288p r13, float r14, Q r15, X0.j r16, AbstractC1390e r17) {
        ArrayList r02 = r11.f3767h;
        int r18 = r02.size();
        int r22 = 0;
    L3:
        if (r22 >= r18) goto L5;
        p r32 = (p) r02.get(r22);
        r32.f3770a.g(r12, r13, r14, r15, r16, r17);
        r12.i(0.0f, r32.f3770a.b());
        r22 = r22 + 1;
        goto L3
    }

    public static final void b(TextPaint r22, float r32) {
        if (Float.isNaN(r32) == false) goto L5;
        return;
    L5:
        if (r32 >= 0.0f) goto L8;
        r32 = 0.0f;
    L8:
        if (r32 <= 1.0f) goto L10;
        r32 = 1.0f;
    L10:
        r22.setAlpha(Math.round(r32 * 255));
    }
}
