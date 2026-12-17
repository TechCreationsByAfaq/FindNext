package E4;

import D4.n;
import D4.o;
import android.animation.TypeEvaluator;
import c0.C0772B;
import com.mapbox.geojson.Point;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p5.AbstractC1545k;
import p5.AbstractC1547m;
import p5.AbstractC1551q;
import p5.C1558x;
import p5.C1559y;

/* loaded from: classes.dex */
public final class f extends d {

    /* renamed from: s, reason: collision with root package name */
    public final boolean f2217s;

    /* renamed from: t, reason: collision with root package name */
    public final o f2218t;

    public f(TypeEvaluator r22, n r32, B5.c r42) {
        kotlin.jvm.internal.l.g(r22, "evaluator");
        super(r22, r32);
        this.f2217s = true;
        if (r42 == null) goto L5;
        r42.invoke(this);
    L5:
        this.f2218t = o.f1650a;
    }

    @Override // E4.d
    public final o o() {
        return this.f2218t;
    }

    @Override // E4.d
    public final Object[] r(Object r52) {
        kotlin.jvm.internal.l.g(r52, "startValue");
        if (this.f2217s == false) goto L17;
        List r53 = v0.c.W((Point) r52);
        Object[] r02 = this.f2206d;
        kotlin.jvm.internal.l.g(r02, "elements");
        ArrayList r12 = new ArrayList(r53.size() + r02.length);
        r12.addAll(r53);
        AbstractC1551q.l0(r12, r02);
        ArrayList r54 = new ArrayList();
        ArrayList r03 = new ArrayList(AbstractC1547m.i0(r12));
        Iterator r13 = r12.iterator();
    L6:
        if (r13.hasNext() == false) goto L8;
        r03.add(D5.b.U((Point) r13.next()));
        goto L6
    L8:
        Iterator r04 = new C1559y(r03).iterator();
    L9:
        ListIterator r14 = (ListIterator) ((C0772B) r04).f9637b;
        if (r14.hasPrevious() == false) goto L15;
        Point r15 = (Point) r14.previous();
        if (r54.isEmpty() == true) goto L13;
        r54.add(D5.b.S(r15, (Point) AbstractC1545k.A0(r54)));
        goto L9
    L13:
        r54.add(r15);
        goto L9
    L15:
        Object[] r55 = new C1558x(r54).toArray(new Point[0]);
        kotlin.jvm.internal.l.e(r55, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        return r55;
    L17:
        return super.r(r52);
    }
}
