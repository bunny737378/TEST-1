package defpackage;

import android.os.Handler;
import android.util.Log;
import com.amazon.device.iap.model.Product;
import com.amazon.device.iap.model.RequestId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class dtb implements etb {
    public final tx3 q;
    public final Handler t;
    public final LinkedHashMap u = new LinkedHashMap();
    public final LinkedHashMap v = new LinkedHashMap();

    public dtb(tx3 tx3Var, Handler handler) {
        this.q = tx3Var;
        this.t = handler;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x016b  */
    /* JADX WARN: Code duplicated, block: B:45:0x017b  */
    /* JADX WARN: Code duplicated, block: B:47:0x017f  */
    /* JADX WARN: Code duplicated, block: B:48:0x018a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0194  */
    /* JADX WARN: Code duplicated, block: B:51:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:54:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:55:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x01db  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:61:0x020d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0217  */
    /* JADX WARN: Code duplicated, block: B:64:0x022b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0235  */
    /* JADX WARN: Code duplicated, block: B:67:0x0249  */
    /* JADX WARN: Code duplicated, block: B:68:0x0254  */
    /* JADX WARN: Code duplicated, block: B:70:0x025e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0271  */
    /* JADX WARN: Code duplicated, block: B:73:0x027b  */
    /* JADX WARN: Code duplicated, block: B:74:0x028e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0298  */
    /* JADX WARN: Code duplicated, block: B:77:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:78:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:80:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:84:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:90:0x02f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x02e0 A[SYNTHETIC] */
    public static void a(LinkedHashMap linkedHashMap, String str, rn rnVar) {
        String strL;
        String str2;
        ArrayList arrayList;
        Iterator it;
        zn znVarB;
        ec ecVar;
        se8 se8Var;
        se8 se8Var2;
        se8 se8Var3;
        se8 se8Var4;
        se8 se8Var5;
        se8 se8Var6;
        se8 se8Var7;
        se8 se8Var8;
        se8 se8Var9;
        se8 se8Var10;
        qe8 qe8Var = qe8.DEBUG;
        wn wnVar = new wn(qe8Var, linkedHashMap, (byte) 4);
        int[] iArr = ye8.a;
        switch (iArr[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var11 = se8.DEBUG;
                if (m23.a.compareTo(se8Var11) <= 0) {
                    strL = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                    str2 = (String) wnVar.b();
                    Log.d(strL, str2);
                }
                if (linkedHashMap.isEmpty()) {
                    ecVar = new ec(qe8Var, (byte) 26);
                    switch (iArr[qe8Var.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                Collection collectionValues = linkedHashMap.values();
                arrayList = new ArrayList();
                it = collectionValues.iterator();
                while (it.hasNext()) {
                    znVarB = qag.b((Product) it.next(), str);
                    if (znVarB != null) {
                        arrayList.add(znVarB);
                    }
                }
                rnVar.j(arrayList);
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                if (linkedHashMap.isEmpty()) {
                    ecVar = new ec(qe8Var, (byte) 26);
                    switch (iArr[qe8Var.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                Collection collectionValues2 = linkedHashMap.values();
                arrayList = new ArrayList();
                it = collectionValues2.iterator();
                while (it.hasNext()) {
                    znVarB = qag.b((Product) it.next(), str);
                    if (znVarB != null) {
                        arrayList.add(znVarB);
                    }
                }
                rnVar.j(arrayList);
                break;
            case 3:
                se8 se8Var12 = se8.WARN;
                if (m23.a.compareTo(se8Var12) <= 0) {
                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) wnVar.b());
                }
                if (linkedHashMap.isEmpty()) {
                    ecVar = new ec(qe8Var, (byte) 26);
                    switch (iArr[qe8Var.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                Collection collectionValues3 = linkedHashMap.values();
                arrayList = new ArrayList();
                it = collectionValues3.iterator();
                while (it.hasNext()) {
                    znVarB = qag.b((Product) it.next(), str);
                    if (znVarB != null) {
                        arrayList.add(znVarB);
                    }
                }
                rnVar.j(arrayList);
                break;
            case 4:
                se8 se8Var13 = se8.INFO;
                if (m23.a.compareTo(se8Var13) <= 0) {
                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) wnVar.b());
                }
                if (linkedHashMap.isEmpty()) {
                    ecVar = new ec(qe8Var, (byte) 26);
                    switch (iArr[qe8Var.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                Collection collectionValues4 = linkedHashMap.values();
                arrayList = new ArrayList();
                it = collectionValues4.iterator();
                while (it.hasNext()) {
                    znVarB = qag.b((Product) it.next(), str);
                    if (znVarB != null) {
                        arrayList.add(znVarB);
                    }
                }
                rnVar.j(arrayList);
                break;
            case 5:
                se8 se8Var14 = se8.DEBUG;
                if (m23.a.compareTo(se8Var14) <= 0) {
                    strL = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                    str2 = (String) wnVar.b();
                    Log.d(strL, str2);
                }
                if (linkedHashMap.isEmpty()) {
                    ecVar = new ec(qe8Var, (byte) 26);
                    switch (iArr[qe8Var.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                Collection collectionValues5 = linkedHashMap.values();
                arrayList = new ArrayList();
                it = collectionValues5.iterator();
                while (it.hasNext()) {
                    znVarB = qag.b((Product) it.next(), str);
                    if (znVarB != null) {
                        arrayList.add(znVarB);
                    }
                }
                rnVar.j(arrayList);
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                if (linkedHashMap.isEmpty()) {
                    ecVar = new ec(qe8Var, (byte) 26);
                    switch (iArr[qe8Var.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                Collection collectionValues6 = linkedHashMap.values();
                arrayList = new ArrayList();
                it = collectionValues6.iterator();
                while (it.hasNext()) {
                    znVarB = qag.b((Product) it.next(), str);
                    if (znVarB != null) {
                        arrayList.add(znVarB);
                    }
                }
                rnVar.j(arrayList);
                break;
            case 7:
                se8 se8Var15 = se8.INFO;
                if (m23.a.compareTo(se8Var15) <= 0) {
                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) wnVar.b());
                }
                if (linkedHashMap.isEmpty()) {
                    ecVar = new ec(qe8Var, (byte) 26);
                    switch (iArr[qe8Var.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                Collection collectionValues7 = linkedHashMap.values();
                arrayList = new ArrayList();
                it = collectionValues7.iterator();
                while (it.hasNext()) {
                    znVarB = qag.b((Product) it.next(), str);
                    if (znVarB != null) {
                        arrayList.add(znVarB);
                    }
                }
                rnVar.j(arrayList);
                break;
            case 8:
                se8 se8Var16 = se8.DEBUG;
                if (m23.a.compareTo(se8Var16) <= 0) {
                    strL = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                    str2 = (String) wnVar.b();
                    Log.d(strL, str2);
                }
                if (linkedHashMap.isEmpty()) {
                    ecVar = new ec(qe8Var, (byte) 26);
                    switch (iArr[qe8Var.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                Collection collectionValues8 = linkedHashMap.values();
                arrayList = new ArrayList();
                it = collectionValues8.iterator();
                while (it.hasNext()) {
                    znVarB = qag.b((Product) it.next(), str);
                    if (znVarB != null) {
                        arrayList.add(znVarB);
                    }
                }
                rnVar.j(arrayList);
                break;
            case 9:
                se8 se8Var17 = se8.DEBUG;
                if (m23.a.compareTo(se8Var17) <= 0) {
                    strL = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                    str2 = (String) wnVar.b();
                    Log.d(strL, str2);
                }
                if (linkedHashMap.isEmpty()) {
                    ecVar = new ec(qe8Var, (byte) 26);
                    switch (iArr[qe8Var.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                Collection collectionValues9 = linkedHashMap.values();
                arrayList = new ArrayList();
                it = collectionValues9.iterator();
                while (it.hasNext()) {
                    znVarB = qag.b((Product) it.next(), str);
                    if (znVarB != null) {
                        arrayList.add(znVarB);
                    }
                }
                rnVar.j(arrayList);
                break;
            case 10:
                se8 se8Var18 = se8.WARN;
                if (m23.a.compareTo(se8Var18) <= 0) {
                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) wnVar.b());
                }
                if (linkedHashMap.isEmpty()) {
                    ecVar = new ec(qe8Var, (byte) 26);
                    switch (iArr[qe8Var.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                Collection collectionValues10 = linkedHashMap.values();
                arrayList = new ArrayList();
                it = collectionValues10.iterator();
                while (it.hasNext()) {
                    znVarB = qag.b((Product) it.next(), str);
                    if (znVarB != null) {
                        arrayList.add(znVarB);
                    }
                }
                rnVar.j(arrayList);
                break;
            case 11:
                se8 se8Var19 = se8.WARN;
                if (m23.a.compareTo(se8Var19) <= 0) {
                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) wnVar.b());
                }
                if (linkedHashMap.isEmpty()) {
                    ecVar = new ec(qe8Var, (byte) 26);
                    switch (iArr[qe8Var.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                Collection collectionValues11 = linkedHashMap.values();
                arrayList = new ArrayList();
                it = collectionValues11.iterator();
                while (it.hasNext()) {
                    znVarB = qag.b((Product) it.next(), str);
                    if (znVarB != null) {
                        arrayList.add(znVarB);
                    }
                }
                rnVar.j(arrayList);
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                if (linkedHashMap.isEmpty()) {
                    ecVar = new ec(qe8Var, (byte) 26);
                    switch (iArr[qe8Var.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                Collection collectionValues12 = linkedHashMap.values();
                arrayList = new ArrayList();
                it = collectionValues12.iterator();
                while (it.hasNext()) {
                    znVarB = qag.b((Product) it.next(), str);
                    if (znVarB != null) {
                        arrayList.add(znVarB);
                    }
                }
                rnVar.j(arrayList);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var20 = se8.WARN;
                if (m23.a.compareTo(se8Var20) <= 0) {
                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) wnVar.b());
                }
                if (linkedHashMap.isEmpty()) {
                    ecVar = new ec(qe8Var, (byte) 26);
                    switch (iArr[qe8Var.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                Collection collectionValues13 = linkedHashMap.values();
                arrayList = new ArrayList();
                it = collectionValues13.iterator();
                while (it.hasNext()) {
                    znVarB = qag.b((Product) it.next(), str);
                    if (znVarB != null) {
                        arrayList.add(znVarB);
                    }
                }
                rnVar.j(arrayList);
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                if (linkedHashMap.isEmpty()) {
                    ecVar = new ec(qe8Var, (byte) 26);
                    switch (iArr[qe8Var.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                Collection collectionValues14 = linkedHashMap.values();
                arrayList = new ArrayList();
                it = collectionValues14.iterator();
                while (it.hasNext()) {
                    znVarB = qag.b((Product) it.next(), str);
                    if (znVarB != null) {
                        arrayList.add(znVarB);
                    }
                }
                rnVar.j(arrayList);
                break;
            default:
                qp3.c();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0192  */
    /* JADX WARN: Code duplicated, block: B:49:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:54:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:65:0x017e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x01d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x01b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x019f A[SYNTHETIC] */
    @Override // defpackage.etb
    public final void b(Set set, String str, rn rnVar, rn rnVar2) {
        String strL;
        String str2;
        Map mapC0;
        RequestId requestIdA;
        ctb ctbVar;
        LinkedHashMap linkedHashMap;
        qe8 qe8Var = qe8.DEBUG;
        t54 t54Var = new t54(qe8Var, set, (byte) 1);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str2 = (String) t54Var.b();
                    Log.d(strL, str2);
                }
                synchronized (this) {
                    mapC0 = jk8.c0(this.v);
                }
                if (mapC0.keySet().containsAll(set)) {
                    requestIdA = this.q.a(set);
                    ctbVar = new ctb(ql2.y1(set), str, rnVar, rnVar2);
                    synchronized (this) {
                        this.u.put(requestIdA, ctbVar);
                        this.t.postDelayed(new btb(this, requestIdA, (byte) 0), 10000L);
                    }
                    return;
                }
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : mapC0.entrySet()) {
                    if (set.contains((String) entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                a(linkedHashMap, str, rnVar);
                return;
            case 2:
                Log.e("[Purchases] - ERROR", (String) t54Var.b());
                synchronized (this) {
                    mapC0 = jk8.c0(this.v);
                    if (mapC0.keySet().containsAll(set)) {
                        requestIdA = this.q.a(set);
                        ctbVar = new ctb(ql2.y1(set), str, rnVar, rnVar2);
                        synchronized (this) {
                            this.u.put(requestIdA, ctbVar);
                            this.t.postDelayed(new btb(this, requestIdA, (byte) 0), 10000L);
                            return;
                        }
                    }
                    linkedHashMap = new LinkedHashMap();
                    while (r8.hasNext()) {
                        if (set.contains((String) entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    a(linkedHashMap, str, rnVar);
                    return;
                }
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) t54Var.b());
                }
                synchronized (this) {
                    mapC0 = jk8.c0(this.v);
                    if (mapC0.keySet().containsAll(set)) {
                        requestIdA = this.q.a(set);
                        ctbVar = new ctb(ql2.y1(set), str, rnVar, rnVar2);
                        synchronized (this) {
                            this.u.put(requestIdA, ctbVar);
                            this.t.postDelayed(new btb(this, requestIdA, (byte) 0), 10000L);
                            return;
                        }
                    }
                    linkedHashMap = new LinkedHashMap();
                    while (r8.hasNext()) {
                        if (set.contains((String) entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    a(linkedHashMap, str, rnVar);
                    return;
                }
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) t54Var.b());
                }
                synchronized (this) {
                    mapC0 = jk8.c0(this.v);
                    if (mapC0.keySet().containsAll(set)) {
                        requestIdA = this.q.a(set);
                        ctbVar = new ctb(ql2.y1(set), str, rnVar, rnVar2);
                        synchronized (this) {
                            this.u.put(requestIdA, ctbVar);
                            this.t.postDelayed(new btb(this, requestIdA, (byte) 0), 10000L);
                            return;
                        }
                    }
                    linkedHashMap = new LinkedHashMap();
                    while (r8.hasNext()) {
                        if (set.contains((String) entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    a(linkedHashMap, str, rnVar);
                    return;
                }
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str2 = (String) t54Var.b();
                    Log.d(strL, str2);
                }
                synchronized (this) {
                    mapC0 = jk8.c0(this.v);
                    if (mapC0.keySet().containsAll(set)) {
                        requestIdA = this.q.a(set);
                        ctbVar = new ctb(ql2.y1(set), str, rnVar, rnVar2);
                        synchronized (this) {
                            this.u.put(requestIdA, ctbVar);
                            this.t.postDelayed(new btb(this, requestIdA, (byte) 0), 10000L);
                            return;
                        }
                    }
                    linkedHashMap = new LinkedHashMap();
                    while (r8.hasNext()) {
                        if (set.contains((String) entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    a(linkedHashMap, str, rnVar);
                    return;
                }
            case 6:
                Log.e("[Purchases] - ERROR", (String) t54Var.b());
                synchronized (this) {
                    mapC0 = jk8.c0(this.v);
                    if (mapC0.keySet().containsAll(set)) {
                        requestIdA = this.q.a(set);
                        ctbVar = new ctb(ql2.y1(set), str, rnVar, rnVar2);
                        synchronized (this) {
                            this.u.put(requestIdA, ctbVar);
                            this.t.postDelayed(new btb(this, requestIdA, (byte) 0), 10000L);
                            return;
                        }
                    }
                    linkedHashMap = new LinkedHashMap();
                    while (r8.hasNext()) {
                        if (set.contains((String) entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    a(linkedHashMap, str, rnVar);
                    return;
                }
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) t54Var.b());
                }
                synchronized (this) {
                    mapC0 = jk8.c0(this.v);
                    if (mapC0.keySet().containsAll(set)) {
                        requestIdA = this.q.a(set);
                        ctbVar = new ctb(ql2.y1(set), str, rnVar, rnVar2);
                        synchronized (this) {
                            this.u.put(requestIdA, ctbVar);
                            this.t.postDelayed(new btb(this, requestIdA, (byte) 0), 10000L);
                            return;
                        }
                    }
                    linkedHashMap = new LinkedHashMap();
                    while (r8.hasNext()) {
                        if (set.contains((String) entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    a(linkedHashMap, str, rnVar);
                    return;
                }
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str2 = (String) t54Var.b();
                    Log.d(strL, str2);
                }
                synchronized (this) {
                    mapC0 = jk8.c0(this.v);
                    if (mapC0.keySet().containsAll(set)) {
                        requestIdA = this.q.a(set);
                        ctbVar = new ctb(ql2.y1(set), str, rnVar, rnVar2);
                        synchronized (this) {
                            this.u.put(requestIdA, ctbVar);
                            this.t.postDelayed(new btb(this, requestIdA, (byte) 0), 10000L);
                            return;
                        }
                    }
                    linkedHashMap = new LinkedHashMap();
                    while (r8.hasNext()) {
                        if (set.contains((String) entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    a(linkedHashMap, str, rnVar);
                    return;
                }
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str2 = (String) t54Var.b();
                    Log.d(strL, str2);
                }
                synchronized (this) {
                    mapC0 = jk8.c0(this.v);
                    if (mapC0.keySet().containsAll(set)) {
                        requestIdA = this.q.a(set);
                        ctbVar = new ctb(ql2.y1(set), str, rnVar, rnVar2);
                        synchronized (this) {
                            this.u.put(requestIdA, ctbVar);
                            this.t.postDelayed(new btb(this, requestIdA, (byte) 0), 10000L);
                            return;
                        }
                    }
                    linkedHashMap = new LinkedHashMap();
                    while (r8.hasNext()) {
                        if (set.contains((String) entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    a(linkedHashMap, str, rnVar);
                    return;
                }
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) t54Var.b());
                }
                synchronized (this) {
                    mapC0 = jk8.c0(this.v);
                    if (mapC0.keySet().containsAll(set)) {
                        requestIdA = this.q.a(set);
                        ctbVar = new ctb(ql2.y1(set), str, rnVar, rnVar2);
                        synchronized (this) {
                            this.u.put(requestIdA, ctbVar);
                            this.t.postDelayed(new btb(this, requestIdA, (byte) 0), 10000L);
                            return;
                        }
                    }
                    linkedHashMap = new LinkedHashMap();
                    while (r8.hasNext()) {
                        if (set.contains((String) entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    a(linkedHashMap, str, rnVar);
                    return;
                }
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) t54Var.b());
                }
                synchronized (this) {
                    mapC0 = jk8.c0(this.v);
                    if (mapC0.keySet().containsAll(set)) {
                        requestIdA = this.q.a(set);
                        ctbVar = new ctb(ql2.y1(set), str, rnVar, rnVar2);
                        synchronized (this) {
                            this.u.put(requestIdA, ctbVar);
                            this.t.postDelayed(new btb(this, requestIdA, (byte) 0), 10000L);
                            return;
                        }
                    }
                    linkedHashMap = new LinkedHashMap();
                    while (r8.hasNext()) {
                        if (set.contains((String) entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    a(linkedHashMap, str, rnVar);
                    return;
                }
            case 12:
                Log.e("[Purchases] - ERROR", (String) t54Var.b());
                synchronized (this) {
                    mapC0 = jk8.c0(this.v);
                    if (mapC0.keySet().containsAll(set)) {
                        requestIdA = this.q.a(set);
                        ctbVar = new ctb(ql2.y1(set), str, rnVar, rnVar2);
                        synchronized (this) {
                            this.u.put(requestIdA, ctbVar);
                            this.t.postDelayed(new btb(this, requestIdA, (byte) 0), 10000L);
                            return;
                        }
                    }
                    linkedHashMap = new LinkedHashMap();
                    while (r8.hasNext()) {
                        if (set.contains((String) entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    a(linkedHashMap, str, rnVar);
                    return;
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) t54Var.b());
                }
                synchronized (this) {
                    mapC0 = jk8.c0(this.v);
                    if (mapC0.keySet().containsAll(set)) {
                        requestIdA = this.q.a(set);
                        ctbVar = new ctb(ql2.y1(set), str, rnVar, rnVar2);
                        synchronized (this) {
                            this.u.put(requestIdA, ctbVar);
                            this.t.postDelayed(new btb(this, requestIdA, (byte) 0), 10000L);
                            return;
                        }
                    }
                    linkedHashMap = new LinkedHashMap();
                    while (r8.hasNext()) {
                        if (set.contains((String) entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    a(linkedHashMap, str, rnVar);
                    return;
                }
            case 14:
                Log.e("[Purchases] - ERROR", (String) t54Var.b());
                synchronized (this) {
                    mapC0 = jk8.c0(this.v);
                    if (mapC0.keySet().containsAll(set)) {
                        requestIdA = this.q.a(set);
                        ctbVar = new ctb(ql2.y1(set), str, rnVar, rnVar2);
                        synchronized (this) {
                            this.u.put(requestIdA, ctbVar);
                            this.t.postDelayed(new btb(this, requestIdA, (byte) 0), 10000L);
                            return;
                        }
                    }
                    linkedHashMap = new LinkedHashMap();
                    while (r8.hasNext()) {
                        if (set.contains((String) entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    a(linkedHashMap, str, rnVar);
                    return;
                }
            default:
                qp3.c();
                return;
        }
    }
}
