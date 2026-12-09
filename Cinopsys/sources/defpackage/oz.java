package defpackage;

import android.content.Context;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oz implements et5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ oz(fsc fscVar, String str, Map map, String str2, m1d m1dVar, y82 y82Var, int i) {
        this.u = fscVar;
        this.v = str;
        this.w = map;
        this.x = str2;
        this.y = m1dVar;
        this.t = i;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x018b  */
    /* JADX WARN: Code duplicated, block: B:48:0x019e A[Catch: all -> 0x01a5, TRY_LEAVE, TryCatch #0 {, blocks: (B:46:0x0191, B:48:0x019e), top: B:59:0x0191 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0191 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.et5
    public final Object b() {
        String strL;
        String str;
        y9e y9eVar;
        switch (this.q) {
            case 0:
                Context context = (Context) this.u;
                gt5 gt5Var = (gt5) this.v;
                su5 su5Var = (su5) this.w;
                hkd hkdVar = (hkd) this.x;
                int i = this.t;
                KeyEvent.Callback callback = (View) this.y;
                callback.getClass();
                return new hzi(context, gt5Var, su5Var, hkdVar, i, (t0b) callback).getLayoutNode();
            default:
                fsc fscVar = (fsc) this.u;
                String str2 = (String) this.v;
                Map map = (Map) this.w;
                String str3 = (String) this.x;
                m1d m1dVar = (m1d) this.y;
                fscVar.k(str2, map, mp4.q);
                qe8 qe8Var = qe8.RC_SUCCESS;
                fc fcVar = new fc(qe8Var, str2, (byte) 7);
                switch (ye8.a[qe8Var.ordinal()]) {
                    case 1:
                        se8 se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                            str = (String) fcVar.b();
                            Log.d(strL, str);
                        }
                        if (!str3.equals(str2)) {
                            y9eVar = (y9e) fscVar.t;
                            synchronized (y9eVar) {
                                str2.getClass();
                                if (y9eVar.o(str2).isEmpty()) {
                                    y9eVar.c(str2);
                                }
                                break;
                            }
                        }
                        m1dVar.q++;
                        return woi.a;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) fcVar.b());
                        if (!str3.equals(str2)) {
                            y9eVar = (y9e) fscVar.t;
                            synchronized (y9eVar) {
                                str2.getClass();
                                if (y9eVar.o(str2).isEmpty()) {
                                    y9eVar.c(str2);
                                }
                                break;
                            }
                        }
                        m1dVar.q++;
                        return woi.a;
                    case 3:
                        se8 se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                        }
                        if (!str3.equals(str2)) {
                            y9eVar = (y9e) fscVar.t;
                            synchronized (y9eVar) {
                                str2.getClass();
                                if (y9eVar.o(str2).isEmpty()) {
                                    y9eVar.c(str2);
                                }
                                break;
                            }
                        }
                        m1dVar.q++;
                        return woi.a;
                    case 4:
                        se8 se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                        }
                        if (!str3.equals(str2)) {
                            y9eVar = (y9e) fscVar.t;
                            synchronized (y9eVar) {
                                str2.getClass();
                                if (y9eVar.o(str2).isEmpty()) {
                                    y9eVar.c(str2);
                                }
                                break;
                            }
                        }
                        m1dVar.q++;
                        return woi.a;
                    case 5:
                        se8 se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                            str = (String) fcVar.b();
                            Log.d(strL, str);
                        }
                        if (!str3.equals(str2)) {
                            y9eVar = (y9e) fscVar.t;
                            synchronized (y9eVar) {
                                str2.getClass();
                                if (y9eVar.o(str2).isEmpty()) {
                                    y9eVar.c(str2);
                                }
                                break;
                            }
                        }
                        m1dVar.q++;
                        return woi.a;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) fcVar.b());
                        if (!str3.equals(str2)) {
                            y9eVar = (y9e) fscVar.t;
                            synchronized (y9eVar) {
                                str2.getClass();
                                if (y9eVar.o(str2).isEmpty()) {
                                    y9eVar.c(str2);
                                }
                                break;
                            }
                        }
                        m1dVar.q++;
                        return woi.a;
                    case 7:
                        se8 se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                        }
                        if (!str3.equals(str2)) {
                            y9eVar = (y9e) fscVar.t;
                            synchronized (y9eVar) {
                                str2.getClass();
                                if (y9eVar.o(str2).isEmpty()) {
                                    y9eVar.c(str2);
                                }
                                break;
                            }
                        }
                        m1dVar.q++;
                        return woi.a;
                    case 8:
                        se8 se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                            str = (String) fcVar.b();
                            Log.d(strL, str);
                        }
                        if (!str3.equals(str2)) {
                            y9eVar = (y9e) fscVar.t;
                            synchronized (y9eVar) {
                                str2.getClass();
                                if (y9eVar.o(str2).isEmpty()) {
                                    y9eVar.c(str2);
                                }
                                break;
                            }
                        }
                        m1dVar.q++;
                        return woi.a;
                    case 9:
                        se8 se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                            str = (String) fcVar.b();
                            Log.d(strL, str);
                        }
                        if (!str3.equals(str2)) {
                            y9eVar = (y9e) fscVar.t;
                            synchronized (y9eVar) {
                                str2.getClass();
                                if (y9eVar.o(str2).isEmpty()) {
                                    y9eVar.c(str2);
                                }
                                break;
                            }
                        }
                        m1dVar.q++;
                        return woi.a;
                    case 10:
                        se8 se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                        }
                        if (!str3.equals(str2)) {
                            y9eVar = (y9e) fscVar.t;
                            synchronized (y9eVar) {
                                str2.getClass();
                                if (y9eVar.o(str2).isEmpty()) {
                                    y9eVar.c(str2);
                                }
                                break;
                            }
                        }
                        m1dVar.q++;
                        return woi.a;
                    case 11:
                        se8 se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                        }
                        if (!str3.equals(str2)) {
                            y9eVar = (y9e) fscVar.t;
                            synchronized (y9eVar) {
                                str2.getClass();
                                if (y9eVar.o(str2).isEmpty()) {
                                    y9eVar.c(str2);
                                }
                                break;
                            }
                        }
                        m1dVar.q++;
                        return woi.a;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) fcVar.b());
                        if (!str3.equals(str2)) {
                            y9eVar = (y9e) fscVar.t;
                            synchronized (y9eVar) {
                                str2.getClass();
                                if (y9eVar.o(str2).isEmpty()) {
                                    y9eVar.c(str2);
                                }
                                break;
                            }
                        }
                        m1dVar.q++;
                        return woi.a;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                        }
                        if (!str3.equals(str2)) {
                            y9eVar = (y9e) fscVar.t;
                            synchronized (y9eVar) {
                                str2.getClass();
                                if (y9eVar.o(str2).isEmpty()) {
                                    y9eVar.c(str2);
                                }
                                break;
                            }
                        }
                        m1dVar.q++;
                        return woi.a;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) fcVar.b());
                        if (!str3.equals(str2)) {
                            y9eVar = (y9e) fscVar.t;
                            synchronized (y9eVar) {
                                str2.getClass();
                                if (y9eVar.o(str2).isEmpty()) {
                                    y9eVar.c(str2);
                                }
                                break;
                            }
                        }
                        m1dVar.q++;
                        return woi.a;
                    default:
                        qp3.c();
                        return null;
                }
        }
    }

    public /* synthetic */ oz(Context context, gt5 gt5Var, su5 su5Var, hkd hkdVar, int i, View view) {
        this.u = context;
        this.v = gt5Var;
        this.w = su5Var;
        this.x = hkdVar;
        this.t = i;
        this.y = view;
    }
}
