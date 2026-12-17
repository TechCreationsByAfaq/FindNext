package O2;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public enum E extends Enum implements Parcelable {
    public static final Parcelable.Creator<E> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ E[] f4486a = null;

    static {
        f4486a = new E[]{new E("PUBLIC_KEY", 0)};
        CREATOR = new U(2);
    }

    public static E a(String r52) {
        E[] r02 = values();
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L9;
        E r32 = r02[r22];
        r32.getClass();
        if (r52.equals("public-key") == true) goto L6;
        r22 = r22 + 1;
        goto L3
    L6:
        return r32;
    L9:
        throw new D(f5.f.s("PublicKeyCredentialType ", r52, " not supported"));
    }

    public static E valueOf(String r12) {
        return (E) Enum.valueOf(E.class, r12);
    }

    public static E[] values() {
        return (E[]) f4486a.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "public-key";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        r12.writeString("public-key");
    }
}
