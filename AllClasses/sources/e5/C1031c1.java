package e5;

import java.io.OutputStream;
import java.util.ArrayList;

/* renamed from: e5.c1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1031c1 extends OutputStream {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f11622a;

    /* renamed from: b, reason: collision with root package name */
    public f5.u f11623b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1034d1 f11624c;

    public C1031c1(C1034d1 r12) {
        this.f11624c = r12;
        this.f11622a = new ArrayList();
    }

    @Override // java.io.OutputStream
    public final void write(int r52) {
        f5.u r12 = this.f11623b;
        if (r12 != null) goto L5;
    L8:
        write(new byte[]{(byte) r52}, 0, 1);
        return;
    L5:
        if (r12.f12102b <= 0) goto L8;
        r12.f12101a.H((byte) r52);
        r12.f12102b--;
        r12.f12103c++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r52, int r6, int r7) {
        f5.u r02 = this.f11623b;
        ArrayList r12 = this.f11622a;
        C1034d1 r22 = this.f11624c;
        if (r02 != null) goto L5;
        r22.g.getClass();
        f5.u r03 = D3.f.c(r7);
        this.f11623b = r03;
        r12.add(r03);
    L5:
        if (r7 <= 0) goto L10;
        int r04 = Math.min(r7, this.f11623b.f12102b);
        if (r04 == 0) goto L8;
        this.f11623b.a(r52, r6, r04);
        r6 = r6 + r04;
        r7 = r7 - r04;
        goto L5
    L8:
        int r05 = Math.max(r7, this.f11623b.f12103c * 2);
        r22.g.getClass();
        f5.u r06 = D3.f.c(r05);
        this.f11623b = r06;
        r12.add(r06);
        goto L5
    }
}
