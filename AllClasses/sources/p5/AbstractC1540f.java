package p5;

import java.util.AbstractList;
import java.util.List;

/* renamed from: p5.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1540f extends AbstractList implements List, C5.c {
    public AbstractC1540f() {
    }

    public abstract int c();

    public abstract Object e(int r12);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int r12) {
        return e(r12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return c();
    }
}
