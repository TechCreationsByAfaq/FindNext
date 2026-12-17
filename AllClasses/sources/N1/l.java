package n1;

import B3.AbstractC0083h;
import android.os.LocaleList;
import i.AbstractC1162k;
import java.util.Locale;

/* loaded from: classes.dex */
public final class l implements k {

    /* renamed from: a, reason: collision with root package name */
    public final LocaleList f13614a;

    public l(Object r12) {
        this.f13614a = AbstractC1162k.f(r12);
    }

    @Override // n1.k
    public final String a() {
        return AbstractC1162k.i(this.f13614a);
    }

    @Override // n1.k
    public final Object b() {
        return this.f13614a;
    }

    public final boolean equals(Object r22) {
        return AbstractC1162k.n(this.f13614a, ((k) r22).b());
    }

    @Override // n1.k
    public final Locale get(int r22) {
        return AbstractC0083h.m(this.f13614a, r22);
    }

    public final int hashCode() {
        return AbstractC1162k.b(this.f13614a);
    }

    @Override // n1.k
    public final boolean isEmpty() {
        return AbstractC1162k.m(this.f13614a);
    }

    @Override // n1.k
    public final int size() {
        return AbstractC0083h.b(this.f13614a);
    }

    public final String toString() {
        return AbstractC1162k.q(this.f13614a);
    }
}
