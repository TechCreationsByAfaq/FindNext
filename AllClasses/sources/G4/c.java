package G4;

import A.AbstractC0028w;
import C4.k;
import F4.f;
import F4.h;
import a.AbstractC0552a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.l;
import u4.AbstractC1780b;
import v4.C1831a;

/* loaded from: classes.dex */
public final class c extends f implements h {

    /* renamed from: w, reason: collision with root package name */
    public static final AtomicLong f2745w = null;

    /* renamed from: u, reason: collision with root package name */
    public final ArrayList f2746u;

    /* renamed from: v, reason: collision with root package name */
    public final ArrayList f2747v;

    static {
        f2745w = new AtomicLong(0);
    }

    public c(k r8) {
        l.g(r8, "delegateProvider");
        super(r8, f2745w.incrementAndGet(), "circleAnnotation", b.f2744a);
        this.f2746u = new ArrayList();
        this.f2747v = new ArrayList();
        LinkedHashMap r82 = this.f2289b;
        Boolean r02 = Boolean.FALSE;
        r82.put("circle-sort-key", r02);
        this.f2289b.put("circle-blur", r02);
        this.f2289b.put("circle-color", r02);
        this.f2289b.put("circle-opacity", r02);
        this.f2289b.put("circle-radius", r02);
        this.f2289b.put("circle-stroke-color", r02);
        this.f2289b.put("circle-stroke-opacity", r02);
        this.f2289b.put("circle-stroke-width", r02);
        this.f2289b.put("circle-color-use-theme", r02);
        this.f2289b.put("circle-stroke-color-use-theme", r02);
    }

    @Override // F4.h
    public final ArrayList a() {
        return this.f2747v;
    }

    @Override // F4.h
    public final ArrayList b() {
        return this.f2746u;
    }

    @Override // F4.f
    public final String e() {
        return "CircleAnnotation";
    }

    @Override // F4.f
    public final void f(String r42) {
        int r02 = r42.hashCode();
        AbstractC1780b r12 = this.f2299n;
        AbstractC1780b r22 = this.f2297l;
        switch(r02) {
            case -1290287090: goto L42;
            case -939323345: goto L38;
            case -917480164: goto L34;
            case -735768543: goto L30;
            case -585897621: goto L26;
            case -567613490: goto L22;
            case -113174716: goto L18;
            case 787555366: goto L14;
            case 945175053: goto L10;
            case 1671319571: goto L6;
            default: goto L55;
        };
    L55:
        return;
    L6:
        if (r42.equals("circle-stroke-opacity") == false) goto L56;
        AbstractC0028w.u((C1831a) r22, "circle-stroke-opacity", AbstractC0552a.G("circle-stroke-opacity"));
        AbstractC0028w.u((C1831a) r12, "circle-stroke-opacity", AbstractC0552a.G("circle-stroke-opacity"));
        return;
    L56:
        return;
    L10:
        if (r42.equals("circle-sort-key") == false) goto L57;
        AbstractC0028w.u((C1831a) r22, "circle-sort-key", AbstractC0552a.G("circle-sort-key"));
        AbstractC0028w.u((C1831a) r12, "circle-sort-key", AbstractC0552a.G("circle-sort-key"));
        return;
    L57:
        return;
    L14:
        if (r42.equals("circle-color") == false) goto L58;
        AbstractC0028w.u((C1831a) r22, "circle-color", AbstractC0552a.G("circle-color"));
        AbstractC0028w.u((C1831a) r12, "circle-color", AbstractC0552a.G("circle-color"));
        return;
    L58:
        return;
    L18:
        if (r42.equals("circle-blur") == false) goto L59;
        AbstractC0028w.u((C1831a) r22, "circle-blur", AbstractC0552a.G("circle-blur"));
        AbstractC0028w.u((C1831a) r12, "circle-blur", AbstractC0552a.G("circle-blur"));
        return;
    L59:
        return;
    L22:
        if (r42.equals("circle-stroke-width") == false) goto L60;
        AbstractC0028w.u((C1831a) r22, "circle-stroke-width", AbstractC0552a.G("circle-stroke-width"));
        AbstractC0028w.u((C1831a) r12, "circle-stroke-width", AbstractC0552a.G("circle-stroke-width"));
        return;
    L60:
        return;
    L26:
        if (r42.equals("circle-stroke-color") == false) goto L61;
        AbstractC0028w.u((C1831a) r22, "circle-stroke-color", AbstractC0552a.G("circle-stroke-color"));
        AbstractC0028w.u((C1831a) r12, "circle-stroke-color", AbstractC0552a.G("circle-stroke-color"));
        return;
    L61:
        return;
    L30:
        if (r42.equals("circle-stroke-color-use-theme") == false) goto L62;
        AbstractC0028w.u((C1831a) r22, "circle-stroke-color-use-theme", AbstractC0552a.G("circle-stroke-color-use-theme"));
        AbstractC0028w.u((C1831a) r12, "circle-stroke-color-use-theme", AbstractC0552a.G("circle-stroke-color-use-theme"));
        return;
    L62:
        return;
    L34:
        if (r42.equals("circle-color-use-theme") == false) goto L63;
        AbstractC0028w.u((C1831a) r22, "circle-color-use-theme", AbstractC0552a.G("circle-color-use-theme"));
        AbstractC0028w.u((C1831a) r12, "circle-color-use-theme", AbstractC0552a.G("circle-color-use-theme"));
        return;
    L63:
        return;
    L38:
        if (r42.equals("circle-radius") == false) goto L64;
        AbstractC0028w.u((C1831a) r22, "circle-radius", AbstractC0552a.G("circle-radius"));
        AbstractC0028w.u((C1831a) r12, "circle-radius", AbstractC0552a.G("circle-radius"));
        return;
    L64:
        return;
    L42:
        if (r42.equals("circle-opacity") == false) goto L65;
        AbstractC0028w.u((C1831a) r22, "circle-opacity", AbstractC0552a.G("circle-opacity"));
        AbstractC0028w.u((C1831a) r12, "circle-opacity", AbstractC0552a.G("circle-opacity"));
        return;
    }
}
