package X3;

import android.database.Cursor;
import b2.C0729b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import k2.C1261g;
import k2.C1262h;
import k2.InterfaceC1260f;

/* loaded from: classes.dex */
public final class d implements InterfaceC1260f {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f7301a;

    public d(HashMap r12) {
        this.f7301a = r12;
    }

    @Override // k2.InterfaceC1260f
    public Object apply(Object r52) {
        Cursor r53 = (Cursor) r52;
        C0729b r02 = C1262h.f12902e;
    L4:
        if (r53.moveToNext() == false) goto L9;
        long r03 = r53.getLong(0);
        Long r22 = Long.valueOf(r03);
        HashMap r32 = this.f7301a;
        Set r23 = (Set) r32.get(r22);
        if (r23 != null) goto L8;
        r23 = new HashSet();
        r32.put(Long.valueOf(r03), r23);
    L8:
        r23.add(new C1261g(r53.getString(1), r53.getString(2)));
        goto L4
    L9:
        return null;
    }

    public d(Set r42) {
        this.f7301a = new HashMap();
        Iterator r43 = r42.iterator();
    L4:
        if (r43.hasNext() == false) goto L6;
        c r02 = (c) r43.next();
        HashMap r12 = this.f7301a;
        r02.getClass();
        r12.put(a.class, r02.f7300a);
        goto L4
    }
}
