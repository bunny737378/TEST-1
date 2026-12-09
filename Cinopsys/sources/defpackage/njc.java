package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class njc implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ njc(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        oba obaVar;
        byte b = this.q;
        byte b2 = 12;
        Object[] objArr = 0;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                pl3 pl3Var = (pl3) obj;
                pl3Var.getClass();
                ((pc3) obj2).j(ul8.Z(pl3Var));
                return woiVar;
            case 1:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                ayc.w(ujcVar);
                ((ek1) ((j27) obj2).u).j(ujcVar);
                return woiVar;
            case 2:
                ylc ylcVar = (ylc) obj2;
                xg1 xg1Var = (xg1) obj;
                xg1Var.getClass();
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                Date date = new Date();
                v1 v1VarN = o7g.N(ylcVar.f.c);
                if (v1VarN != null) {
                    xg1Var.f(v1VarN, new c33(atomicBoolean, ylcVar, date, (byte) 3));
                } else {
                    Log.e("[Purchases] - ERROR", String.format("Invalid product type passed to %s.", Arrays.copyOf(new Object[]{"queryPurchaseHistory"}, 1)));
                    hh1 hh1VarA = ih1.a();
                    hh1VarA.q = 5;
                    zg1.e(ylcVar, hh1VarA.a(), null, null, 12);
                }
                return woiVar;
            case 3:
                final bmc bmcVar = (bmc) obj2;
                xg1 xg1Var2 = (xg1) obj;
                xg1Var2.getClass();
                final String str = bmcVar.f.d;
                v1 v1VarN2 = o7g.N(str);
                if (v1VarN2 != null) {
                    final cc ccVar = new cc(bmcVar, b2);
                    final AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                    final Date date2 = new Date();
                    xg1Var2.f(v1VarN2, new wkc() { // from class: amc
                        @Override // defpackage.wkc
                        public final void b(ih1 ih1Var, List list) {
                            ih1Var.getClass();
                            list.getClass();
                            if (!atomicBoolean2.getAndSet(true)) {
                                ArrayList arrayList = new ArrayList();
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    vl2.x0(arrayList, ((yhc) it.next()).e());
                                }
                                m64 m64Var = bmcVar.f.b;
                                if (m64Var != null) {
                                    int i = ih1Var.a;
                                    String str2 = ih1Var.c;
                                    str2.getClass();
                                    xw2 xw2Var = uk4.t;
                                    m64Var.c(e64.GOOGLE_QUERY_PURCHASES_REQUEST, jk8.S(new k3b("product_type_queried", str), new k3b("billing_response_code", Integer.valueOf(i)), new k3b("billing_debug_message", str2), new k3b("response_time_millis", Long.valueOf(uk4.d(v7h.L(date2, new Date())))), new k3b("found_product_ids", arrayList)));
                                }
                                ccVar.b(ih1Var, list);
                                return;
                            }
                            qe8 qe8Var = qe8.GOOGLE_ERROR;
                            ei1 ei1Var = new ei1(qe8Var, ih1Var, (byte) 6);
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
                    });
                } else {
                    Log.e("[Purchases] - ERROR", String.format("Invalid product type passed to %s.", Arrays.copyOf(new Object[]{"queryPurchasesByType"}, 1)));
                    hh1 hh1VarA2 = ih1.a();
                    hh1VarA2.q = 5;
                    zg1.e(bmcVar, hh1VarA2.a(), np4.q, null, 12);
                }
                return woiVar;
            case 4:
                rnc rncVar = (rnc) obj;
                rncVar.getClass();
                return rnc.a(rncVar, false, false, null, null, null, null, null, null, null, null, null, null, null, ((snc) obj2).a, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -8193, 4095);
            case 5:
                rnc rncVar2 = (rnc) obj;
                rncVar2.getClass();
                return rnc.a(rncVar2, false, false, null, null, null, null, null, null, null, null, null, null, null, null, (xni) obj2, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -16385, 4095);
            case 6:
                ((kd4) obj).getClass();
                return new mu((qoc) obj2, (byte) 10);
            case 7:
                nrc nrcVar = (nrc) obj;
                nrcVar.getClass();
                nrc nrcVar2 = (nrc) ((src) obj2);
                return Boolean.valueOf(e77.i(nrcVar.c, nrcVar2.c) && nrcVar.d == nrcVar2.d && nrcVar.e == nrcVar2.e);
            case 8:
                zxc zxcVar = (zxc) obj2;
                Throwable th = (Throwable) obj;
                if (th != null) {
                    CancellationException cancellationExceptionB = th instanceof CancellationException ? (CancellationException) th : null;
                    if (cancellationExceptionB == null) {
                        String message = th.getMessage();
                        if (message == null) {
                            message = "Channel was cancelled";
                        }
                        cancellationExceptionB = v76.b(message, th);
                    }
                    zxcVar.e(cancellationExceptionB);
                }
                return woiVar;
            case 9:
                ((y0d) obj2).a((gm4) obj);
                return woiVar;
            case 10:
                ((l76) obj2).a(0);
                return woiVar;
            case 11:
                bjd bjdVar = (bjd) obj;
                bjdVar.getClass();
                bn1.X(new lbc((byte) 16, (ja3) (objArr == true ? 1 : 0), obj2, (Object) bjdVar));
                return woiVar;
            case 12:
                rr5 rr5Var = (rr5) obj;
                rr5Var.getClass();
                ((bm2) obj2).x = rr5Var;
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return obj == ((z3a) obj2) ? "(this)" : String.valueOf(obj);
            case 14:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                xcdVar.c(zsk.t(((Number) ((s8h) obj2).c.d()).floatValue(), 0.0f, 1.0f));
                return woiVar;
            case 15:
                jmb jmbVar = (jmb) obj;
                if (((jt9) obj2).a(jmbVar.c)) {
                    jmbVar.a();
                }
                return woiVar;
            case 16:
                ((u97) obj2).l(null);
                return woiVar;
            case 17:
                xie xieVar = (xie) obj2;
                xcd xcdVar2 = (xcd) obj;
                xcdVar2.r(xcdVar2.K.b() * xieVar.q);
                xcdVar2.s(xieVar.t);
                xcdVar2.f(xieVar.u);
                xcdVar2.d(xieVar.v);
                xcdVar2.u(xieVar.w);
                return woiVar;
            case 18:
                ome omeVar = (ome) obj;
                omeVar.getClass();
                return ome.b(omeVar, false, null, 0, null, (nz1) obj2, null, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, null, false, false, null, null, null, null, null, null, false, null, false, -33, 16383);
            case 19:
                ome omeVar2 = (ome) obj;
                omeVar2.getClass();
                return ome.b(omeVar2, false, null, 0, (bz1) obj2, null, null, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, null, false, false, null, null, null, null, null, null, false, null, false, -17, 16383);
            case 20:
                wv0 wv0Var = (wv0) obj2;
                ome omeVar3 = (ome) obj;
                omeVar3.getClass();
                deb debVar = omeVar3.M;
                return ome.b(omeVar3, false, null, 0, null, null, null, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, null, false, false, null, debVar.contains(wv0Var) ? debVar.l(wv0Var) : debVar.d(wv0Var), null, null, null, null, false, null, false, -1, 16319);
            case 21:
                ome omeVar4 = (ome) obj;
                omeVar4.getClass();
                return ome.b(omeVar4, false, null, 0, null, null, null, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, null, false, false, null, null, null, null, null, (i4) obj2, true, null, false, -1, 13311);
            case 22:
                ome omeVar5 = (ome) obj;
                omeVar5.getClass();
                return ome.b(omeVar5, false, null, 0, null, null, null, null, null, null, null, false, false, false, (f5h) obj2, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, null, false, false, null, null, null, null, null, null, false, null, false, -16385, 16383);
            case 23:
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.j(l8eVar, ((vke) obj2).a());
                return woiVar;
            case 24:
                oba obaVar2 = (oba) obj2;
                n00 n00Var = (n00) obj;
                n00Var.getClass();
                if (obaVar2 == null || (obaVar = (oba) n00Var.b()) == null || obaVar.a != obaVar2.a || obaVar.b != obaVar2.b) {
                    return n00Var.a(rn3.e0(wr4.b, h15.b), null);
                }
                sh3 sh3Var = et9.a;
                return new j83(qr4.n(new tji(200, 150, sh3Var), new rne((byte) 20)).a(qr4.f(new tji(200, 150, sh3Var), 0.0f, 2)), qr4.q(new tji(120, 150, sh3Var), new rne((byte) 21)).a(qr4.g(new tji(120, 150, sh3Var), 0.0f, 2)), rn3.l(2), 4);
            case 25:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.h = edg.v0(kadVar.a.c(upf.Companion.serializer(), (upf) obj2));
                return woiVar;
            case 26:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.h = edg.v0(kadVar2.a.c(dmf.Companion.serializer(), (dmf) obj2));
                return woiVar;
            case 27:
                kad kadVar3 = (kad) obj;
                kadVar3.getClass();
                kadVar3.h = edg.v0(kadVar3.a.c(nlf.Companion.serializer(), (nlf) obj2));
                return woiVar;
            case 28:
                kad kadVar4 = (kad) obj;
                kadVar4.getClass();
                kadVar4.h = edg.v0(kadVar4.a.c(wef.Companion.serializer(), (wef) obj2));
                return woiVar;
            default:
                kad kadVar5 = (kad) obj;
                kadVar5.getClass();
                kadVar5.h = edg.v0(kadVar5.a.c(imf.Companion.serializer(), (imf) obj2));
                return woiVar;
        }
    }
}
