package defpackage;

import android.util.Log;
import java.util.Date;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tlc {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ wlc b;
    public final /* synthetic */ Set c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Date e;
    public final /* synthetic */ cc f;

    public /* synthetic */ tlc(AtomicBoolean atomicBoolean, wlc wlcVar, Set set, String str, Date date, cc ccVar) {
        this.a = atomicBoolean;
        this.b = wlcVar;
        this.c = set;
        this.d = str;
        this.e = date;
        this.f = ccVar;
    }

    public final void a(ih1 ih1Var, slc slcVar) {
        ih1Var.getClass();
        if (!this.a.getAndSet(true)) {
            m64 m64Var = ((xlc) this.b.i).b;
            if (m64Var != null) {
                int i = ih1Var.a;
                String str = ih1Var.c;
                str.getClass();
                xw2 xw2Var = uk4.t;
                m64Var.c(e64.GOOGLE_QUERY_PRODUCT_DETAILS_REQUEST, jk8.S(new k3b("requested_product_ids", this.c), new k3b("product_type_queried", this.d), new k3b("billing_response_code", Integer.valueOf(i)), new k3b("billing_debug_message", str), new k3b("response_time_millis", Long.valueOf(uk4.d(v7h.L(this.e, new Date()))))));
            }
            zg1.e((wlc) this.f.t, ih1Var, slcVar, null, 12);
            return;
        }
        qe8 qe8Var = qe8.GOOGLE_ERROR;
        ei1 ei1Var = new ei1(qe8Var, ih1Var, (byte) 4);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) ei1Var.b());
                break;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) ei1Var.b());
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) ei1Var.b());
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) ei1Var.b());
                break;
            default:
                qp3.c();
                break;
        }
    }
}
