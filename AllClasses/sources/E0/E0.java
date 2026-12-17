package E0;

import android.os.Bundle;
import android.os.Parcelable;
import b0.C0723k;
import c.AbstractActivityC0756l;
import c.C0755k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class E0 implements V1.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1805a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1806b;

    public /* synthetic */ E0(Object r12, int r22) {
        this.f1805a = r22;
        this.f1806b = r12;
    }

    @Override // V1.c
    public final Bundle a() {
        switch(this.f1805a) {
            case 0: goto L8;
            case 1: goto L7;
            default: goto L4;
        };
    L4:
        Bundle r02 = new Bundle();
        C0755k r12 = ((AbstractActivityC0756l) this.f1806b).f9605n;
        r12.getClass();
        LinkedHashMap r32 = r12.f9591b;
        r02.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList(r32.values()));
        r02.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList(r32.keySet()));
        r02.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList(r12.f9593d));
        r02.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(r12.g));
        return r02;
    L8:
        Map r03 = ((C0723k) this.f1806b).a();
        Bundle r13 = new Bundle();
        Iterator r04 = ((LinkedHashMap) r03).entrySet().iterator();
    L10:
        if (r04.hasNext() == false) goto L16;
        Map.Entry r22 = (Map.Entry) r04.next();
        String r33 = (String) r22.getKey();
        List r23 = (List) r22.getValue();
        if ((r23 instanceof ArrayList) == false) goto L14;
        ArrayList<? extends Parcelable> r24 = (ArrayList) r23;
    L15:
        r13.putParcelableArrayList(r33, r24);
        goto L10
    L14:
        r24 = new ArrayList(r23);
        goto L15
    L16:
        return r13;
    L7:
        return androidx.lifecycle.O.a((androidx.lifecycle.O) this.f1806b);
    }
}
