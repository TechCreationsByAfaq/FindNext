package P0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* loaded from: classes.dex */
public final class k extends CharacterStyle {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f5564a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5565b;

    public k(boolean r12, boolean r22) {
        this.f5564a = r12;
        this.f5565b = r22;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint r22) {
        r22.setUnderlineText(this.f5564a);
        r22.setStrikeThruText(this.f5565b);
    }
}
