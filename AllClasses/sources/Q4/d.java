package Q4;

import O5.InterfaceC0383i;
import com.mapbox.common.location.Location;
import java.util.Arrays;
import o5.C1514n;
import s5.InterfaceC1690d;

/* loaded from: classes.dex */
public final class d implements InterfaceC0383i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5878a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f5879b;

    public /* synthetic */ d(r r12, int r22) {
        this.f5878a = r22;
        this.f5879b = r12;
    }

    @Override // O5.InterfaceC0383i
    public final Object b(Object r6, InterfaceC1690d r7) {
        C1514n r72 = C1514n.f14137a;
        r r02 = this.f5879b;
        switch(this.f5878a) {
            case 0: goto L10;
            default: goto L4;
        };
    L4:
        Double r62 = ((Location) r6).getHorizontalAccuracy();
        if (r62 == null) goto L9;
        double[] r63 = {r62.doubleValue()};
        r02.getClass();
        v r03 = r02.f5922c;
        if (r03 == null) goto L9;
        r03.d(Arrays.copyOf(r63, 1));
    L9:
        return r72;
    L10:
        double[] r64 = {((Number) r6).doubleValue()};
        r02.getClass();
        v r04 = r02.f5922c;
        if (r04 == null) goto L13;
        v.b(r04, Arrays.copyOf(r64, 1), 4);
    L13:
        return r72;
    }
}
