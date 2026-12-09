package defpackage;

import android.util.Log;
import java.io.File;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pn6 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ pn6(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x026e  */
    /* JADX WARN: Code duplicated, block: B:94:0x02ce  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        se8 se8Var;
        String strL;
        String str;
        byte b = this.q;
        char c = 1;
        byte b2 = 3;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                jn6 jn6Var = (jn6) obj2;
                if (((Throwable) obj) != null) {
                    jn6Var.A.C(leg.e);
                }
                return woi.a;
            case 1:
                ufg ufgVar = (ufg) obj2;
                Throwable th = (Throwable) obj;
                ff8 ff8Var = mp6.a;
                if (th != null) {
                    if (v7h.d0(ff8Var)) {
                        ff8Var.f("Cancelling request because engine Job failed with error", th);
                    }
                    ufgVar.l(v76.b("Engine failed", th));
                } else {
                    ff8Var.i("Cancelling request because engine Job completed");
                    ufgVar.s0();
                }
                return woi.a;
            case 2:
                ((md4) obj2).a();
                return woi.a;
            case 3:
                z37 z37Var = (z37) obj2;
                gw0 gw0Var = z37Var.g;
                wv0 wv0Var = z37Var.a;
                gw0Var.getClass();
                wv0Var.getClass();
                return Long.valueOf(wv0Var == wv0.x ? 5000L : 300L);
            case 4:
                return Integer.valueOf(((gl7) obj2).c(((Integer) obj).intValue()));
            case 5:
                return new ch((jm7) obj2, c == true ? 1 : 0);
            case 6:
                return new ch((um7) obj2, b2);
            case 7:
                hkd hkdVar = (hkd) obj2;
                return Boolean.valueOf(hkdVar != null ? hkdVar.c(obj) : true);
            case 8:
                k49 k49Var = (k49) obj;
                k49Var.getClass();
                k49Var.a = (q29) obj2;
                return woi.a;
            case 9:
                am8 am8Var = (am8) obj;
                am8Var.getClass();
                am8Var.a = (z9a) obj2;
                return woi.a;
            case 10:
                hg1 hg1Var = (hg1) obj;
                hg1Var.getClass();
                hg1Var.a = (aaa) obj2;
                return woi.a;
            case 11:
                File file = (File) obj;
                file.getClass();
                return new x1a(zsk.H((da3) obj2), file);
            case 12:
                ((v4a) obj2).g(null);
                return woi.a;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((n6a) obj2).a.setValue((q6a) obj);
                return woi.a;
            case 14:
                ((p3a) obj2).b((qr9) obj);
                return Boolean.TRUE;
            case 15:
                lg2 lg2Var = (lg2) obj;
                lg2Var.getClass();
                List list = (List) ((xs4) obj2).c;
                list.getClass();
                lg2Var.b = list;
                return woi.a;
            case 16:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                ((pn6) obj2).j(ujcVar);
                return woi.a;
            case 17:
                ujc ujcVar2 = (ujc) obj;
                ujcVar2.getClass();
                ((pn6) obj2).j(ujcVar2);
                return woi.a;
            case 18:
                ujc ujcVar3 = (ujc) obj;
                ujcVar3.getClass();
                ((eji) obj2).e(ujcVar3, null);
                return woi.a;
            case 19:
                ltb ltbVar = (ltb) obj;
                ltbVar.getClass();
                u54 u54Var = (u54) ((lb5) obj2).v;
                synchronized (u54Var) {
                    u54Var.a.edit().putString((String) u54Var.m.getValue(), ltbVar.a().toString()).apply();
                    synchronized (u54Var) {
                        try {
                            u54Var.a.edit().putLong((String) u54Var.n.getValue(), new Date().getTime()).apply();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    se8Var = se8.DEBUG;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        q8k.i(se8Var, new StringBuilder("[Purchases] - "), "Successfully updated product entitlement mappings.");
                    }
                    return woi.a;
                }
                se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    q8k.i(se8Var, new StringBuilder("[Purchases] - "), "Successfully updated product entitlement mappings.");
                }
                return woi.a;
            case 20:
                wl3 wl3Var = (wl3) obj2;
                ujc ujcVar4 = (ujc) obj;
                ujcVar4.getClass();
                qe8 qe8Var = qe8.GOOGLE_ERROR;
                tn tnVar = new tn(qe8Var, ujcVar4, (byte) 2);
                switch (ye8.a[qe8Var.ordinal()]) {
                    case 1:
                        se8 se8Var2 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            strL = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                            str = (String) tnVar.b();
                            Log.d(strL, str);
                        }
                        if (wl3Var != null) {
                            wl3Var.j(new ymg(ujcVar4));
                        }
                        return woi.a;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) tnVar.b());
                        if (wl3Var != null) {
                            wl3Var.j(new ymg(ujcVar4));
                        }
                        return woi.a;
                    case 3:
                        se8 se8Var3 = se8.WARN;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.w(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        if (wl3Var != null) {
                            wl3Var.j(new ymg(ujcVar4));
                        }
                        return woi.a;
                    case 4:
                        se8 se8Var4 = se8.INFO;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            Log.i(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        if (wl3Var != null) {
                            wl3Var.j(new ymg(ujcVar4));
                        }
                        return woi.a;
                    case 5:
                        se8 se8Var5 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            strL = bjb.l(se8Var5, new StringBuilder("[Purchases] - "));
                            str = (String) tnVar.b();
                            Log.d(strL, str);
                        }
                        if (wl3Var != null) {
                            wl3Var.j(new ymg(ujcVar4));
                        }
                        return woi.a;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) tnVar.b());
                        if (wl3Var != null) {
                            wl3Var.j(new ymg(ujcVar4));
                        }
                        return woi.a;
                    case 7:
                        se8 se8Var6 = se8.INFO;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            Log.i(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        if (wl3Var != null) {
                            wl3Var.j(new ymg(ujcVar4));
                        }
                        return woi.a;
                    case 8:
                        se8 se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                            str = (String) tnVar.b();
                            Log.d(strL, str);
                        }
                        if (wl3Var != null) {
                            wl3Var.j(new ymg(ujcVar4));
                        }
                        return woi.a;
                    case 9:
                        se8 se8Var8 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            strL = bjb.l(se8Var8, new StringBuilder("[Purchases] - "));
                            str = (String) tnVar.b();
                            Log.d(strL, str);
                        }
                        if (wl3Var != null) {
                            wl3Var.j(new ymg(ujcVar4));
                        }
                        return woi.a;
                    case 10:
                        se8 se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        if (wl3Var != null) {
                            wl3Var.j(new ymg(ujcVar4));
                        }
                        return woi.a;
                    case 11:
                        se8 se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        if (wl3Var != null) {
                            wl3Var.j(new ymg(ujcVar4));
                        }
                        return woi.a;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) tnVar.b());
                        if (wl3Var != null) {
                            wl3Var.j(new ymg(ujcVar4));
                        }
                        return woi.a;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var11 = se8.WARN;
                        if (m23.a.compareTo(se8Var11) <= 0) {
                            Log.w(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        if (wl3Var != null) {
                            wl3Var.j(new ymg(ujcVar4));
                        }
                        return woi.a;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) tnVar.b());
                        if (wl3Var != null) {
                            wl3Var.j(new ymg(ujcVar4));
                        }
                        return woi.a;
                    default:
                        qp3.c();
                        return null;
                }
            case 21:
                lg5 lg5Var = (lg5) obj2;
                l8e l8eVar = (l8e) obj;
                if (lg5Var.b() > 0.0f) {
                    j8e.q(l8eVar, new a3c(lg5Var.b(), new ti2(0.0f, 1.0f), 0));
                }
                return woi.a;
            case 22:
                ujc ujcVar5 = (ujc) obj;
                ujcVar5.getClass();
                ((oc3) obj2).j(jn4.h0(ujcVar5));
                return woi.a;
            case 23:
                pl3 pl3Var = (pl3) obj;
                pl3Var.getClass();
                ((oc3) obj2).j(ul8.Z(pl3Var));
                return woi.a;
            case 24:
                ujc ujcVar6 = (ujc) obj;
                ujcVar6.getClass();
                ((oc3) obj2).j(jn4.h0(ujcVar6));
                return woi.a;
            case 25:
                pl3 pl3Var2 = (pl3) obj;
                pl3Var2.getClass();
                ((oc3) obj2).j(ul8.Z(pl3Var2));
                return woi.a;
            case 26:
                hpc hpcVar = (hpc) obj2;
                Double d = (Double) obj;
                double dDoubleValue = d.doubleValue();
                fpc fpcVar = hpcVar.b;
                gpc gpcVar = (gpc) fpcVar.i.q.getValue();
                if (gpcVar != null) {
                    i53.A(e9e.r(hpcVar), null, null, new bm1(gpcVar, hpcVar, ul8.Q(dDoubleValue), dDoubleValue % 1.0d == 0.0d ? null : d, null, (byte) 6), 3);
                    fpcVar.h.j(null);
                }
                return woi.a;
            case 27:
                ((r13) obj2).c(obj);
                return woi.a;
            case 28:
                p0d p0dVar = (p0d) obj2;
                Throwable th3 = (Throwable) obj;
                CancellationException cancellationExceptionB = v76.b("Recomposer effect job completed", th3);
                synchronized (p0dVar.d) {
                    u97 u97Var = p0dVar.e;
                    if (u97Var != null) {
                        n5g n5gVar = p0dVar.v;
                        j0d j0dVar = j0d.t;
                        n5gVar.getClass();
                        n5gVar.n(null, j0dVar);
                        u97Var.l(cancellationExceptionB);
                        p0dVar.s = null;
                        u97Var.W(new xva(p0dVar, th3, (byte) 23));
                    } else {
                        p0dVar.f = cancellationExceptionB;
                        n5g n5gVar2 = p0dVar.v;
                        j0d j0dVar2 = j0d.q;
                        n5gVar2.getClass();
                        n5gVar2.n(null, j0dVar2);
                    }
                }
                return woi.a;
            default:
                ((mzf) obj2).remove(obj);
                return woi.a;
        }
    }

    public /* synthetic */ pn6(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
    }
}
