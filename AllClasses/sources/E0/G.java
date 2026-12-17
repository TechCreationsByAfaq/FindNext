package E0;

import android.R;
import java.util.LinkedHashMap;
import s1.C1678d;

/* loaded from: classes.dex */
public abstract class G {
    public static final void a(s1.i r42, K0.o r52) {
        if (Y.j(r52) == false) goto L29;
        K0.u r02 = K0.i.f3362w;
        LinkedHashMap r53 = r52.f3377d.f3366a;
        Object r03 = r53.get(r02);
        if (r03 != null) goto L7;
        r03 = null;
    L7:
        K0.a r04 = (K0.a) r03;
        if (r04 == null) goto L10;
        r42.a(new C1678d(null, R.id.accessibilityActionPageUp, r04.f3330a, null));
    L10:
        Object r05 = r53.get(K0.i.f3364y);
        if (r05 != null) goto L13;
        r05 = null;
    L13:
        K0.a r06 = (K0.a) r05;
        if (r06 == null) goto L16;
        r42.a(new C1678d(null, R.id.accessibilityActionPageDown, r06.f3330a, null));
    L16:
        Object r07 = r53.get(K0.i.f3363x);
        if (r07 != null) goto L19;
        r07 = null;
    L19:
        K0.a r08 = (K0.a) r07;
        if (r08 == null) goto L22;
        r42.a(new C1678d(null, R.id.accessibilityActionPageLeft, r08.f3330a, null));
    L22:
        Object r54 = r53.get(K0.i.f3365z);
        if (r54 != null) goto L25;
        r54 = null;
    L25:
        K0.a r55 = (K0.a) r54;
        if (r55 == null) goto L30;
        r42.a(new C1678d(null, R.id.accessibilityActionPageRight, r55.f3330a, null));
        return;
    L30:
        return;
    }
}
