package P0;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* loaded from: classes.dex */
public final class g implements LineHeightSpan {

    /* renamed from: a, reason: collision with root package name */
    public final float f5546a;

    public g(float r12) {
        this.f5546a = r12;
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence r32, int r42, int r52, int r6, int r7, Paint.FontMetricsInt r8) {
        int r33 = r8.descent - r8.ascent;
        if (r33 > 0) goto L5;
        return;
    L5:
        int r43 = (int) Math.ceil(this.f5546a);
        int r34 = (int) Math.ceil(r8.descent * ((r43 * 1.0f) / r33));
        r8.descent = r34;
        r8.ascent = r34 - r43;
    }
}
