package i3;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public final class r extends AbstractC1202c implements Cloneable {
    public static final Parcelable.Creator<r> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f12596a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12597b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12598c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f12599d;

    /* renamed from: e, reason: collision with root package name */
    public final String f12600e;

    static {
        CREATOR = new S4.c(23);
    }

    public r(String r32, String r42, String r52, String r6, boolean r7) {
        if (TextUtils.isEmpty(r32) == true) goto L7;
        if (TextUtils.isEmpty(r42) == true) goto L7;
    L10:
        boolean r02 = true;
    L12:
        com.google.android.gms.common.internal.I.a("Cannot create PhoneAuthCredential without either sessionInfo + smsCode or temporary proof + phoneNumber.", r02);
        this.f12596a = r32;
        this.f12597b = r42;
        this.f12598c = r52;
        this.f12599d = r7;
        this.f12600e = r6;
        return;
    L7:
        if (TextUtils.isEmpty(r52) == false) goto L9;
    L11:
        r02 = false;
        goto L12
    L9:
        if (TextUtils.isEmpty(r6) == true) goto L11;
        goto L10
    }

    @Override // i3.AbstractC1202c
    public final String b() {
        return "phone";
    }

    public final Object clone() {
        boolean r52 = this.f12599d;
        String r42 = this.f12600e;
        return new r(this.f12596a, this.f12597b, this.f12598c, r42, r52);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.m(r52, 1, this.f12596a, false);
        AbstractC1812s.m(r52, 2, this.f12597b, false);
        AbstractC1812s.m(r52, 4, this.f12598c, false);
        boolean r02 = this.f12599d;
        AbstractC1812s.r(r52, 5, 4);
        r52.writeInt(r02 ? 1 : 0);
        AbstractC1812s.m(r52, 6, this.f12600e, false);
        AbstractC1812s.t(r62, r52);
    }
}
