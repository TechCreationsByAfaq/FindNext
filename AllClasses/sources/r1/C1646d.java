package r1;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;

/* renamed from: r1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1646d implements InterfaceC1645c, InterfaceC1648f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15302a;

    /* renamed from: b, reason: collision with root package name */
    public ClipData f15303b;

    /* renamed from: c, reason: collision with root package name */
    public int f15304c;

    /* renamed from: d, reason: collision with root package name */
    public int f15305d;

    /* renamed from: e, reason: collision with root package name */
    public Uri f15306e;

    /* renamed from: f, reason: collision with root package name */
    public Bundle f15307f;

    public /* synthetic */ C1646d() {
        this.f15302a = 0;
    }

    @Override // r1.InterfaceC1645c
    public C1649g a() {
        return new C1649g(new C1646d(this));
    }

    @Override // r1.InterfaceC1648f
    public ClipData b() {
        return this.f15303b;
    }

    @Override // r1.InterfaceC1645c
    public void e(Bundle r12) {
        this.f15307f = r12;
    }

    @Override // r1.InterfaceC1648f
    public int f() {
        return this.f15305d;
    }

    @Override // r1.InterfaceC1648f
    public ContentInfo g() {
        return null;
    }

    @Override // r1.InterfaceC1648f
    public int i() {
        return this.f15304c;
    }

    @Override // r1.InterfaceC1645c
    public void s(Uri r12) {
        this.f15306e = r12;
    }

    public String toString() {
        switch(this.f15302a) {
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        StringBuilder r02 = new StringBuilder("ContentInfoCompat{clip=");
        r02.append(this.f15303b.getDescription());
        r02.append(", source=");
        int r12 = this.f15304c;
        if (r12 != 0) goto L9;
        String r13 = "SOURCE_APP";
    L25:
        r02.append(r13);
        r02.append(", flags=");
        int r14 = this.f15305d;
        if ((r14 & 1) == 0) goto L28;
        String r15 = "FLAG_CONVERT_TO_PLAIN_TEXT";
    L29:
        r02.append(r15);
        String r16 = "";
        Uri r22 = this.f15306e;
        if (r22 != null) goto L32;
        String r23 = "";
    L33:
        r02.append(r23);
        if (this.f15307f == null) goto L38;
        r16 = ", hasExtras";
    L38:
        return S0.r.u(r02, r16, "}");
    L32:
        r23 = ", hasLinkUri(" + r22.toString().length() + ")";
        goto L33
    L28:
        r15 = String.valueOf(r14);
        goto L29
    L9:
        if (r12 != 1) goto L11;
        r13 = "SOURCE_CLIPBOARD";
        goto L25
    L11:
        if (r12 != 2) goto L13;
        r13 = "SOURCE_INPUT_METHOD";
        goto L25
    L13:
        if (r12 != 3) goto L15;
        r13 = "SOURCE_DRAG_AND_DROP";
        goto L25
    L15:
        if (r12 != 4) goto L17;
        r13 = "SOURCE_AUTOFILL";
        goto L25
    L17:
        if (r12 == 5) goto L19;
        r13 = String.valueOf(r12);
        goto L25
    L19:
        r13 = "SOURCE_PROCESS_TEXT";
        goto L25
    L5:
        return super.toString();
    }

    @Override // r1.InterfaceC1645c
    public void u(int r12) {
        this.f15305d = r12;
    }

    public C1646d(C1646d r42) {
        this.f15302a = 1;
        ClipData r02 = r42.f15303b;
        r02.getClass();
        this.f15303b = r02;
        int r03 = r42.f15304c;
        if (r03 >= 0) goto L5;
        Locale r04 = Locale.US;
        throw new IllegalArgumentException("source is out of range of [0, 5] (too low)");
    L5:
        if (r03 > 5) goto L12;
        this.f15304c = r03;
        int r05 = r42.f15305d;
        if ((r05 & 1) != r05) goto L11;
        this.f15305d = r05;
        this.f15306e = r42.f15306e;
        this.f15307f = r42.f15307f;
        return;
    L11:
        throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(r05) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
    L12:
        Locale r06 = Locale.US;
        throw new IllegalArgumentException("source is out of range of [0, 5] (too high)");
    }
}
