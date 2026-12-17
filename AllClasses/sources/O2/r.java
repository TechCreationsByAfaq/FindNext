package O2;

import A.AbstractC0028w;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class r implements Parcelable {
    public static final Parcelable.Creator<r> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final Enum f4565a;

    static {
        CREATOR = new U(23);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public r(InterfaceC0350a r12) {
        this.f4565a = (Enum) r12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static r a(int r7) {
        if (r7 != (-262)) goto L5;
        G r72 = G.f4491b;
    L17:
        return new r(r72);
    L5:
        G[] r12 = G.values();
        int r22 = r12.length;
        int r32 = 0;
        int r42 = 0;
    L6:
        if (r42 >= r22) goto L11;
        G r52 = r12[r42];
        if (r52.f4493a == r7) goto L9;
        r42 = r42 + 1;
        goto L6
    L9:
        r72 = r52;
        goto L17
    L11:
        EnumC0367s[] r13 = EnumC0367s.values();
        int r23 = r13.length;
    L12:
        if (r32 >= r23) goto L20;
        EnumC0367s r43 = r13[r32];
        if (r43.f4567a == r7) goto L15;
        r32 = r32 + 1;
        goto L12
    L15:
        r72 = r43;
        goto L17
    L20:
        throw new C0366q(AbstractC0028w.o("Algorithm with COSE value ", r7, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [O2.a, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [O2.a, java.lang.Enum] */
    public final boolean equals(Object r32) {
        if ((r32 instanceof r) == true) goto L6;
        return false;
    L6:
        if (this.f4565a.a() != ((r) r32).f4565a.a()) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4565a});
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [O2.a, java.lang.Enum] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        r12.writeInt(this.f4565a.a());
    }
}
