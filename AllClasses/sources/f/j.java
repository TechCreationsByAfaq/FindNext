package f;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class j implements Parcelable {
    public static final Parcelable.Creator<j> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final IntentSender f11882a;

    /* renamed from: b, reason: collision with root package name */
    public final Intent f11883b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11884c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11885d;

    static {
        CREATOR = new S4.c(18);
    }

    public j(IntentSender r12, Intent r22, int r32, int r42) {
        this.f11882a = r12;
        this.f11883b = r22;
        this.f11884c = r32;
        this.f11885d = r42;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r22, int r32) {
        l.g(r22, "dest");
        r22.writeParcelable(this.f11882a, r32);
        r22.writeParcelable(this.f11883b, r32);
        r22.writeInt(this.f11884c);
        r22.writeInt(this.f11885d);
    }
}
