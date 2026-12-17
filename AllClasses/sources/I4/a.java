package I4;

import android.content.res.TypedArray;
import android.graphics.Color;
import com.mapbox.maps.ImageHolder;
import java.util.Locale;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class a extends m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3003a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TypedArray f3004b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f3005c;

    public /* synthetic */ a(TypedArray r12, float r22, int r32) {
        this.f3003a = r32;
        this.f3004b = r12;
        this.f3005c = r22;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r7) {
        switch(this.f3003a) {
            case 0: goto L27;
            case 1: goto L25;
            case 2: goto L23;
            default: goto L4;
        };
    L4:
        X4.a r72 = (X4.a) r7;
        l.g(r72, "$this$ScaleBarSettings");
        TypedArray r02 = this.f3004b;
        r72.f7302a = r02.getBoolean(115, true);
        r72.f7303b = r02.getInt(116, 8388659);
        float r32 = this.f3005c;
        float r12 = 4.0f * r32;
        r72.f7304c = r02.getDimension(120, r12);
        r72.f7305d = r02.getDimension(122, r12);
        r72.f7306e = r02.getDimension(121, r12);
        r72.f7307f = r02.getDimension(119, r12);
        r72.g = r02.getColor(130, -16777216);
        r72.f7308h = r02.getColor(123, -16777216);
        r72.f7309i = r02.getColor(126, -1);
        float r13 = 2.0f * r32;
        r72.j = r02.getDimension(114, r13);
        r72.f7310k = r02.getDimension(117, r13);
        float r33 = r32 * 8.0f;
        r72.f7311l = r02.getDimension(128, r33);
        r72.f7312m = r02.getDimension(129, r13);
        r72.f7313n = r02.getDimension(131, r33);
        String r14 = Locale.getDefault().getCountry();
        l.f(r14, "getDefault().country");
        Locale r34 = Locale.getDefault();
        l.f(r34, "getDefault()");
        String r15 = r14.toUpperCase(r34);
        l.f(r15, "this as java.lang.String).toUpperCase(locale)");
        int r35 = r15.hashCode();
        if (r35 == 2438) goto L18;
        if (r35 == 2464) goto L15;
        if (r35 == 2718) goto L12;
    L19:
        boolean r16 = true;
    L21:
        r72.f7314o = r02.getBoolean(118, r16);
        r72.f7315p = r02.getInt(125, 15);
        r72.f7316q = r02.getBoolean(127, true);
        r72.f7317r = r02.getFloat(124, 0.5f);
        r72.f7318s = r02.getBoolean(132, false);
        return C1514n.f14137a;
    L12:
        if (r15.equals("US") == false) goto L19;
    L20:
        r16 = false;
        goto L21
    L15:
        if (r15.equals("MM") == true) goto L20;
    L18:
        if (r15.equals("LR") == true) goto L20;
    L23:
        U4.a r73 = (U4.a) r7;
        l.g(r73, "$this$LogoSettings");
        TypedArray r03 = this.f3004b;
        r73.f7046a = r03.getBoolean(97, true);
        r73.f7047b = r03.getInt(98, 8388691);
        float r17 = this.f3005c * 4.0f;
        r73.f7048c = r03.getDimension(100, r17);
        r73.f7049d = r03.getDimension(102, r17);
        r73.f7050e = r03.getDimension(101, r17);
        r73.f7051f = r03.getDimension(99, r17);
        return C1514n.f14137a;
    L25:
        K4.a r74 = (K4.a) r7;
        l.g(r74, "$this$CompassSettings");
        TypedArray r04 = this.f3004b;
        r74.f3473a = r04.getBoolean(20, true);
        r74.f3474b = r04.getInt(22, 8388661);
        float r18 = this.f3005c * 4.0f;
        r74.f3475c = r04.getDimension(25, r18);
        r74.f3476d = r04.getDimension(27, r18);
        r74.f3477e = r04.getDimension(26, r18);
        r74.f3478f = r04.getDimension(24, r18);
        r74.g = r04.getFloat(28, 1.0f);
        r74.f3479h = r04.getFloat(29, 0.0f);
        r74.f3480i = r04.getBoolean(30, true);
        r74.j = r04.getBoolean(21, true);
        r74.f3481k = r04.getBoolean(19, true);
        r74.f3482l = ImageHolder.Companion.from(r04.getResourceId(23, -1));
        return C1514n.f14137a;
    L27:
        b r75 = (b) r7;
        l.g(r75, "$this$AttributionSettings");
        TypedArray r05 = this.f3004b;
        r75.f3006a = r05.getBoolean(1, true);
        r75.f3007b = r05.getColor(3, Color.parseColor("#FF1E8CAB"));
        r75.f3008c = r05.getInt(2, 8388691);
        float r22 = this.f3005c;
        r75.f3009d = r05.getDimension(5, 92.0f * r22);
        float r23 = r22 * 4.0f;
        r75.f3010e = r05.getDimension(7, r23);
        r75.f3011f = r05.getDimension(6, r23);
        r75.g = r05.getDimension(4, r23);
        r75.f3012h = r05.getBoolean(0, true);
        return C1514n.f14137a;
    }
}
