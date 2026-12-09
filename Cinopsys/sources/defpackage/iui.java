package defpackage;

import android.os.Handler;
import com.amazon.device.iap.model.RequestId;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class iui implements jui {
    public final tx3 q;
    public final Handler t;
    public final LinkedHashMap u = new LinkedHashMap();

    public iui(tx3 tx3Var, Handler handler) {
        this.q = tx3Var;
        this.t = handler;
    }

    @Override // defpackage.jui
    public final void c(gt5 gt5Var, gt5 gt5Var2) {
        synchronized (this) {
        }
        RequestId requestIdC = this.q.c();
        hui huiVar = new hui(gt5Var, gt5Var2);
        synchronized (this) {
            this.u.put(requestIdC, huiVar);
            this.t.postDelayed(new btb(this, requestIdC, (byte) 1), 10000L);
        }
    }
}
