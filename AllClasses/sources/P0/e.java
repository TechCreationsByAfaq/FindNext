package P0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* loaded from: classes.dex */
public final class e extends MetricAffectingSpan {

    /* renamed from: a, reason: collision with root package name */
    public final float f5544a;

    public e(float r12) {
        this.f5544a = r12;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint r22) {
        r22.setLetterSpacing(this.f5544a);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint r22) {
        r22.setLetterSpacing(this.f5544a);
    }
}
