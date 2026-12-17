package M3;

import B.O;
import B3.C0095u;
import I.v;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import d3.C0981a;
import d3.C0983c;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements SuccessContinuation, Continuation {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f4042a;

    public /* synthetic */ a(b r12) {
        this.f4042a = r12;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object r6) {
        Void r62 = (Void) r6;
        b r63 = this.f4042a;
        Task r02 = r63.f4045c.b();
        Task r12 = r63.f4046d.b();
        return Tasks.whenAllComplete(new Task[]{r02, r12}).continueWithTask(r63.f4044b, new C0095u(r63, r02, r12, 4));
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task r6) {
        b r02 = this.f4042a;
        r02.getClass();
        if (r6.isSuccessful() == false) goto L37;
        N3.e r12 = r02.f4045c;
        monitor-enter(r12);
        r12.f4153c = Tasks.forResult(null);     // Catch: Throwable -> L34
        monitor-exit(r12);     // Catch: Throwable -> L34
        r12.f4152b.a();
        N3.g r62 = (N3.g) r6.getResult();
        if (r62 == null) goto L32;
        JSONArray r13 = r62.f4164d;
        C0983c r42 = r02.f4043a;
        if (r42 != null) goto L44;
    L20:
        O r03 = r02.f4049h;
        ((v) r03.f318b).I(r62);     // Catch: d -> L27
        Iterator r63 = ((Set) r03.f320d).iterator();     // Catch: d -> L27
    L23:
        if (r63.hasNext() == false) goto L33;
        if (r63.next() != null) goto L30;
        ((Executor) r03.f319c).execute(new O3.a(0));     // Catch: d -> L27
        goto L23
    L30:
        throw new ClassCastException();     // Catch: d -> L27
    L33:
        boolean r64 = true;
    L39:
        return Boolean.valueOf(r64);
    L27:
        e = move-exception;
        Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscribers. Continuing to listen for changes.", e);
        goto L33
    L44:
        r42.a(b.c(r13));     // Catch: C0981a -> L16 JSONException -> L18
        throw null;     // Catch: C0981a -> L16 JSONException -> L18
    L16:
        e = move-exception;
        Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e);
    L18:
        e = move-exception;
        Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e);
        goto L20
    L32:
        Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
    L34:
        th = move-exception;
        throw th;
    L37:
        r64 = false;
        goto L39
    }
}
