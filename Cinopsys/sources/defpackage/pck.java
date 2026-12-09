package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class pck {
    public final l9e a;
    public final ac3 b;
    public final da3 c;
    public final Handler d = new Handler(Looper.getMainLooper());
    public final vjd e = new vjd(this, (byte) 1);

    public pck(Executor executor) {
        l9e l9eVar = new l9e(executor);
        this.a = l9eVar;
        ac3 ac3VarW = e77.w(l9eVar);
        this.b = ac3VarW;
        e77.w(new l9e(executor));
        this.c = bv3.a(ac3VarW);
    }
}
