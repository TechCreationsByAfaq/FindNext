package i3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzac;
import com.google.android.gms.internal.p002firebaseauthapi.zzajb;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public final class F extends AbstractC1202c {
    public static final Parcelable.Creator<F> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f12549a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12550b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12551c;

    /* renamed from: d, reason: collision with root package name */
    public final zzajb f12552d;

    /* renamed from: e, reason: collision with root package name */
    public final String f12553e;

    /* renamed from: f, reason: collision with root package name */
    public final String f12554f;

    /* renamed from: l, reason: collision with root package name */
    public final String f12555l;

    static {
        CREATOR = new E(0);
    }

    public F(String r12, String r22, String r32, zzajb r42, String r52, String r6, String r7) {
        this.f12549a = zzac.zzb(r12);
        this.f12550b = r22;
        this.f12551c = r32;
        this.f12552d = r42;
        this.f12553e = r52;
        this.f12554f = r6;
        this.f12555l = r7;
    }

    public static F f(zzajb r9) {
        com.google.android.gms.common.internal.I.h(r9, "Must specify a non-null webSignInCredential");
        return new F(null, null, null, r9, null, null, null);
    }

    @Override // i3.AbstractC1202c
    public final String b() {
        return this.f12549a;
    }

    public final AbstractC1202c d() {
        String r6 = this.f12554f;
        String r7 = this.f12555l;
        return new F(this.f12549a, this.f12550b, this.f12551c, this.f12552d, this.f12553e, r6, r7);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.m(r52, 1, this.f12549a, false);
        AbstractC1812s.m(r52, 2, this.f12550b, false);
        AbstractC1812s.m(r52, 3, this.f12551c, false);
        AbstractC1812s.l(r52, 4, this.f12552d, r6, false);
        AbstractC1812s.m(r52, 5, this.f12553e, false);
        AbstractC1812s.m(r52, 6, this.f12554f, false);
        AbstractC1812s.m(r52, 7, this.f12555l, false);
        AbstractC1812s.t(r02, r52);
    }
}
