package B3;

import com.google.protobuf.AbstractC0911k;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import m3.C1370e;
import v3.EnumC1829e;
import y3.C1969h;

/* loaded from: classes.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public int f571a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f572b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f573c;

    /* renamed from: d, reason: collision with root package name */
    public AbstractC0911k f574d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f575e;

    public P() {
        this.f571a = 0;
        this.f572b = new HashMap();
        this.f573c = true;
        this.f574d = AbstractC0911k.f10824b;
        this.f575e = false;
    }

    public final O a() {
        C1370e r12 = C1969h.f17071c;
        Iterator r22 = this.f572b.entrySet().iterator();
        C1370e r6 = r12;
        C1370e r7 = r6;
        C1370e r8 = r7;
    L4:
        if (r22.hasNext() == false) goto L16;
        Map.Entry r13 = (Map.Entry) r22.next();
        C1969h r32 = (C1969h) r13.getKey();
        EnumC1829e r14 = (EnumC1829e) r13.getValue();
        int r42 = r14.ordinal();
        if (r42 != 0) goto L7;
        r8 = r8.a(r32);
        goto L4
    L7:
        if (r42 != 1) goto L9;
        r6 = r6.a(r32);
        goto L4
    L9:
        if (r42 != 2) goto L11;
        r7 = r7.a(r32);
        goto L4
    L11:
        D5.b.r("Encountered invalid change type: %s", new Object[]{r14});
        throw null;
    L16:
        return new O(this.f574d, this.f575e, r6, r7, r8);
    }
}
