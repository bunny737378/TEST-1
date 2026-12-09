package androidx.work;

import android.content.Context;
import defpackage.m78;
import defpackage.nal;
import defpackage.o2k;
import defpackage.o78;
import defpackage.ox1;
import defpackage.x23;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Worker extends o78 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    @Override // defpackage.o78
    public final ox1 a() {
        Executor executor = this.b.e;
        executor.getClass();
        return nal.r(new x23(executor, new o2k(this)));
    }

    public abstract m78 c();
}
