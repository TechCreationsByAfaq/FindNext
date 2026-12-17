package P0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* loaded from: classes.dex */
public final class j extends CharacterStyle {

    /* renamed from: a, reason: collision with root package name */
    public final int f5560a;

    /* renamed from: b, reason: collision with root package name */
    public final float f5561b;

    /* renamed from: c, reason: collision with root package name */
    public final float f5562c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5563d;

    public j(int r12, float r22, float r32, float r42) {
        this.f5560a = r12;
        this.f5561b = r22;
        this.f5562c = r32;
        this.f5563d = r42;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint r52) {
        float r02 = this.f5562c;
        int r12 = this.f5560a;
        r52.setShadowLayer(this.f5563d, this.f5561b, r02, r12);
    }
}
