package com.google.android.recaptcha;

import com.google.android.gms.tasks.Task;

/* loaded from: classes.dex */
public interface RecaptchaTasksClient {
    Task<String> executeTask(RecaptchaAction r12);

    Task<String> executeTask(RecaptchaAction r12, long r22);
}
