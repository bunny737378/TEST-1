package defpackage;

import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ftg implements gt5 {
    public final /* synthetic */ yh1 A;
    public final /* synthetic */ yh1 B;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ ArrayList t;
    public final /* synthetic */ wag u;
    public final /* synthetic */ wag v;
    public final /* synthetic */ bm2 w;
    public final /* synthetic */ String x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ boolean z;

    public /* synthetic */ ftg(wag wagVar, wag wagVar2, ArrayList arrayList, bm2 bm2Var, String str, boolean z, boolean z2, yh1 yh1Var, yh1 yh1Var2) {
        this.u = wagVar;
        this.v = wagVar2;
        this.t = arrayList;
        this.w = bm2Var;
        this.x = str;
        this.y = z;
        this.z = z2;
        this.A = yh1Var;
        this.B = yh1Var2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String strL;
        String str;
        String strL2;
        String str2;
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((pl3) obj).getClass();
                qe8 qe8Var = qe8.PURCHASE;
                wag wagVar = this.u;
                tkc tkcVar = new tkc(qe8Var, wagVar, (byte) 1);
                switch (ye8.a[qe8Var.ordinal()]) {
                    case 1:
                        se8 se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                            str = (String) tkcVar.b();
                            Log.d(strL, str);
                        }
                        bm2.u(wagVar, this.v, this.t, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) tkcVar.b());
                        bm2.u(wagVar, this.v, this.t, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 3:
                        se8 se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) tkcVar.b());
                        }
                        bm2.u(wagVar, this.v, this.t, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 4:
                        se8 se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) tkcVar.b());
                        }
                        bm2.u(wagVar, this.v, this.t, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 5:
                        se8 se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                            str = (String) tkcVar.b();
                            Log.d(strL, str);
                        }
                        bm2.u(wagVar, this.v, this.t, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) tkcVar.b());
                        bm2.u(wagVar, this.v, this.t, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 7:
                        se8 se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) tkcVar.b());
                        }
                        bm2.u(wagVar, this.v, this.t, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 8:
                        se8 se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                            str = (String) tkcVar.b();
                            Log.d(strL, str);
                        }
                        bm2.u(wagVar, this.v, this.t, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 9:
                        se8 se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                            str = (String) tkcVar.b();
                            Log.d(strL, str);
                        }
                        bm2.u(wagVar, this.v, this.t, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 10:
                        se8 se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) tkcVar.b());
                        }
                        bm2.u(wagVar, this.v, this.t, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 11:
                        se8 se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) tkcVar.b());
                        }
                        bm2.u(wagVar, this.v, this.t, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) tkcVar.b());
                        bm2.u(wagVar, this.v, this.t, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) tkcVar.b());
                        }
                        bm2.u(wagVar, this.v, this.t, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) tkcVar.b());
                        bm2.u(wagVar, this.v, this.t, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    default:
                        qp3.c();
                        return null;
                }
            default:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                qe8 qe8Var2 = qe8.RC_ERROR;
                wag wagVar2 = this.u;
                ukc ukcVar = new ukc(qe8Var2, wagVar2, ujcVar, (byte) 1);
                switch (ye8.a[qe8Var2.ordinal()]) {
                    case 1:
                        se8 se8Var11 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var11) <= 0) {
                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                            str2 = (String) ukcVar.b();
                            break;
                        }
                        ArrayList arrayList = this.t;
                        arrayList.add(ujcVar);
                        bm2.u(wagVar2, this.v, arrayList, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) ukcVar.b());
                        ArrayList arrayList2 = this.t;
                        arrayList2.add(ujcVar);
                        bm2.u(wagVar2, this.v, arrayList2, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 3:
                        se8 se8Var12 = se8.WARN;
                        if (m23.a.compareTo(se8Var12) <= 0) {
                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) ukcVar.b());
                        }
                        ArrayList arrayList3 = this.t;
                        arrayList3.add(ujcVar);
                        bm2.u(wagVar2, this.v, arrayList3, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 4:
                        se8 se8Var13 = se8.INFO;
                        if (m23.a.compareTo(se8Var13) <= 0) {
                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) ukcVar.b());
                        }
                        ArrayList arrayList4 = this.t;
                        arrayList4.add(ujcVar);
                        bm2.u(wagVar2, this.v, arrayList4, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 5:
                        se8 se8Var14 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var14) <= 0) {
                            strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                            str2 = (String) ukcVar.b();
                            break;
                        }
                        ArrayList arrayList5 = this.t;
                        arrayList5.add(ujcVar);
                        bm2.u(wagVar2, this.v, arrayList5, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) ukcVar.b());
                        ArrayList arrayList6 = this.t;
                        arrayList6.add(ujcVar);
                        bm2.u(wagVar2, this.v, arrayList6, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 7:
                        se8 se8Var15 = se8.INFO;
                        if (m23.a.compareTo(se8Var15) <= 0) {
                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) ukcVar.b());
                        }
                        ArrayList arrayList7 = this.t;
                        arrayList7.add(ujcVar);
                        bm2.u(wagVar2, this.v, arrayList7, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 8:
                        se8 se8Var16 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var16) <= 0) {
                            strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                            str2 = (String) ukcVar.b();
                            break;
                        }
                        ArrayList arrayList8 = this.t;
                        arrayList8.add(ujcVar);
                        bm2.u(wagVar2, this.v, arrayList8, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 9:
                        se8 se8Var17 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var17) <= 0) {
                            strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                            str2 = (String) ukcVar.b();
                            break;
                        }
                        ArrayList arrayList9 = this.t;
                        arrayList9.add(ujcVar);
                        bm2.u(wagVar2, this.v, arrayList9, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 10:
                        se8 se8Var18 = se8.WARN;
                        if (m23.a.compareTo(se8Var18) <= 0) {
                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) ukcVar.b());
                        }
                        ArrayList arrayList10 = this.t;
                        arrayList10.add(ujcVar);
                        bm2.u(wagVar2, this.v, arrayList10, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 11:
                        se8 se8Var19 = se8.WARN;
                        if (m23.a.compareTo(se8Var19) <= 0) {
                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) ukcVar.b());
                        }
                        ArrayList arrayList11 = this.t;
                        arrayList11.add(ujcVar);
                        bm2.u(wagVar2, this.v, arrayList11, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) ukcVar.b());
                        ArrayList arrayList12 = this.t;
                        arrayList12.add(ujcVar);
                        bm2.u(wagVar2, this.v, arrayList12, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var20 = se8.WARN;
                        if (m23.a.compareTo(se8Var20) <= 0) {
                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) ukcVar.b());
                        }
                        ArrayList arrayList13 = this.t;
                        arrayList13.add(ujcVar);
                        bm2.u(wagVar2, this.v, arrayList13, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) ukcVar.b());
                        ArrayList arrayList14 = this.t;
                        arrayList14.add(ujcVar);
                        bm2.u(wagVar2, this.v, arrayList14, this.w, this.x, this.y, this.z, this.A, this.B);
                        return woiVar;
                    default:
                        qp3.c();
                        return null;
                }
                Log.d(strL2, str2);
                ArrayList arrayList15 = this.t;
                arrayList15.add(ujcVar);
                bm2.u(wagVar2, this.v, arrayList15, this.w, this.x, this.y, this.z, this.A, this.B);
                return woiVar;
        }
    }

    public /* synthetic */ ftg(ArrayList arrayList, wag wagVar, wag wagVar2, bm2 bm2Var, String str, boolean z, boolean z2, yh1 yh1Var, yh1 yh1Var2) {
        this.t = arrayList;
        this.u = wagVar;
        this.v = wagVar2;
        this.w = bm2Var;
        this.x = str;
        this.y = z;
        this.z = z2;
        this.A = yh1Var;
        this.B = yh1Var2;
    }
}
