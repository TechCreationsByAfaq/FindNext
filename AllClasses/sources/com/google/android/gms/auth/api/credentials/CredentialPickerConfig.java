package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import i3.E;
import v.AbstractC1812s;
import y2.AbstractC1960a;

@Deprecated
/* loaded from: classes.dex */
public final class CredentialPickerConfig extends AbstractC1960a implements ReflectedParcelable {
    public static final Parcelable.Creator<CredentialPickerConfig> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f10079a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10080b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10081c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10082d;

    static {
        CREATOR = new E(13);
    }

    public CredentialPickerConfig(int r12, boolean r22, boolean r32, boolean r42, int r52) {
        this.f10079a = r12;
        this.f10080b = r22;
        this.f10081c = r32;
        if (r12 >= 2) goto L10;
        int r13 = 1;
        if (true != r42) goto L8;
        r13 = 3;
    L8:
        this.f10082d = r13;
        return;
    L10:
        this.f10082d = r52;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        int r02 = 1;
        AbstractC1812s.r(r52, 1, 4);
        r52.writeInt(this.f10080b ? 1 : 0);
        AbstractC1812s.r(r52, 2, 4);
        r52.writeInt(this.f10081c ? 1 : 0);
        int r22 = this.f10082d;
        if (r22 == 3) goto L6;
        r02 = 0;
    L6:
        AbstractC1812s.r(r52, 3, 4);
        r52.writeInt(r02);
        AbstractC1812s.r(r52, 4, 4);
        r52.writeInt(r22);
        AbstractC1812s.r(r52, 1000, 4);
        r52.writeInt(this.f10079a);
        AbstractC1812s.t(r62, r52);
    }
}
