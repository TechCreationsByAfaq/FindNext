package p5;

import c0.C0772B;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

/* renamed from: p5.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1559y extends AbstractC1538d {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f14918a;

    public C1559y(ArrayList r12) {
        this.f14918a = r12;
    }

    @Override // p5.AbstractC1535a
    public final int c() {
        return this.f14918a.size();
    }

    @Override // java.util.List
    public final Object get(int r22) {
        return this.f14918a.get(AbstractC1545k.o0(r22, this));
    }

    @Override // p5.AbstractC1538d, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new C0772B(this, 0);
    }

    @Override // p5.AbstractC1538d, java.util.List
    public final ListIterator listIterator() {
        return new C0772B(this, 0);
    }

    @Override // p5.AbstractC1538d, java.util.List
    public final ListIterator listIterator(int r22) {
        return new C0772B(this, r22);
    }
}
