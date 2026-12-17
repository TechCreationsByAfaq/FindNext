package v5;

import A.AbstractC0028w;
import java.io.Serializable;
import kotlin.jvm.internal.l;
import p5.AbstractC1538d;

/* loaded from: classes.dex */
public final class b extends AbstractC1538d implements InterfaceC1832a, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Enum[] f16276a;

    public b(Enum[] r22) {
        l.g(r22, "entries");
        this.f16276a = r22;
    }

    @Override // p5.AbstractC1535a
    public final int c() {
        return this.f16276a.length;
    }

    @Override // p5.AbstractC1535a, java.util.Collection, java.util.List
    public final boolean contains(Object r52) {
        if ((r52 instanceof Enum) == true) goto L5;
        return false;
    L5:
        Enum r53 = (Enum) r52;
        l.g(r53, "element");
        int r02 = r53.ordinal();
        Enum[] r32 = this.f16276a;
        l.g(r32, "<this>");
        if (r02 >= 0) goto L8;
    L10:
        Enum r03 = null;
    L11:
        if (r03 != r53) goto L14;
        return true;
    L14:
        return false;
    L8:
        if (r02 >= r32.length) goto L10;
        r03 = r32[r02];
        goto L11
    }

    @Override // java.util.List
    public final Object get(int r52) {
        Enum[] r02 = this.f16276a;
        int r12 = r02.length;
        if (r52 < 0) goto L8;
        if (r52 >= r12) goto L8;
        return r02[r52];
    L8:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r52, r12, ", size: "));
    }

    @Override // p5.AbstractC1538d, java.util.List
    public final int indexOf(Object r52) {
        if ((r52 instanceof Enum) == true) goto L5;
        return -1;
    L5:
        Enum r53 = (Enum) r52;
        l.g(r53, "element");
        int r02 = r53.ordinal();
        Enum[] r32 = this.f16276a;
        l.g(r32, "<this>");
        if (r02 >= 0) goto L8;
    L10:
        Enum r22 = null;
    L11:
        if (r22 == r53) goto L13;
        return -1;
    L13:
        return r02;
    L8:
        if (r02 >= r32.length) goto L10;
        r22 = r32[r02];
        goto L11
    }

    @Override // p5.AbstractC1538d, java.util.List
    public final int lastIndexOf(Object r22) {
        if ((r22 instanceof Enum) == true) goto L6;
        return -1;
    L6:
        Enum r23 = (Enum) r22;
        l.g(r23, "element");
        return indexOf(r23);
    }
}
