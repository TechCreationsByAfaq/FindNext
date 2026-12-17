package androidx.datastore.preferences.protobuf;

import com.google.protobuf.C0931u0;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import r.C1594c;
import r.C1596e;

/* loaded from: classes.dex */
public class c0 extends AbstractSet {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9225a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f9226b;

    public /* synthetic */ c0(Map r12, int r22) {
        this.f9225a = r22;
        this.f9226b = r12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object r32) {
        switch(this.f9225a) {
            case 0: goto L11;
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        Map.Entry r33 = (Map.Entry) r32;
        if (contains(r33) == true) goto L9;
        Comparable r02 = (Comparable) r33.getKey();
        Object r34 = r33.getValue();
        ((C0931u0) this.f9226b).h(r02, r34);
        return true;
    L9:
        return false;
    L11:
        Map.Entry r35 = (Map.Entry) r32;
        if (contains(r35) == true) goto L14;
        Comparable r03 = (Comparable) r35.getKey();
        Object r36 = r35.getValue();
        ((Z) this.f9226b).j(r03, r36);
        return true;
    L14:
        return false;
    L5:
        return super.add(r32);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch(this.f9225a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        super.clear();
        return;
    L6:
        ((C0931u0) this.f9226b).clear();
        return;
    L8:
        ((Z) this.f9226b).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object r32) {
        switch(this.f9225a) {
            case 0: goto L15;
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        Map.Entry r33 = (Map.Entry) r32;
        Object r02 = r33.getKey();
        Object r03 = ((C0931u0) this.f9226b).get(r02);
        Object r34 = r33.getValue();
        if (r03 == r34) goto L13;
        if (r03 != null) goto L10;
    L12:
        return false;
    L10:
        if (r03.equals(r34) == false) goto L12;
    L13:
        return true;
    L15:
        Map.Entry r35 = (Map.Entry) r32;
        Object r04 = r35.getKey();
        Object r05 = ((Z) this.f9226b).get(r04);
        Object r36 = r35.getValue();
        if (r05 == r36) goto L22;
        if (r05 != null) goto L19;
    L21:
        return false;
    L19:
        if (r05.equals(r36) == false) goto L21;
    L22:
        return true;
    L5:
        return super.contains(r32);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch(this.f9225a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return new C1594c((C1596e) this.f9226b);
    L7:
        return new b0((C0931u0) this.f9226b, 1);
    L9:
        return new b0((Z) this.f9226b, 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object r22) {
        switch(this.f9225a) {
            case 0: goto L11;
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        Map.Entry r23 = (Map.Entry) r22;
        if (contains(r23) == false) goto L9;
        ((C0931u0) this.f9226b).remove(r23.getKey());
        return true;
    L9:
        return false;
    L11:
        Map.Entry r24 = (Map.Entry) r22;
        if (contains(r24) == false) goto L14;
        ((Z) this.f9226b).remove(r24.getKey());
        return true;
    L14:
        return false;
    L5:
        return super.remove(r22);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch(this.f9225a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return ((C1596e) this.f9226b).f15007c;
    L7:
        return ((C0931u0) this.f9226b).size();
    L9:
        return ((Z) this.f9226b).size();
    }
}
