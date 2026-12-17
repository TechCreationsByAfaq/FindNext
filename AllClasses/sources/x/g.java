package X;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class g extends AbstractSet implements Set, C5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7238a;

    /* renamed from: b, reason: collision with root package name */
    public final e f7239b;

    public /* synthetic */ g(int r12, e r22) {
        this.f7238a = r12;
        this.f7239b = r22;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object r22) {
        switch(this.f7238a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        Map.Entry r23 = (Map.Entry) r22;
        throw new UnsupportedOperationException();
    L5:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch(this.f7238a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        this.f7239b.clear();
        return;
    L6:
        this.f7239b.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object r42) {
        switch(this.f7238a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return this.f7239b.containsKey(r42);
    L7:
        if ((r42 instanceof Map.Entry) == false) goto L28;
        Map.Entry r43 = (Map.Entry) r42;
        if ((r43 instanceof Object) == false) goto L12;
        Map.Entry r02 = r43;
    L14:
        if ((r02 instanceof Map.Entry) == false) goto L29;
        Object r03 = r43.getKey();
        e r22 = this.f7239b;
        Object r04 = r22.get(r03);
        if (r04 == null) goto L20;
        return r04.equals(r43.getValue());
    L20:
        if (r43.getValue() == null) goto L22;
        return false;
    L22:
        if (r22.containsKey(r43.getKey()) == false) goto L27;
        return true;
    L27:
        return false;
    L29:
        return false;
    L12:
        r02 = null;
        goto L14
    L28:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch(this.f7238a) {
            case 0: goto L10;
            default: goto L4;
        };
    L4:
        o[] r22 = new o[8];
        int r32 = 0;
    L5:
        if (r32 >= 8) goto L8;
        r22[r32] = new p(1);
        r32 = r32 + 1;
        goto L5
    L8:
        return new i(this.f7239b, r22);
    L10:
        return new h(this.f7239b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object r32) {
        switch(this.f7238a) {
            case 0: goto L10;
            default: goto L4;
        };
    L4:
        e r02 = this.f7239b;
        if (r02.containsKey(r32) == false) goto L7;
        r02.remove(r32);
        return true;
    L7:
        return false;
    L10:
        if ((r32 instanceof Map.Entry) == false) goto L22;
        Map.Entry r33 = (Map.Entry) r32;
        if ((r33 instanceof Object) == false) goto L15;
        Map.Entry r03 = r33;
    L17:
        if ((r03 instanceof Map.Entry) == false) goto L23;
        Object r04 = r33.getKey();
        Object r34 = r33.getValue();
        return this.f7239b.remove(r04, r34);
    L23:
        return false;
    L15:
        r03 = null;
        goto L17
    L22:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch(this.f7238a) {
            case 0: goto L5;
            default: goto L4;
        };
    L4:
        e r02 = this.f7239b;
        r02.getClass();
        return r02.f7233f;
    L5:
        e r03 = this.f7239b;
        r03.getClass();
        return r03.f7233f;
    }
}
