package m3;

import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.EmptyStackException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: m3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1369d implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13414a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13415b;

    public C1369d(Iterator r22) {
        this.f13414a = 1;
        this.f13415b = r22;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch(this.f13414a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return ((Iterator) this.f13415b).hasNext();
    L7:
        if (((ArrayDeque) this.f13415b).size() <= 0) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch(this.f13414a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        ArrayDeque r02 = (ArrayDeque) this.f13415b;
        AbstractC1375j r12 = (AbstractC1375j) r02.pop();     // Catch: EmptyStackException -> L13
        AbstractMap.SimpleEntry r22 = new AbstractMap.SimpleEntry(r12.f13419a, r12.f13420b);     // Catch: EmptyStackException -> L13
        InterfaceC1373h r13 = r12.f13422d;     // Catch: EmptyStackException -> L13
    L8:
        if (r13.isEmpty() == true) goto L12;
        r02.push((AbstractC1375j) r13);     // Catch: EmptyStackException -> L13
        r13 = r13.e();     // Catch: EmptyStackException -> L13
        goto L8
    L12:
        return r22;
    L14:
        throw new NoSuchElementException();
    L5:
        return ((Map.Entry) ((Iterator) this.f13415b).next()).getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch(this.f13414a) {
            case 0: goto L7;
            default: goto L4;
        };
    L4:
        ((Iterator) this.f13415b).remove();
        return;
    L7:
        throw new UnsupportedOperationException("remove called on immutable collection");
    }

    public C1369d(InterfaceC1373h r32, Object r42, Comparator r52) {
        this.f13414a = 0;
        this.f13415b = new ArrayDeque();
    L4:
        if (r32.isEmpty() == true) goto L21;
        if (r42 == null) goto L7;
        int r02 = r52.compare(r32.getKey(), r42);
    L8:
        if (r02 < 0) goto L9;
        if (r02 == 0) goto L11;
        ((ArrayDeque) this.f13415b).push((AbstractC1375j) r32);
        r32 = r32.e();
        goto L4
    L11:
        ((ArrayDeque) this.f13415b).push((AbstractC1375j) r32);
        return;
    L9:
        r32 = r32.n();
        goto L4
    L7:
        r02 = 1;
        goto L8
    }
}
