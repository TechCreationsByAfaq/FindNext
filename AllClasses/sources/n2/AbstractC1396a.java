package n2;

import android.util.SparseArray;
import b2.EnumC0731d;
import f5.f;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: n2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1396a {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseArray f13616a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f13617b = null;

    static {
        f13616a = new SparseArray();
        HashMap r02 = new HashMap();
        f13617b = r02;
        r02.put(EnumC0731d.f9535a, 0);
        r02.put(EnumC0731d.f9536b, 1);
        r02.put(EnumC0731d.f9537c, 2);
        Iterator r03 = r02.keySet().iterator();
    L4:
        if (r03.hasNext() == false) goto L6;
        EnumC0731d r12 = (EnumC0731d) r03.next();
        f13616a.append(((Integer) f13617b.get(r12)).intValue(), r12);
        goto L4
    }

    public static int a(EnumC0731d r32) {
        Integer r02 = (Integer) f13617b.get(r32);
        if (r02 == null) goto L7;
        return r02.intValue();
    L7:
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + r32);
    }

    public static EnumC0731d b(int r22) {
        EnumC0731d r02 = (EnumC0731d) f13616a.get(r22);
        if (r02 == null) goto L6;
        return r02;
    L6:
        throw new IllegalArgumentException(f.q(r22, "Unknown Priority for value "));
    }
}
