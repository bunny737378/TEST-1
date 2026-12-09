package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.Window;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ma0 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ ma0(fsc fscVar, y82 y82Var, lz3 lz3Var, String str) {
        this.q = (byte) 11;
        this.t = fscVar;
        this.u = lz3Var;
        this.v = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r6v4, types: [a3b] */
    /* JADX WARN: Type inference failed for: r6v5, types: [a3b] */
    /* JADX WARN: Type inference failed for: r6v6, types: [a3b] */
    /* JADX WARN: Type inference failed for: r6v7, types: [a3b] */
    @Override // defpackage.et5
    public final Object b() {
        int i;
        b1d b1dVarA;
        b1d b1dVarA2;
        LinkedHashMap linkedHashMap;
        String strL;
        String str;
        ick jakVar;
        ick jakVar2;
        boolean z;
        byte b = 4;
        int i2 = 0;
        z = false;
        z = false;
        boolean z2 = false;
        a3b a3bVar = 0;
        switch (this.q) {
            case 0:
                la0 la0Var = (la0) this.t;
                et5 et5Var = (et5) this.u;
                ((e4a) this.v).setValue(Boolean.TRUE);
                i53.A(la0Var.b, null, null, new k6(la0Var, (ja3) a3bVar, b), 3);
                et5Var.b();
                return woi.a;
            case 1:
                mu0 mu0Var = (mu0) this.t;
                bm2 bm2Var = (bm2) this.u;
                m1d m1dVar = (m1d) this.v;
                mu0Var.a();
                vk0 vk0Var = (vk0) bm2Var.v;
                int i3 = m1dVar.q;
                do {
                    i = vk0Var.get();
                } while (!vk0Var.compareAndSet(i, ((i >>> 27) & 15) == i3 ? i - 1 : i));
                return woi.a;
            case 2:
                a6a a6aVar = (a6a) this.t;
                ze zeVar = (ze) this.u;
                gt5 gt5Var = (gt5) this.v;
                uc2 uc2VarC = sy1.C(a6aVar, zeVar);
                if (uc2VarC != null) {
                    gt5Var.j(uc2VarC);
                }
                return woi.a;
            case 3:
                m32 m32Var = (m32) this.t;
                i76 i76Var = (i76) this.u;
                si siVar = (si) this.v;
                bf3 bf3Var = m32Var.b;
                bf3Var.getClass();
                return bf3Var.k(siVar.h.d, i76Var.a());
            case 4:
                o1d o1dVar = (o1d) this.t;
                ArrayList arrayList = (ArrayList) this.u;
                da6 da6Var = (da6) this.v;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (jn4.S(da6Var, (w96) ((k3b) obj).t)) {
                        arrayList2.add(obj);
                    }
                }
                o1dVar.q = arrayList2;
                return woi.a;
            case 5:
                List list = (List) this.t;
                qx3 qx3Var = (qx3) this.u;
                e4a e4aVar = (e4a) this.v;
                tj6 tj6Var = (tj6) ql2.N0(((c4b) qx3Var.e.u).h(), list);
                int i4 = tj6Var == null ? -1 : rj6.a[tj6Var.ordinal()];
                if (i4 != -1) {
                    if (i4 == 1) {
                        a3bVar = ((uj6) e4aVar.getValue()).a;
                    } else if (i4 == 2) {
                        a3bVar = ((uj6) e4aVar.getValue()).b;
                    } else if (i4 == 3) {
                        a3bVar = ((uj6) e4aVar.getValue()).c;
                    } else {
                        if (i4 != 4) {
                            qp3.c();
                            return null;
                        }
                        a3bVar = ((uj6) e4aVar.getValue()).d;
                    }
                }
                if (((uj6) e4aVar.getValue()).s && a3bVar != 0 && (!a3bVar.a.isEmpty() || a3bVar.e != null)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 6:
                return new g2b((wt5) ((e4a) this.v).getValue(), (gt5) ((e4a) this.t).getValue(), ((Number) ((et5) this.u).b()).intValue());
            case 7:
                hn9 hn9Var = (hn9) this.t;
                p6b p6bVar = (p6b) this.u;
                String str2 = (String) this.v;
                hn9Var.b.l(p6bVar);
                hn9Var.b.l(hn9Var.c(str2));
                return woi.a;
            case 8:
                gt5 gt5Var2 = (gt5) this.t;
                gca gcaVar = (gca) this.u;
                j1d j1dVar = (j1d) this.v;
                b1d b1dVar = b1d.e;
                xcd xcdVar = gca.r0;
                gt5Var2.j(xcdVar);
                boolean zI = e77.i(gcaVar.d0, xcdVar.F);
                Object[] objArr = gcaVar.g0 != xcdVar.G ? 1 : 0;
                uua uuaVarA = xcdVar.F.a(xcdVar.I, xcdVar.L, xcdVar.K);
                xcdVar.O = uuaVarA;
                boolean zI2 = e77.i(gcaVar.f0, uuaVarA != null ? uuaVarA.a() : null);
                j1dVar.q = !zI2;
                if (!zI || objArr != 0 || !zI2) {
                    gcaVar.d0 = xcdVar.F;
                    gcaVar.g0 = xcdVar.G;
                    uua uuaVar = xcdVar.O;
                    if (uuaVar == null || (b1dVarA = uuaVar.a()) == null) {
                        b1dVarA = b1dVar;
                    }
                    gcaVar.f0 = b1dVarA;
                    uua uuaVar2 = xcdVar.O;
                    if (uuaVar2 != null && (b1dVarA2 = uuaVar2.a()) != null) {
                        w47 w47VarB0 = jn4.b0(b1dVarA2);
                        b1dVar = new b1d(w47VarB0.a, w47VarB0.b, w47VarB0.c, w47VarB0.d);
                    }
                    gcaVar.e0 = b1dVar;
                    if (gcaVar.h0 && (objArr != 0 || (gcaVar.g0 && !zI))) {
                        gcaVar.M.H();
                    }
                }
                gcaVar.h0 = true;
                return woi.a;
            case 9:
                n6a n6aVar = (n6a) this.t;
                iod iodVar = (iod) this.u;
                List list2 = (List) this.v;
                mp4 mp4Var = mp4.q;
                n6aVar.c.setValue(iodVar);
                n6aVar.b.setValue(list2);
                n6aVar.d.setValue(mp4Var);
                return woi.a;
            case 10:
                Context context = (Context) this.t;
                oae oaeVar = (oae) this.u;
                ez1.P(context, ((xv0) jk8.R((wv0) this.v, oaeVar.c)).c());
                oaeVar.b.c.n(null, Boolean.TRUE);
                return woi.a;
            case 11:
                woi woiVar = woi.a;
                fsc fscVar = (fsc) this.t;
                lz3 lz3Var = (lz3) this.u;
                String str3 = (String) this.v;
                y9e y9eVar = (y9e) fscVar.t;
                synchronized (y9eVar) {
                    Map mapK = y9eVar.k();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(kk8.Q(mapK.size()));
                    for (Object obj2 : mapK.entrySet()) {
                        Object key = ((Map.Entry) obj2).getKey();
                        Map.Entry entry = (Map.Entry) obj2;
                        linkedHashMap2.put(key, y9e.j((String) entry.getKey(), (Map) entry.getValue()));
                    }
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                        if (!((Map) entry2.getValue()).isEmpty()) {
                            linkedHashMap.put(entry2.getKey(), entry2.getValue());
                        }
                        break;
                    }
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                    if (!xcg.X0((String) entry3.getKey())) {
                        linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                    }
                }
                if (linkedHashMap3.isEmpty()) {
                    qe8 qe8Var = qe8.DEBUG;
                    skc skcVar = new skc(qe8Var, (byte) 12);
                    switch (ye8.a[qe8Var.ordinal()]) {
                        case 1:
                            se8 se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str = (String) skcVar.b();
                                Log.d(strL, str);
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 3:
                            se8 se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 4:
                            se8 se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 5:
                            se8 se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str = (String) skcVar.b();
                                Log.d(strL, str);
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 7:
                            se8 se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 8:
                            se8 se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str = (String) skcVar.b();
                                Log.d(strL, str);
                            }
                            break;
                        case 9:
                            se8 se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str = (String) skcVar.b();
                                Log.d(strL, str);
                            }
                            break;
                        case 10:
                            se8 se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 11:
                            se8 se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8 se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        default:
                            qp3.c();
                            return null;
                    }
                } else {
                    int size2 = linkedHashMap3.size();
                    m1d m1dVar2 = new m1d();
                    for (Map.Entry entry4 : linkedHashMap3.entrySet()) {
                        String str4 = (String) entry4.getKey();
                        Map map = (Map) entry4.getValue();
                        p26 p26Var = (p26) fscVar.u;
                        Map mapT = k2g.T(map);
                        int i5 = size2;
                        y82 y82Var = null;
                        oz ozVar = new oz(fscVar, str4, map, str3, m1dVar2, y82Var, i5);
                        String str5 = str3;
                        m1d m1dVar3 = m1dVar2;
                        size2 = i5;
                        pp5 pp5Var = new pp5(fscVar, str4, map, m1dVar3, y82Var, size2);
                        str4.getClass();
                        lz3Var.getClass();
                        gy0 gy0Var = (gy0) p26Var.t;
                        oq4 oq4Var = new oq4(str4);
                        Map mapSingletonMap = Collections.singletonMap("attributes", mapT);
                        mapSingletonMap.getClass();
                        gy0.o(new uv0(gy0Var, oq4Var, mapSingletonMap, str4, new tof((Object) pp5Var, (byte) 8), new ixe((Object) ozVar, (Object) pp5Var, (byte) 5)), (sc4) gy0Var.t, lz3Var);
                        m1dVar2 = m1dVar3;
                        str3 = str5;
                    }
                }
                return woiVar;
            case 12:
                View view = (View) this.t;
                hc2 hc2Var = (hc2) this.u;
                s9g s9gVar = (s9g) this.v;
                Context context2 = view.getContext();
                context2.getClass();
                Window window = ((Activity) context2).getWindow();
                window.setStatusBarColor(rn3.Y(0L));
                window.setNavigationBarColor(rn3.Y(0L));
                boolean z3 = !hc2Var.l;
                vgl vglVar = new vgl(view);
                int i6 = Build.VERSION.SDK_INT;
                if (i6 >= 35) {
                    jakVar = new lak(window, vglVar);
                } else if (i6 >= 30) {
                    jakVar = new kak(window, vglVar);
                } else {
                    jakVar = i6 >= 26 ? new jak(window, vglVar) : new iak(window, vglVar);
                }
                Boolean bool = (Boolean) s9gVar.b.getValue();
                jakVar.w0(bool != null ? bool.booleanValue() : z3);
                vgl vglVar2 = new vgl(view);
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 35) {
                    jakVar2 = new lak(window, vglVar2);
                } else if (i7 >= 30) {
                    jakVar2 = new kak(window, vglVar2);
                } else {
                    jakVar2 = i7 >= 26 ? new jak(window, vglVar2) : new iak(window, vglVar2);
                }
                jakVar2.v0(z3);
                return woi.a;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                o0 o0Var = (o0) this.t;
                ev evVar = (ev) this.u;
                vbd vbdVar = (vbd) this.v;
                o0Var.removeOnAttachStateChangeListener(evVar);
                nal.s(o0Var).a.remove(vbdVar);
                return woi.a;
            default:
                final gck gckVar = (gck) this.t;
                String str6 = (String) this.u;
                ncb ncbVar = (ncb) this.v;
                woi woiVar2 = woi.a;
                gdk gdkVarW = gckVar.c.w();
                List listF = gdkVarW.f(str6);
                if (listF.size() > 1) {
                    throw new UnsupportedOperationException("Can't apply UPDATE policy to the chains of work.");
                }
                zck zckVar = (zck) ql2.M0(listF);
                if (zckVar == null) {
                    hr4.a(new ubk(gckVar, str6, y05.t, bn1.N(ncbVar), 0));
                } else {
                    String str7 = zckVar.a;
                    bdk bdkVarE = gdkVarW.e(str7);
                    if (bdkVarE == null) {
                        ds.r(bjb.q("WorkSpec with ", str7, ", that matches a name \"", str6, "\", wasn't found"));
                        return null;
                    }
                    if (!bdkVarE.c()) {
                        throw new UnsupportedOperationException("Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
                    }
                    if (zckVar.b == dck.x) {
                        gdkVarW.c(str7);
                        hr4.a(new ubk(gckVar, str6, y05.t, bn1.N(ncbVar), 0));
                    } else {
                        final bdk bdkVarB = bdk.b(ncbVar.b, zckVar.a, null, null, null, 0, 0L, 0, 0, 0L, 0, 33554430);
                        ssb ssbVar = gckVar.f;
                        ssbVar.getClass();
                        final WorkDatabase workDatabase = gckVar.c;
                        workDatabase.getClass();
                        n33 n33Var = gckVar.b;
                        n33Var.getClass();
                        final List list3 = gckVar.e;
                        list3.getClass();
                        final Set set = ncbVar.c;
                        final String str8 = bdkVarB.a;
                        final bdk bdkVarE2 = workDatabase.w().e(str8);
                        if (bdkVarE2 == null) {
                            ds.i(lra.p("Worker with ", str8, " doesn't exist"));
                            return null;
                        }
                        if (!bdkVarE2.b.a()) {
                            if (bdkVarE2.c() ^ bdkVarB.c()) {
                                throw new UnsupportedOperationException("Can't update " + (bdkVarE2.c() ? "Periodic" : "OneTime") + " Worker to " + ((Object) (bdkVarB.c() ? "Periodic" : "OneTime")) + " Worker. Update operation must preserve worker's type.");
                            }
                            synchronized (ssbVar.k) {
                                z = ssbVar.c(str8) != null;
                                break;
                            }
                            if (!z) {
                                Iterator it = list3.iterator();
                                while (it.hasNext()) {
                                    ((mod) it.next()).d(str8);
                                }
                            }
                            final boolean z4 = z;
                            workDatabase.o(new Runnable(str8, bdkVarE2, bdkVarB, list3, set, z4, gckVar) { // from class: mdk
                                public final /* synthetic */ String t;
                                public final /* synthetic */ bdk u;
                                public final /* synthetic */ bdk v;
                                public final /* synthetic */ List w;
                                public final /* synthetic */ Set x;
                                public final /* synthetic */ boolean y;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    WorkDatabase workDatabase2 = this.q;
                                    gdk gdkVarW2 = workDatabase2.w();
                                    idk idkVarX = workDatabase2.x();
                                    bdk bdkVar = this.u;
                                    dck dckVar = bdkVar.b;
                                    int i8 = bdkVar.k;
                                    long j = bdkVar.n;
                                    int i9 = bdkVar.t + 1;
                                    int i10 = bdkVar.s;
                                    long j2 = bdkVar.u;
                                    int i11 = bdkVar.v;
                                    bdk bdkVar2 = this.v;
                                    bdk bdkVarB2 = bdk.b(bdkVar2, null, dckVar, null, null, i8, j, i10, i9, j2, i11, 29613053);
                                    if (bdkVar2.v == 1) {
                                        bdkVarB2.u = bdkVar2.u;
                                        bdkVarB2.v++;
                                    }
                                    bdk bdkVarQ0 = qgl.q0(this.w, bdkVarB2);
                                    gdkVarW2.getClass();
                                    bki.P(gdkVarW2.a, false, true, new iqd(gdkVarW2, bdkVarQ0));
                                    idkVarX.getClass();
                                    String str9 = this.t;
                                    str9.getClass();
                                    bki.P(idkVarX.a, false, true, new e60(str9, (byte) 21));
                                    idkVarX.a(str9, this.x);
                                    if (this.y) {
                                        return;
                                    }
                                    gdkVarW2.g(str9, -1L);
                                    tck tckVarV = workDatabase2.v();
                                    tckVarV.getClass();
                                    bki.P(tckVarV.a, false, true, new e60(str9, (byte) 11));
                                }
                            });
                            if (!z4) {
                                pod.b(n33Var, workDatabase, list3);
                            }
                        }
                    }
                }
                return woiVar2;
        }
    }

    public /* synthetic */ ma0(e4a e4aVar, e4a e4aVar2, et5 et5Var) {
        this.q = (byte) 6;
        this.v = e4aVar;
        this.t = e4aVar2;
        this.u = et5Var;
    }

    public /* synthetic */ ma0(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }
}
