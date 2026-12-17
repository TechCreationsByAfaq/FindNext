package q2;

import android.os.Bundle;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.internal.I;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* renamed from: q2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1573d implements e {

    /* renamed from: b, reason: collision with root package name */
    public static final C1573d f14952b = null;

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f14953a;

    static {
        f14952b = new C1573d(new Bundle());
    }

    public /* synthetic */ C1573d(Bundle r12) {
        this.f14953a = r12;
    }

    public final boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof C1573d) == true) goto L8;
        return false;
    L8:
        Bundle r72 = ((C1573d) r7).f14953a;
        Bundle r12 = this.f14953a;
        if (r12 == null) goto L24;
        if (r72 == null) goto L24;
        if (r12.size() != r72.size()) goto L25;
        Set<String> r32 = r12.keySet();
        if (r32.containsAll(r72.keySet()) == false) goto L25;
        Iterator<String> r33 = r32.iterator();
    L20:
        if (r33.hasNext() == false) goto L30;
        String r42 = r33.next();
        if (I.j(r12.get(r42), r72.get(r42)) == true) goto L20;
    L30:
        return true;
    L25:
        return false;
    L24:
        if (r12 != r72) goto L25;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f14953a});
    }
}
