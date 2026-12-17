package j5;

import c5.G;
import com.google.protobuf.AbstractC0891a;
import com.google.protobuf.C0921p;
import com.google.protobuf.D;
import com.google.protobuf.InterfaceC0912k0;
import com.google.protobuf.r;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.logging.Logger;

/* renamed from: j5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1233a extends InputStream implements G {

    /* renamed from: a, reason: collision with root package name */
    public AbstractC0891a f12800a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0912k0 f12801b;

    /* renamed from: c, reason: collision with root package name */
    public ByteArrayInputStream f12802c;

    public C1233a(AbstractC0891a r12, InterfaceC0912k0 r22) {
        this.f12800a = r12;
        this.f12801b = r22;
    }

    @Override // java.io.InputStream
    public final int available() {
        AbstractC0891a r02 = this.f12800a;
        if (r02 != null) goto L5;
        ByteArrayInputStream r03 = this.f12802c;
        if (r03 != null) goto L9;
        return 0;
    L9:
        return r03.available();
    L5:
        return ((D) r02).c(null);
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f12800a == null) goto L5;
        this.f12802c = new ByteArrayInputStream(this.f12800a.d());
        this.f12800a = null;
    L5:
        ByteArrayInputStream r02 = this.f12802c;
        if (r02 != null) goto L8;
        return -1;
    L8:
        return r02.read();
    }

    @Override // java.io.InputStream
    public final int read(byte[] r52, int r6, int r7) {
        AbstractC0891a r02 = this.f12800a;
        if (r02 == null) goto L16;
        int r03 = ((D) r02).c(null);
        if (r03 != 0) goto L8;
        this.f12800a = null;
        this.f12802c = null;
        return -1;
    L8:
        if (r7 < r03) goto L15;
        Logger r72 = r.f10869d;
        C0921p r73 = new C0921p(r52, r6, r03);
        this.f12800a.e(r73);
        if (r73.P0() != 0) goto L14;
        this.f12800a = null;
        this.f12802c = null;
        return r03;
    L14:
        throw new IllegalStateException("Did not write as much data as expected.");
    L15:
        this.f12802c = new ByteArrayInputStream(this.f12800a.d());
        this.f12800a = null;
    L16:
        ByteArrayInputStream r04 = this.f12802c;
        if (r04 != null) goto L19;
        return -1;
    L19:
        return r04.read(r52, r6, r7);
    }
}
