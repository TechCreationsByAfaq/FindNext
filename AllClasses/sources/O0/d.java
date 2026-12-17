package O0;

import a.AbstractC0552a;
import java.text.BreakIterator;

/* loaded from: classes.dex */
public final class d extends AbstractC0552a {

    /* renamed from: w, reason: collision with root package name */
    public final BreakIterator f4460w;

    public d(CharSequence r22) {
        BreakIterator r02 = BreakIterator.getCharacterInstance();
        r02.setText(r22.toString());
        this.f4460w = r02;
    }

    @Override // a.AbstractC0552a
    public final int N(int r22) {
        return this.f4460w.following(r22);
    }

    @Override // a.AbstractC0552a
    public final int S(int r22) {
        return this.f4460w.preceding(r22);
    }
}
