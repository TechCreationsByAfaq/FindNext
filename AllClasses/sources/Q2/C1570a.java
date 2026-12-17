package q2;

import c5.p0;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.internal.I;
import java.util.Arrays;

/* renamed from: q2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1570a implements e {

    /* renamed from: c, reason: collision with root package name */
    public static final C1570a f14946c = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14947a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14948b;

    static {
        p0 r02 = new p0(20, false);
        r02.f10032b = Boolean.FALSE;
        f14946c = new C1570a(r02);
    }

    public C1570a(p0 r22) {
        this.f14947a = ((Boolean) r22.f10032b).booleanValue();
        this.f14948b = (String) r22.f10033c;
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1570a) == true) goto L8;
        return false;
    L8:
        C1570a r53 = (C1570a) r52;
        r53.getClass();
        if (I.j(null, null) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.f14947a != r53.f14947a) goto L15;
        if (I.j(this.f14948b, r53.f14948b) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.f14947a), this.f14948b});
    }
}
