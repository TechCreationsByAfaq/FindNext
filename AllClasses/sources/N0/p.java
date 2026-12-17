package N0;

import android.os.Build;
import android.text.StaticLayout;
import android.text.TextPaint;

/* loaded from: classes.dex */
public final class p implements u {
    @Override // N0.u
    public StaticLayout a(v r6) {
        CharSequence r02 = r6.f4091a;
        TextPaint r12 = r6.f4093c;
        int r22 = r6.f4094d;
        StaticLayout.Builder r03 = StaticLayout.Builder.obtain(r02, 0, r6.f4092b, r12, r22);
        r03.setTextDirection(r6.f4095e);
        r03.setAlignment(r6.f4096f);
        r03.setMaxLines(r6.g);
        r03.setEllipsize(r6.f4097h);
        r03.setEllipsizedWidth(r6.f4098i);
        r03.setLineSpacing(0.0f, 1.0f);
        r03.setIncludePad(r6.f4099k);
        r03.setBreakStrategy(r6.f4100l);
        r03.setHyphenationFrequency(r6.f4103o);
        r03.setIndents(null, null);
        int r13 = Build.VERSION.SDK_INT;
        if (r13 < 26) goto L6;
        q.a(r03, r6.j);
    L6:
        if (r13 < 28) goto L9;
        r.a(r03, true);
    L9:
        if (r13 < 33) goto L12;
        s.b(r03, r6.f4101m, r6.f4102n);
    L12:
        return r03.build();
    }
}
