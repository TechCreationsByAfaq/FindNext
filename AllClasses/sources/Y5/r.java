package Y5;

import java.util.RandomAccess;
import p5.AbstractC1538d;

/* loaded from: classes.dex */
public final class r extends AbstractC1538d implements RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public final j[] f7576a;

    public r(j[] r12, int[] r22) {
        this.f7576a = r12;
    }

    @Override // p5.AbstractC1535a
    public final int c() {
        return this.f7576a.length;
    }

    @Override // p5.AbstractC1535a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object r22) {
        if ((r22 instanceof j) == true) goto L7;
        return false;
    L7:
        return super.contains((j) r22);
    }

    @Override // java.util.List
    public final Object get(int r22) {
        return this.f7576a[r22];
    }

    @Override // p5.AbstractC1538d, java.util.List
    public final /* bridge */ int indexOf(Object r22) {
        if ((r22 instanceof j) == true) goto L7;
        return -1;
    L7:
        return super.indexOf((j) r22);
    }

    @Override // p5.AbstractC1538d, java.util.List
    public final /* bridge */ int lastIndexOf(Object r22) {
        if ((r22 instanceof j) == true) goto L7;
        return -1;
    L7:
        return super.lastIndexOf((j) r22);
    }
}
