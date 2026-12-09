package defpackage;

import com.amazon.device.iap.PurchasingListener;
import com.amazon.device.iap.model.RequestId;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class btb implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ RequestId t;
    public final /* synthetic */ PurchasingListener u;

    public /* synthetic */ btb(PurchasingListener purchasingListener, RequestId requestId, byte b) {
        this.q = b;
        this.u = purchasingListener;
        this.t = requestId;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ctb ctbVar;
        hui huiVar;
        switch (this.q) {
            case 0:
                dtb dtbVar = (dtb) this.u;
                RequestId requestId = this.t;
                synchronized (dtbVar) {
                    ctbVar = (ctb) dtbVar.u.remove(requestId);
                }
                if (ctbVar != null) {
                    ctbVar.d.j(new ujc(wjc.UnknownError, String.format("Timeout error trying to get Amazon product data for SKUs: %s. Please check that the SKUs are correct.", Arrays.copyOf(new Object[]{ctbVar.a.toString()}, 1))));
                    return;
                }
                return;
            default:
                iui iuiVar = (iui) this.u;
                RequestId requestId2 = this.t;
                synchronized (iuiVar) {
                    huiVar = (hui) iuiVar.u.remove(requestId2);
                }
                if (huiVar != null) {
                    huiVar.b.j(new ujc(wjc.UnknownError, "Timeout error trying to get Amazon user data."));
                    return;
                }
                return;
        }
    }
}
