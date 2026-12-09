package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c33 implements ka3, bvg, wkc, gjd {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ c33(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }

    @Override // defpackage.gjd
    public final Object apply(Object obj) {
        ijd ijdVar = (ijd) this.t;
        HashMap map = (HashMap) this.u;
        gy0 gy0Var = (gy0) this.v;
        ArrayList arrayList = (ArrayList) gy0Var.u;
        Cursor cursor = (Cursor) obj;
        ijdVar.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            int i = cursor.getInt(1);
            ne8 ne8Var = ne8.t;
            if (i != 0) {
                if (i == 1) {
                    ne8Var = ne8.u;
                } else if (i == 2) {
                    ne8Var = ne8.v;
                } else if (i == 3) {
                    ne8Var = ne8.w;
                } else if (i == 4) {
                    ne8Var = ne8.x;
                } else if (i == 5) {
                    ne8Var = ne8.y;
                } else if (i == 6) {
                    ne8Var = ne8.z;
                } else {
                    bki.q(Integer.valueOf(i), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                }
            }
            long j = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(new oe8(j, ne8Var));
        }
        for (Map.Entry entry : map.entrySet()) {
            int i2 = ue8.c;
            arrayList.add(new ue8((String) entry.getKey(), Collections.unmodifiableList((List) entry.getValue())));
        }
        long jC = ijdVar.t.c();
        SQLiteDatabase sQLiteDatabaseC = ijdVar.c();
        sQLiteDatabaseC.beginTransaction();
        try {
            Cursor cursorRawQuery = sQLiteDatabaseC.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
            try {
                cursorRawQuery.moveToNext();
                uah uahVar = new uah(cursorRawQuery.getLong(0), jC);
                cursorRawQuery.close();
                sQLiteDatabaseC.setTransactionSuccessful();
                sQLiteDatabaseC.endTransaction();
                gy0Var.t = uahVar;
                gy0Var.v = new q26(new fag(ijdVar.c().compileStatement("PRAGMA page_size").simpleQueryForLong() * ijdVar.c().compileStatement("PRAGMA page_count").simpleQueryForLong(), jq0.f.a));
                gy0Var.w = (String) ijdVar.w.get();
                return new yh2((uah) gy0Var.t, Collections.unmodifiableList(arrayList), (q26) gy0Var.v, (String) gy0Var.w);
            } catch (Throwable th) {
                cursorRawQuery.close();
                throw th;
            }
        } catch (Throwable th2) {
            sQLiteDatabaseC.endTransaction();
            throw th2;
        }
    }

    @Override // defpackage.wkc
    public final void b(ih1 ih1Var, List list) {
        String strL;
        Object objB;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.t;
        ylc ylcVar = (ylc) this.u;
        zlc zlcVar = ylcVar.f;
        Date date = (Date) this.v;
        ih1Var.getClass();
        list.getClass();
        byte b = 1;
        if (atomicBoolean.getAndSet(true)) {
            qe8 qe8Var = qe8.GOOGLE_ERROR;
            ei1 ei1Var = new ei1(qe8Var, ih1Var, (byte) 5);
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
            return;
        }
        String str = zlcVar.c;
        m64 m64Var = zlcVar.b;
        if (m64Var != null) {
            int i = ih1Var.a;
            String str2 = ih1Var.c;
            str2.getClass();
            xw2 xw2Var = uk4.t;
            m64Var.c(e64.GOOGLE_QUERY_PURCHASE_HISTORY_REQUEST, jk8.S(new k3b("product_type_queried", str), new k3b("billing_response_code", Integer.valueOf(i)), new k3b("billing_debug_message", str2), new k3b("response_time_millis", Long.valueOf(uk4.d(v7h.L(date, new Date()))))));
        }
        List<yhc> list2 = !list.isEmpty() ? list : null;
        if (list2 != null) {
            for (yhc yhcVar : list2) {
                qe8 qe8Var2 = qe8.RC_PURCHASE_SUCCESS;
                di1 di1Var = new di1(qe8Var2, yhcVar, b);
                switch (ye8.a[qe8Var2.ordinal()]) {
                    case 1:
                        se8 se8Var11 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var11) <= 0) {
                            strL = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                            objB = di1Var.b();
                            break;
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) di1Var.b());
                        break;
                    case 3:
                        se8 se8Var12 = se8.WARN;
                        if (m23.a.compareTo(se8Var12) <= 0) {
                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) di1Var.b());
                        }
                        break;
                    case 4:
                        se8 se8Var13 = se8.INFO;
                        if (m23.a.compareTo(se8Var13) <= 0) {
                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) di1Var.b());
                        }
                        break;
                    case 5:
                        se8 se8Var14 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var14) <= 0) {
                            strL = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                            objB = di1Var.b();
                            break;
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) di1Var.b());
                        break;
                    case 7:
                        se8 se8Var15 = se8.INFO;
                        if (m23.a.compareTo(se8Var15) <= 0) {
                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) di1Var.b());
                        }
                        break;
                    case 8:
                        se8 se8Var16 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var16) <= 0) {
                            strL = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                            objB = di1Var.b();
                            break;
                        }
                        break;
                    case 9:
                        se8 se8Var17 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var17) <= 0) {
                            strL = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                            objB = di1Var.b();
                            break;
                        }
                        break;
                    case 10:
                        se8 se8Var18 = se8.WARN;
                        if (m23.a.compareTo(se8Var18) <= 0) {
                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) di1Var.b());
                        }
                        break;
                    case 11:
                        se8 se8Var19 = se8.WARN;
                        if (m23.a.compareTo(se8Var19) <= 0) {
                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) di1Var.b());
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) di1Var.b());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var20 = se8.WARN;
                        if (m23.a.compareTo(se8Var20) <= 0) {
                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) di1Var.b());
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) di1Var.b());
                        break;
                    default:
                        qp3.c();
                        return;
                }
                Log.d(strL, (String) objB);
            }
        } else {
            qe8 qe8Var3 = qe8.DEBUG;
            skc skcVar = new skc(qe8Var3, (byte) 9);
            switch (ye8.a[qe8Var3.ordinal()]) {
                case 1:
                    se8 se8Var21 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var21) <= 0) {
                        Log.d(bjb.l(se8Var21, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    }
                    break;
                case 2:
                    Log.e("[Purchases] - ERROR", (String) skcVar.b());
                    break;
                case 3:
                    se8 se8Var22 = se8.WARN;
                    if (m23.a.compareTo(se8Var22) <= 0) {
                        Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    }
                    break;
                case 4:
                    se8 se8Var23 = se8.INFO;
                    if (m23.a.compareTo(se8Var23) <= 0) {
                        Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    }
                    break;
                case 5:
                    se8 se8Var24 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var24) <= 0) {
                        Log.d(bjb.l(se8Var24, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    }
                    break;
                case 6:
                    Log.e("[Purchases] - ERROR", (String) skcVar.b());
                    break;
                case 7:
                    se8 se8Var25 = se8.INFO;
                    if (m23.a.compareTo(se8Var25) <= 0) {
                        Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    }
                    break;
                case 8:
                    se8 se8Var26 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var26) <= 0) {
                        Log.d(bjb.l(se8Var26, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    }
                    break;
                case 9:
                    se8 se8Var27 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var27) <= 0) {
                        Log.d(bjb.l(se8Var27, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    }
                    break;
                case 10:
                    se8 se8Var28 = se8.WARN;
                    if (m23.a.compareTo(se8Var28) <= 0) {
                        Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    }
                    break;
                case 11:
                    se8 se8Var29 = se8.WARN;
                    if (m23.a.compareTo(se8Var29) <= 0) {
                        Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    }
                    break;
                case 12:
                    Log.e("[Purchases] - ERROR", (String) skcVar.b());
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    se8 se8Var30 = se8.WARN;
                    if (m23.a.compareTo(se8Var30) <= 0) {
                        Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    }
                    break;
                case 14:
                    Log.e("[Purchases] - ERROR", (String) skcVar.b());
                    break;
                default:
                    qp3.c();
                    return;
            }
        }
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            yhc yhcVar2 = (yhc) it.next();
            yhcVar2.getClass();
            arrayList.add(h6e.D0(yhcVar2, dbb.l0(zlcVar.c), null, null, null, null));
        }
        zg1.e(ylcVar, ih1Var, arrayList, null, 12);
    }

    @Override // defpackage.bvg
    public final Object f() {
        by3 by3Var = (by3) this.t;
        pr0 pr0Var = (pr0) this.u;
        iq0 iq0Var = (iq0) this.v;
        ijd ijdVar = by3Var.d;
        ijdVar.getClass();
        frb frbVar = pr0Var.c;
        String str = iq0Var.a;
        String str2 = pr0Var.a;
        String strE = bki.E("SQLiteEventStore");
        if (Log.isLoggable(strE, 3)) {
            Log.d(strE, "Storing event with priority=" + frbVar + ", name=" + str + " for destination " + str2);
        }
        ((Long) ijdVar.i(new ne5(ijdVar, iq0Var, pr0Var, (byte) 4))).getClass();
        by3Var.a.e0(pr0Var, 1, false);
        return null;
    }

    @Override // defpackage.ka3
    public final Object h(nfl nflVar) {
        byte b = this.q;
        Object obj = this.v;
        Object obj2 = this.u;
        Object obj3 = this.t;
        URL url = null;
        switch (b) {
            case 0:
                e33 e33Var = (e33) obj3;
                nfl nflVar2 = (nfl) obj2;
                nfl nflVar3 = (nfl) obj;
                if (!nflVar2.j()) {
                    return leg.k0(new pe5(nflVar2.g(), "Firebase Installations failed to get installation auth token for config update listener connection."));
                }
                try {
                    if (!nflVar3.j()) {
                        return leg.k0(new pe5(nflVar3.g(), "Firebase Installations failed to get installation ID for config update listener connection."));
                    }
                    try {
                        url = new URL(e33Var.c(e33Var.n));
                    } catch (MalformedURLException unused) {
                        Log.e("FirebaseRemoteConfig", "URL is malformed");
                    }
                    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                    e33Var.i(httpURLConnection, (String) nflVar3.h(), ((rq0) nflVar2.h()).a);
                    return leg.l0(httpURLConnection);
                } catch (IOException e) {
                    return leg.k0(new pe5(e, "Failed to open HTTP stream connection"));
                }
            default:
                jyg jygVar = (jyg) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                vjk vjkVar = (vjk) obj;
                if (nflVar.j()) {
                    jygVar.b(nflVar.h());
                } else if (nflVar.g() != null) {
                    jygVar.a(nflVar.g());
                } else if (atomicBoolean.getAndSet(true)) {
                    ((nfl) ((z8a) vjkVar.q).t).m(null);
                }
                return leg.l0(null);
        }
    }
}
