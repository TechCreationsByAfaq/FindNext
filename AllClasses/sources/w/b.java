package W;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class b extends m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7141a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Collection f7142b;

    public /* synthetic */ b(int r12, Collection r22) {
        this.f7141a = r12;
        this.f7142b = r22;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        switch(this.f7141a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return Boolean.valueOf(((List) r22).retainAll(this.f7142b));
    L7:
        return Boolean.valueOf(this.f7142b.contains(r22));
    L9:
        return Boolean.valueOf(this.f7142b.contains(r22));
    }
}
