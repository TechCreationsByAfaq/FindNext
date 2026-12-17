package K1;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class d implements InputFilter {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f3439a;

    /* renamed from: b, reason: collision with root package name */
    public c f3440b;

    public d(TextView r12) {
        this.f3439a = r12;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence r42, int r52, int r6, Spanned r7, int r8, int r9) {
        TextView r02 = this.f3439a;
        if (r02.isInEditMode() == false) goto L5;
        return r42;
    L5:
        int r12 = I1.j.a().b();
        if (r12 != 0) goto L8;
    L27:
        I1.j r53 = I1.j.a();
        if (this.f3440b != null) goto L30;
        this.f3440b = new c(r02, this);
    L30:
        r53.g(this.f3440b);
        return r42;
    L8:
        if (r12 != 1) goto L10;
        if (r9 != 0) goto L19;
        if (r8 != 0) goto L19;
        if (r7.length() != 0) goto L19;
        if (r42 != r02.getText()) goto L19;
        return r42;
    L19:
        if (r42 == null) goto L32;
        if (r52 == 0) goto L22;
    L24:
        r42 = r42.subSequence(r52, r6);
    L26:
        return I1.j.a().f(0, r42.length(), 0, r42);
    L22:
        if (r6 != r42.length()) goto L24;
    L32:
        return r42;
    L10:
        if (r12 == 3) goto L27;
        return r42;
    }
}
