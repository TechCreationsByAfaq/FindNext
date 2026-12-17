package r2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.zzbz;
import i3.E;
import java.util.ArrayList;
import java.util.Map;
import r.C1596e;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public final class d extends zzbz {
    public static final Parcelable.Creator<d> CREATOR = null;

    /* renamed from: l, reason: collision with root package name */
    public static final C1596e f15374l = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f15375a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f15376b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f15377c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f15378d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f15379e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f15380f;

    static {
        CREATOR = new E(8);
        C1596e r02 = new C1596e(0);
        f15374l = r02;
        r02.put("registered", E2.a.b(2, "registered"));
        r02.put("in_progress", E2.a.b(3, "in_progress"));
        r02.put("success", E2.a.b(4, "success"));
        r02.put("failed", E2.a.b(5, "failed"));
        r02.put("escrowed", E2.a.b(6, "escrowed"));
    }

    public d(int r12, ArrayList r22, ArrayList r32, ArrayList r42, ArrayList r52, ArrayList r6) {
        this.f15375a = r12;
        this.f15376b = r22;
        this.f15377c = r32;
        this.f15378d = r42;
        this.f15379e = r52;
        this.f15380f = r6;
    }

    @Override // E2.b
    public final Map getFieldMappings() {
        return f15374l;
    }

    @Override // E2.b
    public final Object getFieldValue(E2.a r42) {
        switch(r42.f2173l) {
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            default: goto L5;
        };
    L5:
        throw new IllegalStateException("Unknown SafeParcelable id=" + r42.f2173l);
    L7:
        return this.f15380f;
    L9:
        return this.f15379e;
    L11:
        return this.f15378d;
    L13:
        return this.f15377c;
    L15:
        return this.f15376b;
    L17:
        return Integer.valueOf(this.f15375a);
    }

    @Override // E2.b
    public final boolean isFieldSet(E2.a r12) {
        return true;
    }

    @Override // E2.b
    public final void setStringsInternal(E2.a r22, String r32, ArrayList r42) {
        int r23 = r22.f2173l;
        if (r23 != 2) goto L5;
        this.f15376b = r42;
        return;
    L5:
        if (r23 != 3) goto L7;
        this.f15377c = r42;
        return;
    L7:
        if (r23 != 4) goto L9;
        this.f15378d = r42;
        return;
    L9:
        if (r23 != 5) goto L11;
        this.f15379e = r42;
        return;
    L11:
        if (r23 != 6) goto L15;
        this.f15380f = r42;
        return;
    L15:
        throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a string list.", new Object[]{Integer.valueOf(r23)}));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.r(r42, 1, 4);
        r42.writeInt(this.f15375a);
        AbstractC1812s.o(r42, 2, this.f15376b);
        AbstractC1812s.o(r42, 3, this.f15377c);
        AbstractC1812s.o(r42, 4, this.f15378d);
        AbstractC1812s.o(r42, 5, this.f15379e);
        AbstractC1812s.o(r42, 6, this.f15380f);
        AbstractC1812s.t(r53, r42);
    }
}
