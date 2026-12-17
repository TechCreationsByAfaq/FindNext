package a2;

import com.findnext.app.LiveLocationService;
import com.google.firebase.firestore.FirebaseFirestore;
import t3.C1718f;
import u5.AbstractC1783c;

/* renamed from: a2.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0634u0 extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public LiveLocationService f8616a;

    /* renamed from: b, reason: collision with root package name */
    public FirebaseFirestore f8617b;

    /* renamed from: c, reason: collision with root package name */
    public C0638v0 f8618c;

    /* renamed from: d, reason: collision with root package name */
    public C1718f f8619d;

    /* renamed from: e, reason: collision with root package name */
    public C1718f f8620e;

    /* renamed from: f, reason: collision with root package name */
    public long f8621f;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f8622l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ LiveLocationService f8623m;

    /* renamed from: n, reason: collision with root package name */
    public int f8624n;

    public C0634u0(LiveLocationService r12, AbstractC1783c r22) {
        this.f8623m = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f8622l = r22;
        this.f8624n |= Integer.MIN_VALUE;
        return LiveLocationService.a(this.f8623m, null, null, this);
    }
}
