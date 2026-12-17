package D2;

import B2.d;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class a extends AbstractC1960a {
    public static final Parcelable.Creator<a> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f1557a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f1558b;

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray f1559c;

    static {
        CREATOR = new d(6);
    }

    public a(int r6, ArrayList r7) {
        this.f1557a = r6;
        this.f1558b = new HashMap();
        this.f1559c = new SparseArray();
        int r62 = r7.size();
        int r02 = 0;
    L3:
        if (r02 >= r62) goto L5;
        c r12 = (c) r7.get(r02);
        String r22 = r12.f1563b;
        int r13 = r12.f1564c;
        Integer r32 = Integer.valueOf(r13);
        this.f1558b.put(r22, r32);
        this.f1559c.put(r13, r22);
        r02 = r02 + 1;
        goto L3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r7, int r8) {
        int r82 = AbstractC1812s.s(20293, r7);
        AbstractC1812s.r(r7, 1, 4);
        r7.writeInt(this.f1557a);
        ArrayList r02 = new ArrayList();
        HashMap r12 = this.f1558b;
        Iterator r22 = r12.keySet().iterator();
    L4:
        if (r22.hasNext() == false) goto L6;
        String r32 = (String) r22.next();
        r02.add(new c(r32, ((Integer) r12.get(r32)).intValue()));
        goto L4
    L6:
        AbstractC1812s.q(r7, 2, r02, false);
        AbstractC1812s.t(r82, r7);
    }
}
