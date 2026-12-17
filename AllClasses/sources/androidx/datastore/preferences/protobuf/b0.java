package androidx.datastore.preferences.protobuf;

import com.google.protobuf.C0931u0;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class b0 implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9218a;

    /* renamed from: b, reason: collision with root package name */
    public int f9219b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9220c;

    /* renamed from: d, reason: collision with root package name */
    public Iterator f9221d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractMap f9222e;

    public /* synthetic */ b0(AbstractMap r12, int r22) {
        this.f9218a = r22;
        this.f9222e = r12;
        this.f9219b = -1;
    }

    public final Iterator a() {
        switch(this.f9218a) {
            case 0: goto L10;
            default: goto L5;
        };
    L5:
        if (this.f9221d != null) goto L8;
        this.f9221d = ((C0931u0) this.f9222e).f10887c.entrySet().iterator();
    L8:
        return this.f9221d;
    L10:
        if (this.f9221d != null) goto L13;
        this.f9221d = ((Z) this.f9222e).f9210b.entrySet().iterator();
    L13:
        return this.f9221d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch(this.f9218a) {
            case 0: goto L13;
            default: goto L4;
        };
    L4:
        int r02 = this.f9219b + 1;
        C0931u0 r22 = (C0931u0) this.f9222e;
        if (r02 >= r22.f10886b.size()) goto L7;
        return true;
    L7:
        if (r22.f10887c.isEmpty() == false) goto L9;
    L11:
        return false;
    L9:
        if (a().hasNext() == false) goto L11;
        return true;
    L13:
        int r03 = this.f9219b + 1;
        Z r23 = (Z) this.f9222e;
        if (r03 >= r23.f9209a.size()) goto L16;
        return true;
    L16:
        if (r23.f9210b.isEmpty() == false) goto L18;
    L20:
        return false;
    L18:
        if (a().hasNext() == false) goto L20;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch(this.f9218a) {
            case 0: goto L9;
            default: goto L4;
        };
    L4:
        this.f9220c = true;
        int r12 = this.f9219b + 1;
        this.f9219b = r12;
        C0931u0 r02 = (C0931u0) this.f9222e;
        if (r12 >= r02.f10886b.size()) goto L8;
        return (Map.Entry) r02.f10886b.get(this.f9219b);
    L8:
        return (Map.Entry) a().next();
    L9:
        this.f9220c = true;
        int r13 = this.f9219b + 1;
        this.f9219b = r13;
        Z r03 = (Z) this.f9222e;
        if (r13 >= r03.f9209a.size()) goto L13;
        return (Map.Entry) r03.f9209a.get(this.f9219b);
    L13:
        return (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        AbstractMap r12 = this.f9222e;
        switch(this.f9218a) {
            case 0: goto L14;
            default: goto L5;
        };
    L5:
        if (this.f9220c == false) goto L12;
        this.f9220c = false;
        int r02 = C0931u0.f10884l;
        C0931u0 r13 = (C0931u0) r12;
        r13.c();
        if (this.f9219b >= r13.f10886b.size()) goto L9;
        int r03 = this.f9219b;
        this.f9219b = r03 - 1;
        r13.j(r03);
        return;
    L9:
        a().remove();
        return;
    L12:
        throw new IllegalStateException("remove() was called before next()");
    L14:
        if (this.f9220c == false) goto L21;
        this.f9220c = false;
        int r04 = Z.f9208f;
        Z r14 = (Z) r12;
        r14.c();
        if (this.f9219b >= r14.f9209a.size()) goto L18;
        int r05 = this.f9219b;
        this.f9219b = r05 - 1;
        r14.k(r05);
        return;
    L18:
        a().remove();
        return;
    L21:
        throw new IllegalStateException("remove() was called before next()");
    }
}
