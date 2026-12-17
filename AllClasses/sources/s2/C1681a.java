package s2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.CredentialPickerConfig;
import com.google.android.gms.common.internal.I;
import i3.E;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: s2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1681a extends AbstractC1960a {
    public static final Parcelable.Creator<C1681a> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f15447a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f15448b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f15449c;

    /* renamed from: d, reason: collision with root package name */
    public final CredentialPickerConfig f15450d;

    /* renamed from: e, reason: collision with root package name */
    public final CredentialPickerConfig f15451e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f15452f;

    /* renamed from: l, reason: collision with root package name */
    public final String f15453l;

    /* renamed from: m, reason: collision with root package name */
    public final String f15454m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f15455n;

    static {
        CREATOR = new E(14);
    }

    public C1681a(int r7, boolean r8, String[] r9, CredentialPickerConfig r10, CredentialPickerConfig r11, boolean r12, String r13, String r14, boolean r15) {
        this.f15447a = r7;
        this.f15448b = r8;
        I.g(r9);
        this.f15449c = r9;
        if (r10 != null) goto L5;
        r10 = new CredentialPickerConfig(2, false, true, false, 1);
    L5:
        this.f15450d = r10;
        if (r11 != null) goto L8;
        r11 = new CredentialPickerConfig(2, false, true, false, 1);
    L8:
        this.f15451e = r11;
        if (r7 >= 3) goto L11;
        this.f15452f = true;
        this.f15453l = null;
        this.f15454m = null;
    L12:
        this.f15455n = r15;
        return;
    L11:
        this.f15452f = r12;
        this.f15453l = r13;
        this.f15454m = r14;
        goto L12
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r02 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.r(r6, 1, 4);
        r6.writeInt(this.f15448b ? 1 : 0);
        AbstractC1812s.n(r6, 2, this.f15449c, false);
        AbstractC1812s.l(r6, 3, this.f15450d, r7, false);
        AbstractC1812s.l(r6, 4, this.f15451e, r7, false);
        AbstractC1812s.r(r6, 5, 4);
        r6.writeInt(this.f15452f ? 1 : 0);
        AbstractC1812s.m(r6, 6, this.f15453l, false);
        AbstractC1812s.m(r6, 7, this.f15454m, false);
        AbstractC1812s.r(r6, 8, 4);
        r6.writeInt(this.f15455n ? 1 : 0);
        AbstractC1812s.r(r6, 1000, 4);
        r6.writeInt(this.f15447a);
        AbstractC1812s.t(r02, r6);
    }
}
