package defpackage;

import android.content.ClipData;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cc implements fe0, gm3, kfg, jp6, f27, wkc, koa, bvg, ka3 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ cc(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.gm3
    public final void a(double d, double d2, double d3, double[] dArr) {
        u71 u71Var = (u71) this.t;
        u71Var.a(d, d2, d3);
        dArr[0] = u71Var.v;
        dArr[1] = u71Var.w;
        dArr[2] = u71Var.x;
    }

    @Override // defpackage.wkc
    public final void b(ih1 ih1Var, List list) {
        bmc bmcVar = (bmc) this.t;
        ih1Var.getClass();
        list.getClass();
        String str = bmcVar.f.d;
        int iQ = kk8.Q(rl2.t0(list, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            yhc yhcVar = (yhc) it.next();
            String strC = yhcVar.c();
            strC.getClass();
            linkedHashMap.put(ual.b0(strC), h6e.D0(yhcVar, dbb.l0(str), null, null, null, null));
        }
        zg1.e(bmcVar, ih1Var, linkedHashMap, null, 12);
    }

    @Override // defpackage.jp6
    public final void c(hp6 hp6Var) {
        String str = (String) this.t;
        hp6Var.b.o("Bearer " + str);
    }

    @Override // defpackage.fe0
    public final int d(int i, eh7 eh7Var) {
        return ((pg1) this.t).a(0, i, eh7Var);
    }

    @Override // defpackage.koa
    public final void e(nfl nflVar) {
        h4d h4dVar = (h4d) this.t;
        nflVar.getClass();
        if (nflVar.j()) {
            h4dVar.b.f();
            vc7 vc7Var = ef8.b;
        }
    }

    @Override // defpackage.bvg
    public final Object f() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 15:
                ijd ijdVar = (ijd) obj;
                long jC = ijdVar.t.c() - ijdVar.v.d;
                SQLiteDatabase sQLiteDatabaseC = ijdVar.c();
                sQLiteDatabaseC.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(jC)};
                    Cursor cursorRawQuery = sQLiteDatabaseC.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (cursorRawQuery.moveToNext()) {
                        try {
                            ijdVar.m(cursorRawQuery.getInt(0), ne8.u, cursorRawQuery.getString(1));
                        } catch (Throwable th) {
                            cursorRawQuery.close();
                            throw th;
                        }
                    }
                    cursorRawQuery.close();
                    int iDelete = sQLiteDatabaseC.delete("events", "timestamp_ms < ?", strArr);
                    sQLiteDatabaseC.setTransactionSuccessful();
                    sQLiteDatabaseC.endTransaction();
                    return Integer.valueOf(iDelete);
                } catch (Throwable th2) {
                    sQLiteDatabaseC.endTransaction();
                    throw th2;
                }
            default:
                gy0 gy0Var = (gy0) obj;
                SQLiteDatabase sQLiteDatabaseC2 = ((ijd) gy0Var.u).c();
                sQLiteDatabaseC2.beginTransaction();
                try {
                    Cursor cursorRawQuery2 = sQLiteDatabaseC2.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (true) {
                            byte[] bArrDecode = null;
                            if (!cursorRawQuery2.moveToNext()) {
                                cursorRawQuery2.close();
                                sQLiteDatabaseC2.setTransactionSuccessful();
                                sQLiteDatabaseC2.endTransaction();
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj2 = arrayList.get(i);
                                    i++;
                                    ((ai2) gy0Var.v).e0((pr0) obj2, 1, false);
                                }
                                return null;
                            }
                            ai2 ai2VarA = pr0.a();
                            ai2VarA.f0(cursorRawQuery2.getString(1));
                            ai2VarA.v = grb.b(cursorRawQuery2.getInt(2));
                            String string = cursorRawQuery2.getString(3);
                            if (string != null) {
                                bArrDecode = Base64.decode(string, 0);
                            }
                            ai2VarA.u = bArrDecode;
                            arrayList.add(ai2VarA.p());
                        }
                    } catch (Throwable th3) {
                        cursorRawQuery2.close();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    sQLiteDatabaseC2.endTransaction();
                    throw th4;
                }
                break;
        }
    }

    @Override // defpackage.f27
    public final boolean g(vjk vjkVar, int i, Bundle bundle) {
        i73 h73Var;
        y70 y70Var = (y70) this.t;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((h27) vjkVar.q).l();
                Parcelable parcelable = (Parcelable) ((h27) vjkVar.q).z();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        h27 h27Var = (h27) vjkVar.q;
        ClipData clipData = new ClipData(h27Var.t(), new ClipData.Item(h27Var.j()));
        if (i2 >= 31) {
            h73Var = new h73(clipData, 2);
        } else {
            j73 j73Var = new j73();
            j73Var.b = clipData;
            j73Var.c = (byte) 2;
            h73Var = j73Var;
        }
        h73Var.b(h27Var.n());
        h73Var.setExtras(bundle);
        return dzi.f(y70Var, h73Var.build()) == null;
    }

    @Override // defpackage.ka3
    public final Object h(nfl nflVar) {
        ((CountDownLatch) this.t).countDown();
        return null;
    }

    public final int i() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 8:
                return k2a.b0(((ml7) obj).h());
            case 9:
                return xg7.N0(((do7) obj).h());
            default:
                fp7 fp7Var = (fp7) obj;
                syf syfVarR = xw2.r();
                gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
                syf syfVarU = xw2.u(syfVarR);
                try {
                    return zo7.a(fp7Var.h());
                } finally {
                    xw2.x(syfVarR, syfVarU, gt5VarE);
                }
        }
    }

    public final void j(ih1 ih1Var) {
        gc gcVar = (gc) this.t;
        ih1Var.getClass();
        zg1.e(gcVar, ih1Var, ((hc) gcVar.h).b, new bc(gcVar, (byte) 1), 4);
    }

    public final void k(ih1 ih1Var, String str) {
        gc gcVar = (gc) this.t;
        ih1Var.getClass();
        str.getClass();
        zg1.e(gcVar, ih1Var, str, new n63(gcVar, (byte) 1), 4);
    }

    @Override // defpackage.kfg
    public final nfl m(Object obj) {
        return leg.l0((y23) this.t);
    }
}
