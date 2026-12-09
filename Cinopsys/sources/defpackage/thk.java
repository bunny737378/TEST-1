package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class thk {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ BasePendingResult b;
    public final /* synthetic */ Object c;

    public thk(y9e y9eVar, BasePendingResult basePendingResult) {
        this.c = y9eVar;
        this.b = basePendingResult;
    }

    public final void a(Status status) {
        ecd ecdVar;
        switch (this.a) {
            case 0:
                ((Map) ((y9e) this.c).t).remove(this.b);
                return;
            default:
                if (!status.d()) {
                    ((jyg) this.c).a.n(e9e.n(status));
                    return;
                }
                BasePendingResult basePendingResult = this.b;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                ual.r("Result has already been consumed.", !basePendingResult.g);
                try {
                    if (!basePendingResult.b.await(0L, timeUnit)) {
                        basePendingResult.c(Status.z);
                    }
                } catch (InterruptedException unused) {
                    basePendingResult.c(Status.x);
                }
                ual.r("Result is not ready.", basePendingResult.d());
                synchronized (basePendingResult.a) {
                    ual.r("Result has already been consumed.", !basePendingResult.g);
                    ual.r("Result is not ready.", basePendingResult.d());
                    ecdVar = basePendingResult.e;
                    basePendingResult.e = null;
                    basePendingResult.g = true;
                    break;
                }
                if (basePendingResult.d.getAndSet(null) != null) {
                    w46.o();
                    return;
                } else {
                    ual.p(ecdVar);
                    ((jyg) this.c).a.l(null);
                    return;
                }
        }
    }

    public thk(BasePendingResult basePendingResult, jyg jygVar, j7k j7kVar) {
        this.b = basePendingResult;
        this.c = jygVar;
    }
}
