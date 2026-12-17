package P0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* loaded from: classes.dex */
public final class a extends MetricAffectingSpan {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5539a;

    /* renamed from: b, reason: collision with root package name */
    public final float f5540b;

    public /* synthetic */ a(int r12, float r22) {
        this.f5539a = r12;
        this.f5540b = r22;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint r42) {
        switch(this.f5539a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        r42.setTextSkewX(r42.getTextSkewX() + this.f5540b);
        return;
    L6:
        r42.baselineShift += (int) Math.ceil(r42.ascent() * this.f5540b);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint r42) {
        switch(this.f5539a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        r42.setTextSkewX(r42.getTextSkewX() + this.f5540b);
        return;
    L6:
        r42.baselineShift += (int) Math.ceil(r42.ascent() * this.f5540b);
    }
}
