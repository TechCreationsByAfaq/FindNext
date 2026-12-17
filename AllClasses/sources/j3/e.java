package j3;

import android.os.Parcel;
import android.os.Parcelable;
import c3.C0794f;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.internal.p002firebaseauthapi.zzahv;
import i3.A;
import i3.F;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public final class e extends i3.l {
    public static final Parcelable.Creator<e> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public zzahv f12732a;

    /* renamed from: b, reason: collision with root package name */
    public c f12733b;

    /* renamed from: c, reason: collision with root package name */
    public String f12734c;

    /* renamed from: d, reason: collision with root package name */
    public String f12735d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f12736e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f12737f;

    /* renamed from: l, reason: collision with root package name */
    public String f12738l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f12739m;

    /* renamed from: n, reason: collision with root package name */
    public f f12740n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f12741o;

    /* renamed from: p, reason: collision with root package name */
    public F f12742p;

    /* renamed from: q, reason: collision with root package name */
    public m f12743q;

    /* renamed from: r, reason: collision with root package name */
    public List f12744r;

    static {
        CREATOR = new b(1);
    }

    public e(C0794f r12, ArrayList r22) {
        r12.a();
        this.f12734c = r12.f9838b;
        this.f12735d = "com.google.firebase.auth.internal.DefaultFirebaseUser";
        this.f12738l = "2";
        f(r22);
    }

    @Override // i3.A
    public final String a() {
        return this.f12733b.f12725b;
    }

    @Override // i3.l
    public final String b() {
        zzahv r02 = this.f12732a;
        if (r02 != null) goto L5;
        return null;
    L5:
        if (r02.zzc() == null) goto L11;
        Map r03 = (Map) l.a(this.f12732a.zzc()).f12592b.get("firebase");
        if (r03 != null) goto L9;
        return null;
    L9:
        return (String) r03.get("tenant");
    L11:
        return null;
    }

    @Override // i3.l
    public final boolean d() {
        Boolean r02 = this.f12739m;
        if (r02 != null) goto L5;
    L6:
        zzahv r03 = this.f12732a;
        if (r03 == null) goto L12;
        Map r04 = (Map) l.a(r03.zzc()).f12592b.get("firebase");
        if (r04 == null) goto L11;
        String r05 = (String) r04.get("sign_in_provider");
    L13:
        boolean r22 = true;
        if (this.f12736e.size() > 1) goto L19;
        if (r05 != null) goto L17;
    L20:
        this.f12739m = Boolean.valueOf(r22);
    L22:
        return this.f12739m.booleanValue();
    L17:
        if (r05.equals("custom") == false) goto L20;
    L19:
        r22 = false;
        goto L20
    L11:
        r05 = null;
        goto L13
    L12:
        r05 = "";
        goto L13
    L5:
        if (r02.booleanValue() == false) goto L22;
        goto L6
    }

    @Override // i3.l
    public final synchronized e f(ArrayList r6) {
        monitor-enter(this);
        I.g(r6);     // Catch: Throwable -> L9
        this.f12736e = new ArrayList(r6.size());     // Catch: Throwable -> L9
        this.f12737f = new ArrayList(r6.size());     // Catch: Throwable -> L9
        int r12 = 0;
    L5:
        if (r12 >= r6.size()) goto L14;
        A r22 = (A) r6.get(r12);     // Catch: Throwable -> L9
        if (r22.a().equals("firebase") == false) goto L11;
        this.f12733b = (c) r22;     // Catch: Throwable -> L9
    L12:
        this.f12736e.add((c) r22);     // Catch: Throwable -> L9
        r12 = r12 + 1;     // Catch: Throwable -> L9
        goto L5
    L11:
        this.f12737f.add(r22.a());     // Catch: Throwable -> L9
        goto L12
    L14:
        if (this.f12733b != null) goto L16;
        this.f12733b = (c) this.f12736e.get(0);     // Catch: Throwable -> L9
    L16:
        monitor-exit(this);
        return this;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // i3.l
    public final void g(ArrayList r52) {
        if (r52.isEmpty() == false) goto L5;
        m r53 = null;
    L15:
        this.f12743q = r53;
        return;
    L5:
        ArrayList r02 = new ArrayList();
        ArrayList r12 = new ArrayList();
        Iterator r54 = r52.iterator();
    L7:
        if (r54.hasNext() == false) goto L14;
        i3.q r22 = (i3.q) r54.next();
        if ((r22 instanceof i3.v) == true) goto L10;
        if ((r22 instanceof i3.y) == false) goto L7;
        r12.add((i3.y) r22);
        goto L7
    L10:
        r02.add((i3.v) r22);
        goto L7
    L14:
        r53 = new m(r02, r12);
        goto L15
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r02 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.l(r6, 1, this.f12732a, r7, false);
        AbstractC1812s.l(r6, 2, this.f12733b, r7, false);
        AbstractC1812s.m(r6, 3, this.f12734c, false);
        AbstractC1812s.m(r6, 4, this.f12735d, false);
        AbstractC1812s.q(r6, 5, this.f12736e, false);
        AbstractC1812s.o(r6, 6, this.f12737f);
        AbstractC1812s.m(r6, 7, this.f12738l, false);
        boolean r12 = d();
        AbstractC1812s.r(r6, 8, 4);
        r6.writeInt(r12 ? 1 : 0);
        AbstractC1812s.l(r6, 9, this.f12740n, r7, false);
        boolean r13 = this.f12741o;
        AbstractC1812s.r(r6, 10, 4);
        r6.writeInt(r13 ? 1 : 0);
        AbstractC1812s.l(r6, 11, this.f12742p, r7, false);
        AbstractC1812s.l(r6, 12, this.f12743q, r7, false);
        AbstractC1812s.q(r6, 13, this.f12744r, false);
        AbstractC1812s.t(r02, r6);
    }
}
