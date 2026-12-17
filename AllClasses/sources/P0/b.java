package P0;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* loaded from: classes.dex */
public final class b extends MetricAffectingSpan {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5541a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5542b;

    public /* synthetic */ b(Object r12, int r22) {
        this.f5541a = r22;
        this.f5542b = r12;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint r22) {
        switch(this.f5541a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        r22.setTypeface((Typeface) this.f5542b);
        return;
    L6:
        r22.setFontFeatureSettings((String) this.f5542b);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint r22) {
        switch(this.f5541a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        r22.setTypeface((Typeface) this.f5542b);
        return;
    L6:
        r22.setFontFeatureSettings((String) this.f5542b);
    }
}
