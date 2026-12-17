package I;

import B3.AbstractC0083h;
import android.view.inputmethod.EditorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import p5.AbstractC1547m;

/* loaded from: classes.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public static final C f2851a = null;

    static {
        f2851a = new C();
    }

    public final void a(EditorInfo r32, T0.b r42) {
        if (kotlin.jvm.internal.l.c(r42, T0.b.f6861c) == false) goto L5;
        AbstractC0083h.v(r32);
        return;
    L5:
        ArrayList r02 = new ArrayList(AbstractC1547m.i0(r42));
        Iterator r43 = r42.f6862a.iterator();
    L7:
        if (r43.hasNext() == false) goto L9;
        r02.add(((T0.a) r43.next()).f6860a);
        goto L7
    L9:
        Locale[] r44 = (Locale[]) r02.toArray(new Locale[0]);
        AbstractC0083h.w(r32, AbstractC0083h.g((Locale[]) Arrays.copyOf(r44, r44.length)));
    }
}
