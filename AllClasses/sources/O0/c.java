package O0;

import E0.Q;
import a.AbstractC0552a;
import android.text.TextPaint;

/* loaded from: classes.dex */
public final class c extends AbstractC0552a {

    /* renamed from: w, reason: collision with root package name */
    public final CharSequence f4458w;

    /* renamed from: x, reason: collision with root package name */
    public final TextPaint f4459x;

    public c(CharSequence r12, TextPaint r22) {
        this.f4458w = r12;
        this.f4459x = r22;
    }

    @Override // a.AbstractC0552a
    public final int N(int r42) {
        CharSequence r02 = this.f4458w;
        int r12 = r02.length();
        return Q.w(this.f4459x, r02, r12, r42);
    }

    @Override // a.AbstractC0552a
    public final int S(int r42) {
        CharSequence r02 = this.f4458w;
        int r12 = r02.length();
        return Q.c(this.f4459x, r02, r12, r42);
    }
}
