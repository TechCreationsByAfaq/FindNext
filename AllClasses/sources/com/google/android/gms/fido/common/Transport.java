package com.google.android.gms.fido.common;

import B2.d;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* loaded from: classes.dex */
public enum Transport extends Enum<Transport> implements ReflectedParcelable {
    public static final Parcelable.Creator<Transport> CREATOR = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Transport f10474b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ Transport[] f10475c = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f10476a;

    static {
        Transport r02 = new Transport("BLUETOOTH_CLASSIC", 0, "bt");
        Transport r22 = new Transport("BLUETOOTH_LOW_ENERGY", 1, "ble");
        Transport r42 = new Transport("NFC", 2, "nfc");
        Transport r6 = new Transport("USB", 3, "usb");
        Transport r8 = new Transport("INTERNAL", 4, "internal");
        Transport r10 = new Transport("HYBRID", 5, "cable");
        f10474b = r10;
        f10475c = new Transport[]{r02, r22, r42, r6, r8, r10};
        CREATOR = new d(18);
    }

    Transport(String r12, int r22, String r32) {
        this.f10476a = r32;
    }

    public static Transport valueOf(String r12) {
        return (Transport) Enum.valueOf(Transport.class, r12);
    }

    public static Transport[] values() {
        return (Transport[]) f10475c.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f10476a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        r12.writeString(this.f10476a);
    }
}
