package r2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.zzbz;
import i3.E;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public final class b extends zzbz {
    public static final Parcelable.Creator<b> CREATOR = null;

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f15368f = null;

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f15369a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15370b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f15371c;

    /* renamed from: d, reason: collision with root package name */
    public final int f15372d;

    /* renamed from: e, reason: collision with root package name */
    public d f15373e;

    static {
        CREATOR = new E(7);
        HashMap r02 = new HashMap();
        f15368f = r02;
        r02.put("authenticatorData", new E2.a(11, true, 11, true, "authenticatorData", 2, e.class));
        r02.put("progress", new E2.a(11, false, 11, false, "progress", 4, d.class));
    }

    public b(HashSet r12, int r22, ArrayList r32, int r42, d r52) {
        this.f15369a = r12;
        this.f15370b = r22;
        this.f15371c = r32;
        this.f15372d = r42;
        this.f15373e = r52;
    }

    @Override // E2.b
    public final void addConcreteTypeArrayInternal(E2.a r32, String r42, ArrayList r52) {
        int r33 = r32.f2173l;
        if (r33 != 2) goto L7;
        this.f15371c = r52;
        this.f15369a.add(Integer.valueOf(r33));
        return;
    L7:
        throw new IllegalArgumentException(String.format("Field with id=%d is not a known ConcreteTypeArray type. Found %s", new Object[]{Integer.valueOf(r33), r52.getClass().getCanonicalName()}));
    }

    @Override // E2.b
    public final void addConcreteTypeInternal(E2.a r32, String r42, E2.b r52) {
        int r33 = r32.f2173l;
        if (r33 != 4) goto L7;
        this.f15373e = (d) r52;
        this.f15369a.add(Integer.valueOf(r33));
        return;
    L7:
        throw new IllegalArgumentException(String.format("Field with id=%d is not a known custom type. Found %s", new Object[]{Integer.valueOf(r33), r52.getClass().getCanonicalName()}));
    }

    @Override // E2.b
    public final /* synthetic */ Map getFieldMappings() {
        return f15368f;
    }

    @Override // E2.b
    public final Object getFieldValue(E2.a r42) {
        int r02 = r42.f2173l;
        if (r02 == 1) goto L15;
        if (r02 == 2) goto L13;
        if (r02 != 4) goto L11;
        return this.f15373e;
    L11:
        throw new IllegalStateException("Unknown SafeParcelable id=" + r42.f2173l);
    L13:
        return this.f15371c;
    L15:
        return Integer.valueOf(this.f15370b);
    }

    @Override // E2.b
    public final boolean isFieldSet(E2.a r22) {
        Integer r23 = Integer.valueOf(r22.f2173l);
        return this.f15369a.contains(r23);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r7, int r8) {
        int r02 = AbstractC1812s.s(20293, r7);
        HashSet r32 = this.f15369a;
        if (r32.contains(1) == false) goto L6;
        AbstractC1812s.r(r7, 1, 4);
        r7.writeInt(this.f15370b);
    L6:
        if (r32.contains(2) == false) goto L9;
        AbstractC1812s.q(r7, 2, this.f15371c, true);
    L9:
        if (r32.contains(3) == false) goto L12;
        AbstractC1812s.r(r7, 3, 4);
        r7.writeInt(this.f15372d);
    L12:
        if (r32.contains(4) == false) goto L14;
        AbstractC1812s.l(r7, 4, this.f15373e, r8, true);
    L14:
        AbstractC1812s.t(r02, r7);
    }
}
