package defpackage;

import android.graphics.Typeface;
import android.util.Log;
import android.util.LongSparseArray;
import com.google.firebase.perf.metrics.AppStartTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yt implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ yt(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:113:0x02db A[Catch: all -> 0x0313, TryCatch #1 {all -> 0x0313, blocks: (B:95:0x02bc, B:97:0x02c0, B:99:0x02c4, B:101:0x02ca, B:102:0x02cc, B:109:0x02d6, B:113:0x02db, B:115:0x02df, B:103:0x02cd, B:104:0x02cf), top: B:144:0x02bc, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0311 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:144:0x02bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x02cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:97:0x02c0 A[Catch: all -> 0x0313, TryCatch #1 {all -> 0x0313, blocks: (B:95:0x02bc, B:97:0x02c0, B:99:0x02c4, B:101:0x02ca, B:102:0x02cc, B:109:0x02d6, B:113:0x02db, B:115:0x02df, B:103:0x02cd, B:104:0x02cf), top: B:144:0x02bc, inners: #2 }] */
    @Override // java.lang.Runnable
    public final void run() {
        String strL;
        String str;
        xg1 xg1Var;
        Long l;
        byte b;
        ArrayList arrayList;
        boolean z = false;
        switch (this.q) {
            case 0:
                zt.h((bu) this.t, (LongSparseArray) this.u);
                return;
            case 1:
                j70 j70Var = (j70) this.t;
                try {
                    ((Runnable) this.u).run();
                    return;
                } finally {
                    j70Var.a();
                }
            case 2:
                AppStartTrace appStartTrace = (AppStartTrace) this.t;
                xqh xqhVar = (xqh) this.u;
                qbh qbhVar = AppStartTrace.P;
                appStartTrace.t.c((arh) xqhVar.h(), bd0.w);
                return;
            case 3:
                ki1 ki1Var = (ki1) this.t;
                k3b k3bVar = (k3b) this.u;
                if (ki1Var.H.remove(k3bVar)) {
                    qe8 qe8Var = qe8.GOOGLE_WARNING;
                    ec ecVar = new ec(qe8Var, (byte) 6);
                    switch (ye8.a[qe8Var.ordinal()]) {
                        case 1:
                            se8 se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str = (String) ecVar.b();
                                Log.d(strL, str);
                            }
                            xg1Var = ki1Var.F;
                            if (xg1Var != null) {
                                synchronized (ki1Var) {
                                    try {
                                        if (ki1Var.F == xg1Var && ki1Var.M != xg1Var && !xg1Var.K()) {
                                            synchronized (xg1Var.a) {
                                                try {
                                                    b = xg1Var.b;
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                                break;
                                            }
                                            if (b == 1) {
                                                z = true;
                                            }
                                        }
                                        if (!z && (l = ki1Var.L) != null) {
                                            long j = ki1Var.K.get();
                                            long jLongValue = ((Number) ki1Var.B.b()).longValue() - l.longValue();
                                            if (jLongValue < 0) {
                                                jLongValue = 0;
                                            }
                                            long j2 = 10000 - jLongValue;
                                            ki1Var.D.postDelayed(new wh1(ki1Var, xg1Var, j), j2 >= 0 ? j2 : 0L);
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                            ((gt5) k3bVar.q).j(new ujc(wjc.StoreProblemError, "Timed out waiting for the billing service to connect."));
                            return;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            xg1Var = ki1Var.F;
                            if (xg1Var != null) {
                                synchronized (ki1Var) {
                                    if (ki1Var.F == xg1Var) {
                                        synchronized (xg1Var.a) {
                                            b = xg1Var.b;
                                            if (b == 1) {
                                                z = true;
                                            }
                                        }
                                    }
                                    if (!z) {
                                    }
                                }
                            }
                            ((gt5) k3bVar.q).j(new ujc(wjc.StoreProblemError, "Timed out waiting for the billing service to connect."));
                            return;
                        case 3:
                            se8 se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            xg1Var = ki1Var.F;
                            if (xg1Var != null) {
                                synchronized (ki1Var) {
                                    if (ki1Var.F == xg1Var) {
                                        synchronized (xg1Var.a) {
                                            b = xg1Var.b;
                                            if (b == 1) {
                                                z = true;
                                            }
                                        }
                                    }
                                    if (!z) {
                                    }
                                }
                            }
                            ((gt5) k3bVar.q).j(new ujc(wjc.StoreProblemError, "Timed out waiting for the billing service to connect."));
                            return;
                        case 4:
                            se8 se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            xg1Var = ki1Var.F;
                            if (xg1Var != null) {
                                synchronized (ki1Var) {
                                    if (ki1Var.F == xg1Var) {
                                        synchronized (xg1Var.a) {
                                            b = xg1Var.b;
                                            if (b == 1) {
                                                z = true;
                                            }
                                        }
                                    }
                                    if (!z) {
                                    }
                                }
                            }
                            ((gt5) k3bVar.q).j(new ujc(wjc.StoreProblemError, "Timed out waiting for the billing service to connect."));
                            return;
                        case 5:
                            se8 se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str = (String) ecVar.b();
                                Log.d(strL, str);
                            }
                            xg1Var = ki1Var.F;
                            if (xg1Var != null) {
                                synchronized (ki1Var) {
                                    if (ki1Var.F == xg1Var) {
                                        synchronized (xg1Var.a) {
                                            b = xg1Var.b;
                                            if (b == 1) {
                                                z = true;
                                            }
                                        }
                                    }
                                    if (!z) {
                                    }
                                }
                            }
                            ((gt5) k3bVar.q).j(new ujc(wjc.StoreProblemError, "Timed out waiting for the billing service to connect."));
                            return;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            xg1Var = ki1Var.F;
                            if (xg1Var != null) {
                                synchronized (ki1Var) {
                                    if (ki1Var.F == xg1Var) {
                                        synchronized (xg1Var.a) {
                                            b = xg1Var.b;
                                            if (b == 1) {
                                                z = true;
                                            }
                                        }
                                    }
                                    if (!z) {
                                    }
                                }
                            }
                            ((gt5) k3bVar.q).j(new ujc(wjc.StoreProblemError, "Timed out waiting for the billing service to connect."));
                            return;
                        case 7:
                            se8 se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            xg1Var = ki1Var.F;
                            if (xg1Var != null) {
                                synchronized (ki1Var) {
                                    if (ki1Var.F == xg1Var) {
                                        synchronized (xg1Var.a) {
                                            b = xg1Var.b;
                                            if (b == 1) {
                                                z = true;
                                            }
                                        }
                                    }
                                    if (!z) {
                                    }
                                }
                            }
                            ((gt5) k3bVar.q).j(new ujc(wjc.StoreProblemError, "Timed out waiting for the billing service to connect."));
                            return;
                        case 8:
                            se8 se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str = (String) ecVar.b();
                                Log.d(strL, str);
                            }
                            xg1Var = ki1Var.F;
                            if (xg1Var != null) {
                                synchronized (ki1Var) {
                                    if (ki1Var.F == xg1Var) {
                                        synchronized (xg1Var.a) {
                                            b = xg1Var.b;
                                            if (b == 1) {
                                                z = true;
                                            }
                                        }
                                    }
                                    if (!z) {
                                    }
                                }
                            }
                            ((gt5) k3bVar.q).j(new ujc(wjc.StoreProblemError, "Timed out waiting for the billing service to connect."));
                            return;
                        case 9:
                            se8 se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str = (String) ecVar.b();
                                Log.d(strL, str);
                            }
                            xg1Var = ki1Var.F;
                            if (xg1Var != null) {
                                synchronized (ki1Var) {
                                    if (ki1Var.F == xg1Var) {
                                        synchronized (xg1Var.a) {
                                            b = xg1Var.b;
                                            if (b == 1) {
                                                z = true;
                                            }
                                        }
                                    }
                                    if (!z) {
                                    }
                                }
                            }
                            ((gt5) k3bVar.q).j(new ujc(wjc.StoreProblemError, "Timed out waiting for the billing service to connect."));
                            return;
                        case 10:
                            se8 se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            xg1Var = ki1Var.F;
                            if (xg1Var != null) {
                                synchronized (ki1Var) {
                                    if (ki1Var.F == xg1Var) {
                                        synchronized (xg1Var.a) {
                                            b = xg1Var.b;
                                            if (b == 1) {
                                                z = true;
                                            }
                                        }
                                    }
                                    if (!z) {
                                    }
                                }
                            }
                            ((gt5) k3bVar.q).j(new ujc(wjc.StoreProblemError, "Timed out waiting for the billing service to connect."));
                            return;
                        case 11:
                            se8 se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            xg1Var = ki1Var.F;
                            if (xg1Var != null) {
                                synchronized (ki1Var) {
                                    if (ki1Var.F == xg1Var) {
                                        synchronized (xg1Var.a) {
                                            b = xg1Var.b;
                                            if (b == 1) {
                                                z = true;
                                            }
                                        }
                                    }
                                    if (!z) {
                                    }
                                }
                            }
                            ((gt5) k3bVar.q).j(new ujc(wjc.StoreProblemError, "Timed out waiting for the billing service to connect."));
                            return;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            xg1Var = ki1Var.F;
                            if (xg1Var != null) {
                                synchronized (ki1Var) {
                                    if (ki1Var.F == xg1Var) {
                                        synchronized (xg1Var.a) {
                                            b = xg1Var.b;
                                            if (b == 1) {
                                                z = true;
                                            }
                                        }
                                    }
                                    if (!z) {
                                    }
                                }
                            }
                            ((gt5) k3bVar.q).j(new ujc(wjc.StoreProblemError, "Timed out waiting for the billing service to connect."));
                            return;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8 se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            xg1Var = ki1Var.F;
                            if (xg1Var != null) {
                                synchronized (ki1Var) {
                                    if (ki1Var.F == xg1Var) {
                                        synchronized (xg1Var.a) {
                                            b = xg1Var.b;
                                            if (b == 1) {
                                                z = true;
                                            }
                                        }
                                    }
                                    if (!z) {
                                    }
                                }
                            }
                            ((gt5) k3bVar.q).j(new ujc(wjc.StoreProblemError, "Timed out waiting for the billing service to connect."));
                            return;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            xg1Var = ki1Var.F;
                            if (xg1Var != null) {
                                synchronized (ki1Var) {
                                    if (ki1Var.F == xg1Var) {
                                        synchronized (xg1Var.a) {
                                            b = xg1Var.b;
                                            if (b == 1) {
                                                z = true;
                                            }
                                        }
                                    }
                                    if (!z) {
                                    }
                                }
                            }
                            ((gt5) k3bVar.q).j(new ujc(wjc.StoreProblemError, "Timed out waiting for the billing service to connect."));
                            return;
                        default:
                            qp3.c();
                            return;
                    }
                }
                return;
            case 4:
                gck gckVar = (gck) this.t;
                String string = ((UUID) this.u).toString();
                string.getClass();
                ual.h(gckVar, string);
                return;
            case 5:
                List list = (List) this.t;
                u53 u53Var = (u53) this.u;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((zc1) it.next()).a(u53Var.e);
                }
                return;
            case 6:
                ((qe3) this.t).a((z23) this.u);
                return;
            case 7:
                Callable callable = (Callable) this.t;
                d04 d04Var = (d04) ((ehd) this.u).q;
                try {
                    d04Var.k(callable.call());
                    return;
                } catch (Exception e) {
                    d04Var.l(e);
                    return;
                }
            case 8:
                ((k6e) this.t).h((bpa) this.u, woi.a);
                return;
            case 9:
                ssb ssbVar = (ssb) this.t;
                bck bckVar = (bck) this.u;
                synchronized (ssbVar.k) {
                    arrayList = new ArrayList(ssbVar.j);
                    break;
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((h05) obj).b(bckVar, false);
                }
                return;
            case 10:
                ((u80) this.t).m((Typeface) this.u);
                return;
            case 11:
                ((te3) this.t).a((er0) this.u);
                return;
            case 12:
                tgk tgkVar = (tgk) this.t;
                String str2 = (String) this.u;
                f9j f9jVar = tgkVar.a;
                Iterator<T> it2 = f9jVar.getListeners().iterator();
                while (it2.hasNext()) {
                    ((b4) it2.next()).e(f9jVar.getInstance(), str2);
                }
                return;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                tgk tgkVar2 = (tgk) this.t;
                wkb wkbVar = (wkb) this.u;
                f9j f9jVar2 = tgkVar2.a;
                Iterator<T> it3 = f9jVar2.getListeners().iterator();
                while (it3.hasNext()) {
                    ((b4) it3.next()).b(f9jVar2.getInstance(), wkbVar);
                }
                return;
            default:
                tgk tgkVar3 = (tgk) this.t;
                xkb xkbVar = (xkb) this.u;
                f9j f9jVar3 = tgkVar3.a;
                Iterator<T> it4 = f9jVar3.getListeners().iterator();
                while (it4.hasNext()) {
                    ((b4) it4.next()).d(f9jVar3.getInstance(), xkbVar);
                }
                return;
        }
    }
}
