package T2;

import com.google.android.gms.common.api.e;
import com.google.android.gms.common.internal.I;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class a implements e {

    /* renamed from: a, reason: collision with root package name */
    public static final a f6871a = null;

    static {
        f6871a = new a();
    }

    public final boolean equals(Object r42) {
        if (r42 != this) goto L6;
        return true;
    L6:
        if ((r42 instanceof a) == true) goto L8;
        return false;
    L8:
        ((a) r42).getClass();
        if (I.j(null, null) == true) goto L11;
    L19:
        return false;
    L11:
        if (I.j(null, null) == false) goto L19;
        if (I.j(null, null) == false) goto L19;
        if (I.j(null, null) == false) goto L19;
        if (I.j(null, null) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        Boolean r12 = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{r12, r12, null, r12, r12, null, null, null, null});
    }
}
