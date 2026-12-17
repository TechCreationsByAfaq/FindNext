package f;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.l;

/* renamed from: f.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1100a implements Parcelable {
    public static final Parcelable.Creator<C1100a> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f11868a;

    /* renamed from: b, reason: collision with root package name */
    public final Intent f11869b;

    static {
        CREATOR = new S4.c(17);
    }

    public C1100a(Intent r12, int r22) {
        this.f11868a = r22;
        this.f11869b = r12;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("ActivityResult{resultCode=");
        int r22 = this.f11868a;
        if (r22 == (-1)) goto L7;
        if (r22 == 0) goto L6;
        String r12 = String.valueOf(r22);
    L8:
        r02.append(r12);
        r02.append(", data=");
        r02.append(this.f11869b);
        r02.append('}');
        return r02.toString();
    L6:
        r12 = "RESULT_CANCELED";
        goto L8
    L7:
        r12 = "RESULT_OK";
        goto L8
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        l.g(r32, "dest");
        r32.writeInt(this.f11868a);
        Intent r02 = this.f11869b;
        if (r02 != null) goto L5;
        int r12 = 0;
    L6:
        r32.writeInt(r12);
        if (r02 == null) goto L10;
        r02.writeToParcel(r32, r42);
        return;
    L10:
        return;
    L5:
        r12 = 1;
        goto L6
    }
}
