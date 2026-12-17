package T0;

import java.util.Locale;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Locale f6860a;

    public a(Locale r12) {
        this.f6860a = r12;
    }

    public final boolean equals(Object r32) {
        if (r32 != null) goto L6;
        return false;
    L6:
        if ((r32 instanceof a) == true) goto L8;
        return false;
    L8:
        if (this != r32) goto L12;
        return true;
    L12:
        return l.c(this.f6860a.toLanguageTag(), ((a) r32).f6860a.toLanguageTag());
    }

    public final int hashCode() {
        return this.f6860a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.f6860a.toLanguageTag();
    }
}
