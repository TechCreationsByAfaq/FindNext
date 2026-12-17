package B3;

import T3.C0526f;
import c5.AbstractC0817e;
import c5.AbstractC0834w;
import c5.Z;
import c5.j0;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.protobuf.AbstractC0891a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import t3.C1727o;
import t3.EnumC1726n;
import u.AbstractC1756i;
import u3.C1778a;
import y3.C1969h;
import y3.C1972k;
import y3.C1973l;
import y3.C1975n;

/* loaded from: classes.dex */
public final class z extends AbstractC0834w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f680a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f681b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f682c;

    public z(C0092q r22, AbstractC0817e r32) {
        this.f680a = 0;
        this.f681b = r22;
        this.f682c = r32;
    }

    @Override // c5.AbstractC0834w
    public final void g(j0 r42, Z r52) {
        switch(this.f680a) {
            case 0: goto L14;
            default: goto L4;
        };
    L4:
        boolean r53 = r42.e();
        TaskCompletionSource r02 = (TaskCompletionSource) this.f681b;
        if (r53 == true) goto L7;
        ((A) this.f682c).getClass();
        HashSet r54 = r.f652d;
        Throwable r55 = r42.f9997c;
        if ((r55 instanceof SSLHandshakeException) == false) goto L12;
        r55.getMessage().contains("no ciphers available");
    L12:
        r02.setException(C3.v.f(r42));
        return;
    L7:
        if (r02.getTask().isComplete() == true) goto L24;
        r02.setException(new C1727o("Received onClose with status OK, but no message.", EnumC1726n.f15564o));
        return;
    L24:
        return;
    L14:
        C0092q r56 = (C0092q) this.f681b;
        boolean r03 = r42.e();
        TaskCompletionSource r12 = (TaskCompletionSource) r56.f650d;
        if (r03 == false) goto L17;
        r12.trySetResult(Collections.emptyList());
        return;
    L17:
        C1727o r43 = C3.v.f(r42);
        EnumC1726n r04 = EnumC1726n.f15566q;
        if (r43.f15570a != r04) goto L22;
        A r57 = ((r) r56.f651e).f655c;
        r57.f511b.d0();
        C1778a r58 = r57.f512c;
        monitor-enter(r58);
        monitor-exit(r58);
    L22:
        r12.trySetException(r43);
    }

    @Override // c5.AbstractC0834w
    public final void j(AbstractC0891a r11) {
        switch(this.f680a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((TaskCompletionSource) this.f681b).setResult(r11);
        return;
    L6:
        C0092q r02 = (C0092q) this.f681b;
        ArrayList r12 = (ArrayList) r02.f649c;
        r12.add((C0526f) r11);
        int r112 = r12.size();
        List r22 = (List) r02.f648b;
        if (r112 != r22.size()) goto L35;
        HashMap r113 = new HashMap();
        Iterator r13 = r12.iterator();
    L10:
        if (r13.hasNext() == false) goto L30;
        C0526f r32 = (C0526f) r13.next();
        H r52 = ((r) r02.f651e).f653a;
        if (AbstractC1756i.c(r32.z(), 1) == false) goto L15;
        D5.b.B(AbstractC1756i.c(r32.z(), 1), "Tried to deserialize a found document from a missing document.", new Object[0]);
        C1969h r53 = r52.b(r32.w().A());
        C1973l r6 = C1973l.g(r32.w().z());
        C1975n r33 = H.f(r32.w().B());
        D5.b.B(!r33.equals(C1975n.f17088b), "Got a document response with no snapshot version", new Object[0]);
        C1972k r7 = new C1972k(r53);
        r7.a(r33, r6);
    L17:
        r113.put(r7.f17077a, r7);
        goto L10
    L15:
        if (AbstractC1756i.c(r32.z(), 2) == false) goto L18;
        D5.b.B(AbstractC1756i.c(r32.z(), 2), "Tried to deserialize a missing document from a found document.", new Object[0]);
        C1969h r54 = r52.b(r32.x());
        C1975n r34 = H.f(r32.y());
        D5.b.B(!r34.equals(C1975n.f17088b), "Got a no document response with no snapshot version", new Object[0]);
        r7 = C1972k.h(r54, r34);
        goto L17
    L18:
        int r03 = r32.z();
        if (r03 != 1) goto L21;
        String r04 = "FOUND";
    L29:
        throw new IllegalArgumentException("Unknown result case: ".concat(r04));
    L21:
        if (r03 != 2) goto L23;
        r04 = "MISSING";
        goto L29
    L23:
        if (r03 == 3) goto L25;
        r04 = "null";
        goto L29
    L25:
        r04 = "RESULT_NOT_SET";
        goto L29
    L30:
        ArrayList r14 = new ArrayList();
        Iterator r23 = r22.iterator();
    L32:
        if (r23.hasNext() == false) goto L34;
        r14.add((C1972k) r113.get((C1969h) r23.next()));
        goto L32
    L34:
        ((TaskCompletionSource) r02.f650d).trySetResult(r14);
    L35:
        ((AbstractC0817e) this.f682c).c(1);
    }

    public z(A r22, TaskCompletionSource r32) {
        this.f680a = 1;
        this.f682c = r22;
        this.f681b = r32;
    }
}
