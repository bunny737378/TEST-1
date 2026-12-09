package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.amazon.device.iap.model.FulfillmentResult;
import com.amazon.device.iap.model.ProductType;
import com.amazon.device.iap.model.Receipt;
import com.amazon.device.iap.model.UserData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class vn extends vg1 implements etb, gjc, kjc, jui {
    public final clc A;
    public final etb B;
    public final gjc C;
    public final kjc D;
    public final jui E;
    public final ConcurrentLinkedQueue F;
    public final fn v;
    public final oj8 w;
    public final boolean x;
    public final Handler y;
    public final m64 z;

    public vn(Context context, u54 u54Var, boolean z, Handler handler, gy0 gy0Var, zkc zkcVar, m64 m64Var) {
        fn fnVar = new fn(gy0Var);
        oj8 oj8Var = new oj8(u54Var);
        tx3 tx3Var = new tx3();
        dtb dtbVar = new dtb(tx3Var, handler);
        zic zicVar = new zic(tx3Var, context);
        jjc jjcVar = new jjc(tx3Var);
        iui iuiVar = new iui(tx3Var, handler);
        super(zkcVar);
        this.v = fnVar;
        this.w = oj8Var;
        this.x = z;
        this.y = handler;
        this.z = m64Var;
        this.A = tx3Var;
        this.B = dtbVar;
        this.C = zicVar;
        this.D = jjcVar;
        this.E = iuiVar;
        this.F = new ConcurrentLinkedQueue();
    }

    public static final void C(vn vnVar, Set set, gt5 gt5Var, gt5 gt5Var2, UserData userData) {
        userData.getClass();
        Date date = new Date();
        etb etbVar = vnVar.B;
        String marketplace = userData.getMarketplace();
        marketplace.getClass();
        etbVar.b(set, marketplace, new rn(vnVar, date, set, gt5Var, (byte) 0), new rn(vnVar, date, set, gt5Var2, (byte) 1));
    }

    public static final woi D(vn vnVar, Date date, boolean z, gt5 gt5Var, gt5 gt5Var2, List list, UserData userData) {
        List list2;
        list.getClass();
        userData.getClass();
        vnVar.H(true, date, list);
        if (z) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Receipt receipt = (Receipt) obj;
                if (receipt.getCancelDate() == null || receipt.getCancelDate().compareTo(new Date()) > 0) {
                    arrayList.add(obj);
                }
            }
            list2 = arrayList;
        } else {
            list2 = list;
        }
        boolean zIsEmpty = list2.isEmpty();
        woi woiVar = woi.a;
        if (zIsEmpty) {
            gt5Var.j(np4.q);
            return woiVar;
        }
        String userId = userData.getUserId();
        userId.getClass();
        vnVar.w(userId, list2, new gn(vnVar, gt5Var2, list2, userData, gt5Var));
        return woiVar;
    }

    public static Map F(List list, Map map, UserData userData) {
        String strL;
        String str;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Receipt receipt = (Receipt) it.next();
            String str2 = (String) map.get(receipt.getReceiptId());
            k3b k3bVar = null;
            if (str2 == null) {
                qe8 qe8Var = qe8.AMAZON_ERROR;
                ec ecVar = new ec(qe8Var, (byte) 3);
                switch (ye8.a[qe8Var.ordinal()]) {
                    case 1:
                        se8 se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        break;
                    case 3:
                        se8 se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        break;
                    case 4:
                        se8 se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        break;
                    case 5:
                        se8 se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        break;
                    case 7:
                        se8 se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        break;
                    case 8:
                        se8 se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        break;
                    case 9:
                        se8 se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        break;
                    case 10:
                        se8 se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        break;
                    case 11:
                        se8 se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        break;
                    default:
                        qp3.c();
                        return null;
                }
            } else {
                wag wagVarA = yag.a(receipt, str2, null, hjc.UNSPECIFIED_STATE, userData);
                String receiptId = receipt.getReceiptId();
                receiptId.getClass();
                k3bVar = new k3b(ual.b0(receiptId), wagVarA);
            }
            if (k3bVar != null) {
                arrayList.add(k3bVar);
            }
        }
        return jk8.b0(arrayList);
    }

    public static final void t(vn vnVar, wag wagVar, ujc ujcVar) {
        if (ujcVar != null) {
            ayc.w(ujcVar);
            return;
        }
        ((tx3) vnVar.A).d(wagVar.w, FulfillmentResult.FULFILLED);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:47:0x01c8 A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x01ce A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x01db A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x01e5 A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0200 A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x020d A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0217 A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0232 A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x023c A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0257 A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0261 A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0279 A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0283 A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x029b A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x02a5 A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x02c0 A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x02cd A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x02d7 A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x02ef A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x02f9 A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0313 A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x031d A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0337 A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0343 A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x034d A[Catch: all -> 0x03a0, TryCatch #0 {, blocks: (B:45:0x01b9, B:46:0x01c5, B:47:0x01c8, B:48:0x01cd, B:49:0x01ce, B:84:0x0366, B:50:0x01db, B:52:0x01e5, B:53:0x0200, B:54:0x020d, B:56:0x0217, B:57:0x0232, B:59:0x023c, B:60:0x0257, B:62:0x0261, B:83:0x0363, B:63:0x0279, B:65:0x0283, B:66:0x029b, B:68:0x02a5, B:69:0x02c0, B:70:0x02cd, B:72:0x02d7, B:73:0x02ef, B:75:0x02f9, B:76:0x0313, B:78:0x031d, B:79:0x0337, B:80:0x0343, B:82:0x034d), top: B:92:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x03a2 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x01b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x01e5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x0217, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x023c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x0261, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x0283, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x02a5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x02d7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x02f9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x031d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:82:0x034d, please report this as an issue */
    public static final void x(LinkedHashMap linkedHashMap, Receipt receipt, m1d m1dVar, vn vnVar, gn gnVar, LinkedHashMap linkedHashMap2, JSONObject jSONObject) throws JSONException {
        String strL;
        String str;
        int i;
        oj8 oj8Var;
        wn wnVar;
        se8 se8Var;
        String str2;
        String str3;
        se8 se8Var2;
        se8 se8Var3;
        se8 se8Var4;
        se8 se8Var5;
        se8 se8Var6;
        se8 se8Var7;
        se8 se8Var8;
        se8 se8Var9;
        se8 se8Var10;
        jSONObject.getClass();
        qe8 qe8Var = qe8.DEBUG;
        zh zhVar = new zh(qe8Var, jSONObject, (byte) 1);
        int[] iArr = ye8.a;
        switch (iArr[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var11 = se8.DEBUG;
                if (m23.a.compareTo(se8Var11) <= 0) {
                    strL = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                    str = (String) zhVar.b();
                    Log.d(strL, str);
                }
                String receiptId = receipt.getReceiptId();
                Object obj = jSONObject.get("termSku");
                obj.getClass();
                linkedHashMap.put(receiptId, (String) obj);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    oj8Var = vnVar.w;
                    synchronized (oj8Var) {
                        wnVar = new wn(qe8Var, linkedHashMap, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject2 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("receiptsToSkus", jSONObject2);
                                u54 u54Var = (u54) oj8Var.t;
                                String str4 = (String) ((cvg) oj8Var.u).getValue();
                                String string = jSONObject3.toString();
                                string.getClass();
                                u54Var.u(str4, string);
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject4 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject5 = new JSONObject();
                                jSONObject5.put("receiptsToSkus", jSONObject4);
                                u54 u54Var2 = (u54) oj8Var.t;
                                String str5 = (String) ((cvg) oj8Var.u).getValue();
                                String string2 = jSONObject5.toString();
                                string2.getClass();
                                u54Var2.u(str5, string2);
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject6 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject7 = new JSONObject();
                                jSONObject7.put("receiptsToSkus", jSONObject6);
                                u54 u54Var3 = (u54) oj8Var.t;
                                String str6 = (String) ((cvg) oj8Var.u).getValue();
                                String string3 = jSONObject7.toString();
                                string3.getClass();
                                u54Var3.u(str6, string3);
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject8 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject9 = new JSONObject();
                                jSONObject9.put("receiptsToSkus", jSONObject8);
                                u54 u54Var4 = (u54) oj8Var.t;
                                String str7 = (String) ((cvg) oj8Var.u).getValue();
                                String string4 = jSONObject9.toString();
                                string4.getClass();
                                u54Var4.u(str7, string4);
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject10 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11 = new JSONObject();
                                jSONObject11.put("receiptsToSkus", jSONObject10);
                                u54 u54Var5 = (u54) oj8Var.t;
                                String str8 = (String) ((cvg) oj8Var.u).getValue();
                                String string5 = jSONObject11.toString();
                                string5.getClass();
                                u54Var5.u(str8, string5);
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject12 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject13 = new JSONObject();
                                jSONObject13.put("receiptsToSkus", jSONObject12);
                                u54 u54Var6 = (u54) oj8Var.t;
                                String str9 = (String) ((cvg) oj8Var.u).getValue();
                                String string6 = jSONObject13.toString();
                                string6.getClass();
                                u54Var6.u(str9, string6);
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject14 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject15 = new JSONObject();
                                jSONObject15.put("receiptsToSkus", jSONObject14);
                                u54 u54Var7 = (u54) oj8Var.t;
                                String str10 = (String) ((cvg) oj8Var.u).getValue();
                                String string7 = jSONObject15.toString();
                                string7.getClass();
                                u54Var7.u(str10, string7);
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject16 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject17 = new JSONObject();
                                jSONObject17.put("receiptsToSkus", jSONObject16);
                                u54 u54Var8 = (u54) oj8Var.t;
                                String str11 = (String) ((cvg) oj8Var.u).getValue();
                                String string8 = jSONObject17.toString();
                                string8.getClass();
                                u54Var8.u(str11, string8);
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject18 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject19 = new JSONObject();
                                jSONObject19.put("receiptsToSkus", jSONObject18);
                                u54 u54Var9 = (u54) oj8Var.t;
                                String str12 = (String) ((cvg) oj8Var.u).getValue();
                                String string9 = jSONObject19.toString();
                                string9.getClass();
                                u54Var9.u(str12, string9);
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111 = new JSONObject();
                                jSONObject111.put("receiptsToSkus", jSONObject110);
                                u54 u54Var10 = (u54) oj8Var.t;
                                String str13 = (String) ((cvg) oj8Var.u).getValue();
                                String string10 = jSONObject111.toString();
                                string10.getClass();
                                u54Var10.u(str13, string10);
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject113 = new JSONObject();
                                jSONObject113.put("receiptsToSkus", jSONObject112);
                                u54 u54Var11 = (u54) oj8Var.t;
                                String str14 = (String) ((cvg) oj8Var.u).getValue();
                                String string11 = jSONObject113.toString();
                                string11.getClass();
                                u54Var11.u(str14, string11);
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject115 = new JSONObject();
                                jSONObject115.put("receiptsToSkus", jSONObject114);
                                u54 u54Var12 = (u54) oj8Var.t;
                                String str15 = (String) ((cvg) oj8Var.u).getValue();
                                String string12 = jSONObject115.toString();
                                string12.getClass();
                                u54Var12.u(str15, string12);
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject117 = new JSONObject();
                                jSONObject117.put("receiptsToSkus", jSONObject116);
                                u54 u54Var13 = (u54) oj8Var.t;
                                String str16 = (String) ((cvg) oj8Var.u).getValue();
                                String string13 = jSONObject117.toString();
                                string13.getClass();
                                u54Var13.u(str16, string13);
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject119 = new JSONObject();
                                jSONObject119.put("receiptsToSkus", jSONObject118);
                                u54 u54Var14 = (u54) oj8Var.t;
                                String str17 = (String) ((cvg) oj8Var.u).getValue();
                                String string14 = jSONObject119.toString();
                                string14.getClass();
                                u54Var14.u(str17, string14);
                                break;
                            default:
                                throw new wv2();
                        }
                    }
                    gnVar.p(linkedHashMap, linkedHashMap2);
                    return;
                }
                return;
            case 2:
                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                String receiptId2 = receipt.getReceiptId();
                Object obj2 = jSONObject.get("termSku");
                obj2.getClass();
                linkedHashMap.put(receiptId2, (String) obj2);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    oj8Var = vnVar.w;
                    synchronized (oj8Var) {
                        wnVar = new wn(qe8Var, linkedHashMap, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject1110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111 = new JSONObject();
                                jSONObject1111.put("receiptsToSkus", jSONObject1110);
                                u54 u54Var15 = (u54) oj8Var.t;
                                String str18 = (String) ((cvg) oj8Var.u).getValue();
                                String string15 = jSONObject1111.toString();
                                string15.getClass();
                                u54Var15.u(str18, string15);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject1112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1113 = new JSONObject();
                                jSONObject1113.put("receiptsToSkus", jSONObject1112);
                                u54 u54Var16 = (u54) oj8Var.t;
                                String str19 = (String) ((cvg) oj8Var.u).getValue();
                                String string16 = jSONObject1113.toString();
                                string16.getClass();
                                u54Var16.u(str19, string16);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1115 = new JSONObject();
                                jSONObject1115.put("receiptsToSkus", jSONObject1114);
                                u54 u54Var17 = (u54) oj8Var.t;
                                String str110 = (String) ((cvg) oj8Var.u).getValue();
                                String string17 = jSONObject1115.toString();
                                string17.getClass();
                                u54Var17.u(str110, string17);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1117 = new JSONObject();
                                jSONObject1117.put("receiptsToSkus", jSONObject1116);
                                u54 u54Var18 = (u54) oj8Var.t;
                                String str111 = (String) ((cvg) oj8Var.u).getValue();
                                String string18 = jSONObject1117.toString();
                                string18.getClass();
                                u54Var18.u(str111, string18);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject1118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1119 = new JSONObject();
                                jSONObject1119.put("receiptsToSkus", jSONObject1118);
                                u54 u54Var19 = (u54) oj8Var.t;
                                String str112 = (String) ((cvg) oj8Var.u).getValue();
                                String string19 = jSONObject1119.toString();
                                string19.getClass();
                                u54Var19.u(str112, string19);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject11110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111 = new JSONObject();
                                jSONObject11111.put("receiptsToSkus", jSONObject11110);
                                u54 u54Var110 = (u54) oj8Var.t;
                                String str113 = (String) ((cvg) oj8Var.u).getValue();
                                String string110 = jSONObject11111.toString();
                                string110.getClass();
                                u54Var110.u(str113, string110);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11113 = new JSONObject();
                                jSONObject11113.put("receiptsToSkus", jSONObject11112);
                                u54 u54Var111 = (u54) oj8Var.t;
                                String str114 = (String) ((cvg) oj8Var.u).getValue();
                                String string111 = jSONObject11113.toString();
                                string111.getClass();
                                u54Var111.u(str114, string111);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject11114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11115 = new JSONObject();
                                jSONObject11115.put("receiptsToSkus", jSONObject11114);
                                u54 u54Var112 = (u54) oj8Var.t;
                                String str115 = (String) ((cvg) oj8Var.u).getValue();
                                String string112 = jSONObject11115.toString();
                                string112.getClass();
                                u54Var112.u(str115, string112);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject11116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11117 = new JSONObject();
                                jSONObject11117.put("receiptsToSkus", jSONObject11116);
                                u54 u54Var113 = (u54) oj8Var.t;
                                String str116 = (String) ((cvg) oj8Var.u).getValue();
                                String string113 = jSONObject11117.toString();
                                string113.getClass();
                                u54Var113.u(str116, string113);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11119 = new JSONObject();
                                jSONObject11119.put("receiptsToSkus", jSONObject11118);
                                u54 u54Var114 = (u54) oj8Var.t;
                                String str117 = (String) ((cvg) oj8Var.u).getValue();
                                String string114 = jSONObject11119.toString();
                                string114.getClass();
                                u54Var114.u(str117, string114);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111 = new JSONObject();
                                jSONObject111111.put("receiptsToSkus", jSONObject111110);
                                u54 u54Var115 = (u54) oj8Var.t;
                                String str118 = (String) ((cvg) oj8Var.u).getValue();
                                String string115 = jSONObject111111.toString();
                                string115.getClass();
                                u54Var115.u(str118, string115);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111113 = new JSONObject();
                                jSONObject111113.put("receiptsToSkus", jSONObject111112);
                                u54 u54Var116 = (u54) oj8Var.t;
                                String str119 = (String) ((cvg) oj8Var.u).getValue();
                                String string116 = jSONObject111113.toString();
                                string116.getClass();
                                u54Var116.u(str119, string116);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111115 = new JSONObject();
                                jSONObject111115.put("receiptsToSkus", jSONObject111114);
                                u54 u54Var117 = (u54) oj8Var.t;
                                String str1110 = (String) ((cvg) oj8Var.u).getValue();
                                String string117 = jSONObject111115.toString();
                                string117.getClass();
                                u54Var117.u(str1110, string117);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111117 = new JSONObject();
                                jSONObject111117.put("receiptsToSkus", jSONObject111116);
                                u54 u54Var118 = (u54) oj8Var.t;
                                String str1111 = (String) ((cvg) oj8Var.u).getValue();
                                String string118 = jSONObject111117.toString();
                                string118.getClass();
                                u54Var118.u(str1111, string118);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            default:
                                throw new wv2();
                        }
                    }
                }
                return;
            case 3:
                se8 se8Var12 = se8.WARN;
                if (m23.a.compareTo(se8Var12) <= 0) {
                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                String receiptId3 = receipt.getReceiptId();
                Object obj3 = jSONObject.get("termSku");
                obj3.getClass();
                linkedHashMap.put(receiptId3, (String) obj3);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    oj8Var = vnVar.w;
                    synchronized (oj8Var) {
                        wnVar = new wn(qe8Var, linkedHashMap, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111119 = new JSONObject();
                                jSONObject111119.put("receiptsToSkus", jSONObject111118);
                                u54 u54Var119 = (u54) oj8Var.t;
                                String str1112 = (String) ((cvg) oj8Var.u).getValue();
                                String string119 = jSONObject111119.toString();
                                string119.getClass();
                                u54Var119.u(str1112, string119);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject1111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111 = new JSONObject();
                                jSONObject1111111.put("receiptsToSkus", jSONObject1111110);
                                u54 u54Var1110 = (u54) oj8Var.t;
                                String str1113 = (String) ((cvg) oj8Var.u).getValue();
                                String string1110 = jSONObject1111111.toString();
                                string1110.getClass();
                                u54Var1110.u(str1113, string1110);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111113 = new JSONObject();
                                jSONObject1111113.put("receiptsToSkus", jSONObject1111112);
                                u54 u54Var1111 = (u54) oj8Var.t;
                                String str1114 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111 = jSONObject1111113.toString();
                                string1111.getClass();
                                u54Var1111.u(str1114, string1111);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111115 = new JSONObject();
                                jSONObject1111115.put("receiptsToSkus", jSONObject1111114);
                                u54 u54Var1112 = (u54) oj8Var.t;
                                String str1115 = (String) ((cvg) oj8Var.u).getValue();
                                String string1112 = jSONObject1111115.toString();
                                string1112.getClass();
                                u54Var1112.u(str1115, string1112);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject1111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111117 = new JSONObject();
                                jSONObject1111117.put("receiptsToSkus", jSONObject1111116);
                                u54 u54Var1113 = (u54) oj8Var.t;
                                String str1116 = (String) ((cvg) oj8Var.u).getValue();
                                String string1113 = jSONObject1111117.toString();
                                string1113.getClass();
                                u54Var1113.u(str1116, string1113);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject1111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111119 = new JSONObject();
                                jSONObject1111119.put("receiptsToSkus", jSONObject1111118);
                                u54 u54Var1114 = (u54) oj8Var.t;
                                String str1117 = (String) ((cvg) oj8Var.u).getValue();
                                String string1114 = jSONObject1111119.toString();
                                string1114.getClass();
                                u54Var1114.u(str1117, string1114);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111 = new JSONObject();
                                jSONObject11111111.put("receiptsToSkus", jSONObject11111110);
                                u54 u54Var1115 = (u54) oj8Var.t;
                                String str1118 = (String) ((cvg) oj8Var.u).getValue();
                                String string1115 = jSONObject11111111.toString();
                                string1115.getClass();
                                u54Var1115.u(str1118, string1115);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject11111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111113 = new JSONObject();
                                jSONObject11111113.put("receiptsToSkus", jSONObject11111112);
                                u54 u54Var1116 = (u54) oj8Var.t;
                                String str1119 = (String) ((cvg) oj8Var.u).getValue();
                                String string1116 = jSONObject11111113.toString();
                                string1116.getClass();
                                u54Var1116.u(str1119, string1116);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject11111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111115 = new JSONObject();
                                jSONObject11111115.put("receiptsToSkus", jSONObject11111114);
                                u54 u54Var1117 = (u54) oj8Var.t;
                                String str11110 = (String) ((cvg) oj8Var.u).getValue();
                                String string1117 = jSONObject11111115.toString();
                                string1117.getClass();
                                u54Var1117.u(str11110, string1117);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111117 = new JSONObject();
                                jSONObject11111117.put("receiptsToSkus", jSONObject11111116);
                                u54 u54Var1118 = (u54) oj8Var.t;
                                String str11111 = (String) ((cvg) oj8Var.u).getValue();
                                String string1118 = jSONObject11111117.toString();
                                string1118.getClass();
                                u54Var1118.u(str11111, string1118);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111119 = new JSONObject();
                                jSONObject11111119.put("receiptsToSkus", jSONObject11111118);
                                u54 u54Var1119 = (u54) oj8Var.t;
                                String str11112 = (String) ((cvg) oj8Var.u).getValue();
                                String string1119 = jSONObject11111119.toString();
                                string1119.getClass();
                                u54Var1119.u(str11112, string1119);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111 = new JSONObject();
                                jSONObject111111111.put("receiptsToSkus", jSONObject111111110);
                                u54 u54Var11110 = (u54) oj8Var.t;
                                String str11113 = (String) ((cvg) oj8Var.u).getValue();
                                String string11110 = jSONObject111111111.toString();
                                string11110.getClass();
                                u54Var11110.u(str11113, string11110);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111113 = new JSONObject();
                                jSONObject111111113.put("receiptsToSkus", jSONObject111111112);
                                u54 u54Var11111 = (u54) oj8Var.t;
                                String str11114 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111 = jSONObject111111113.toString();
                                string11111.getClass();
                                u54Var11111.u(str11114, string11111);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111115 = new JSONObject();
                                jSONObject111111115.put("receiptsToSkus", jSONObject111111114);
                                u54 u54Var11112 = (u54) oj8Var.t;
                                String str11115 = (String) ((cvg) oj8Var.u).getValue();
                                String string11112 = jSONObject111111115.toString();
                                string11112.getClass();
                                u54Var11112.u(str11115, string11112);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            default:
                                throw new wv2();
                        }
                    }
                }
                return;
            case 4:
                se8 se8Var13 = se8.INFO;
                if (m23.a.compareTo(se8Var13) <= 0) {
                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                String receiptId4 = receipt.getReceiptId();
                Object obj4 = jSONObject.get("termSku");
                obj4.getClass();
                linkedHashMap.put(receiptId4, (String) obj4);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    oj8Var = vnVar.w;
                    synchronized (oj8Var) {
                        wnVar = new wn(qe8Var, linkedHashMap, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111117 = new JSONObject();
                                jSONObject111111117.put("receiptsToSkus", jSONObject111111116);
                                u54 u54Var11113 = (u54) oj8Var.t;
                                String str11116 = (String) ((cvg) oj8Var.u).getValue();
                                String string11113 = jSONObject111111117.toString();
                                string11113.getClass();
                                u54Var11113.u(str11116, string11113);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111119 = new JSONObject();
                                jSONObject111111119.put("receiptsToSkus", jSONObject111111118);
                                u54 u54Var11114 = (u54) oj8Var.t;
                                String str11117 = (String) ((cvg) oj8Var.u).getValue();
                                String string11114 = jSONObject111111119.toString();
                                string11114.getClass();
                                u54Var11114.u(str11117, string11114);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111 = new JSONObject();
                                jSONObject1111111111.put("receiptsToSkus", jSONObject1111111110);
                                u54 u54Var11115 = (u54) oj8Var.t;
                                String str11118 = (String) ((cvg) oj8Var.u).getValue();
                                String string11115 = jSONObject1111111111.toString();
                                string11115.getClass();
                                u54Var11115.u(str11118, string11115);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111113 = new JSONObject();
                                jSONObject1111111113.put("receiptsToSkus", jSONObject1111111112);
                                u54 u54Var11116 = (u54) oj8Var.t;
                                String str11119 = (String) ((cvg) oj8Var.u).getValue();
                                String string11116 = jSONObject1111111113.toString();
                                string11116.getClass();
                                u54Var11116.u(str11119, string11116);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject1111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111115 = new JSONObject();
                                jSONObject1111111115.put("receiptsToSkus", jSONObject1111111114);
                                u54 u54Var11117 = (u54) oj8Var.t;
                                String str111110 = (String) ((cvg) oj8Var.u).getValue();
                                String string11117 = jSONObject1111111115.toString();
                                string11117.getClass();
                                u54Var11117.u(str111110, string11117);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject1111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111117 = new JSONObject();
                                jSONObject1111111117.put("receiptsToSkus", jSONObject1111111116);
                                u54 u54Var11118 = (u54) oj8Var.t;
                                String str111111 = (String) ((cvg) oj8Var.u).getValue();
                                String string11118 = jSONObject1111111117.toString();
                                string11118.getClass();
                                u54Var11118.u(str111111, string11118);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111119 = new JSONObject();
                                jSONObject1111111119.put("receiptsToSkus", jSONObject1111111118);
                                u54 u54Var11119 = (u54) oj8Var.t;
                                String str111112 = (String) ((cvg) oj8Var.u).getValue();
                                String string11119 = jSONObject1111111119.toString();
                                string11119.getClass();
                                u54Var11119.u(str111112, string11119);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject11111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111 = new JSONObject();
                                jSONObject11111111111.put("receiptsToSkus", jSONObject11111111110);
                                u54 u54Var111110 = (u54) oj8Var.t;
                                String str111113 = (String) ((cvg) oj8Var.u).getValue();
                                String string111110 = jSONObject11111111111.toString();
                                string111110.getClass();
                                u54Var111110.u(str111113, string111110);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject11111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111113 = new JSONObject();
                                jSONObject11111111113.put("receiptsToSkus", jSONObject11111111112);
                                u54 u54Var111111 = (u54) oj8Var.t;
                                String str111114 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111 = jSONObject11111111113.toString();
                                string111111.getClass();
                                u54Var111111.u(str111114, string111111);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111115 = new JSONObject();
                                jSONObject11111111115.put("receiptsToSkus", jSONObject11111111114);
                                u54 u54Var111112 = (u54) oj8Var.t;
                                String str111115 = (String) ((cvg) oj8Var.u).getValue();
                                String string111112 = jSONObject11111111115.toString();
                                string111112.getClass();
                                u54Var111112.u(str111115, string111112);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111117 = new JSONObject();
                                jSONObject11111111117.put("receiptsToSkus", jSONObject11111111116);
                                u54 u54Var111113 = (u54) oj8Var.t;
                                String str111116 = (String) ((cvg) oj8Var.u).getValue();
                                String string111113 = jSONObject11111111117.toString();
                                string111113.getClass();
                                u54Var111113.u(str111116, string111113);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject11111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111119 = new JSONObject();
                                jSONObject11111111119.put("receiptsToSkus", jSONObject11111111118);
                                u54 u54Var111114 = (u54) oj8Var.t;
                                String str111117 = (String) ((cvg) oj8Var.u).getValue();
                                String string111114 = jSONObject11111111119.toString();
                                string111114.getClass();
                                u54Var111114.u(str111117, string111114);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111 = new JSONObject();
                                jSONObject111111111111.put("receiptsToSkus", jSONObject111111111110);
                                u54 u54Var111115 = (u54) oj8Var.t;
                                String str111118 = (String) ((cvg) oj8Var.u).getValue();
                                String string111115 = jSONObject111111111111.toString();
                                string111115.getClass();
                                u54Var111115.u(str111118, string111115);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111113 = new JSONObject();
                                jSONObject111111111113.put("receiptsToSkus", jSONObject111111111112);
                                u54 u54Var111116 = (u54) oj8Var.t;
                                String str111119 = (String) ((cvg) oj8Var.u).getValue();
                                String string111116 = jSONObject111111111113.toString();
                                string111116.getClass();
                                u54Var111116.u(str111119, string111116);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            default:
                                throw new wv2();
                        }
                    }
                }
                return;
            case 5:
                se8 se8Var14 = se8.DEBUG;
                if (m23.a.compareTo(se8Var14) <= 0) {
                    strL = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                    str = (String) zhVar.b();
                    Log.d(strL, str);
                }
                String receiptId5 = receipt.getReceiptId();
                Object obj5 = jSONObject.get("termSku");
                obj5.getClass();
                linkedHashMap.put(receiptId5, (String) obj5);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    oj8Var = vnVar.w;
                    synchronized (oj8Var) {
                        wnVar = new wn(qe8Var, linkedHashMap, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111115 = new JSONObject();
                                jSONObject111111111115.put("receiptsToSkus", jSONObject111111111114);
                                u54 u54Var111117 = (u54) oj8Var.t;
                                String str1111110 = (String) ((cvg) oj8Var.u).getValue();
                                String string111117 = jSONObject111111111115.toString();
                                string111117.getClass();
                                u54Var111117.u(str1111110, string111117);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111117 = new JSONObject();
                                jSONObject111111111117.put("receiptsToSkus", jSONObject111111111116);
                                u54 u54Var111118 = (u54) oj8Var.t;
                                String str1111111 = (String) ((cvg) oj8Var.u).getValue();
                                String string111118 = jSONObject111111111117.toString();
                                string111118.getClass();
                                u54Var111118.u(str1111111, string111118);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111119 = new JSONObject();
                                jSONObject111111111119.put("receiptsToSkus", jSONObject111111111118);
                                u54 u54Var111119 = (u54) oj8Var.t;
                                String str1111112 = (String) ((cvg) oj8Var.u).getValue();
                                String string111119 = jSONObject111111111119.toString();
                                string111119.getClass();
                                u54Var111119.u(str1111112, string111119);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111 = new JSONObject();
                                jSONObject1111111111111.put("receiptsToSkus", jSONObject1111111111110);
                                u54 u54Var1111110 = (u54) oj8Var.t;
                                String str1111113 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111110 = jSONObject1111111111111.toString();
                                string1111110.getClass();
                                u54Var1111110.u(str1111113, string1111110);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject1111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111113 = new JSONObject();
                                jSONObject1111111111113.put("receiptsToSkus", jSONObject1111111111112);
                                u54 u54Var1111111 = (u54) oj8Var.t;
                                String str1111114 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111 = jSONObject1111111111113.toString();
                                string1111111.getClass();
                                u54Var1111111.u(str1111114, string1111111);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject1111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111115 = new JSONObject();
                                jSONObject1111111111115.put("receiptsToSkus", jSONObject1111111111114);
                                u54 u54Var1111112 = (u54) oj8Var.t;
                                String str1111115 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111112 = jSONObject1111111111115.toString();
                                string1111112.getClass();
                                u54Var1111112.u(str1111115, string1111112);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111117 = new JSONObject();
                                jSONObject1111111111117.put("receiptsToSkus", jSONObject1111111111116);
                                u54 u54Var1111113 = (u54) oj8Var.t;
                                String str1111116 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111113 = jSONObject1111111111117.toString();
                                string1111113.getClass();
                                u54Var1111113.u(str1111116, string1111113);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject1111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111119 = new JSONObject();
                                jSONObject1111111111119.put("receiptsToSkus", jSONObject1111111111118);
                                u54 u54Var1111114 = (u54) oj8Var.t;
                                String str1111117 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111114 = jSONObject1111111111119.toString();
                                string1111114.getClass();
                                u54Var1111114.u(str1111117, string1111114);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject11111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111 = new JSONObject();
                                jSONObject11111111111111.put("receiptsToSkus", jSONObject11111111111110);
                                u54 u54Var1111115 = (u54) oj8Var.t;
                                String str1111118 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111115 = jSONObject11111111111111.toString();
                                string1111115.getClass();
                                u54Var1111115.u(str1111118, string1111115);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111113 = new JSONObject();
                                jSONObject11111111111113.put("receiptsToSkus", jSONObject11111111111112);
                                u54 u54Var1111116 = (u54) oj8Var.t;
                                String str1111119 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111116 = jSONObject11111111111113.toString();
                                string1111116.getClass();
                                u54Var1111116.u(str1111119, string1111116);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111115 = new JSONObject();
                                jSONObject11111111111115.put("receiptsToSkus", jSONObject11111111111114);
                                u54 u54Var1111117 = (u54) oj8Var.t;
                                String str11111110 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111117 = jSONObject11111111111115.toString();
                                string1111117.getClass();
                                u54Var1111117.u(str11111110, string1111117);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject11111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111117 = new JSONObject();
                                jSONObject11111111111117.put("receiptsToSkus", jSONObject11111111111116);
                                u54 u54Var1111118 = (u54) oj8Var.t;
                                String str11111111 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111118 = jSONObject11111111111117.toString();
                                string1111118.getClass();
                                u54Var1111118.u(str11111111, string1111118);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111119 = new JSONObject();
                                jSONObject11111111111119.put("receiptsToSkus", jSONObject11111111111118);
                                u54 u54Var1111119 = (u54) oj8Var.t;
                                String str11111112 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111119 = jSONObject11111111111119.toString();
                                string1111119.getClass();
                                u54Var1111119.u(str11111112, string1111119);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111 = new JSONObject();
                                jSONObject111111111111111.put("receiptsToSkus", jSONObject111111111111110);
                                u54 u54Var11111110 = (u54) oj8Var.t;
                                String str11111113 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111110 = jSONObject111111111111111.toString();
                                string11111110.getClass();
                                u54Var11111110.u(str11111113, string11111110);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            default:
                                throw new wv2();
                        }
                    }
                }
                return;
            case 6:
                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                String receiptId6 = receipt.getReceiptId();
                Object obj6 = jSONObject.get("termSku");
                obj6.getClass();
                linkedHashMap.put(receiptId6, (String) obj6);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    oj8Var = vnVar.w;
                    synchronized (oj8Var) {
                        wnVar = new wn(qe8Var, linkedHashMap, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111113 = new JSONObject();
                                jSONObject111111111111113.put("receiptsToSkus", jSONObject111111111111112);
                                u54 u54Var11111111 = (u54) oj8Var.t;
                                String str11111114 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111 = jSONObject111111111111113.toString();
                                string11111111.getClass();
                                u54Var11111111.u(str11111114, string11111111);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111115 = new JSONObject();
                                jSONObject111111111111115.put("receiptsToSkus", jSONObject111111111111114);
                                u54 u54Var11111112 = (u54) oj8Var.t;
                                String str11111115 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111112 = jSONObject111111111111115.toString();
                                string11111112.getClass();
                                u54Var11111112.u(str11111115, string11111112);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111117 = new JSONObject();
                                jSONObject111111111111117.put("receiptsToSkus", jSONObject111111111111116);
                                u54 u54Var11111113 = (u54) oj8Var.t;
                                String str11111116 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111113 = jSONObject111111111111117.toString();
                                string11111113.getClass();
                                u54Var11111113.u(str11111116, string11111113);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111119 = new JSONObject();
                                jSONObject111111111111119.put("receiptsToSkus", jSONObject111111111111118);
                                u54 u54Var11111114 = (u54) oj8Var.t;
                                String str11111117 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111114 = jSONObject111111111111119.toString();
                                string11111114.getClass();
                                u54Var11111114.u(str11111117, string11111114);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject1111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111 = new JSONObject();
                                jSONObject1111111111111111.put("receiptsToSkus", jSONObject1111111111111110);
                                u54 u54Var11111115 = (u54) oj8Var.t;
                                String str11111118 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111115 = jSONObject1111111111111111.toString();
                                string11111115.getClass();
                                u54Var11111115.u(str11111118, string11111115);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject1111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111113 = new JSONObject();
                                jSONObject1111111111111113.put("receiptsToSkus", jSONObject1111111111111112);
                                u54 u54Var11111116 = (u54) oj8Var.t;
                                String str11111119 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111116 = jSONObject1111111111111113.toString();
                                string11111116.getClass();
                                u54Var11111116.u(str11111119, string11111116);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111115 = new JSONObject();
                                jSONObject1111111111111115.put("receiptsToSkus", jSONObject1111111111111114);
                                u54 u54Var11111117 = (u54) oj8Var.t;
                                String str111111110 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111117 = jSONObject1111111111111115.toString();
                                string11111117.getClass();
                                u54Var11111117.u(str111111110, string11111117);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject1111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111117 = new JSONObject();
                                jSONObject1111111111111117.put("receiptsToSkus", jSONObject1111111111111116);
                                u54 u54Var11111118 = (u54) oj8Var.t;
                                String str111111111 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111118 = jSONObject1111111111111117.toString();
                                string11111118.getClass();
                                u54Var11111118.u(str111111111, string11111118);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject1111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111119 = new JSONObject();
                                jSONObject1111111111111119.put("receiptsToSkus", jSONObject1111111111111118);
                                u54 u54Var11111119 = (u54) oj8Var.t;
                                String str111111112 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111119 = jSONObject1111111111111119.toString();
                                string11111119.getClass();
                                u54Var11111119.u(str111111112, string11111119);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111 = new JSONObject();
                                jSONObject11111111111111111.put("receiptsToSkus", jSONObject11111111111111110);
                                u54 u54Var111111110 = (u54) oj8Var.t;
                                String str111111113 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111110 = jSONObject11111111111111111.toString();
                                string111111110.getClass();
                                u54Var111111110.u(str111111113, string111111110);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111113 = new JSONObject();
                                jSONObject11111111111111113.put("receiptsToSkus", jSONObject11111111111111112);
                                u54 u54Var111111111 = (u54) oj8Var.t;
                                String str111111114 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111 = jSONObject11111111111111113.toString();
                                string111111111.getClass();
                                u54Var111111111.u(str111111114, string111111111);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject11111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111115 = new JSONObject();
                                jSONObject11111111111111115.put("receiptsToSkus", jSONObject11111111111111114);
                                u54 u54Var111111112 = (u54) oj8Var.t;
                                String str111111115 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111112 = jSONObject11111111111111115.toString();
                                string111111112.getClass();
                                u54Var111111112.u(str111111115, string111111112);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111117 = new JSONObject();
                                jSONObject11111111111111117.put("receiptsToSkus", jSONObject11111111111111116);
                                u54 u54Var111111113 = (u54) oj8Var.t;
                                String str111111116 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111113 = jSONObject11111111111111117.toString();
                                string111111113.getClass();
                                u54Var111111113.u(str111111116, string111111113);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject11111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111119 = new JSONObject();
                                jSONObject11111111111111119.put("receiptsToSkus", jSONObject11111111111111118);
                                u54 u54Var111111114 = (u54) oj8Var.t;
                                String str111111117 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111114 = jSONObject11111111111111119.toString();
                                string111111114.getClass();
                                u54Var111111114.u(str111111117, string111111114);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            default:
                                throw new wv2();
                        }
                    }
                }
                return;
            case 7:
                se8 se8Var15 = se8.INFO;
                if (m23.a.compareTo(se8Var15) <= 0) {
                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                String receiptId7 = receipt.getReceiptId();
                Object obj7 = jSONObject.get("termSku");
                obj7.getClass();
                linkedHashMap.put(receiptId7, (String) obj7);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    oj8Var = vnVar.w;
                    synchronized (oj8Var) {
                        wnVar = new wn(qe8Var, linkedHashMap, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111 = new JSONObject();
                                jSONObject111111111111111111.put("receiptsToSkus", jSONObject111111111111111110);
                                u54 u54Var111111115 = (u54) oj8Var.t;
                                String str111111118 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111115 = jSONObject111111111111111111.toString();
                                string111111115.getClass();
                                u54Var111111115.u(str111111118, string111111115);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111113 = new JSONObject();
                                jSONObject111111111111111113.put("receiptsToSkus", jSONObject111111111111111112);
                                u54 u54Var111111116 = (u54) oj8Var.t;
                                String str111111119 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111116 = jSONObject111111111111111113.toString();
                                string111111116.getClass();
                                u54Var111111116.u(str111111119, string111111116);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111115 = new JSONObject();
                                jSONObject111111111111111115.put("receiptsToSkus", jSONObject111111111111111114);
                                u54 u54Var111111117 = (u54) oj8Var.t;
                                String str1111111110 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111117 = jSONObject111111111111111115.toString();
                                string111111117.getClass();
                                u54Var111111117.u(str1111111110, string111111117);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111117 = new JSONObject();
                                jSONObject111111111111111117.put("receiptsToSkus", jSONObject111111111111111116);
                                u54 u54Var111111118 = (u54) oj8Var.t;
                                String str1111111111 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111118 = jSONObject111111111111111117.toString();
                                string111111118.getClass();
                                u54Var111111118.u(str1111111111, string111111118);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111119 = new JSONObject();
                                jSONObject111111111111111119.put("receiptsToSkus", jSONObject111111111111111118);
                                u54 u54Var111111119 = (u54) oj8Var.t;
                                String str1111111112 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111119 = jSONObject111111111111111119.toString();
                                string111111119.getClass();
                                u54Var111111119.u(str1111111112, string111111119);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject1111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111 = new JSONObject();
                                jSONObject1111111111111111111.put("receiptsToSkus", jSONObject1111111111111111110);
                                u54 u54Var1111111110 = (u54) oj8Var.t;
                                String str1111111113 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111110 = jSONObject1111111111111111111.toString();
                                string1111111110.getClass();
                                u54Var1111111110.u(str1111111113, string1111111110);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111113 = new JSONObject();
                                jSONObject1111111111111111113.put("receiptsToSkus", jSONObject1111111111111111112);
                                u54 u54Var1111111111 = (u54) oj8Var.t;
                                String str1111111114 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111 = jSONObject1111111111111111113.toString();
                                string1111111111.getClass();
                                u54Var1111111111.u(str1111111114, string1111111111);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject1111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111115 = new JSONObject();
                                jSONObject1111111111111111115.put("receiptsToSkus", jSONObject1111111111111111114);
                                u54 u54Var1111111112 = (u54) oj8Var.t;
                                String str1111111115 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111112 = jSONObject1111111111111111115.toString();
                                string1111111112.getClass();
                                u54Var1111111112.u(str1111111115, string1111111112);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject1111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111117 = new JSONObject();
                                jSONObject1111111111111111117.put("receiptsToSkus", jSONObject1111111111111111116);
                                u54 u54Var1111111113 = (u54) oj8Var.t;
                                String str1111111116 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111113 = jSONObject1111111111111111117.toString();
                                string1111111113.getClass();
                                u54Var1111111113.u(str1111111116, string1111111113);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111119 = new JSONObject();
                                jSONObject1111111111111111119.put("receiptsToSkus", jSONObject1111111111111111118);
                                u54 u54Var1111111114 = (u54) oj8Var.t;
                                String str1111111117 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111114 = jSONObject1111111111111111119.toString();
                                string1111111114.getClass();
                                u54Var1111111114.u(str1111111117, string1111111114);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111 = new JSONObject();
                                jSONObject11111111111111111111.put("receiptsToSkus", jSONObject11111111111111111110);
                                u54 u54Var1111111115 = (u54) oj8Var.t;
                                String str1111111118 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111115 = jSONObject11111111111111111111.toString();
                                string1111111115.getClass();
                                u54Var1111111115.u(str1111111118, string1111111115);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject11111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111113 = new JSONObject();
                                jSONObject11111111111111111113.put("receiptsToSkus", jSONObject11111111111111111112);
                                u54 u54Var1111111116 = (u54) oj8Var.t;
                                String str1111111119 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111116 = jSONObject11111111111111111113.toString();
                                string1111111116.getClass();
                                u54Var1111111116.u(str1111111119, string1111111116);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111115 = new JSONObject();
                                jSONObject11111111111111111115.put("receiptsToSkus", jSONObject11111111111111111114);
                                u54 u54Var1111111117 = (u54) oj8Var.t;
                                String str11111111110 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111117 = jSONObject11111111111111111115.toString();
                                string1111111117.getClass();
                                u54Var1111111117.u(str11111111110, string1111111117);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject11111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111117 = new JSONObject();
                                jSONObject11111111111111111117.put("receiptsToSkus", jSONObject11111111111111111116);
                                u54 u54Var1111111118 = (u54) oj8Var.t;
                                String str11111111111 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111118 = jSONObject11111111111111111117.toString();
                                string1111111118.getClass();
                                u54Var1111111118.u(str11111111111, string1111111118);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            default:
                                throw new wv2();
                        }
                    }
                }
                return;
            case 8:
                se8 se8Var16 = se8.DEBUG;
                if (m23.a.compareTo(se8Var16) <= 0) {
                    strL = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                    str = (String) zhVar.b();
                    Log.d(strL, str);
                }
                String receiptId8 = receipt.getReceiptId();
                Object obj8 = jSONObject.get("termSku");
                obj8.getClass();
                linkedHashMap.put(receiptId8, (String) obj8);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    oj8Var = vnVar.w;
                    synchronized (oj8Var) {
                        wnVar = new wn(qe8Var, linkedHashMap, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject11111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111119 = new JSONObject();
                                jSONObject11111111111111111119.put("receiptsToSkus", jSONObject11111111111111111118);
                                u54 u54Var1111111119 = (u54) oj8Var.t;
                                String str11111111112 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111119 = jSONObject11111111111111111119.toString();
                                string1111111119.getClass();
                                u54Var1111111119.u(str11111111112, string1111111119);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111 = new JSONObject();
                                jSONObject111111111111111111111.put("receiptsToSkus", jSONObject111111111111111111110);
                                u54 u54Var11111111110 = (u54) oj8Var.t;
                                String str11111111113 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111110 = jSONObject111111111111111111111.toString();
                                string11111111110.getClass();
                                u54Var11111111110.u(str11111111113, string11111111110);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111113 = new JSONObject();
                                jSONObject111111111111111111113.put("receiptsToSkus", jSONObject111111111111111111112);
                                u54 u54Var11111111111 = (u54) oj8Var.t;
                                String str11111111114 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111 = jSONObject111111111111111111113.toString();
                                string11111111111.getClass();
                                u54Var11111111111.u(str11111111114, string11111111111);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111115 = new JSONObject();
                                jSONObject111111111111111111115.put("receiptsToSkus", jSONObject111111111111111111114);
                                u54 u54Var11111111112 = (u54) oj8Var.t;
                                String str11111111115 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111112 = jSONObject111111111111111111115.toString();
                                string11111111112.getClass();
                                u54Var11111111112.u(str11111111115, string11111111112);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111117 = new JSONObject();
                                jSONObject111111111111111111117.put("receiptsToSkus", jSONObject111111111111111111116);
                                u54 u54Var11111111113 = (u54) oj8Var.t;
                                String str11111111116 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111113 = jSONObject111111111111111111117.toString();
                                string11111111113.getClass();
                                u54Var11111111113.u(str11111111116, string11111111113);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111119 = new JSONObject();
                                jSONObject111111111111111111119.put("receiptsToSkus", jSONObject111111111111111111118);
                                u54 u54Var11111111114 = (u54) oj8Var.t;
                                String str11111111117 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111114 = jSONObject111111111111111111119.toString();
                                string11111111114.getClass();
                                u54Var11111111114.u(str11111111117, string11111111114);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111 = new JSONObject();
                                jSONObject1111111111111111111111.put("receiptsToSkus", jSONObject1111111111111111111110);
                                u54 u54Var11111111115 = (u54) oj8Var.t;
                                String str11111111118 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111115 = jSONObject1111111111111111111111.toString();
                                string11111111115.getClass();
                                u54Var11111111115.u(str11111111118, string11111111115);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject1111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111113 = new JSONObject();
                                jSONObject1111111111111111111113.put("receiptsToSkus", jSONObject1111111111111111111112);
                                u54 u54Var11111111116 = (u54) oj8Var.t;
                                String str11111111119 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111116 = jSONObject1111111111111111111113.toString();
                                string11111111116.getClass();
                                u54Var11111111116.u(str11111111119, string11111111116);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject1111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111115 = new JSONObject();
                                jSONObject1111111111111111111115.put("receiptsToSkus", jSONObject1111111111111111111114);
                                u54 u54Var11111111117 = (u54) oj8Var.t;
                                String str111111111110 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111117 = jSONObject1111111111111111111115.toString();
                                string11111111117.getClass();
                                u54Var11111111117.u(str111111111110, string11111111117);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111117 = new JSONObject();
                                jSONObject1111111111111111111117.put("receiptsToSkus", jSONObject1111111111111111111116);
                                u54 u54Var11111111118 = (u54) oj8Var.t;
                                String str111111111111 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111118 = jSONObject1111111111111111111117.toString();
                                string11111111118.getClass();
                                u54Var11111111118.u(str111111111111, string11111111118);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111119 = new JSONObject();
                                jSONObject1111111111111111111119.put("receiptsToSkus", jSONObject1111111111111111111118);
                                u54 u54Var11111111119 = (u54) oj8Var.t;
                                String str111111111112 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111119 = jSONObject1111111111111111111119.toString();
                                string11111111119.getClass();
                                u54Var11111111119.u(str111111111112, string11111111119);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject11111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111 = new JSONObject();
                                jSONObject11111111111111111111111.put("receiptsToSkus", jSONObject11111111111111111111110);
                                u54 u54Var111111111110 = (u54) oj8Var.t;
                                String str111111111113 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111110 = jSONObject11111111111111111111111.toString();
                                string111111111110.getClass();
                                u54Var111111111110.u(str111111111113, string111111111110);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111113 = new JSONObject();
                                jSONObject11111111111111111111113.put("receiptsToSkus", jSONObject11111111111111111111112);
                                u54 u54Var111111111111 = (u54) oj8Var.t;
                                String str111111111114 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111 = jSONObject11111111111111111111113.toString();
                                string111111111111.getClass();
                                u54Var111111111111.u(str111111111114, string111111111111);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject11111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111115 = new JSONObject();
                                jSONObject11111111111111111111115.put("receiptsToSkus", jSONObject11111111111111111111114);
                                u54 u54Var111111111112 = (u54) oj8Var.t;
                                String str111111111115 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111112 = jSONObject11111111111111111111115.toString();
                                string111111111112.getClass();
                                u54Var111111111112.u(str111111111115, string111111111112);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            default:
                                throw new wv2();
                        }
                    }
                }
                return;
            case 9:
                se8 se8Var17 = se8.DEBUG;
                if (m23.a.compareTo(se8Var17) <= 0) {
                    strL = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                    str = (String) zhVar.b();
                    Log.d(strL, str);
                }
                String receiptId9 = receipt.getReceiptId();
                Object obj9 = jSONObject.get("termSku");
                obj9.getClass();
                linkedHashMap.put(receiptId9, (String) obj9);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    oj8Var = vnVar.w;
                    synchronized (oj8Var) {
                        wnVar = new wn(qe8Var, linkedHashMap, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject11111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111117 = new JSONObject();
                                jSONObject11111111111111111111117.put("receiptsToSkus", jSONObject11111111111111111111116);
                                u54 u54Var111111111113 = (u54) oj8Var.t;
                                String str111111111116 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111113 = jSONObject11111111111111111111117.toString();
                                string111111111113.getClass();
                                u54Var111111111113.u(str111111111116, string111111111113);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject11111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111119 = new JSONObject();
                                jSONObject11111111111111111111119.put("receiptsToSkus", jSONObject11111111111111111111118);
                                u54 u54Var111111111114 = (u54) oj8Var.t;
                                String str111111111117 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111114 = jSONObject11111111111111111111119.toString();
                                string111111111114.getClass();
                                u54Var111111111114.u(str111111111117, string111111111114);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111 = new JSONObject();
                                jSONObject111111111111111111111111.put("receiptsToSkus", jSONObject111111111111111111111110);
                                u54 u54Var111111111115 = (u54) oj8Var.t;
                                String str111111111118 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111115 = jSONObject111111111111111111111111.toString();
                                string111111111115.getClass();
                                u54Var111111111115.u(str111111111118, string111111111115);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111113 = new JSONObject();
                                jSONObject111111111111111111111113.put("receiptsToSkus", jSONObject111111111111111111111112);
                                u54 u54Var111111111116 = (u54) oj8Var.t;
                                String str111111111119 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111116 = jSONObject111111111111111111111113.toString();
                                string111111111116.getClass();
                                u54Var111111111116.u(str111111111119, string111111111116);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111115 = new JSONObject();
                                jSONObject111111111111111111111115.put("receiptsToSkus", jSONObject111111111111111111111114);
                                u54 u54Var111111111117 = (u54) oj8Var.t;
                                String str1111111111110 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111117 = jSONObject111111111111111111111115.toString();
                                string111111111117.getClass();
                                u54Var111111111117.u(str1111111111110, string111111111117);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject111111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111117 = new JSONObject();
                                jSONObject111111111111111111111117.put("receiptsToSkus", jSONObject111111111111111111111116);
                                u54 u54Var111111111118 = (u54) oj8Var.t;
                                String str1111111111111 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111118 = jSONObject111111111111111111111117.toString();
                                string111111111118.getClass();
                                u54Var111111111118.u(str1111111111111, string111111111118);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111119 = new JSONObject();
                                jSONObject111111111111111111111119.put("receiptsToSkus", jSONObject111111111111111111111118);
                                u54 u54Var111111111119 = (u54) oj8Var.t;
                                String str1111111111112 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111119 = jSONObject111111111111111111111119.toString();
                                string111111111119.getClass();
                                u54Var111111111119.u(str1111111111112, string111111111119);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject1111111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111 = new JSONObject();
                                jSONObject1111111111111111111111111.put("receiptsToSkus", jSONObject1111111111111111111111110);
                                u54 u54Var1111111111110 = (u54) oj8Var.t;
                                String str1111111111113 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111110 = jSONObject1111111111111111111111111.toString();
                                string1111111111110.getClass();
                                u54Var1111111111110.u(str1111111111113, string1111111111110);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject1111111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111113 = new JSONObject();
                                jSONObject1111111111111111111111113.put("receiptsToSkus", jSONObject1111111111111111111111112);
                                u54 u54Var1111111111111 = (u54) oj8Var.t;
                                String str1111111111114 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111 = jSONObject1111111111111111111111113.toString();
                                string1111111111111.getClass();
                                u54Var1111111111111.u(str1111111111114, string1111111111111);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111115 = new JSONObject();
                                jSONObject1111111111111111111111115.put("receiptsToSkus", jSONObject1111111111111111111111114);
                                u54 u54Var1111111111112 = (u54) oj8Var.t;
                                String str1111111111115 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111112 = jSONObject1111111111111111111111115.toString();
                                string1111111111112.getClass();
                                u54Var1111111111112.u(str1111111111115, string1111111111112);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111117 = new JSONObject();
                                jSONObject1111111111111111111111117.put("receiptsToSkus", jSONObject1111111111111111111111116);
                                u54 u54Var1111111111113 = (u54) oj8Var.t;
                                String str1111111111116 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111113 = jSONObject1111111111111111111111117.toString();
                                string1111111111113.getClass();
                                u54Var1111111111113.u(str1111111111116, string1111111111113);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject1111111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111119 = new JSONObject();
                                jSONObject1111111111111111111111119.put("receiptsToSkus", jSONObject1111111111111111111111118);
                                u54 u54Var1111111111114 = (u54) oj8Var.t;
                                String str1111111111117 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111114 = jSONObject1111111111111111111111119.toString();
                                string1111111111114.getClass();
                                u54Var1111111111114.u(str1111111111117, string1111111111114);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111 = new JSONObject();
                                jSONObject11111111111111111111111111.put("receiptsToSkus", jSONObject11111111111111111111111110);
                                u54 u54Var1111111111115 = (u54) oj8Var.t;
                                String str1111111111118 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111115 = jSONObject11111111111111111111111111.toString();
                                string1111111111115.getClass();
                                u54Var1111111111115.u(str1111111111118, string1111111111115);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject11111111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111113 = new JSONObject();
                                jSONObject11111111111111111111111113.put("receiptsToSkus", jSONObject11111111111111111111111112);
                                u54 u54Var1111111111116 = (u54) oj8Var.t;
                                String str1111111111119 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111116 = jSONObject11111111111111111111111113.toString();
                                string1111111111116.getClass();
                                u54Var1111111111116.u(str1111111111119, string1111111111116);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            default:
                                throw new wv2();
                        }
                    }
                }
                return;
            case 10:
                se8 se8Var18 = se8.WARN;
                if (m23.a.compareTo(se8Var18) <= 0) {
                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                String receiptId10 = receipt.getReceiptId();
                Object obj10 = jSONObject.get("termSku");
                obj10.getClass();
                linkedHashMap.put(receiptId10, (String) obj10);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    oj8Var = vnVar.w;
                    synchronized (oj8Var) {
                        wnVar = new wn(qe8Var, linkedHashMap, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject11111111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111115 = new JSONObject();
                                jSONObject11111111111111111111111115.put("receiptsToSkus", jSONObject11111111111111111111111114);
                                u54 u54Var1111111111117 = (u54) oj8Var.t;
                                String str11111111111110 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111117 = jSONObject11111111111111111111111115.toString();
                                string1111111111117.getClass();
                                u54Var1111111111117.u(str11111111111110, string1111111111117);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject11111111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111117 = new JSONObject();
                                jSONObject11111111111111111111111117.put("receiptsToSkus", jSONObject11111111111111111111111116);
                                u54 u54Var1111111111118 = (u54) oj8Var.t;
                                String str11111111111111 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111118 = jSONObject11111111111111111111111117.toString();
                                string1111111111118.getClass();
                                u54Var1111111111118.u(str11111111111111, string1111111111118);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111119 = new JSONObject();
                                jSONObject11111111111111111111111119.put("receiptsToSkus", jSONObject11111111111111111111111118);
                                u54 u54Var1111111111119 = (u54) oj8Var.t;
                                String str11111111111112 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111119 = jSONObject11111111111111111111111119.toString();
                                string1111111111119.getClass();
                                u54Var1111111111119.u(str11111111111112, string1111111111119);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111 = new JSONObject();
                                jSONObject111111111111111111111111111.put("receiptsToSkus", jSONObject111111111111111111111111110);
                                u54 u54Var11111111111110 = (u54) oj8Var.t;
                                String str11111111111113 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111110 = jSONObject111111111111111111111111111.toString();
                                string11111111111110.getClass();
                                u54Var11111111111110.u(str11111111111113, string11111111111110);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111111111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111113 = new JSONObject();
                                jSONObject111111111111111111111111113.put("receiptsToSkus", jSONObject111111111111111111111111112);
                                u54 u54Var11111111111111 = (u54) oj8Var.t;
                                String str11111111111114 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111111 = jSONObject111111111111111111111111113.toString();
                                string11111111111111.getClass();
                                u54Var11111111111111.u(str11111111111114, string11111111111111);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject111111111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111115 = new JSONObject();
                                jSONObject111111111111111111111111115.put("receiptsToSkus", jSONObject111111111111111111111111114);
                                u54 u54Var11111111111112 = (u54) oj8Var.t;
                                String str11111111111115 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111112 = jSONObject111111111111111111111111115.toString();
                                string11111111111112.getClass();
                                u54Var11111111111112.u(str11111111111115, string11111111111112);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111117 = new JSONObject();
                                jSONObject111111111111111111111111117.put("receiptsToSkus", jSONObject111111111111111111111111116);
                                u54 u54Var11111111111113 = (u54) oj8Var.t;
                                String str11111111111116 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111113 = jSONObject111111111111111111111111117.toString();
                                string11111111111113.getClass();
                                u54Var11111111111113.u(str11111111111116, string11111111111113);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111111111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111119 = new JSONObject();
                                jSONObject111111111111111111111111119.put("receiptsToSkus", jSONObject111111111111111111111111118);
                                u54 u54Var11111111111114 = (u54) oj8Var.t;
                                String str11111111111117 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111114 = jSONObject111111111111111111111111119.toString();
                                string11111111111114.getClass();
                                u54Var11111111111114.u(str11111111111117, string11111111111114);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject1111111111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111111 = new JSONObject();
                                jSONObject1111111111111111111111111111.put("receiptsToSkus", jSONObject1111111111111111111111111110);
                                u54 u54Var11111111111115 = (u54) oj8Var.t;
                                String str11111111111118 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111115 = jSONObject1111111111111111111111111111.toString();
                                string11111111111115.getClass();
                                u54Var11111111111115.u(str11111111111118, string11111111111115);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111113 = new JSONObject();
                                jSONObject1111111111111111111111111113.put("receiptsToSkus", jSONObject1111111111111111111111111112);
                                u54 u54Var11111111111116 = (u54) oj8Var.t;
                                String str11111111111119 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111116 = jSONObject1111111111111111111111111113.toString();
                                string11111111111116.getClass();
                                u54Var11111111111116.u(str11111111111119, string11111111111116);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111115 = new JSONObject();
                                jSONObject1111111111111111111111111115.put("receiptsToSkus", jSONObject1111111111111111111111111114);
                                u54 u54Var11111111111117 = (u54) oj8Var.t;
                                String str111111111111110 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111117 = jSONObject1111111111111111111111111115.toString();
                                string11111111111117.getClass();
                                u54Var11111111111117.u(str111111111111110, string11111111111117);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject1111111111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111117 = new JSONObject();
                                jSONObject1111111111111111111111111117.put("receiptsToSkus", jSONObject1111111111111111111111111116);
                                u54 u54Var11111111111118 = (u54) oj8Var.t;
                                String str111111111111111 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111118 = jSONObject1111111111111111111111111117.toString();
                                string11111111111118.getClass();
                                u54Var11111111111118.u(str111111111111111, string11111111111118);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111119 = new JSONObject();
                                jSONObject1111111111111111111111111119.put("receiptsToSkus", jSONObject1111111111111111111111111118);
                                u54 u54Var11111111111119 = (u54) oj8Var.t;
                                String str111111111111112 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111119 = jSONObject1111111111111111111111111119.toString();
                                string11111111111119.getClass();
                                u54Var11111111111119.u(str111111111111112, string11111111111119);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject11111111111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111111 = new JSONObject();
                                jSONObject11111111111111111111111111111.put("receiptsToSkus", jSONObject11111111111111111111111111110);
                                u54 u54Var111111111111110 = (u54) oj8Var.t;
                                String str111111111111113 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111110 = jSONObject11111111111111111111111111111.toString();
                                string111111111111110.getClass();
                                u54Var111111111111110.u(str111111111111113, string111111111111110);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            default:
                                throw new wv2();
                        }
                    }
                }
                return;
            case 11:
                se8 se8Var19 = se8.WARN;
                if (m23.a.compareTo(se8Var19) <= 0) {
                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                String receiptId11 = receipt.getReceiptId();
                Object obj11 = jSONObject.get("termSku");
                obj11.getClass();
                linkedHashMap.put(receiptId11, (String) obj11);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    oj8Var = vnVar.w;
                    synchronized (oj8Var) {
                        wnVar = new wn(qe8Var, linkedHashMap, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject11111111111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111113 = new JSONObject();
                                jSONObject11111111111111111111111111113.put("receiptsToSkus", jSONObject11111111111111111111111111112);
                                u54 u54Var111111111111111 = (u54) oj8Var.t;
                                String str111111111111114 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111111 = jSONObject11111111111111111111111111113.toString();
                                string111111111111111.getClass();
                                u54Var111111111111111.u(str111111111111114, string111111111111111);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject11111111111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111115 = new JSONObject();
                                jSONObject11111111111111111111111111115.put("receiptsToSkus", jSONObject11111111111111111111111111114);
                                u54 u54Var111111111111112 = (u54) oj8Var.t;
                                String str111111111111115 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111112 = jSONObject11111111111111111111111111115.toString();
                                string111111111111112.getClass();
                                u54Var111111111111112.u(str111111111111115, string111111111111112);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111117 = new JSONObject();
                                jSONObject11111111111111111111111111117.put("receiptsToSkus", jSONObject11111111111111111111111111116);
                                u54 u54Var111111111111113 = (u54) oj8Var.t;
                                String str111111111111116 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111113 = jSONObject11111111111111111111111111117.toString();
                                string111111111111113.getClass();
                                u54Var111111111111113.u(str111111111111116, string111111111111113);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111119 = new JSONObject();
                                jSONObject11111111111111111111111111119.put("receiptsToSkus", jSONObject11111111111111111111111111118);
                                u54 u54Var111111111111114 = (u54) oj8Var.t;
                                String str111111111111117 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111114 = jSONObject11111111111111111111111111119.toString();
                                string111111111111114.getClass();
                                u54Var111111111111114.u(str111111111111117, string111111111111114);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111111111111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111111 = new JSONObject();
                                jSONObject111111111111111111111111111111.put("receiptsToSkus", jSONObject111111111111111111111111111110);
                                u54 u54Var111111111111115 = (u54) oj8Var.t;
                                String str111111111111118 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111115 = jSONObject111111111111111111111111111111.toString();
                                string111111111111115.getClass();
                                u54Var111111111111115.u(str111111111111118, string111111111111115);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject111111111111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111113 = new JSONObject();
                                jSONObject111111111111111111111111111113.put("receiptsToSkus", jSONObject111111111111111111111111111112);
                                u54 u54Var111111111111116 = (u54) oj8Var.t;
                                String str111111111111119 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111116 = jSONObject111111111111111111111111111113.toString();
                                string111111111111116.getClass();
                                u54Var111111111111116.u(str111111111111119, string111111111111116);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111115 = new JSONObject();
                                jSONObject111111111111111111111111111115.put("receiptsToSkus", jSONObject111111111111111111111111111114);
                                u54 u54Var111111111111117 = (u54) oj8Var.t;
                                String str1111111111111110 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111117 = jSONObject111111111111111111111111111115.toString();
                                string111111111111117.getClass();
                                u54Var111111111111117.u(str1111111111111110, string111111111111117);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111111111111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111117 = new JSONObject();
                                jSONObject111111111111111111111111111117.put("receiptsToSkus", jSONObject111111111111111111111111111116);
                                u54 u54Var111111111111118 = (u54) oj8Var.t;
                                String str1111111111111111 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111118 = jSONObject111111111111111111111111111117.toString();
                                string111111111111118.getClass();
                                u54Var111111111111118.u(str1111111111111111, string111111111111118);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111111111111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111119 = new JSONObject();
                                jSONObject111111111111111111111111111119.put("receiptsToSkus", jSONObject111111111111111111111111111118);
                                u54 u54Var111111111111119 = (u54) oj8Var.t;
                                String str1111111111111112 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111119 = jSONObject111111111111111111111111111119.toString();
                                string111111111111119.getClass();
                                u54Var111111111111119.u(str1111111111111112, string111111111111119);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111111111 = new JSONObject();
                                jSONObject1111111111111111111111111111111.put("receiptsToSkus", jSONObject1111111111111111111111111111110);
                                u54 u54Var1111111111111110 = (u54) oj8Var.t;
                                String str1111111111111113 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111110 = jSONObject1111111111111111111111111111111.toString();
                                string1111111111111110.getClass();
                                u54Var1111111111111110.u(str1111111111111113, string1111111111111110);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111111113 = new JSONObject();
                                jSONObject1111111111111111111111111111113.put("receiptsToSkus", jSONObject1111111111111111111111111111112);
                                u54 u54Var1111111111111111 = (u54) oj8Var.t;
                                String str1111111111111114 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111111 = jSONObject1111111111111111111111111111113.toString();
                                string1111111111111111.getClass();
                                u54Var1111111111111111.u(str1111111111111114, string1111111111111111);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject1111111111111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111111115 = new JSONObject();
                                jSONObject1111111111111111111111111111115.put("receiptsToSkus", jSONObject1111111111111111111111111111114);
                                u54 u54Var1111111111111112 = (u54) oj8Var.t;
                                String str1111111111111115 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111112 = jSONObject1111111111111111111111111111115.toString();
                                string1111111111111112.getClass();
                                u54Var1111111111111112.u(str1111111111111115, string1111111111111112);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111111117 = new JSONObject();
                                jSONObject1111111111111111111111111111117.put("receiptsToSkus", jSONObject1111111111111111111111111111116);
                                u54 u54Var1111111111111113 = (u54) oj8Var.t;
                                String str1111111111111116 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111113 = jSONObject1111111111111111111111111111117.toString();
                                string1111111111111113.getClass();
                                u54Var1111111111111113.u(str1111111111111116, string1111111111111113);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject1111111111111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111111119 = new JSONObject();
                                jSONObject1111111111111111111111111111119.put("receiptsToSkus", jSONObject1111111111111111111111111111118);
                                u54 u54Var1111111111111114 = (u54) oj8Var.t;
                                String str1111111111111117 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111114 = jSONObject1111111111111111111111111111119.toString();
                                string1111111111111114.getClass();
                                u54Var1111111111111114.u(str1111111111111117, string1111111111111114);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            default:
                                throw new wv2();
                        }
                    }
                }
                return;
            case 12:
                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                String receiptId12 = receipt.getReceiptId();
                Object obj12 = jSONObject.get("termSku");
                obj12.getClass();
                linkedHashMap.put(receiptId12, (String) obj12);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    oj8Var = vnVar.w;
                    synchronized (oj8Var) {
                        wnVar = new wn(qe8Var, linkedHashMap, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject11111111111111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111111111 = new JSONObject();
                                jSONObject11111111111111111111111111111111.put("receiptsToSkus", jSONObject11111111111111111111111111111110);
                                u54 u54Var1111111111111115 = (u54) oj8Var.t;
                                String str1111111111111118 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111115 = jSONObject11111111111111111111111111111111.toString();
                                string1111111111111115.getClass();
                                u54Var1111111111111115.u(str1111111111111118, string1111111111111115);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject11111111111111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111111113 = new JSONObject();
                                jSONObject11111111111111111111111111111113.put("receiptsToSkus", jSONObject11111111111111111111111111111112);
                                u54 u54Var1111111111111116 = (u54) oj8Var.t;
                                String str1111111111111119 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111116 = jSONObject11111111111111111111111111111113.toString();
                                string1111111111111116.getClass();
                                u54Var1111111111111116.u(str1111111111111119, string1111111111111116);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111111115 = new JSONObject();
                                jSONObject11111111111111111111111111111115.put("receiptsToSkus", jSONObject11111111111111111111111111111114);
                                u54 u54Var1111111111111117 = (u54) oj8Var.t;
                                String str11111111111111110 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111117 = jSONObject11111111111111111111111111111115.toString();
                                string1111111111111117.getClass();
                                u54Var1111111111111117.u(str11111111111111110, string1111111111111117);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111111117 = new JSONObject();
                                jSONObject11111111111111111111111111111117.put("receiptsToSkus", jSONObject11111111111111111111111111111116);
                                u54 u54Var1111111111111118 = (u54) oj8Var.t;
                                String str11111111111111111 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111118 = jSONObject11111111111111111111111111111117.toString();
                                string1111111111111118.getClass();
                                u54Var1111111111111118.u(str11111111111111111, string1111111111111118);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject11111111111111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111111119 = new JSONObject();
                                jSONObject11111111111111111111111111111119.put("receiptsToSkus", jSONObject11111111111111111111111111111118);
                                u54 u54Var1111111111111119 = (u54) oj8Var.t;
                                String str11111111111111112 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111119 = jSONObject11111111111111111111111111111119.toString();
                                string1111111111111119.getClass();
                                u54Var1111111111111119.u(str11111111111111112, string1111111111111119);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject111111111111111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111111111 = new JSONObject();
                                jSONObject111111111111111111111111111111111.put("receiptsToSkus", jSONObject111111111111111111111111111111110);
                                u54 u54Var11111111111111110 = (u54) oj8Var.t;
                                String str11111111111111113 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111111110 = jSONObject111111111111111111111111111111111.toString();
                                string11111111111111110.getClass();
                                u54Var11111111111111110.u(str11111111111111113, string11111111111111110);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111111113 = new JSONObject();
                                jSONObject111111111111111111111111111111113.put("receiptsToSkus", jSONObject111111111111111111111111111111112);
                                u54 u54Var11111111111111111 = (u54) oj8Var.t;
                                String str11111111111111114 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111111111 = jSONObject111111111111111111111111111111113.toString();
                                string11111111111111111.getClass();
                                u54Var11111111111111111.u(str11111111111111114, string11111111111111111);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111111111111111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111111115 = new JSONObject();
                                jSONObject111111111111111111111111111111115.put("receiptsToSkus", jSONObject111111111111111111111111111111114);
                                u54 u54Var11111111111111112 = (u54) oj8Var.t;
                                String str11111111111111115 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111111112 = jSONObject111111111111111111111111111111115.toString();
                                string11111111111111112.getClass();
                                u54Var11111111111111112.u(str11111111111111115, string11111111111111112);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111111111111111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111111117 = new JSONObject();
                                jSONObject111111111111111111111111111111117.put("receiptsToSkus", jSONObject111111111111111111111111111111116);
                                u54 u54Var11111111111111113 = (u54) oj8Var.t;
                                String str11111111111111116 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111111113 = jSONObject111111111111111111111111111111117.toString();
                                string11111111111111113.getClass();
                                u54Var11111111111111113.u(str11111111111111116, string11111111111111113);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111111119 = new JSONObject();
                                jSONObject111111111111111111111111111111119.put("receiptsToSkus", jSONObject111111111111111111111111111111118);
                                u54 u54Var11111111111111114 = (u54) oj8Var.t;
                                String str11111111111111117 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111111114 = jSONObject111111111111111111111111111111119.toString();
                                string11111111111111114.getClass();
                                u54Var11111111111111114.u(str11111111111111117, string11111111111111114);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111111111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111111111111 = new JSONObject();
                                jSONObject1111111111111111111111111111111111.put("receiptsToSkus", jSONObject1111111111111111111111111111111110);
                                u54 u54Var11111111111111115 = (u54) oj8Var.t;
                                String str11111111111111118 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111111115 = jSONObject1111111111111111111111111111111111.toString();
                                string11111111111111115.getClass();
                                u54Var11111111111111115.u(str11111111111111118, string11111111111111115);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject1111111111111111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111111111113 = new JSONObject();
                                jSONObject1111111111111111111111111111111113.put("receiptsToSkus", jSONObject1111111111111111111111111111111112);
                                u54 u54Var11111111111111116 = (u54) oj8Var.t;
                                String str11111111111111119 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111111116 = jSONObject1111111111111111111111111111111113.toString();
                                string11111111111111116.getClass();
                                u54Var11111111111111116.u(str11111111111111119, string11111111111111116);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111111111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111111111115 = new JSONObject();
                                jSONObject1111111111111111111111111111111115.put("receiptsToSkus", jSONObject1111111111111111111111111111111114);
                                u54 u54Var11111111111111117 = (u54) oj8Var.t;
                                String str111111111111111110 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111111117 = jSONObject1111111111111111111111111111111115.toString();
                                string11111111111111117.getClass();
                                u54Var11111111111111117.u(str111111111111111110, string11111111111111117);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject1111111111111111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111111111117 = new JSONObject();
                                jSONObject1111111111111111111111111111111117.put("receiptsToSkus", jSONObject1111111111111111111111111111111116);
                                u54 u54Var11111111111111118 = (u54) oj8Var.t;
                                String str111111111111111111 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111111118 = jSONObject1111111111111111111111111111111117.toString();
                                string11111111111111118.getClass();
                                u54Var11111111111111118.u(str111111111111111111, string11111111111111118);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            default:
                                throw new wv2();
                        }
                    }
                }
                return;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var20 = se8.WARN;
                if (m23.a.compareTo(se8Var20) <= 0) {
                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                String receiptId13 = receipt.getReceiptId();
                Object obj13 = jSONObject.get("termSku");
                obj13.getClass();
                linkedHashMap.put(receiptId13, (String) obj13);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    oj8Var = vnVar.w;
                    synchronized (oj8Var) {
                        wnVar = new wn(qe8Var, linkedHashMap, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject1111111111111111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111111111119 = new JSONObject();
                                jSONObject1111111111111111111111111111111119.put("receiptsToSkus", jSONObject1111111111111111111111111111111118);
                                u54 u54Var11111111111111119 = (u54) oj8Var.t;
                                String str111111111111111112 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111111119 = jSONObject1111111111111111111111111111111119.toString();
                                string11111111111111119.getClass();
                                u54Var11111111111111119.u(str111111111111111112, string11111111111111119);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject11111111111111111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111111111111 = new JSONObject();
                                jSONObject11111111111111111111111111111111111.put("receiptsToSkus", jSONObject11111111111111111111111111111111110);
                                u54 u54Var111111111111111110 = (u54) oj8Var.t;
                                String str111111111111111113 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111111110 = jSONObject11111111111111111111111111111111111.toString();
                                string111111111111111110.getClass();
                                u54Var111111111111111110.u(str111111111111111113, string111111111111111110);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111111111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111111111113 = new JSONObject();
                                jSONObject11111111111111111111111111111111113.put("receiptsToSkus", jSONObject11111111111111111111111111111111112);
                                u54 u54Var111111111111111111 = (u54) oj8Var.t;
                                String str111111111111111114 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111111111 = jSONObject11111111111111111111111111111111113.toString();
                                string111111111111111111.getClass();
                                u54Var111111111111111111.u(str111111111111111114, string111111111111111111);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111111111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111111111115 = new JSONObject();
                                jSONObject11111111111111111111111111111111115.put("receiptsToSkus", jSONObject11111111111111111111111111111111114);
                                u54 u54Var111111111111111112 = (u54) oj8Var.t;
                                String str111111111111111115 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111111112 = jSONObject11111111111111111111111111111111115.toString();
                                string111111111111111112.getClass();
                                u54Var111111111111111112.u(str111111111111111115, string111111111111111112);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject11111111111111111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111111111117 = new JSONObject();
                                jSONObject11111111111111111111111111111111117.put("receiptsToSkus", jSONObject11111111111111111111111111111111116);
                                u54 u54Var111111111111111113 = (u54) oj8Var.t;
                                String str111111111111111116 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111111113 = jSONObject11111111111111111111111111111111117.toString();
                                string111111111111111113.getClass();
                                u54Var111111111111111113.u(str111111111111111116, string111111111111111113);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject11111111111111111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111111111119 = new JSONObject();
                                jSONObject11111111111111111111111111111111119.put("receiptsToSkus", jSONObject11111111111111111111111111111111118);
                                u54 u54Var111111111111111114 = (u54) oj8Var.t;
                                String str111111111111111117 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111111114 = jSONObject11111111111111111111111111111111119.toString();
                                string111111111111111114.getClass();
                                u54Var111111111111111114.u(str111111111111111117, string111111111111111114);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111111111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111111111111 = new JSONObject();
                                jSONObject111111111111111111111111111111111111.put("receiptsToSkus", jSONObject111111111111111111111111111111111110);
                                u54 u54Var111111111111111115 = (u54) oj8Var.t;
                                String str111111111111111118 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111111115 = jSONObject111111111111111111111111111111111111.toString();
                                string111111111111111115.getClass();
                                u54Var111111111111111115.u(str111111111111111118, string111111111111111115);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111111111111111111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111111111113 = new JSONObject();
                                jSONObject111111111111111111111111111111111113.put("receiptsToSkus", jSONObject111111111111111111111111111111111112);
                                u54 u54Var111111111111111116 = (u54) oj8Var.t;
                                String str111111111111111119 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111111116 = jSONObject111111111111111111111111111111111113.toString();
                                string111111111111111116.getClass();
                                u54Var111111111111111116.u(str111111111111111119, string111111111111111116);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111111111111111111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111111111115 = new JSONObject();
                                jSONObject111111111111111111111111111111111115.put("receiptsToSkus", jSONObject111111111111111111111111111111111114);
                                u54 u54Var111111111111111117 = (u54) oj8Var.t;
                                String str1111111111111111110 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111111117 = jSONObject111111111111111111111111111111111115.toString();
                                string111111111111111117.getClass();
                                u54Var111111111111111117.u(str1111111111111111110, string111111111111111117);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111111111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111111111117 = new JSONObject();
                                jSONObject111111111111111111111111111111111117.put("receiptsToSkus", jSONObject111111111111111111111111111111111116);
                                u54 u54Var111111111111111118 = (u54) oj8Var.t;
                                String str1111111111111111111 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111111118 = jSONObject111111111111111111111111111111111117.toString();
                                string111111111111111118.getClass();
                                u54Var111111111111111118.u(str1111111111111111111, string111111111111111118);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111111111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111111111119 = new JSONObject();
                                jSONObject111111111111111111111111111111111119.put("receiptsToSkus", jSONObject111111111111111111111111111111111118);
                                u54 u54Var111111111111111119 = (u54) oj8Var.t;
                                String str1111111111111111112 = (String) ((cvg) oj8Var.u).getValue();
                                String string111111111111111119 = jSONObject111111111111111111111111111111111119.toString();
                                string111111111111111119.getClass();
                                u54Var111111111111111119.u(str1111111111111111112, string111111111111111119);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject1111111111111111111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111111111111111 = new JSONObject();
                                jSONObject1111111111111111111111111111111111111.put("receiptsToSkus", jSONObject1111111111111111111111111111111111110);
                                u54 u54Var1111111111111111110 = (u54) oj8Var.t;
                                String str1111111111111111113 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111111110 = jSONObject1111111111111111111111111111111111111.toString();
                                string1111111111111111110.getClass();
                                u54Var1111111111111111110.u(str1111111111111111113, string1111111111111111110);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111111111111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111111111111113 = new JSONObject();
                                jSONObject1111111111111111111111111111111111113.put("receiptsToSkus", jSONObject1111111111111111111111111111111111112);
                                u54 u54Var1111111111111111111 = (u54) oj8Var.t;
                                String str1111111111111111114 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111111111 = jSONObject1111111111111111111111111111111111113.toString();
                                string1111111111111111111.getClass();
                                u54Var1111111111111111111.u(str1111111111111111114, string1111111111111111111);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject1111111111111111111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111111111111115 = new JSONObject();
                                jSONObject1111111111111111111111111111111111115.put("receiptsToSkus", jSONObject1111111111111111111111111111111111114);
                                u54 u54Var1111111111111111112 = (u54) oj8Var.t;
                                String str1111111111111111115 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111111112 = jSONObject1111111111111111111111111111111111115.toString();
                                string1111111111111111112.getClass();
                                u54Var1111111111111111112.u(str1111111111111111115, string1111111111111111112);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            default:
                                throw new wv2();
                        }
                    }
                }
                return;
            case 14:
                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                String receiptId14 = receipt.getReceiptId();
                Object obj14 = jSONObject.get("termSku");
                obj14.getClass();
                linkedHashMap.put(receiptId14, (String) obj14);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    oj8Var = vnVar.w;
                    synchronized (oj8Var) {
                        wnVar = new wn(qe8Var, linkedHashMap, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject1111111111111111111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111111111111117 = new JSONObject();
                                jSONObject1111111111111111111111111111111111117.put("receiptsToSkus", jSONObject1111111111111111111111111111111111116);
                                u54 u54Var1111111111111111113 = (u54) oj8Var.t;
                                String str1111111111111111116 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111111113 = jSONObject1111111111111111111111111111111111117.toString();
                                string1111111111111111113.getClass();
                                u54Var1111111111111111113.u(str1111111111111111116, string1111111111111111113);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject1111111111111111111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111111111111119 = new JSONObject();
                                jSONObject1111111111111111111111111111111111119.put("receiptsToSkus", jSONObject1111111111111111111111111111111111118);
                                u54 u54Var1111111111111111114 = (u54) oj8Var.t;
                                String str1111111111111111117 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111111114 = jSONObject1111111111111111111111111111111111119.toString();
                                string1111111111111111114.getClass();
                                u54Var1111111111111111114.u(str1111111111111111117, string1111111111111111114);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111111111111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111111111111111 = new JSONObject();
                                jSONObject11111111111111111111111111111111111111.put("receiptsToSkus", jSONObject11111111111111111111111111111111111110);
                                u54 u54Var1111111111111111115 = (u54) oj8Var.t;
                                String str1111111111111111118 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111111115 = jSONObject11111111111111111111111111111111111111.toString();
                                string1111111111111111115.getClass();
                                u54Var1111111111111111115.u(str1111111111111111118, string1111111111111111115);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111111111111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111111111111113 = new JSONObject();
                                jSONObject11111111111111111111111111111111111113.put("receiptsToSkus", jSONObject11111111111111111111111111111111111112);
                                u54 u54Var1111111111111111116 = (u54) oj8Var.t;
                                String str1111111111111111119 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111111116 = jSONObject11111111111111111111111111111111111113.toString();
                                string1111111111111111116.getClass();
                                u54Var1111111111111111116.u(str1111111111111111119, string1111111111111111116);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject11111111111111111111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111111111111115 = new JSONObject();
                                jSONObject11111111111111111111111111111111111115.put("receiptsToSkus", jSONObject11111111111111111111111111111111111114);
                                u54 u54Var1111111111111111117 = (u54) oj8Var.t;
                                String str11111111111111111110 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111111117 = jSONObject11111111111111111111111111111111111115.toString();
                                string1111111111111111117.getClass();
                                u54Var1111111111111111117.u(str11111111111111111110, string1111111111111111117);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject11111111111111111111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111111111111117 = new JSONObject();
                                jSONObject11111111111111111111111111111111111117.put("receiptsToSkus", jSONObject11111111111111111111111111111111111116);
                                u54 u54Var1111111111111111118 = (u54) oj8Var.t;
                                String str11111111111111111111 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111111118 = jSONObject11111111111111111111111111111111111117.toString();
                                string1111111111111111118.getClass();
                                u54Var1111111111111111118.u(str11111111111111111111, string1111111111111111118);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject11111111111111111111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject11111111111111111111111111111111111119 = new JSONObject();
                                jSONObject11111111111111111111111111111111111119.put("receiptsToSkus", jSONObject11111111111111111111111111111111111118);
                                u54 u54Var1111111111111111119 = (u54) oj8Var.t;
                                String str11111111111111111112 = (String) ((cvg) oj8Var.u).getValue();
                                String string1111111111111111119 = jSONObject11111111111111111111111111111111111119.toString();
                                string1111111111111111119.getClass();
                                u54Var1111111111111111119.u(str11111111111111111112, string1111111111111111119);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111111111111111111111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111111111111111 = new JSONObject();
                                jSONObject111111111111111111111111111111111111111.put("receiptsToSkus", jSONObject111111111111111111111111111111111111110);
                                u54 u54Var11111111111111111110 = (u54) oj8Var.t;
                                String str11111111111111111113 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111111111110 = jSONObject111111111111111111111111111111111111111.toString();
                                string11111111111111111110.getClass();
                                u54Var11111111111111111110.u(str11111111111111111113, string11111111111111111110);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) wnVar.b();
                                    Log.d(str2, str3);
                                }
                                JSONObject jSONObject111111111111111111111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111111111111113 = new JSONObject();
                                jSONObject111111111111111111111111111111111111113.put("receiptsToSkus", jSONObject111111111111111111111111111111111111112);
                                u54 u54Var11111111111111111111 = (u54) oj8Var.t;
                                String str11111111111111111114 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111111111111 = jSONObject111111111111111111111111111111111111113.toString();
                                string11111111111111111111.getClass();
                                u54Var11111111111111111111.u(str11111111111111111114, string11111111111111111111);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111111111111111111111111111114 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111111111111115 = new JSONObject();
                                jSONObject111111111111111111111111111111111111115.put("receiptsToSkus", jSONObject111111111111111111111111111111111111114);
                                u54 u54Var11111111111111111112 = (u54) oj8Var.t;
                                String str11111111111111111115 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111111111112 = jSONObject111111111111111111111111111111111111115.toString();
                                string11111111111111111112.getClass();
                                u54Var11111111111111111112.u(str11111111111111111115, string11111111111111111112);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject111111111111111111111111111111111111116 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111111111111117 = new JSONObject();
                                jSONObject111111111111111111111111111111111111117.put("receiptsToSkus", jSONObject111111111111111111111111111111111111116);
                                u54 u54Var11111111111111111113 = (u54) oj8Var.t;
                                String str11111111111111111116 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111111111113 = jSONObject111111111111111111111111111111111111117.toString();
                                string11111111111111111113.getClass();
                                u54Var11111111111111111113.u(str11111111111111111116, string11111111111111111113);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject111111111111111111111111111111111111118 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject111111111111111111111111111111111111119 = new JSONObject();
                                jSONObject111111111111111111111111111111111111119.put("receiptsToSkus", jSONObject111111111111111111111111111111111111118);
                                u54 u54Var11111111111111111114 = (u54) oj8Var.t;
                                String str11111111111111111117 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111111111114 = jSONObject111111111111111111111111111111111111119.toString();
                                string11111111111111111114.getClass();
                                u54Var11111111111111111114.u(str11111111111111111117, string11111111111111111114);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                                }
                                JSONObject jSONObject1111111111111111111111111111111111111110 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111111111111111111 = new JSONObject();
                                jSONObject1111111111111111111111111111111111111111.put("receiptsToSkus", jSONObject1111111111111111111111111111111111111110);
                                u54 u54Var11111111111111111115 = (u54) oj8Var.t;
                                String str11111111111111111118 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111111111115 = jSONObject1111111111111111111111111111111111111111.toString();
                                string11111111111111111115.getClass();
                                u54Var11111111111111111115.u(str11111111111111111118, string11111111111111111115);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                                JSONObject jSONObject1111111111111111111111111111111111111112 = new JSONObject(jk8.W(oj8Var.r0(), linkedHashMap));
                                JSONObject jSONObject1111111111111111111111111111111111111113 = new JSONObject();
                                jSONObject1111111111111111111111111111111111111113.put("receiptsToSkus", jSONObject1111111111111111111111111111111111111112);
                                u54 u54Var11111111111111111116 = (u54) oj8Var.t;
                                String str11111111111111111119 = (String) ((cvg) oj8Var.u).getValue();
                                String string11111111111111111116 = jSONObject1111111111111111111111111111111111111113.toString();
                                string11111111111111111116.getClass();
                                u54Var11111111111111111116.u(str11111111111111111119, string11111111111111111116);
                                gnVar.p(linkedHashMap, linkedHashMap2);
                                return;
                            default:
                                throw new wv2();
                        }
                    }
                }
                return;
            default:
                qp3.c();
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0177  */
    public static final void y(LinkedHashMap linkedHashMap, Receipt receipt, m1d m1dVar, gn gnVar, LinkedHashMap linkedHashMap2, ujc ujcVar) {
        String strL;
        String str;
        int i;
        ujcVar.getClass();
        qe8 qe8Var = qe8.AMAZON_ERROR;
        tn tnVar = new tn(qe8Var, ujcVar, (byte) 0);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str = (String) tnVar.b();
                    Log.d(strL, str);
                }
                linkedHashMap.put(receipt.getReceiptId(), ujcVar);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    gnVar.p(linkedHashMap2, linkedHashMap);
                }
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) tnVar.b());
                linkedHashMap.put(receipt.getReceiptId(), ujcVar);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    gnVar.p(linkedHashMap2, linkedHashMap);
                }
                break;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                }
                linkedHashMap.put(receipt.getReceiptId(), ujcVar);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    gnVar.p(linkedHashMap2, linkedHashMap);
                }
                break;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                }
                linkedHashMap.put(receipt.getReceiptId(), ujcVar);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    gnVar.p(linkedHashMap2, linkedHashMap);
                }
                break;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str = (String) tnVar.b();
                    Log.d(strL, str);
                }
                linkedHashMap.put(receipt.getReceiptId(), ujcVar);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    gnVar.p(linkedHashMap2, linkedHashMap);
                }
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) tnVar.b());
                linkedHashMap.put(receipt.getReceiptId(), ujcVar);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    gnVar.p(linkedHashMap2, linkedHashMap);
                }
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                }
                linkedHashMap.put(receipt.getReceiptId(), ujcVar);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    gnVar.p(linkedHashMap2, linkedHashMap);
                }
                break;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str = (String) tnVar.b();
                    Log.d(strL, str);
                }
                linkedHashMap.put(receipt.getReceiptId(), ujcVar);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    gnVar.p(linkedHashMap2, linkedHashMap);
                }
                break;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str = (String) tnVar.b();
                    Log.d(strL, str);
                }
                linkedHashMap.put(receipt.getReceiptId(), ujcVar);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    gnVar.p(linkedHashMap2, linkedHashMap);
                }
                break;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                }
                linkedHashMap.put(receipt.getReceiptId(), ujcVar);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    gnVar.p(linkedHashMap2, linkedHashMap);
                }
                break;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                }
                linkedHashMap.put(receipt.getReceiptId(), ujcVar);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    gnVar.p(linkedHashMap2, linkedHashMap);
                }
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) tnVar.b());
                linkedHashMap.put(receipt.getReceiptId(), ujcVar);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    gnVar.p(linkedHashMap2, linkedHashMap);
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                }
                linkedHashMap.put(receipt.getReceiptId(), ujcVar);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    gnVar.p(linkedHashMap2, linkedHashMap);
                }
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) tnVar.b());
                linkedHashMap.put(receipt.getReceiptId(), ujcVar);
                i = m1dVar.q - 1;
                m1dVar.q = i;
                if (i == 0) {
                    gnVar.p(linkedHashMap2, linkedHashMap);
                }
                break;
            default:
                qp3.c();
                break;
        }
    }

    public static final woi z(gt5 gt5Var, gt5 gt5Var2, UserData userData) {
        userData.getClass();
        String marketplace = userData.getMarketplace();
        woi woiVar = woi.a;
        if (marketplace == null) {
            gt5Var2.j(new ujc(wjc.StoreProblemError, "Failed to get marketplace from user data. It was null."));
            return woiVar;
        }
        gt5Var.j(marketplace);
        return woiVar;
    }

    public final void A(final Receipt receipt, final UserData userData, oag oagVar, final hqb hqbVar) {
        if (receipt.getProductType() != ProductType.SUBSCRIPTION) {
            wag wagVarA = yag.a(receipt, oagVar.getId(), hqbVar, hjc.PURCHASED, userData);
            p26 p26VarK = k();
            if (p26VarK != null) {
                p26VarK.u(bn1.N(wagVarA));
                return;
            }
            return;
        }
        fn fnVar = this.v;
        String receiptId = receipt.getReceiptId();
        receiptId.getClass();
        String userId = userData.getUserId();
        userId.getClass();
        fnVar.a(receiptId, userId, new gt5() { // from class: in
            @Override // defpackage.gt5
            public final Object j(Object obj) throws JSONException {
                Receipt receipt2 = receipt;
                UserData userData2 = userData;
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                Object obj2 = jSONObject.get("termSku");
                obj2.getClass();
                wag wagVarA2 = yag.a(receipt2, (String) obj2, hqbVar, hjc.PURCHASED, userData2);
                p26 p26VarK2 = this.k();
                if (p26VarK2 != null) {
                    p26VarK2.u(bn1.N(wagVarA2));
                }
                return woi.a;
            }
        }, new un(1, this, vn.class, "onPurchaseError", "onPurchaseError(Lcom/revenuecat/purchases/PurchasesError;)V", 0, (byte) 0));
    }

    public final void B() {
        if (E()) {
            throw null;
        }
    }

    public final boolean E() {
        String strL;
        String str;
        if (this.x) {
            return true;
        }
        qe8 qe8Var = qe8.AMAZON_WARNING;
        ec ecVar = new ec(qe8Var, (byte) 2);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                return false;
            case 2:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                return false;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                return false;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                return false;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                return false;
            case 6:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                return false;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                return false;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                return false;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                return false;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                return false;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                return false;
            case 12:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                return false;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                return false;
            case 14:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                return false;
            default:
                qp3.c();
                return false;
        }
    }

    public final void G(boolean z, Date date, Set set) {
        m64 m64Var = this.z;
        if (m64Var != null) {
            xw2 xw2Var = uk4.t;
            m64Var.c(e64.AMAZON_QUERY_PRODUCT_DETAILS_REQUEST, jk8.S(new k3b("successful", Boolean.valueOf(z)), new k3b("response_time_millis", Long.valueOf(uk4.d(v7h.L(date, new Date())))), new k3b("requested_product_ids", set)));
        }
    }

    public final void H(boolean z, Date date, List list) {
        ArrayList arrayList;
        m64 m64Var = this.z;
        if (m64Var != null) {
            xw2 xw2Var = uk4.t;
            long jL = v7h.L(date, new Date());
            if (list != null) {
                arrayList = new ArrayList(rl2.t0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Receipt) it.next()).getSku());
                }
            } else {
                arrayList = null;
            }
            m64Var.c(e64.AMAZON_QUERY_PURCHASES_REQUEST, zsk.F(jk8.S(new k3b("successful", Boolean.valueOf(z)), new k3b("response_time_millis", Long.valueOf(uk4.d(jL))), new k3b("found_product_ids", arrayList))));
        }
    }

    @Override // defpackage.kjc
    public final void a(on onVar, f5 f5Var) {
        this.D.a(onVar, f5Var);
    }

    @Override // defpackage.etb
    public final void b(Set set, String str, rn rnVar, rn rnVar2) {
        this.B.b(set, str, rnVar, rnVar2);
    }

    @Override // defpackage.jui
    public final void c(gt5 gt5Var, gt5 gt5Var2) {
        this.E.c(gt5Var, gt5Var2);
    }

    @Override // defpackage.gjc
    public final void e(Handler handler, Activity activity, String str, oag oagVar, hn hnVar, j0 j0Var) {
        activity.getClass();
        this.C.e(handler, activity, str, oagVar, hnVar, j0Var);
    }

    @Override // defpackage.vg1
    public final void h(boolean z, wag wagVar, boolean z2, kob kobVar) {
        wagVar.getClass();
        kobVar.getClass();
        if (!E() || wagVar.u == ntb.UNKNOWN || wagVar.x == hjc.PENDING) {
            return;
        }
        if (z) {
            v(new z(this, wagVar, (byte) 10));
        }
        oj8 oj8Var = this.w;
        String str = wagVar.w;
        Boolean bool = wagVar.y;
        synchronized (oj8Var) {
            str.getClass();
            ((u54) oj8Var.t).a(str, bool);
        }
    }

    @Override // defpackage.vg1
    public final void j(String str, ntb ntbVar, String str2, gt5 gt5Var, gt5 gt5Var2) {
        String strL;
        String str3;
        ntbVar.getClass();
        str2.getClass();
        qe8 qe8Var = qe8.DEBUG;
        sn snVar = new sn(qe8Var, str2, ntbVar, (byte) 0);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str3 = (String) snVar.b();
                    Log.d(strL, str3);
                }
                n(new f5(gt5Var, (Object) str2, gt5Var2, (byte) 7), gt5Var2, str);
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) snVar.b());
                n(new f5(gt5Var, (Object) str2, gt5Var2, (byte) 7), gt5Var2, str);
                break;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) snVar.b());
                }
                n(new f5(gt5Var, (Object) str2, gt5Var2, (byte) 7), gt5Var2, str);
                break;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) snVar.b());
                }
                n(new f5(gt5Var, (Object) str2, gt5Var2, (byte) 7), gt5Var2, str);
                break;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str3 = (String) snVar.b();
                    Log.d(strL, str3);
                }
                n(new f5(gt5Var, (Object) str2, gt5Var2, (byte) 7), gt5Var2, str);
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) snVar.b());
                n(new f5(gt5Var, (Object) str2, gt5Var2, (byte) 7), gt5Var2, str);
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) snVar.b());
                }
                n(new f5(gt5Var, (Object) str2, gt5Var2, (byte) 7), gt5Var2, str);
                break;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str3 = (String) snVar.b();
                    Log.d(strL, str3);
                }
                n(new f5(gt5Var, (Object) str2, gt5Var2, (byte) 7), gt5Var2, str);
                break;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str3 = (String) snVar.b();
                    Log.d(strL, str3);
                }
                n(new f5(gt5Var, (Object) str2, gt5Var2, (byte) 7), gt5Var2, str);
                break;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) snVar.b());
                }
                n(new f5(gt5Var, (Object) str2, gt5Var2, (byte) 7), gt5Var2, str);
                break;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) snVar.b());
                }
                n(new f5(gt5Var, (Object) str2, gt5Var2, (byte) 7), gt5Var2, str);
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) snVar.b());
                n(new f5(gt5Var, (Object) str2, gt5Var2, (byte) 7), gt5Var2, str);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) snVar.b());
                }
                n(new f5(gt5Var, (Object) str2, gt5Var2, (byte) 7), gt5Var2, str);
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) snVar.b());
                n(new f5(gt5Var, (Object) str2, gt5Var2, (byte) 7), gt5Var2, str);
                break;
            default:
                qp3.c();
                break;
        }
    }

    @Override // defpackage.vg1
    public final void l(gt5 gt5Var, gt5 gt5Var2) {
        v(new f5((Object) this, (Object) gt5Var2, (Object) gt5Var, (byte) 5));
    }

    @Override // defpackage.vg1
    public final void m(Activity activity, String str, blc blcVar, k9d k9dVar, hqb hqbVar, Boolean bool) {
        activity.getClass();
        blcVar.getClass();
        yn ynVar = blcVar instanceof yn ? (yn) blcVar : null;
        if (ynVar == null) {
            ujc ujcVar = new ujc(wjc.UnknownError, String.format("Purchase for a %s purchase must be a %s.", Arrays.copyOf(new Object[]{"Amazon", "AmazonPurchaseInfo"}, 2)));
            ayc.w(ujcVar);
            p26 p26VarK = k();
            if (p26VarK != null) {
                p26VarK.t(ujcVar);
            }
            return;
        }
        zn znVar = ynVar.a;
        if (E()) {
            if (k9dVar == null) {
                v(new p9((Object) this, (Object) activity, (Object) str, (Object) znVar, (Object) hqbVar, (byte) 2));
                return;
            }
            qe8 qe8Var = qe8.AMAZON_WARNING;
            ec ecVar = new ec(qe8Var, (byte) 1);
            switch (ye8.a[qe8Var.ordinal()]) {
                case 1:
                    se8 se8Var = se8.DEBUG;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 2:
                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                    break;
                case 3:
                    se8 se8Var2 = se8.WARN;
                    if (m23.a.compareTo(se8Var2) <= 0) {
                        Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 4:
                    se8 se8Var3 = se8.INFO;
                    if (m23.a.compareTo(se8Var3) <= 0) {
                        Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 5:
                    se8 se8Var4 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var4) <= 0) {
                        Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 6:
                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                    break;
                case 7:
                    se8 se8Var5 = se8.INFO;
                    if (m23.a.compareTo(se8Var5) <= 0) {
                        Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 8:
                    se8 se8Var6 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var6) <= 0) {
                        Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 9:
                    se8 se8Var7 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var7) <= 0) {
                        Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 10:
                    se8 se8Var8 = se8.WARN;
                    if (m23.a.compareTo(se8Var8) <= 0) {
                        Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 11:
                    se8 se8Var9 = se8.WARN;
                    if (m23.a.compareTo(se8Var9) <= 0) {
                        Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 12:
                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    se8 se8Var10 = se8.WARN;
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
    }

    @Override // defpackage.vg1
    public final void n(gt5 gt5Var, gt5 gt5Var2, String str) {
        v(new mn((Object) this, (Object) gt5Var2, false, (Object) new ln(gt5Var, (byte) 1), (byte) 0));
    }

    @Override // defpackage.vg1
    public final void o(ntb ntbVar, Set set, gt5 gt5Var, gt5 gt5Var2) {
        ntbVar.getClass();
        if (E()) {
            v(new mf((byte) 1, gt5Var2, (Object) this, (Object) set, (Object) gt5Var));
        }
    }

    @Override // defpackage.vg1
    public final void p(gt5 gt5Var, gt5 gt5Var2, String str) {
        str.getClass();
        if (E()) {
            v(new mn((Object) this, (Object) gt5Var2, true, (Object) gt5Var, (byte) 0));
        }
    }

    @Override // defpackage.vg1
    public final void r(long j) {
        cf cfVar = new cf(this, (byte) 1);
        if (e77.i(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            cfVar.run();
        } else {
            this.y.post(cfVar);
        }
    }

    public final void u() {
        synchronized (this) {
        }
    }

    public final synchronized void v(gt5 gt5Var) {
        if (k() != null) {
            this.F.add(gt5Var);
            r(0L);
        }
    }

    public final void w(String str, List list, gn gnVar) {
        Map mapR0 = this.w.r0();
        final LinkedHashMap linkedHashMap = new LinkedHashMap(mapR0);
        final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Receipt) obj).getProductType() != ProductType.SUBSCRIPTION) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            Receipt receipt = (Receipt) obj2;
            lra.A(receipt.getReceiptId(), receipt.getSku(), arrayList2);
        }
        jk8.X(linkedHashMap, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (((Receipt) obj3).getProductType() == ProductType.SUBSCRIPTION) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj4 = arrayList3.get(i2);
            i2++;
            if (!mapR0.containsKey(((Receipt) obj4).getReceiptId())) {
                arrayList4.add(obj4);
            }
        }
        if (arrayList4.isEmpty()) {
            gnVar.p(linkedHashMap, linkedHashMap2);
            return;
        }
        final m1d m1dVar = new m1d();
        m1dVar.q = arrayList4.size();
        int size3 = arrayList4.size();
        for (int i3 = 0; i3 < size3; i3++) {
            final Receipt receipt2 = (Receipt) arrayList4.get(i3);
            fn fnVar = this.v;
            String receiptId = receipt2.getReceiptId();
            receiptId.getClass();
            final gn gnVar2 = gnVar;
            gt5 gt5Var = new gt5() { // from class: nn
                @Override // defpackage.gt5
                public final Object j(Object obj5) throws JSONException {
                    vn.x(linkedHashMap, receipt2, m1dVar, this, gnVar2, linkedHashMap2, (JSONObject) obj5);
                    return woi.a;
                }
            };
            final LinkedHashMap linkedHashMap3 = linkedHashMap;
            linkedHashMap = linkedHashMap3;
            fnVar.a(receiptId, str, gt5Var, new gt5() { // from class: pn
                @Override // defpackage.gt5
                public final Object j(Object obj5) {
                    vn.y(linkedHashMap2, receipt2, m1dVar, gnVar2, linkedHashMap3, (ujc) obj5);
                    return woi.a;
                }
            });
            gnVar = gnVar2;
        }
    }
}
