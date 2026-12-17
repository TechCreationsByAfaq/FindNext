package a0;

import S.AbstractC0477j0;
import S.T0;
import X.n;

/* loaded from: classes.dex */
public final class c extends X.e {

    /* renamed from: l, reason: collision with root package name */
    public d f7649l;

    @Override // X.e, V.c
    public final /* bridge */ /* synthetic */ V.d a() {
        return e();
    }

    @Override // X.e
    public final /* bridge */ /* synthetic */ X.c b() {
        return e();
    }

    @Override // X.e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object r22) {
        if ((r22 instanceof AbstractC0477j0) == true) goto L7;
        return false;
    L7:
        return super.containsKey((AbstractC0477j0) r22);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object r22) {
        if ((r22 instanceof T0) == true) goto L7;
        return false;
    L7:
        return super.containsValue((T0) r22);
    }

    public final d e() {
        n r02 = this.f7230c;
        d r12 = this.f7649l;
        if (r02 == r12.f7223a) goto L6;
        this.f7229b = new Z.b();
        r12 = new d(this.f7230c, this.f7233f);
    L6:
        this.f7649l = r12;
        return r12;
    }

    @Override // X.e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object r22) {
        if ((r22 instanceof AbstractC0477j0) == true) goto L7;
        return null;
    L7:
        return (T0) super.get((AbstractC0477j0) r22);
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object r22, Object r32) {
        if ((r22 instanceof AbstractC0477j0) == true) goto L6;
        return r32;
    L6:
        return (T0) super.getOrDefault((AbstractC0477j0) r22, (T0) r32);
    }

    @Override // X.e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object r22) {
        if ((r22 instanceof AbstractC0477j0) == true) goto L7;
        return null;
    L7:
        return (T0) super.remove((AbstractC0477j0) r22);
    }
}
