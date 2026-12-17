package E2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class h extends AbstractC1960a {
    public static final Parcelable.Creator<h> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f2191a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f2192b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2193c;

    static {
        CREATOR = new B2.d(9);
    }

    public h(int r11, String r12, ArrayList r13) {
        this.f2191a = r11;
        HashMap r112 = new HashMap();
        int r02 = r13.size();
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L8;
        f r32 = (f) r13.get(r22);
        String r42 = r32.f2186b;
        HashMap r52 = new HashMap();
        ArrayList r33 = r32.f2187c;
        I.g(r33);
        int r6 = r33.size();
        int r7 = 0;
    L5:
        if (r7 >= r6) goto L7;
        g r8 = (g) r33.get(r7);
        r52.put(r8.f2189b, r8.f2190c);
        r7 = r7 + 1;
        goto L5
    L7:
        r112.put(r42, r52);
        r22 = r22 + 1;
        goto L3
    L8:
        this.f2192b = r112;
        I.g(r12);
        this.f2193c = r12;
        Iterator r122 = r112.keySet().iterator();
    L10:
        if (r122.hasNext() == false) goto L15;
        Map r132 = (Map) r112.get((String) r122.next());
        Iterator r03 = r132.keySet().iterator();
    L13:
        if (r03.hasNext() == false) goto L10;
        ((a) r132.get((String) r03.next())).f2176o = this;
        goto L13
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        HashMap r12 = this.f2192b;
        Iterator r22 = r12.keySet().iterator();
    L4:
        if (r22.hasNext() == false) goto L10;
        String r32 = (String) r22.next();
        r02.append(r32);
        r02.append(":\n");
        Map r33 = (Map) r12.get(r32);
        Iterator r42 = r33.keySet().iterator();
    L7:
        if (r42.hasNext() == false) goto L4;
        String r52 = (String) r42.next();
        r02.append("  ");
        r02.append(r52);
        r02.append(": ");
        r02.append(r33.get(r52));
        goto L7
    L10:
        return r02.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r7, int r8) {
        int r82 = AbstractC1812s.s(20293, r7);
        AbstractC1812s.r(r7, 1, 4);
        r7.writeInt(this.f2191a);
        ArrayList r02 = new ArrayList();
        HashMap r12 = this.f2192b;
        Iterator r22 = r12.keySet().iterator();
    L4:
        if (r22.hasNext() == false) goto L6;
        String r32 = (String) r22.next();
        r02.add(new f((Map) r12.get(r32), r32));
        goto L4
    L6:
        AbstractC1812s.q(r7, 2, r02, false);
        AbstractC1812s.m(r7, 3, this.f2193c, false);
        AbstractC1812s.t(r82, r7);
    }
}
