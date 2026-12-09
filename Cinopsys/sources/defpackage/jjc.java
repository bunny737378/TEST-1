package defpackage;

import com.amazon.device.iap.model.RequestId;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class jjc implements kjc {
    public final tx3 q;
    public final LinkedHashMap t = new LinkedHashMap();

    public jjc(tx3 tx3Var) {
        this.q = tx3Var;
    }

    @Override // defpackage.kjc
    public final void a(on onVar, f5 f5Var) {
        RequestId requestIdB = this.q.b();
        synchronized (this) {
            this.t.put(requestIdB, new k3b(onVar, f5Var));
        }
    }
}
