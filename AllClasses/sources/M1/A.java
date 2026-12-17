package M1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class A implements Parcelable {
    public static final Parcelable.Creator<A> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f3842a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f3843b;

    /* renamed from: c, reason: collision with root package name */
    public C0335b[] f3844c;

    /* renamed from: d, reason: collision with root package name */
    public int f3845d;

    /* renamed from: e, reason: collision with root package name */
    public String f3846e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f3847f;

    /* renamed from: l, reason: collision with root package name */
    public ArrayList f3848l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f3849m;

    static {
        CREATOR = new B2.d(16);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r22, int r32) {
        r22.writeTypedList(this.f3842a);
        r22.writeStringList(this.f3843b);
        r22.writeTypedArray(this.f3844c, r32);
        r22.writeInt(this.f3845d);
        r22.writeString(this.f3846e);
        r22.writeStringList(this.f3847f);
        r22.writeTypedList(this.f3848l);
        r22.writeTypedList(this.f3849m);
    }
}
