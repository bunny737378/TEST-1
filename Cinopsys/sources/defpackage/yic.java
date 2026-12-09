package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.util.Log;
import com.amazon.device.iap.model.RequestId;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class yic extends ResultReceiver {
    public final /* synthetic */ zic q;
    public final /* synthetic */ oag t;
    public final /* synthetic */ hn u;
    public final /* synthetic */ j0 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yic(Handler handler, zic zicVar, oag oagVar, hn hnVar, j0 j0Var) {
        super(handler);
        this.q = zicVar;
        this.t = oagVar;
        this.u = hnVar;
        this.v = j0Var;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        zic zicVar = this.q;
        oag oagVar = this.t;
        hn hnVar = this.u;
        j0 j0Var = this.v;
        synchronized (zicVar) {
            Object obj = bundle != null ? bundle.get("request_id") : null;
            RequestId requestId = obj instanceof RequestId ? (RequestId) obj : null;
            if (requestId != null) {
                zicVar.u.put(requestId, new xic(oagVar, new Date(), hnVar, j0Var));
                zicVar.t.put(oagVar.getId(), oagVar.a());
            } else {
                Log.e("[Purchases] - ERROR", "No RequestId coming from ProxyAmazonBillingActivity");
            }
        }
    }
}
