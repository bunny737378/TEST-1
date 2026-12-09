package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.Socket;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class gy0 implements a1g, igc, hxi, lgc {
    public final /* synthetic */ byte q;
    public Object t;
    public Object u;
    public Object v;
    public Object w;

    public gy0(Application application, it6 it6Var) {
        yik yikVar;
        this.q = (byte) 1;
        try {
            yikVar = new yik(application, yik.l, e50.a, a36.c);
        } catch (NoClassDefFoundError e) {
            Log.e("[Purchases] - ERROR", "Cannot find Blockstore at runtime. Disabling automatic backups.", e);
            yikVar = null;
        }
        ufg ufgVarQ = jn4.q();
        ay3 ay3Var = xc4.a;
        da3 da3VarA = bv3.a(i53.G(ufgVarQ, gx3.u.i0(1)));
        da3 da3VarA2 = bv3.a(i53.G(jn4.q(), ji8.a));
        it6Var.getClass();
        this.t = it6Var;
        this.u = yikVar;
        this.v = da3VarA;
        this.w = da3VarA2;
    }

    public static final void f(gy0 gy0Var, et5 et5Var) {
        i53.A((hc3) gy0Var.w, null, null, new dk1(et5Var, null, (byte) 0), 3);
    }

    public static void o(v21 v21Var, sc4 sc4Var, lz3 lz3Var) {
        boolean zIsShutdown;
        sc4Var.getClass();
        lz3Var.getClass();
        synchronized (((ExecutorService) sc4Var.b)) {
            zIsShutdown = ((ExecutorService) sc4Var.b).isShutdown();
        }
        if (zIsShutdown) {
            Log.e("[Purchases] - ERROR", "Enqueuing operation in closed dispatcher.");
        } else {
            sc4Var.a(v21Var, lz3Var);
        }
    }

    public static LinkedHashSet q(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("offerings");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONArray jSONArray2 = jSONArray.getJSONObject(i).getJSONArray("packages");
            int length2 = jSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                String strOptString = jSONArray2.getJSONObject(i2).optString("platform_product_identifier");
                strOptString.getClass();
                if (xcg.X0(strOptString)) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    linkedHashSet.add(strOptString);
                }
            }
        }
        return linkedHashSet;
    }

    public final void A(cr5 cr5Var) {
        iq5 iq5VarJ = cr5Var.j();
        if (iq5VarJ.S) {
            ((yq5) this.w).g(iq5VarJ);
        }
        if (((cr5) ((HashMap) this.u).put(iq5VarJ.w, null)) == null || !wq5.F(2)) {
            return;
        }
        Log.v("FragmentManager", "Removed fragment from active set " + iq5VarJ);
    }

    public final void B(pl3 pl3Var, String str) {
        yxi yxiVar;
        pl3Var.getClass();
        str.getClass();
        String strF = ((it6) this.v).f();
        if (str.equals(strF)) {
            synchronized (this) {
            }
            m64 m64Var = (m64) this.w;
            if (m64Var == null || (yxiVar = pl3Var.q.t) == yxi.NOT_REQUESTED) {
                return;
            }
            e64 e64Var = e64.CUSTOMER_INFO_VERIFICATION_RESULT;
            Map mapSingletonMap = Collections.singletonMap("verification_result", yxiVar.name());
            mapSingletonMap.getClass();
            m64Var.c(e64Var, mapSingletonMap);
            return;
        }
        qe8 qe8Var = qe8.DEBUG;
        dm3 dm3Var = new dm3(qe8Var, str, strF, (byte) 0);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) dm3Var.b());
                }
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) dm3Var.b());
                break;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) dm3Var.b());
                }
                break;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) dm3Var.b());
                }
                break;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) dm3Var.b());
                }
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) dm3Var.b());
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) dm3Var.b());
                }
                break;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) dm3Var.b());
                }
                break;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) dm3Var.b());
                }
                break;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) dm3Var.b());
                }
                break;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) dm3Var.b());
                }
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) dm3Var.b());
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) dm3Var.b());
                }
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) dm3Var.b());
                break;
            default:
                qp3.c();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ee  */
    public final void C(Collection collection) throws IOException {
        Object obj;
        String str;
        String str2;
        collection.getClass();
        Collection collection2 = collection;
        ArrayList arrayList = new ArrayList(rl2.t0(collection2, 10));
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(((lmi) it.next()).b());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            if (obj2 instanceof jmi) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (true) {
            String str3 = null;
            if (i3 >= size2) {
                break;
            }
            Object obj3 = arrayList2.get(i3);
            i3++;
            jmi jmiVar = (jmi) obj3;
            if (hz1.D0(jmiVar) instanceof bcd) {
                Context context = (Context) this.t;
                if (jmiVar.b().length() != 0) {
                    if (!((Set) this.w).contains(jmiVar.b())) {
                        if (context.getResources().getIdentifier(jmiVar.b(), "font", context.getPackageName()) == 0) {
                            String strB = jmiVar.b();
                            if (!edg.w0(strB, ".ttf", false)) {
                                strB = strB.concat(".ttf");
                            }
                            for (String str4 : (List) this.v) {
                                String[] list = context.getResources().getAssets().list(str4);
                                if (list != null) {
                                    int length = list.length;
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= length) {
                                            str2 = null;
                                            break;
                                        }
                                        str2 = list[i4];
                                        if (e77.i(str2, strB)) {
                                            break;
                                        } else {
                                            i4++;
                                        }
                                    }
                                    if (str2 != null) {
                                        str = str4 + '/' + str2;
                                    } else {
                                        str = null;
                                    }
                                } else {
                                    str = null;
                                }
                                if (str != null) {
                                    str3 = str;
                                    break;
                                }
                            }
                            if (str3 == null) {
                            }
                        }
                    }
                }
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList3.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj4 = arrayList3.get(i5);
            int i6 = i5 + 1;
            jmi jmiVar2 = (jmi) obj4;
            try {
                new URL(jmiVar2.a());
                arrayList4.add(obj4);
            } catch (MalformedURLException e) {
                Log.e("[Purchases] - ERROR", "Malformed URL for font: " + jmiVar2.b() + ". Skipping download.", e);
            }
            i5 = i6;
        }
        int size4 = arrayList4.size();
        while (i < size4) {
            Object obj5 = arrayList4.get(i);
            i++;
            jmi jmiVar3 = (jmi) obj5;
            tq0 tq0Var = (tq0) this.u;
            jmiVar3.getClass();
            ccd ccdVarD0 = hz1.D0(jmiVar3);
            if (ccdVarD0 instanceof bcd) {
                ye4 ye4Var = (ye4) ((bcd) ccdVarD0).a;
                synchronized (tq0Var.g) {
                    obj = ((LinkedHashMap) tq0Var.i).get((String) ((LinkedHashMap) tq0Var.h).get(ye4Var));
                }
                if (obj != null) {
                    List listB = ((af4) obj).b();
                    if (!listB.isEmpty()) {
                        Iterator it2 = listB.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (!((ze4) it2.next()).a().exists()) {
                                    se8 se8Var = se8.WARN;
                                    if (m23.a.compareTo(se8Var) <= 0) {
                                        Log.w(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Cached font files missing for " + ((af4) obj).a() + ", re-downloading");
                                    }
                                    synchronized (tq0Var.g) {
                                        if (((LinkedHashMap) tq0Var.i).get(((af4) obj).a()) == obj) {
                                            ((LinkedHashMap) tq0Var.i).remove(((af4) obj).a());
                                            Set setEntrySet = ((LinkedHashMap) tq0Var.h).entrySet();
                                            setEntrySet.getClass();
                                            Iterator it3 = setEntrySet.iterator();
                                            while (it3.hasNext()) {
                                                Map.Entry entry = (Map.Entry) it3.next();
                                                entry.getClass();
                                                if (e77.i(entry.getValue(), ((af4) obj).a)) {
                                                    it3.remove();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                i53.A((hc3) tq0Var.b, null, null, new xh(tq0Var, ye4Var.d(), ye4Var.a(), ye4Var, null, (byte) 8), 3);
            } else if (!(ccdVarD0 instanceof zbd)) {
                qp3.c();
                return;
            } else {
                String str5 = (String) ((zbd) ccdVarD0).a();
                str5.getClass();
                Log.e("[Purchases] - ERROR", str5);
            }
        }
    }

    @Override // defpackage.a1g
    public final ssf D() {
        return (fy3) this.w;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x0019, B:12:0x0028, B:13:0x003b), top: B:20:0x0001 }] */
    public final synchronized void E(gt5 gt5Var) {
        if (((gt5) this.w) != null) {
            File fileE = ((lo4) this.t).e((String) this.u);
            if (!fileE.exists() || fileE.length() == 0) {
                gt5Var.j(sp4.a);
            } else {
                ((lo4) this.t).f((String) this.u, new ju0((Object) gt5Var, (Object) this, (byte) 9));
            }
        } else {
            gt5Var.j(sp4.a);
        }
    }

    public final void F(v06 v06Var, f56 f56Var) {
        j56 j56Var = ((j56[]) this.t)[v06Var.ordinal()];
        f56 f56Var2 = ((f56[]) this.u)[v06Var.ordinal()];
        if (f56Var2 != null) {
            f56Var = f56Var2;
        }
        v06[] v06VarArr = kz5.a;
        if (j56Var != null && !j56Var.s && f56Var != null) {
            f56Var.a(j56Var);
        }
        G(v06Var, null);
    }

    public final void G(v06 v06Var, j56 j56Var) {
        j56[] j56VarArr = (j56[]) this.t;
        if (j56VarArr[v06Var.ordinal()] != j56Var) {
            ((f56[]) this.u)[v06Var.ordinal()] = null;
        }
        j56VarArr[v06Var.ordinal()] = j56Var;
    }

    public final void H() {
        synchronized (this) {
        }
    }

    public final Object I(Map map, String str, cr crVar) {
        yik yikVar = (yik) this.u;
        woi woiVar = woi.a;
        if (yikVar != null) {
            if (map.get("com.revenuecat.purchases.app_user_id") != null) {
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    q8k.i(se8Var, new StringBuilder("[Purchases] - "), "Block store: Not storing user id since there is one already present.");
                    return woiVar;
                }
            } else {
                int size = map.size();
                se8 se8Var2 = se8.DEBUG;
                if (size < 16) {
                    if (m23.a.compareTo(se8Var2) <= 0) {
                        Log.d(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), "Block store: Storing UserID: " + str + " in Block store.");
                    }
                    xfl xflVar = new xfl();
                    byte[] bytes = str.getBytes(g52.a);
                    bytes.getClass();
                    xflVar.k(bytes);
                    xflVar.l();
                    xflVar.m();
                    lag lagVarF = xflVar.f();
                    fy1 fy1Var = new fy1(1, ayc.J(crVar));
                    fy1Var.w();
                    iyg iygVarB = iyg.b();
                    iygVarB.a = new a85[]{s06.e, s06.f};
                    iygVarB.d = new z8a(yikVar, lagVarF, (byte) 22);
                    iygVarB.c = (short) 1645;
                    iygVarB.b = false;
                    nfl nflVarB = yikVar.b(1, iygVarB.a());
                    gk1 gk1Var = new gk1(new g6(fy1Var, str, (byte) 11));
                    nflVarB.getClass();
                    vjd vjdVar = lyg.a;
                    nflVarB.d(vjdVar, gk1Var);
                    nflVarB.c(vjdVar, new fk1(fy1Var, (byte) 1));
                    Object objT = fy1Var.t();
                    if (objT == jc3.q) {
                        return objT;
                    }
                } else if (m23.a.compareTo(se8Var2) <= 0) {
                    q8k.i(se8Var2, new StringBuilder("[Purchases] - "), "Block store: Not storing user id since block store is already full.");
                    return woiVar;
                }
            }
        }
        return woiVar;
    }

    public final void J(pl3 pl3Var) {
        pl3Var.getClass();
        if (((yik) this.u) != null) {
            String strF = ((it6) this.t).f();
            if (!it6.j.e(strF) || ((Set) pl3Var.G.getValue()).isEmpty()) {
                return;
            }
            i53.A((hc3) this.v, null, null, new cr((byte) 6, null, this, strF), 3);
        }
    }

    public final void K(v4g v4gVar) {
        v4gVar.getClass();
        xh1 xh1Var = new xh1(this, v4gVar, (byte) 16);
        synchronized (this.v) {
        }
        ((Handler) ((p26) this.t).t).postDelayed(xh1Var, 5400000L);
    }

    public final void a(iq5 iq5Var) {
        if (((ArrayList) this.t).contains(iq5Var)) {
            w46.u("Fragment already added: ", iq5Var);
            return;
        }
        synchronized (((ArrayList) this.t)) {
            ((ArrayList) this.t).add(iq5Var);
        }
        iq5Var.C = true;
    }

    @Override // defpackage.a1g
    public final l1g c() {
        return (gy3) this.v;
    }

    @Override // defpackage.a1g
    public final void cancel() throws IOException {
        ((Socket) this.t).close();
    }

    @Override // defpackage.dxi
    public final long d(j30 j30Var, j30 j30Var2, j30 j30Var3) {
        int iB = j30Var.b();
        long jMax = 0;
        for (int i = 0; i < iB; i++) {
            jMax = Math.max(jMax, ((k30) this.t).get(i).c(j30Var.a(i), j30Var2.a(i), j30Var3.a(i)));
        }
        return jMax;
    }

    public final void e(et5 et5Var) {
        String strF = ((it6) this.t).f();
        if (((yik) this.u) == null || !it6.j.e(strF)) {
            f(this, et5Var);
        } else {
            i53.A((hc3) this.v, null, null, new l6((Object) this, (Object) strF, (Object) et5Var, (ja3) null, (byte) 6), 3);
        }
    }

    public final synchronized void g(xy4 xy4Var) {
        String string;
        try {
            lo4 lo4Var = (lo4) this.t;
            String str = (String) this.u;
            StringBuilder sb = new StringBuilder();
            gt5 gt5Var = (gt5) this.v;
            if (gt5Var == null || (string = (String) gt5Var.j(xy4Var)) == null) {
                string = xy4Var.toString();
            }
            sb.append(string);
            sb.append('\n');
            lo4Var.b(str, sb.toString());
        } catch (Exception e) {
            throw e;
        }
    }

    @Override // defpackage.kgc
    public final Object get() {
        switch (this.q) {
            case 8:
                return new we5((nd5) ((w25) this.t).q, (xbe) ((igc) this.u).get(), (yb3) ((w25) this.v).q, (vbe) ((igc) this.w).get());
            default:
                return new gy0((Executor) ((lgc) this.t).get(), (ijd) ((lgc) this.u).get(), (ai2) ((fsc) this.v).get(), (ijd) ((lgc) this.w).get(), (byte) 22);
        }
    }

    @Override // defpackage.dxi
    public final j30 h(long j, j30 j30Var, j30 j30Var2, j30 j30Var3) {
        j30 j30VarC = (j30) this.v;
        if (j30VarC == null) {
            j30VarC = j30Var3.c();
            this.v = j30VarC;
        }
        int iB = j30VarC.b();
        int i = 0;
        while (true) {
            j30 j30Var4 = (j30) this.v;
            if (i >= iB) {
                if (j30Var4 != null) {
                    return j30Var4;
                }
                e77.X("velocityVector");
                throw null;
            }
            if (j30Var4 == null) {
                e77.X("velocityVector");
                throw null;
            }
            long j2 = j;
            j30Var4.e(i, ((k30) this.t).get(i).b(j2, j30Var.a(i), j30Var2.a(i), j30Var3.a(i)));
            i++;
            j = j2;
        }
    }

    @Override // defpackage.dxi
    public final j30 k(long j, j30 j30Var, j30 j30Var2, j30 j30Var3) {
        j30 j30VarC = (j30) this.u;
        if (j30VarC == null) {
            j30VarC = j30Var.c();
            this.u = j30VarC;
        }
        int iB = j30VarC.b();
        int i = 0;
        while (true) {
            j30 j30Var4 = (j30) this.u;
            if (i >= iB) {
                if (j30Var4 != null) {
                    return j30Var4;
                }
                e77.X("valueVector");
                throw null;
            }
            if (j30Var4 == null) {
                e77.X("valueVector");
                throw null;
            }
            long j2 = j;
            j30Var4.e(i, ((k30) this.t).get(i).e(j2, j30Var.a(i), j30Var2.a(i), j30Var3.a(i)));
            i++;
            j = j2;
        }
    }

    @Override // defpackage.dxi
    public final j30 l(j30 j30Var, j30 j30Var2, j30 j30Var3) {
        j30 j30VarC = (j30) this.w;
        if (j30VarC == null) {
            j30VarC = j30Var3.c();
            this.w = j30VarC;
        }
        int iB = j30VarC.b();
        int i = 0;
        while (true) {
            j30 j30Var4 = (j30) this.w;
            if (i >= iB) {
                if (j30Var4 != null) {
                    return j30Var4;
                }
                e77.X("endVelocityVector");
                throw null;
            }
            if (j30Var4 == null) {
                e77.X("endVelocityVector");
                throw null;
            }
            j30Var4.e(i, ((k30) this.t).get(i).d(j30Var.a(i), j30Var2.a(i), j30Var3.a(i)));
            i++;
        }
    }

    public final void m(v4g v4gVar) {
        Runnable runnable;
        v4gVar.getClass();
        synchronized (this.v) {
            runnable = (Runnable) ((LinkedHashMap) this.w).remove(v4gVar);
        }
        if (runnable != null) {
            ((Handler) ((p26) this.t).t).removeCallbacks(runnable);
        }
    }

    public final synchronized void n(int i) {
        ((lo4) this.t).g((String) this.u, i, new pz4(this, (byte) 0));
    }

    public final j56 p(v06 v06Var, f56 f56Var) {
        j56 j56Var = ((j56[]) this.t)[v06Var.ordinal()];
        if (j56Var != null) {
            if (j56Var.s) {
                j56Var = null;
            }
            if (j56Var != null) {
                return j56Var;
            }
        }
        j56 j56VarB = f56Var.b();
        G(v06Var, j56VarB);
        ((f56[]) this.u)[v06Var.ordinal()] = f56Var;
        return j56VarB;
    }

    public final iq5 r(String str) {
        cr5 cr5Var = (cr5) ((HashMap) this.u).get(str);
        if (cr5Var != null) {
            return cr5Var.j();
        }
        return null;
    }

    public final iq5 s(String str) {
        iq5 iq5VarJ;
        for (cr5 cr5Var : ((HashMap) this.u).values()) {
            if (cr5Var != null && (iq5VarJ = cr5Var.j().j(str)) != null) {
                return iq5VarJ;
            }
        }
        return null;
    }

    public final ArrayList t() {
        ArrayList arrayList = new ArrayList();
        for (cr5 cr5Var : ((HashMap) this.u).values()) {
            if (cr5Var != null) {
                arrayList.add(cr5Var);
            }
        }
        return arrayList;
    }

    public final String toString() {
        switch (this.q) {
            case 5:
                String string = ((Socket) this.t).toString();
                string.getClass();
                return string;
            default:
                return super.toString();
        }
    }

    public final ArrayList u() {
        ArrayList arrayList = new ArrayList();
        for (cr5 cr5Var : ((HashMap) this.u).values()) {
            if (cr5Var != null) {
                arrayList.add(cr5Var.j());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final Object v(ojg ojgVar) {
        yik yikVar = (yik) this.u;
        if (yikVar == null) {
            return np4.q;
        }
        lbb lbbVar = new lbb((byte) 5);
        lbbVar.d();
        scd scdVarB = lbbVar.b();
        fy1 fy1Var = new fy1(1, ayc.J(ojgVar));
        fy1Var.w();
        iyg iygVarB = iyg.b();
        iygVarB.a = new a85[]{s06.g};
        iygVarB.d = new vmb((Object) yikVar, (Object) scdVarB, (byte) 22);
        byte b = 0;
        iygVarB.b = false;
        iygVarB.c = (short) 1668;
        nfl nflVarB = yikVar.b(0, iygVarB.a());
        gk1 gk1Var = new gk1(new ek1(fy1Var, b));
        nflVarB.getClass();
        vjd vjdVar = lyg.a;
        nflVarB.d(vjdVar, gk1Var);
        nflVarB.c(vjdVar, new fk1(fy1Var, b));
        return fy1Var.t();
    }

    public final List w() {
        ArrayList arrayList;
        if (((ArrayList) this.t).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.t)) {
            arrayList = new ArrayList((ArrayList) this.t);
        }
        return arrayList;
    }

    public final pzi x(kg2 kg2Var, String str) {
        pzi pziVar;
        pzi pziVarA;
        synchronized (((dvg) this.w)) {
            pziVar = (pzi) ((uzi) this.t).a.get(str);
            if (kg2Var.e(pziVar)) {
                szi sziVar = (szi) this.u;
                if (sziVar instanceof dnd) {
                    dnd dndVar = (dnd) sziVar;
                    pziVar.getClass();
                    ss7 ss7Var = dndVar.d;
                    if (ss7Var != null) {
                        pq6 pq6Var = dndVar.e;
                        pq6Var.getClass();
                        yg7.x(pziVar, pq6Var, ss7Var);
                    }
                }
                pziVar.getClass();
            } else {
                x2a x2aVar = new x2a((vg3) this.v);
                x2aVar.a.put(zsk.g, str);
                szi sziVar2 = (szi) this.u;
                sziVar2.getClass();
                try {
                    try {
                        pziVarA = sziVar2.c(kg2Var, x2aVar);
                    } catch (AbstractMethodError unused) {
                        Class clsB = kg2Var.b();
                        clsB.getClass();
                        pziVarA = sziVar2.a(clsB);
                    }
                } catch (AbstractMethodError unused2) {
                    Class clsB2 = kg2Var.b();
                    clsB2.getClass();
                    pziVarA = sziVar2.b(clsB2, x2aVar);
                }
                pziVar = pziVarA;
                uzi uziVar = (uzi) this.t;
                uziVar.getClass();
                pziVar.getClass();
                pzi pziVar2 = (pzi) uziVar.a.put(str, pziVar);
                if (pziVar2 != null) {
                    pziVar2.b();
                }
            }
        }
        return pziVar;
    }

    public final boolean y(v06 v06Var) {
        j56 j56Var = ((j56[]) this.t)[v06Var.ordinal()];
        return (j56Var == null || j56Var.s) ? false : true;
    }

    public final void z(cr5 cr5Var) {
        iq5 iq5VarJ = cr5Var.j();
        String str = iq5VarJ.w;
        HashMap map = (HashMap) this.u;
        if (map.get(str) != null) {
            return;
        }
        map.put(iq5VarJ.w, cr5Var);
        if (wq5.F(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + iq5VarJ);
        }
    }

    public /* synthetic */ gy0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
    }

    public /* synthetic */ gy0(byte b, boolean z) {
        this.q = b;
    }

    public gy0(String str, sc4 sc4Var, k90 k90Var, tq0 tq0Var) {
        this.q = (byte) 0;
        str.getClass();
        this.t = sc4Var;
        this.u = k90Var;
        this.v = tq0Var;
        Map mapSingletonMap = Collections.singletonMap("Authorization", "Bearer ".concat(str));
        mapSingletonMap.getClass();
        this.w = mapSingletonMap;
    }

    public gy0(Context context, tq0 tq0Var) {
        this.q = (byte) 12;
        this.t = context;
        this.u = tq0Var;
        this.v = bn1.O("fonts", "public/assets");
        this.w = ze0.f1(new String[]{"sans-serif", "serif", "monospace"});
    }

    public gy0(vg1 vg1Var, qgl qglVar, sc4 sc4Var, k90 k90Var) {
        this.q = (byte) 13;
        this.v = vg1Var;
        this.w = qglVar;
        this.t = sc4Var;
        this.u = k90Var;
    }

    public gy0(p26 p26Var, y9e y9eVar) {
        this.q = (byte) 18;
        this.t = p26Var;
        this.u = y9eVar;
        this.v = new Object();
        this.w = new LinkedHashMap();
    }

    public gy0(da3 da3Var, d2 d2Var, e00 e00Var, vt vtVar) {
        this.q = (byte) 16;
        this.t = da3Var;
        this.u = vtVar;
        this.v = rn3.d(Integer.MAX_VALUE, 6, null);
        this.w = new uk0((byte) 0);
        u97 u97Var = (u97) da3Var.q.R(akd.H);
        if (u97Var != null) {
            u97Var.W(new yh1((Object) d2Var, (Object) this, (Object) e00Var, (byte) 14));
        }
    }

    public gy0(u54 u54Var, fsc fscVar, it6 it6Var, lb5 lb5Var, k90 k90Var, m64 m64Var) {
        this.q = (byte) 4;
        new Handler(Looper.getMainLooper());
        it6Var.getClass();
        this.t = u54Var;
        this.u = fscVar;
        this.v = it6Var;
        this.w = m64Var;
    }

    public gy0(byte b) {
        this.q = b;
        switch (b) {
            case 10:
                ws4 ws4Var = v06.I;
                this.t = new j56[ws4Var.b()];
                this.u = new f56[ws4Var.b()];
                this.v = new pq6((byte) 24, false);
                break;
            default:
                this.t = new ArrayList();
                this.u = new HashMap();
                this.v = new HashMap();
                break;
        }
    }

    public gy0(uzi uziVar, szi sziVar, vg3 vg3Var) {
        this.q = (byte) 21;
        uziVar.getClass();
        sziVar.getClass();
        vg3Var.getClass();
        this.t = uziVar;
        this.u = sziVar;
        this.v = vg3Var;
        this.w = new dvg((byte) 0);
    }

    public gy0(Socket socket) {
        this.q = (byte) 5;
        this.t = socket;
        this.u = new AtomicInteger();
        this.v = new gy3(this);
        this.w = new fy3(this);
    }

    public gy0(URL url, lo0 lo0Var, String str, String str2) {
        this.q = (byte) 2;
        this.t = url;
        this.u = lo0Var;
        this.w = str;
        this.v = str2;
    }

    public gy0(k30 k30Var) {
        this.q = (byte) 20;
        this.t = k30Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public gy0(fg5 fg5Var) {
        this(new ehd(fg5Var));
        this.q = (byte) 20;
    }
}
