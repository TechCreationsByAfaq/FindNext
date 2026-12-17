package K;

import B.C0045n;
import android.os.Build;
import androidx.compose.foundation.MagnifierElement;
import e0.C1003n;
import o5.C1514n;
import v.e0;
import v.q0;

/* loaded from: classes.dex */
public final class U extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3229a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y0.b f3230b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.X f3231c;

    public /* synthetic */ U(Y0.b r12, S.X r22, int r32) {
        this.f3229a = r32;
        this.f3230b = r12;
        this.f3231c = r22;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r6) {
        switch(this.f3229a) {
            case 0: goto L16;
            default: goto L4;
        };
    L4:
        C1003n r02 = C1003n.f11167a;
        C0045n r12 = new C0045n((B5.a) r6, 17);
        U r62 = new U(this.f3230b, this.f3231c, 0);
        if (e0.a() == false) goto L15;
        if (Build.VERSION.SDK_INT != 28) goto L9;
        q0 r22 = q0.f16067b;
    L11:
        if (e0.a() == true) goto L13;
        return r02;
    L13:
        return new MagnifierElement(r12, r62, r22);
    L9:
        r22 = q0.f16068c;
        goto L11
    L15:
        throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
    L16:
        long r03 = ((Y0.g) r6).f7352a;
        float r63 = Float.intBitsToFloat((int) (r03 >> 32));
        Y0.b r23 = this.f3230b;
        Y0.j r64 = new Y0.j(I2.b.g(r23.G(r63), r23.G(Float.intBitsToFloat((int) (r03 & 4294967295L)))));
        this.f3231c.setValue(r64);
        return C1514n.f14137a;
    }
}
