package X;

import java.util.Iterator;
import java.util.Map;
import p5.AbstractC1541g;

/* loaded from: classes.dex */
public final class k extends AbstractC1541g implements V.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7243a;

    /* renamed from: b, reason: collision with root package name */
    public final c f7244b;

    public /* synthetic */ k(c r12, int r22) {
        this.f7243a = r22;
        this.f7244b = r12;
    }

    @Override // p5.AbstractC1535a
    public final int c() {
        switch(this.f7243a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        c r02 = this.f7244b;
        r02.getClass();
        return r02.f7224b;
    L6:
        c r03 = this.f7244b;
        r03.getClass();
        return r03.f7224b;
    }

    @Override // p5.AbstractC1535a, java.util.Collection, java.util.List
    public final boolean contains(Object r42) {
        switch(this.f7243a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return this.f7244b.containsKey(r42);
    L7:
        if ((r42 instanceof Map.Entry) == false) goto L24;
        Map.Entry r43 = (Map.Entry) r42;
        if ((r43 instanceof Map.Entry) == false) goto L25;
        Object r02 = r43.getKey();
        c r22 = this.f7244b;
        Object r03 = r22.get(r02);
        if (r03 == null) goto L16;
        return r03.equals(r43.getValue());
    L16:
        if (r43.getValue() == null) goto L18;
        return false;
    L18:
        if (r22.containsKey(r43.getKey()) == false) goto L23;
        return true;
    L23:
        return false;
    L25:
        return false;
    L24:
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch(this.f7243a) {
            case 0: goto L9;
            default: goto L4;
        };
    L4:
        c r12 = this.f7244b;
        o[] r32 = new o[8];
        int r42 = 0;
    L5:
        if (r42 >= 8) goto L8;
        r32[r42] = new p(1);
        r42 = r42 + 1;
        goto L5
    L8:
        return new l(r12.f7223a, r32);
    L9:
        c r13 = this.f7244b;
        o[] r33 = new o[8];
        int r43 = 0;
    L10:
        if (r43 >= 8) goto L13;
        r33[r43] = new p(0);
        r43 = r43 + 1;
        goto L10
    L13:
        return new l(r13.f7223a, r33);
    }
}
