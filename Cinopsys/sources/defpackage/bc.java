package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bc implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gc t;

    public /* synthetic */ bc(gc gcVar, byte b) {
        this.q = b;
        this.t = gcVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String strConcat;
        String strL;
        String str;
        byte b = this.q;
        woi woiVar = woi.a;
        gc gcVar = this.t;
        byte b2 = 0;
        switch (b) {
            case 0:
                xg1 xg1Var = (xg1) obj;
                xg1Var.getClass();
                String str2 = ((hc) gcVar.h).b;
                if (str2 == null) {
                    ds.i("Purchase token must be set");
                    return null;
                }
                v1 v1Var = new v1();
                v1Var.q = str2;
                xg1Var.a(v1Var, new cc(gcVar, b2));
                return woiVar;
            default:
                ih1 ih1Var = (ih1) obj;
                ih1Var.getClass();
                if (ih1Var.a != 8 || ((hc) gcVar.h).c != kob.RESTORE) {
                    strConcat = "Error acknowledging purchase - ".concat(ick.E0(ih1Var));
                    qe8 qe8Var = qe8.GOOGLE_ERROR;
                    fc fcVar = new fc(qe8Var, strConcat, (byte) 0);
                    switch (ye8.a[qe8Var.ordinal()]) {
                        case 1:
                            se8 se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                            }
                            ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                            return woiVar;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) fcVar.b());
                            ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                            return woiVar;
                        case 3:
                            se8 se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                            }
                            ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                            return woiVar;
                        case 4:
                            se8 se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                            }
                            ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                            return woiVar;
                        case 5:
                            se8 se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                            }
                            ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                            return woiVar;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) fcVar.b());
                            ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                            return woiVar;
                        case 7:
                            se8 se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                            }
                            ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                            return woiVar;
                        case 8:
                            se8 se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                            }
                            ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                            return woiVar;
                        case 9:
                            se8 se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                            }
                            ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                            return woiVar;
                        case 10:
                            se8 se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                            }
                            ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                            return woiVar;
                        case 11:
                            se8 se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                            }
                            ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                            return woiVar;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) fcVar.b());
                            ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                            return woiVar;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8 se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                            }
                            ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                            return woiVar;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) fcVar.b());
                            ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                            return woiVar;
                        default:
                            qp3.c();
                            break;
                    }
                    return null;
                }
                qe8 qe8Var2 = qe8.GOOGLE_WARNING;
                ec ecVar = new ec(qe8Var2, b2);
                switch (ye8.a[qe8Var2.ordinal()]) {
                    case 1:
                        se8 se8Var11 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var11) <= 0) {
                            strL = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        strConcat = "Couldn't acknowledge purchase after restoring it, this most likely means the subscription has expired already or the product has already been acknowledged.";
                        ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                        return woiVar;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        strConcat = "Couldn't acknowledge purchase after restoring it, this most likely means the subscription has expired already or the product has already been acknowledged.";
                        ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                        return woiVar;
                    case 3:
                        se8 se8Var12 = se8.WARN;
                        if (m23.a.compareTo(se8Var12) <= 0) {
                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        strConcat = "Couldn't acknowledge purchase after restoring it, this most likely means the subscription has expired already or the product has already been acknowledged.";
                        ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                        return woiVar;
                    case 4:
                        se8 se8Var13 = se8.INFO;
                        if (m23.a.compareTo(se8Var13) <= 0) {
                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        strConcat = "Couldn't acknowledge purchase after restoring it, this most likely means the subscription has expired already or the product has already been acknowledged.";
                        ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                        return woiVar;
                    case 5:
                        se8 se8Var14 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var14) <= 0) {
                            strL = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        strConcat = "Couldn't acknowledge purchase after restoring it, this most likely means the subscription has expired already or the product has already been acknowledged.";
                        ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                        return woiVar;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        strConcat = "Couldn't acknowledge purchase after restoring it, this most likely means the subscription has expired already or the product has already been acknowledged.";
                        ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                        return woiVar;
                    case 7:
                        se8 se8Var15 = se8.INFO;
                        if (m23.a.compareTo(se8Var15) <= 0) {
                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        strConcat = "Couldn't acknowledge purchase after restoring it, this most likely means the subscription has expired already or the product has already been acknowledged.";
                        ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                        return woiVar;
                    case 8:
                        se8 se8Var16 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var16) <= 0) {
                            strL = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        strConcat = "Couldn't acknowledge purchase after restoring it, this most likely means the subscription has expired already or the product has already been acknowledged.";
                        ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                        return woiVar;
                    case 9:
                        se8 se8Var17 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var17) <= 0) {
                            strL = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        strConcat = "Couldn't acknowledge purchase after restoring it, this most likely means the subscription has expired already or the product has already been acknowledged.";
                        ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                        return woiVar;
                    case 10:
                        se8 se8Var18 = se8.WARN;
                        if (m23.a.compareTo(se8Var18) <= 0) {
                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        strConcat = "Couldn't acknowledge purchase after restoring it, this most likely means the subscription has expired already or the product has already been acknowledged.";
                        ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                        return woiVar;
                    case 11:
                        se8 se8Var19 = se8.WARN;
                        if (m23.a.compareTo(se8Var19) <= 0) {
                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        strConcat = "Couldn't acknowledge purchase after restoring it, this most likely means the subscription has expired already or the product has already been acknowledged.";
                        ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                        return woiVar;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        strConcat = "Couldn't acknowledge purchase after restoring it, this most likely means the subscription has expired already or the product has already been acknowledged.";
                        ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                        return woiVar;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var20 = se8.WARN;
                        if (m23.a.compareTo(se8Var20) <= 0) {
                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        strConcat = "Couldn't acknowledge purchase after restoring it, this most likely means the subscription has expired already or the product has already been acknowledged.";
                        ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                        return woiVar;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        strConcat = "Couldn't acknowledge purchase after restoring it, this most likely means the subscription has expired already or the product has already been acknowledged.";
                        ((ta1) gcVar.i).j(bv3.i(ih1Var.a, strConcat));
                        return woiVar;
                    default:
                        qp3.c();
                        return null;
                }
        }
    }
}
