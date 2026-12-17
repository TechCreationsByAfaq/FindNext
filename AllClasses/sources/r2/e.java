package r2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.zzbz;
import i3.E;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public final class e extends zzbz {
    public static final Parcelable.Creator<e> CREATOR = null;

    /* renamed from: l, reason: collision with root package name */
    public static final HashMap f15381l = null;

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f15382a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15383b;

    /* renamed from: c, reason: collision with root package name */
    public f f15384c;

    /* renamed from: d, reason: collision with root package name */
    public String f15385d;

    /* renamed from: e, reason: collision with root package name */
    public String f15386e;

    /* renamed from: f, reason: collision with root package name */
    public final String f15387f;

    static {
        CREATOR = new E(9);
        HashMap r02 = new HashMap();
        f15381l = r02;
        r02.put("authenticatorInfo", new E2.a(11, false, 11, false, "authenticatorInfo", 2, f.class));
        r02.put("signature", new E2.a(7, false, 7, false, "signature", 3, null));
        r02.put("package", new E2.a(7, false, 7, false, "package", 4, null));
    }

    public e(HashSet r12, int r22, f r32, String r42, String r52, String r6) {
        this.f15382a = r12;
        this.f15383b = r22;
        this.f15384c = r32;
        this.f15385d = r42;
        this.f15386e = r52;
        this.f15387f = r6;
    }

    @Override // E2.b
    public final void addConcreteTypeInternal(E2.a r32, String r42, E2.b r52) {
        int r33 = r32.f2173l;
        if (r33 != 2) goto L7;
        this.f15384c = (f) r52;
        this.f15382a.add(Integer.valueOf(r33));
        return;
    L7:
        throw new IllegalArgumentException(String.format("Field with id=%d is not a known custom type. Found %s", new Object[]{Integer.valueOf(r33), r52.getClass().getCanonicalName()}));
    }

    @Override // E2.b
    public final /* synthetic */ Map getFieldMappings() {
        return f15381l;
    }

    @Override // E2.b
    public final Object getFieldValue(E2.a r42) {
        int r02 = r42.f2173l;
        if (r02 == 1) goto L19;
        if (r02 == 2) goto L17;
        if (r02 == 3) goto L15;
        if (r02 != 4) goto L13;
        return this.f15386e;
    L13:
        throw new IllegalStateException("Unknown SafeParcelable id=" + r42.f2173l);
    L15:
        return this.f15385d;
    L17:
        return this.f15384c;
    L19:
        return Integer.valueOf(this.f15383b);
    }

    @Override // E2.b
    public final boolean isFieldSet(E2.a r22) {
        Integer r23 = Integer.valueOf(r22.f2173l);
        return this.f15382a.contains(r23);
    }

    @Override // E2.b
    public final void setStringInternal(E2.a r22, String r32, String r42) {
        int r23 = r22.f2173l;
        if (r23 != 3) goto L5;
        this.f15385d = r42;
    L10:
        this.f15382a.add(Integer.valueOf(r23));
        return;
    L5:
        if (r23 != 4) goto L8;
        this.f15386e = r42;
        goto L10
    L8:
        throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a string.", new Object[]{Integer.valueOf(r23)}));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r7, int r8) {
        int r02 = AbstractC1812s.s(20293, r7);
        HashSet r32 = this.f15382a;
        if (r32.contains(1) == false) goto L6;
        AbstractC1812s.r(r7, 1, 4);
        r7.writeInt(this.f15383b);
    L6:
        if (r32.contains(2) == false) goto L9;
        AbstractC1812s.l(r7, 2, this.f15384c, r8, true);
    L9:
        if (r32.contains(3) == false) goto L12;
        AbstractC1812s.m(r7, 3, this.f15385d, true);
    L12:
        if (r32.contains(4) == false) goto L15;
        AbstractC1812s.m(r7, 4, this.f15386e, true);
    L15:
        if (r32.contains(5) == false) goto L17;
        AbstractC1812s.m(r7, 5, this.f15387f, true);
    L17:
        AbstractC1812s.t(r02, r7);
    }
}
