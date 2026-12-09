package defpackage;

import android.util.Log;
import com.amazon.device.iap.model.UserData;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gn implements ut5 {
    public final /* synthetic */ gt5 q;
    public final /* synthetic */ List t;
    public final /* synthetic */ UserData u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ gn(vn vnVar, gt5 gt5Var, List list, UserData userData, gt5 gt5Var2) {
        this.q = gt5Var;
        this.t = list;
        this.u = userData;
        this.v = gt5Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        String strL;
        String str;
        UserData userData = this.u;
        Map map = (Map) obj;
        Map map2 = (Map) obj2;
        map.getClass();
        map2.getClass();
        if (!map2.isEmpty()) {
            String strR0 = ql2.R0(map2.keySet(), "\n", null, null, null, 62);
            qe8 qe8Var = qe8.AMAZON_ERROR;
            fc fcVar = new fc(qe8Var, strR0, (byte) 1);
            switch (ye8.a[qe8Var.ordinal()]) {
                case 1:
                    se8 se8Var = se8.DEBUG;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                        str = (String) fcVar.b();
                        Log.d(strL, str);
                    }
                    break;
                case 2:
                    Log.e("[Purchases] - ERROR", (String) fcVar.b());
                    break;
                case 3:
                    se8 se8Var2 = se8.WARN;
                    if (m23.a.compareTo(se8Var2) <= 0) {
                        Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                    }
                    break;
                case 4:
                    se8 se8Var3 = se8.INFO;
                    if (m23.a.compareTo(se8Var3) <= 0) {
                        Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                    }
                    break;
                case 5:
                    se8 se8Var4 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var4) <= 0) {
                        strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                        str = (String) fcVar.b();
                        Log.d(strL, str);
                    }
                    break;
                case 6:
                    Log.e("[Purchases] - ERROR", (String) fcVar.b());
                    break;
                case 7:
                    se8 se8Var5 = se8.INFO;
                    if (m23.a.compareTo(se8Var5) <= 0) {
                        Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                    }
                    break;
                case 8:
                    se8 se8Var6 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var6) <= 0) {
                        strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                        str = (String) fcVar.b();
                        Log.d(strL, str);
                    }
                    break;
                case 9:
                    se8 se8Var7 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var7) <= 0) {
                        strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                        str = (String) fcVar.b();
                        Log.d(strL, str);
                    }
                    break;
                case 10:
                    se8 se8Var8 = se8.WARN;
                    if (m23.a.compareTo(se8Var8) <= 0) {
                        Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                    }
                    break;
                case 11:
                    se8 se8Var9 = se8.WARN;
                    if (m23.a.compareTo(se8Var9) <= 0) {
                        Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                    }
                    break;
                case 12:
                    Log.e("[Purchases] - ERROR", (String) fcVar.b());
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    se8 se8Var10 = se8.WARN;
                    if (m23.a.compareTo(se8Var10) <= 0) {
                        Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                    }
                    break;
                case 14:
                    Log.e("[Purchases] - ERROR", (String) fcVar.b());
                    break;
                default:
                    qp3.c();
                    return null;
            }
        }
        boolean zIsEmpty = map.isEmpty();
        woi woiVar = woi.a;
        if (zIsEmpty) {
            this.q.j(new ujc(wjc.InvalidReceiptError, "Error fetching purchase history. All receipts are invalid."));
            return woiVar;
        }
        this.v.j(vn.F(this.t, map, userData));
        return woiVar;
    }
}
