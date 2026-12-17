package r1;

import android.view.DisplayCutout;
import java.util.Objects;

/* renamed from: r1.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1653k {

    /* renamed from: a, reason: collision with root package name */
    public final DisplayCutout f15331a;

    public C1653k(DisplayCutout r12) {
        this.f15331a = r12;
    }

    public final boolean equals(Object r32) {
        if (this != r32) goto L5;
        return true;
    L5:
        if (r32 != null) goto L7;
        return false;
    L7:
        if (C1653k.class == r32.getClass()) goto L10;
        return false;
    L10:
        return Objects.equals(this.f15331a, ((C1653k) r32).f15331a);
    }

    public final int hashCode() {
        return G2.d.b(this.f15331a);
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f15331a + "}";
    }
}
