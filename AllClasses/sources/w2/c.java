package w2;

import com.google.android.gms.common.api.Scope;
import java.util.Comparator;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Comparator {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ c f16351b = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16352a;

    static {
        f16351b = new c(0);
    }

    public /* synthetic */ c(int r12) {
        this.f16352a = r12;
    }

    @Override // java.util.Comparator
    public final int compare(Object r22, Object r32) {
        switch(this.f16352a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return ((Scope) r22).f10157b.compareTo(((Scope) r32).f10157b);
    L7:
        return ((Scope) r22).f10157b.compareTo(((Scope) r32).f10157b);
    }
}
