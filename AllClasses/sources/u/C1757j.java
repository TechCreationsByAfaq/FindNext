package u;

/* renamed from: u.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1757j {

    /* renamed from: a, reason: collision with root package name */
    public final C1760m f15773a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15774b;

    public C1757j(C1760m r12, int r22) {
        this.f15773a = r12;
        this.f15774b = r22;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("AnimationResult(endReason=");
        int r12 = this.f15774b;
        if (r12 != 1) goto L5;
        String r13 = "BoundReached";
    L9:
        r02.append(r13);
        r02.append(", endState=");
        r02.append(this.f15773a);
        r02.append(')');
        return r02.toString();
    L5:
        if (r12 == 2) goto L7;
        r13 = "null";
        goto L9
    L7:
        r13 = "Finished";
        goto L9
    }
}
