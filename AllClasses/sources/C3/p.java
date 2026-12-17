package C3;

import android.os.AsyncTask;
import com.google.android.gms.tasks.TaskExecutors;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final Executor f945a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final U1.c f946b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final s f947c = null;

    static {
        f945a = TaskExecutors.MAIN_THREAD;
        f946b = new U1.c();
        f947c = new s(AsyncTask.THREAD_POOL_EXECUTOR);
    }
}
