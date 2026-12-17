package s4;

import com.mapbox.bindgen.Value;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p5.AbstractC1545k;
import p5.AbstractC1547m;

/* renamed from: s4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1686c extends Value {

    /* renamed from: a, reason: collision with root package name */
    public Object f15458a;

    public C1686c(C1684a r42) {
        r42.getClass();
        ArrayList r02 = new ArrayList();
        String r22 = r42.f15456a;
        r02.add(new Value(r22));
        ArrayList r43 = r42.f15457b;
        r02.addAll(r43);
        super(r02);
        if ("literal".equals(r22) == false) goto L6;
        this.f15458a = ((C1686c) AbstractC1545k.A0(r43)).f15458a;
        return;
    }

    public C1686c(double r12) {
        super(r12);
        this.f15458a = Double.valueOf(r12);
    }

    public C1686c(long r12) {
        super(r12);
        this.f15458a = Long.valueOf(r12);
    }

    public C1686c(String r12) {
        super(r12);
        this.f15458a = r12;
    }

    public C1686c(HashMap r22) {
        l.g(r22, "value");
        super(r22);
        this.f15458a = r22;
    }

    public C1686c(List r42) {
        l.g(r42, "value");
        ArrayList r02 = new ArrayList(AbstractC1547m.i0(r42));
        Iterator r12 = r42.iterator();
    L4:
        if (r12.hasNext() == false) goto L6;
        r02.add(I2.b.Y(r12.next()));
        goto L4
    L6:
        super(r02);
        this.f15458a = r42;
    }
}
