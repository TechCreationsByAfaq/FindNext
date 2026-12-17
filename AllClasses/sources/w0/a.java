package W0;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import kotlin.jvm.internal.l;
import l0.M;
import n0.AbstractC1390e;
import n0.C1392g;
import n0.C1393h;

/* loaded from: classes.dex */
public final class a extends CharacterStyle implements UpdateAppearance {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1390e f7168a;

    public a(AbstractC1390e r12) {
        this.f7168a = r12;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint r7) {
        if (r7 == null) goto L30;
        C1392g r02 = C1392g.f13602a;
        AbstractC1390e r12 = this.f7168a;
        if (l.c(r12, r02) == false) goto L7;
        r7.setStyle(Paint.Style.FILL);
        return;
    L7:
        if ((r12 instanceof C1393h) == false) goto L32;
        r7.setStyle(Paint.Style.STROKE);
        C1393h r13 = (C1393h) r12;
        r7.setStrokeWidth(r13.f13603a);
        r7.setStrokeMiter(r13.f13604b);
        int r03 = r13.f13606d;
        if (M.s(r03, 0) == false) goto L12;
        Paint.Join r04 = Paint.Join.MITER;
    L18:
        r7.setStrokeJoin(r04);
        int r05 = r13.f13605c;
        if (M.r(r05, 0) == false) goto L22;
        Paint.Cap r06 = Paint.Cap.BUTT;
    L28:
        r7.setStrokeCap(r06);
        r13.getClass();
        r7.setPathEffect(null);
        return;
    L22:
        if (M.r(r05, 1) == false) goto L25;
        r06 = Paint.Cap.ROUND;
        goto L28
    L25:
        if (M.r(r05, 2) == false) goto L27;
        r06 = Paint.Cap.SQUARE;
        goto L28
    L27:
        r06 = Paint.Cap.BUTT;
        goto L28
    L12:
        if (M.s(r03, 1) == false) goto L15;
        r04 = Paint.Join.ROUND;
        goto L18
    L15:
        if (M.s(r03, 2) == false) goto L17;
        r04 = Paint.Join.BEVEL;
        goto L18
    L17:
        r04 = Paint.Join.MITER;
        goto L18
    L32:
        return;
    }
}
