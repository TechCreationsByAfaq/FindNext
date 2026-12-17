package P0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* loaded from: classes.dex */
public final class f extends MetricAffectingSpan {

    /* renamed from: a, reason: collision with root package name */
    public final float f5545a;

    public f(float r12) {
        this.f5545a = r12;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint r32) {
        float r02 = r32.getTextSize();
        float r12 = r32.getTextScaleX() * r02;
        if (r12 == 0.0f) goto L7;
        r32.setLetterSpacing(this.f5545a / r12);
        return;
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint r32) {
        float r02 = r32.getTextSize();
        float r12 = r32.getTextScaleX() * r02;
        if (r12 == 0.0f) goto L7;
        r32.setLetterSpacing(this.f5545a / r12);
        return;
    }
}
