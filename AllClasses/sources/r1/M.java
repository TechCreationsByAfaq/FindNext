package r1;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.neartrack.familygps.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class M {

    /* renamed from: d, reason: collision with root package name */
    public static final ArrayList f15270d = null;

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap f15271a;

    /* renamed from: b, reason: collision with root package name */
    public SparseArray f15272b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f15273c;

    static {
        f15270d = new ArrayList();
    }

    public final View a(View r52) {
        WeakHashMap r02 = this.f15271a;
        if (r02 != null) goto L5;
    L22:
        return null;
    L5:
        if (r02.containsKey(r52) == false) goto L22;
        if ((r52 instanceof ViewGroup) == false) goto L15;
        ViewGroup r03 = (ViewGroup) r52;
        int r22 = r03.getChildCount() - 1;
    L10:
        if (r22 < 0) goto L15;
        View r32 = a(r03.getChildAt(r22));
        if (r32 != null) goto L13;
        r22 = r22 - 1;
        goto L10
    L13:
        return r32;
    L15:
        ArrayList r53 = (ArrayList) r52.getTag(R.id.tag_unhandled_key_listeners);
        if (r53 == null) goto L22;
        int r04 = r53.size() - 1;
        if (r04 < 0) goto L22;
        r53.get(r04).getClass();
        throw new ClassCastException();
    }
}
