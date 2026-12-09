package defpackage;

import android.util.Log;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wla implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ lb5 t;
    public final /* synthetic */ String u;

    public /* synthetic */ wla(lb5 lb5Var, String str, byte b) {
        this.q = b;
        this.t = lb5Var;
        this.u = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        switch (this.q) {
            case 0:
                lb5 lb5Var = this.t;
                String str = this.u;
                pl3 pl3Var = (pl3) obj;
                pl3Var.getClass();
                synchronized (lb5Var) {
                    se8 se8Var = se8.WARN;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        Log.w("[Purchases] - " + se8Var.name(), "Using offline computed customer info. In this state EntitlementInfo's isSandbox will always be false. Additionally, the expiration date may be inaccurate. Once the transactions are synced with our backend, these values will be automatically corrected.");
                    }
                    m64 m64Var = (m64) lb5Var.x;
                    if (m64Var != null) {
                        m64Var.c(e64.ENTERED_OFFLINE_ENTITLEMENTS_MODE, np4.q);
                    }
                    lb5Var.y = pl3Var;
                    String strK = ((u54) lb5Var.v).k();
                    if (strK != null) {
                        ((u54) lb5Var.v).d(strK);
                    }
                    List list = (List) ((LinkedHashMap) lb5Var.z).remove(str);
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((gt5) ((k3b) it.next()).q).j(pl3Var);
                        }
                    }
                    break;
                }
                return woi.a;
            default:
                lb5 lb5Var2 = this.t;
                String str2 = this.u;
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                synchronized (lb5Var2) {
                    List list2 = (List) ((LinkedHashMap) lb5Var2.z).remove(str2);
                    if (list2 != null) {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            ((gt5) ((k3b) it2.next()).t).j(ujcVar);
                        }
                    }
                }
                return woi.a;
        }
    }
}
