package r2;

import A.AbstractC0028w;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.zzbz;
import i3.E;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public final class f extends zzbz {
    public static final Parcelable.Creator<f> CREATOR = null;

    /* renamed from: m, reason: collision with root package name */
    public static final HashMap f15388m = null;

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f15389a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15390b;

    /* renamed from: c, reason: collision with root package name */
    public String f15391c;

    /* renamed from: d, reason: collision with root package name */
    public int f15392d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f15393e;

    /* renamed from: f, reason: collision with root package name */
    public final PendingIntent f15394f;

    /* renamed from: l, reason: collision with root package name */
    public final a f15395l;

    static {
        CREATOR = new E(10);
        HashMap r02 = new HashMap();
        f15388m = r02;
        r02.put("accountType", new E2.a(7, false, 7, false, "accountType", 2, null));
        r02.put("status", new E2.a(0, false, 0, false, "status", 3, null));
        r02.put("transferBytes", new E2.a(8, false, 8, false, "transferBytes", 4, null));
    }

    public f(HashSet r12, int r22, String r32, int r42, byte[] r52, PendingIntent r6, a r7) {
        this.f15389a = r12;
        this.f15390b = r22;
        this.f15391c = r32;
        this.f15392d = r42;
        this.f15393e = r52;
        this.f15394f = r6;
        this.f15395l = r7;
    }

    @Override // E2.b
    public final /* synthetic */ Map getFieldMappings() {
        return f15388m;
    }

    @Override // E2.b
    public final Object getFieldValue(E2.a r42) {
        int r02 = r42.f2173l;
        if (r02 == 1) goto L19;
        if (r02 == 2) goto L17;
        if (r02 == 3) goto L15;
        if (r02 != 4) goto L13;
        return this.f15393e;
    L13:
        throw new IllegalStateException("Unknown SafeParcelable id=" + r42.f2173l);
    L15:
        return Integer.valueOf(this.f15392d);
    L17:
        return this.f15391c;
    L19:
        return Integer.valueOf(this.f15390b);
    }

    @Override // E2.b
    public final boolean isFieldSet(E2.a r22) {
        Integer r23 = Integer.valueOf(r22.f2173l);
        return this.f15389a.contains(r23);
    }

    @Override // E2.b
    public final void setDecodedBytesInternal(E2.a r22, String r32, byte[] r42) {
        int r23 = r22.f2173l;
        if (r23 != 4) goto L7;
        this.f15393e = r42;
        Integer r24 = Integer.valueOf(r23);
        this.f15389a.add(r24);
        return;
    L7:
        throw new IllegalArgumentException(AbstractC0028w.o("Field with id=", r23, " is not known to be an byte array."));
    }

    @Override // E2.b
    public final void setIntegerInternal(E2.a r22, String r32, int r42) {
        int r23 = r22.f2173l;
        if (r23 != 3) goto L7;
        this.f15392d = r42;
        Integer r24 = Integer.valueOf(r23);
        this.f15389a.add(r24);
        return;
    L7:
        throw new IllegalArgumentException(AbstractC0028w.o("Field with id=", r23, " is not known to be an int."));
    }

    @Override // E2.b
    public final void setStringInternal(E2.a r22, String r32, String r42) {
        int r23 = r22.f2173l;
        if (r23 != 2) goto L7;
        this.f15391c = r42;
        this.f15389a.add(Integer.valueOf(r23));
        return;
    L7:
        throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a string.", new Object[]{Integer.valueOf(r23)}));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r7, int r8) {
        int r02 = AbstractC1812s.s(20293, r7);
        HashSet r32 = this.f15389a;
        if (r32.contains(1) == false) goto L6;
        AbstractC1812s.r(r7, 1, 4);
        r7.writeInt(this.f15390b);
    L6:
        if (r32.contains(2) == false) goto L9;
        AbstractC1812s.m(r7, 2, this.f15391c, true);
    L9:
        if (r32.contains(3) == false) goto L12;
        int r52 = this.f15392d;
        AbstractC1812s.r(r7, 3, 4);
        r7.writeInt(r52);
    L12:
        if (r32.contains(4) == false) goto L15;
        AbstractC1812s.f(r7, 4, this.f15393e, true);
    L15:
        if (r32.contains(5) == false) goto L18;
        AbstractC1812s.l(r7, 5, this.f15394f, r8, true);
    L18:
        if (r32.contains(6) == false) goto L20;
        AbstractC1812s.l(r7, 6, this.f15395l, r8, true);
    L20:
        AbstractC1812s.t(r02, r7);
    }
}
