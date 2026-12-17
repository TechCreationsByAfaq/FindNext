package a2;

import android.net.Uri;
import com.mapbox.geojson.Point;
import java.util.List;
import o5.C1514n;

/* loaded from: classes.dex */
public final /* synthetic */ class L implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7870a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S.X f7871b;

    public /* synthetic */ L(S.X r12, int r22) {
        this.f7870a = r22;
        this.f7871b = r12;
    }

    @Override // B5.c
    public final Object invoke(Object r8) {
        C1514n r12 = C1514n.f14137a;
        S.X r22 = this.f7871b;
        switch(this.f7870a) {
            case 0: goto L42;
            case 1: goto L40;
            case 2: goto L38;
            case 3: goto L32;
            case 4: goto L30;
            case 5: goto L28;
            case 6: goto L26;
            case 7: goto L24;
            case 8: goto L22;
            case 9: goto L20;
            case 10: goto L18;
            case 11: goto L16;
            default: goto L4;
        };
    L4:
        String r82 = (String) r8;
        kotlin.jvm.internal.l.g(r82, "it");
        StringBuilder r02 = new StringBuilder();
        int r32 = r82.length();
        int r42 = 0;
    L5:
        if (r42 >= r32) goto L14;
        char r52 = r82.charAt(r42);
        if (r52 != '+') goto L9;
    L12:
        r02.append(r52);
    L13:
        r42 = r42 + 1;
        goto L5
    L9:
        if ('0' > r52) goto L13;
        if (r52 >= ':') goto L13;
    L14:
        r22.setValue(K5.f.B0(16, r02.toString()));
        return r12;
    L16:
        Boolean r83 = (Boolean) r8;
        r83.booleanValue();
        r22.setValue(r83);
        return r12;
    L18:
        String r84 = (String) r8;
        kotlin.jvm.internal.l.g(r84, "it");
        r22.setValue(K5.f.C0(r84).toString());
        return r12;
    L20:
        String r85 = (String) r8;
        kotlin.jvm.internal.l.g(r85, "it");
        r22.setValue(r85);
        return r12;
    L22:
        String r86 = (String) r8;
        kotlin.jvm.internal.l.g(r86, "it");
        r22.setValue(K5.f.B0(40, r86));
        return r12;
    L24:
        r22.setValue((Point) r8);
        return r12;
    L26:
        String r87 = (String) r8;
        kotlin.jvm.internal.l.g(r87, "it");
        List r03 = AbstractC0639v1.f8639a;
        r22.setValue(r87);
        return r12;
    L28:
        String r88 = (String) r8;
        kotlin.jvm.internal.l.g(r88, "it");
        r22.setValue(r88);
        return r12;
    L30:
        r22.setValue((d3) r8);
        return r12;
    L32:
        Uri r89 = (Uri) r8;
        if (r89 == null) goto L35;
        String r810 = r89.toString();
    L36:
        r22.setValue(r810);
        return r12;
    L35:
        r810 = null;
        goto L36
    L38:
        String r811 = (String) r8;
        kotlin.jvm.internal.l.g(r811, "it");
        r22.setValue(r811);
        return r12;
    L40:
        String r812 = (String) r8;
        kotlin.jvm.internal.l.g(r812, "it");
        r22.setValue(r812);
        return r12;
    L42:
        r22.setValue((Point) r8);
        return r12;
    }
}
