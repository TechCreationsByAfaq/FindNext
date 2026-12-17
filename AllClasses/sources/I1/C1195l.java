package i1;

import android.content.res.Resources;
import java.util.Objects;

/* renamed from: i1.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1195l {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f12516a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources.Theme f12517b;

    public C1195l(Resources r12, Resources.Theme r22) {
        this.f12516a = r12;
        this.f12517b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (C1195l.class != r52.getClass()) goto L17;
        C1195l r53 = (C1195l) r52;
        if (this.f12516a.equals(r53.f12516a) == false) goto L16;
        if (Objects.equals(this.f12517b, r53.f12517b) == false) goto L16;
        return true;
    L16:
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.f12516a, this.f12517b});
    }
}
