package Q2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class m extends AbstractC1960a {
    public static final Parcelable.Creator<m> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f5802a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5803b;

    /* renamed from: c, reason: collision with root package name */
    public final String f5804c;

    static {
        CREATOR = new P2.i(29);
    }

    public m(int r12, String r22, ArrayList r32) {
        this.f5802a = r32;
        this.f5803b = r12;
        this.f5804c = r22;
    }

    public final String toString() {
        String r02 = String.valueOf(this.f5802a);
        int r12 = r02.length();
        int r22 = this.f5803b;
        int r13 = r12 + 45;
        StringBuilder r32 = new StringBuilder((r13 + String.valueOf(r22).length()) + 1);
        r32.append("GeofencingRequest[geofences=");
        r32.append(r02);
        r32.append(", initialTrigger=");
        r32.append(r22);
        r32.append("]");
        return r32.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.q(r42, 1, this.f5802a, false);
        AbstractC1812s.r(r42, 2, 4);
        r42.writeInt(this.f5803b);
        AbstractC1812s.m(r42, 4, this.f5804c, false);
        AbstractC1812s.t(r53, r42);
    }
}
