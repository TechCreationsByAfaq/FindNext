package d4;

import B3.G;
import S0.r;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import k3.d;

/* renamed from: d4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0985b implements d {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C0985b f11126a = null;

    static {
        f11126a = new C0985b();
    }

    @Override // k3.d
    public Object e(G r32) {
        Set r33 = r32.r(AbstractC0984a.class);
        C0985b r02 = new C0985b();
        new HashMap();
        new HashMap();
        Iterator r34 = r33.iterator();
        if (r34.hasNext() == true) goto L6;
        return r02;
    L6:
        throw r.o(r34);
    }
}
