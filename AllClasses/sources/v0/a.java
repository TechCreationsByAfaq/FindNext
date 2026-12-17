package V0;

import B3.AbstractC0083h;
import T0.b;
import U0.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import p5.AbstractC1547m;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f7081a = null;

    static {
        f7081a = new a();
    }

    public final Object a(b r32) {
        ArrayList r02 = new ArrayList(AbstractC1547m.i0(r32));
        Iterator r33 = r32.f6862a.iterator();
    L4:
        if (r33.hasNext() == false) goto L6;
        r02.add(((T0.a) r33.next()).f6860a);
        goto L4
    L6:
        Locale[] r34 = (Locale[]) r02.toArray(new Locale[0]);
        return AbstractC0083h.i(AbstractC0083h.g((Locale[]) Arrays.copyOf(r34, r34.length)));
    }

    public final void b(e r32, b r42) {
        ArrayList r02 = new ArrayList(AbstractC1547m.i0(r42));
        Iterator r43 = r42.f6862a.iterator();
    L4:
        if (r43.hasNext() == false) goto L6;
        r02.add(((T0.a) r43.next()).f6860a);
        goto L4
    L6:
        Locale[] r44 = (Locale[]) r02.toArray(new Locale[0]);
        AbstractC0083h.s(r32, AbstractC0083h.g((Locale[]) Arrays.copyOf(r44, r44.length)));
    }
}
