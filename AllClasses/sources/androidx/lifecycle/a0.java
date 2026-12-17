package androidx.lifecycle;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f9383a;

    public a0() {
        this.f9383a = new LinkedHashMap();
    }

    public final void a() {
        LinkedHashMap r02 = this.f9383a;
        Iterator r12 = r02.values().iterator();
    L4:
        if (r12.hasNext() == false) goto L6;
        ((X) r12.next()).a();
        goto L4
    L6:
        r02.clear();
    }
}
