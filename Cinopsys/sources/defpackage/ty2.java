package defpackage;

import android.content.Context;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ty2 implements rw2, lgc {
    public static final ry2 A = new ry2((byte) 0);
    public final /* synthetic */ byte q;
    public final Object t;
    public final Object u;
    public final Object v;
    public final Object w;
    public final Object x;
    public final Object y;
    public final Object z;

    /* JADX WARN: Multi-variable type inference failed */
    public ty2(ArrayList arrayList, ArrayList arrayList2, xw2 xw2Var) {
        int i = 0;
        Object[] objArr = 0;
        this.q = (byte) 0;
        this.t = new HashMap();
        this.u = new HashMap();
        this.v = new HashMap();
        this.w = new HashSet();
        this.y = new AtomicReference();
        yy4 yy4Var = new yy4();
        this.x = yy4Var;
        this.z = xw2Var;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(dw2.c(yy4Var, yy4.class, aeg.class, zgc.class));
        arrayList3.add(dw2.c(this, ty2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            dw2 dw2Var = (dw2) obj;
            if (dw2Var != null) {
                arrayList3.add(dw2Var);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            arrayList4.add(obj2);
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((hgc) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((xw2) this.z).w(componentRegistrar));
                        it.remove();
                    }
                } catch (q87 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                for (Object obj3 : ((dw2) it2.next()).b.toArray()) {
                    if (obj3.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (((HashSet) this.w).contains(obj3.toString())) {
                            it2.remove();
                            break;
                        }
                        ((HashSet) this.w).add(obj3.toString());
                    }
                }
            }
            if (((HashMap) this.t).isEmpty()) {
                ayc.v(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.t).keySet());
                arrayList6.addAll(arrayList3);
                ayc.v(arrayList6);
            }
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                dw2 dw2Var2 = (dw2) obj4;
                ((HashMap) this.t).put(dw2Var2, new ak7(new sy2(this, dw2Var2, objArr == true ? 1 : 0)));
            }
            arrayList5.addAll(l(arrayList3));
            arrayList5.addAll(m());
            k();
        }
        int size4 = arrayList5.size();
        while (i < size4) {
            Object obj5 = arrayList5.get(i);
            i++;
            ((Runnable) obj5).run();
        }
        Boolean bool = (Boolean) ((AtomicReference) this.y).get();
        if (bool != null) {
            i((HashMap) this.t, bool.booleanValue());
        }
    }

    public static void h(ArrayList arrayList, ArrayList arrayList2, dob dobVar, dob dobVar2) {
        if (arrayList.size() == arrayList2.size()) {
            int size = arrayList2.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                int i3 = i + 1;
                if (i < 0) {
                    bn1.b0();
                    throw null;
                }
                ccd ccdVar = (ccd) obj;
                if (ccdVar instanceof zbd) {
                    dobVar.j(((zbd) ccdVar).a());
                    return;
                }
                if (i == arrayList2.size() - 1) {
                    ccdVar.getClass();
                    dobVar2.j(((bcd) ccdVar).a);
                }
                i = i3;
            }
        }
    }

    @Override // defpackage.rw2
    public final synchronized hgc d(plc plcVar) {
        jo7 jo7Var = (jo7) ((HashMap) this.v).get(plcVar);
        if (jo7Var != null) {
            return jo7Var;
        }
        return A;
    }

    @Override // defpackage.rw2
    public final wra e(plc plcVar) {
        hgc hgcVarF = f(plcVar);
        if (hgcVarF == null) {
            return new wra(wra.c, wra.d);
        }
        return hgcVarF instanceof wra ? (wra) hgcVarF : new wra(null, hgcVarF);
    }

    @Override // defpackage.rw2
    public final synchronized hgc f(plc plcVar) {
        qt.h("Null interface requested.", plcVar);
        return (hgc) ((HashMap) this.u).get(plcVar);
    }

    @Override // defpackage.kgc
    public final Object get() {
        return new tq0((Context) ((vgl) this.t).t, (kl9) ((lgc) this.u).get(), (ijd) ((lgc) this.v).get(), (ai2) ((fsc) this.w).get(), (Executor) ((lgc) this.x).get(), (ijd) ((lgc) this.y).get(), new evg((byte) 5), new evg((byte) 4), (ijd) ((lgc) this.z).get());
    }

    public final void i(HashMap map, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            dw2 dw2Var = (dw2) entry.getKey();
            hgc hgcVar = (hgc) entry.getValue();
            byte b = dw2Var.d;
            if (b == 1 || (b == 2 && z)) {
                hgcVar.get();
            }
        }
        yy4 yy4Var = (yy4) this.x;
        synchronized (yy4Var) {
            arrayDeque = yy4Var.b;
            if (arrayDeque != null) {
                yy4Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                w46.o();
            }
        }
    }

    public final Object j() {
        Map map = (Map) ((j23) this.y).d(un6.a);
        if (map != null) {
            return map.get(tq6.a);
        }
        return null;
    }

    public final void k() {
        HashMap map = (HashMap) this.u;
        HashMap map2 = (HashMap) this.v;
        for (dw2 dw2Var : ((HashMap) this.t).keySet()) {
            for (b14 b14Var : dw2Var.c) {
                boolean z = b14Var.b == 2;
                plc plcVar = b14Var.a;
                if (z && !map2.containsKey(plcVar)) {
                    Set set = Collections.EMPTY_SET;
                    jo7 jo7Var = new jo7();
                    jo7Var.b = null;
                    jo7Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    jo7Var.a.addAll(set);
                    map2.put(plcVar, jo7Var);
                } else if (map.containsKey(plcVar)) {
                    continue;
                } else {
                    byte b = b14Var.b;
                    if (b == 1) {
                        throw new d14("Unsatisfied dependency for component " + dw2Var + ": " + plcVar);
                    }
                    if (b != 2) {
                        map.put(plcVar, new wra(wra.c, wra.d));
                    }
                }
            }
        }
    }

    public final ArrayList l(ArrayList arrayList) {
        HashMap map = (HashMap) this.u;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            dw2 dw2Var = (dw2) obj;
            if (!dw2Var.e) {
                hgc hgcVar = (hgc) ((HashMap) this.t).get(dw2Var);
                for (plc plcVar : dw2Var.b) {
                    if (map.containsKey(plcVar)) {
                        arrayList2.add(new xh1((wra) ((hgc) map.get(plcVar)), hgcVar, (byte) 2));
                    } else {
                        map.put(plcVar, hgcVar);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList m() {
        HashMap map = (HashMap) this.v;
        ArrayList arrayList = new ArrayList();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.t).entrySet()) {
            dw2 dw2Var = (dw2) entry.getKey();
            if (dw2Var.e) {
                hgc hgcVar = (hgc) entry.getValue();
                for (plc plcVar : dw2Var.b) {
                    if (!map2.containsKey(plcVar)) {
                        map2.put(plcVar, new HashSet());
                    }
                    ((Set) map2.get(plcVar)).add(hgcVar);
                }
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (map.containsKey(entry2.getKey())) {
                jo7 jo7Var = (jo7) map.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new xh1(jo7Var, (hgc) it.next(), (byte) 3));
                }
            } else {
                plc plcVar2 = (plc) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                jo7 jo7Var2 = new jo7();
                jo7Var2.b = null;
                jo7Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                jo7Var2.a.addAll(set);
                map.put(plcVar2, jo7Var2);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0172  */
    public final void n(boolean z, wl3 wl3Var) {
        String strL;
        String str;
        if (((k90) this.t).f.q) {
            qe8 qe8Var = qe8.DEBUG;
            ji1 ji1Var = new ji1(qe8Var, (byte) 3);
            switch (ye8.a[qe8Var.ordinal()]) {
                case 1:
                    se8 se8Var = se8.DEBUG;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                    }
                    break;
                case 2:
                    Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                    break;
                case 3:
                    se8 se8Var2 = se8.WARN;
                    if (m23.a.compareTo(se8Var2) <= 0) {
                        Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                    }
                    break;
                case 4:
                    se8 se8Var3 = se8.INFO;
                    if (m23.a.compareTo(se8Var3) <= 0) {
                        Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                    }
                    break;
                case 5:
                    se8 se8Var4 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var4) <= 0) {
                        Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                    }
                    break;
                case 6:
                    Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                    break;
                case 7:
                    se8 se8Var5 = se8.INFO;
                    if (m23.a.compareTo(se8Var5) <= 0) {
                        Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                    }
                    break;
                case 8:
                    se8 se8Var6 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var6) <= 0) {
                        Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                    }
                    break;
                case 9:
                    se8 se8Var7 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var7) <= 0) {
                        Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                    }
                    break;
                case 10:
                    se8 se8Var8 = se8.WARN;
                    if (m23.a.compareTo(se8Var8) <= 0) {
                        Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                    }
                    break;
                case 11:
                    se8 se8Var9 = se8.WARN;
                    if (m23.a.compareTo(se8Var9) <= 0) {
                        Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                    }
                    break;
                case 12:
                    Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    se8 se8Var10 = se8.WARN;
                    if (m23.a.compareTo(se8Var10) <= 0) {
                        Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                    }
                    break;
                case 14:
                    Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                    break;
                default:
                    qp3.c();
                    return;
            }
            ((sc4) this.w).a(new bob(this, ((it6) this.x).f(), z, wl3Var), lz3.NONE);
            return;
        }
        qe8 qe8Var2 = qe8.DEBUG;
        ec ecVar = new ec(qe8Var2, (byte) 23);
        switch (ye8.a[qe8Var2.ordinal()]) {
            case 1:
                se8 se8Var11 = se8.DEBUG;
                if (m23.a.compareTo(se8Var11) <= 0) {
                    strL = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                if (wl3Var != null) {
                    wl3Var.j(xmg.a);
                }
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                if (wl3Var != null) {
                    wl3Var.j(xmg.a);
                }
                break;
            case 3:
                se8 se8Var12 = se8.WARN;
                if (m23.a.compareTo(se8Var12) <= 0) {
                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                if (wl3Var != null) {
                    wl3Var.j(xmg.a);
                }
                break;
            case 4:
                se8 se8Var13 = se8.INFO;
                if (m23.a.compareTo(se8Var13) <= 0) {
                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                if (wl3Var != null) {
                    wl3Var.j(xmg.a);
                }
                break;
            case 5:
                se8 se8Var14 = se8.DEBUG;
                if (m23.a.compareTo(se8Var14) <= 0) {
                    strL = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                if (wl3Var != null) {
                    wl3Var.j(xmg.a);
                }
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                if (wl3Var != null) {
                    wl3Var.j(xmg.a);
                }
                break;
            case 7:
                se8 se8Var15 = se8.INFO;
                if (m23.a.compareTo(se8Var15) <= 0) {
                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                if (wl3Var != null) {
                    wl3Var.j(xmg.a);
                }
                break;
            case 8:
                se8 se8Var16 = se8.DEBUG;
                if (m23.a.compareTo(se8Var16) <= 0) {
                    strL = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                if (wl3Var != null) {
                    wl3Var.j(xmg.a);
                }
                break;
            case 9:
                se8 se8Var17 = se8.DEBUG;
                if (m23.a.compareTo(se8Var17) <= 0) {
                    strL = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                if (wl3Var != null) {
                    wl3Var.j(xmg.a);
                }
                break;
            case 10:
                se8 se8Var18 = se8.WARN;
                if (m23.a.compareTo(se8Var18) <= 0) {
                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                if (wl3Var != null) {
                    wl3Var.j(xmg.a);
                }
                break;
            case 11:
                se8 se8Var19 = se8.WARN;
                if (m23.a.compareTo(se8Var19) <= 0) {
                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                if (wl3Var != null) {
                    wl3Var.j(xmg.a);
                }
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                if (wl3Var != null) {
                    wl3Var.j(xmg.a);
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var20 = se8.WARN;
                if (m23.a.compareTo(se8Var20) <= 0) {
                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                if (wl3Var != null) {
                    wl3Var.j(xmg.a);
                }
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                if (wl3Var != null) {
                    wl3Var.j(xmg.a);
                }
                break;
            default:
                qp3.c();
                break;
        }
    }

    public final String toString() {
        switch (this.q) {
            case 2:
                return "HttpRequestData(url=" + ((psi) this.t) + ", method=" + ((qo6) this.u) + ')';
            default:
                return super.toString();
        }
    }

    public ty2(k90 k90Var, u54 u54Var, vg1 vg1Var, sc4 sc4Var, it6 it6Var, pq6 pq6Var, aca acaVar) {
        this.q = (byte) 3;
        it6Var.getClass();
        this.t = k90Var;
        this.u = u54Var;
        this.v = vg1Var;
        this.w = sc4Var;
        this.x = it6Var;
        this.y = pq6Var;
        this.z = acaVar;
    }

    public /* synthetic */ ty2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
        this.y = obj6;
        this.z = obj7;
    }

    public ty2(psi psiVar, qo6 qo6Var, ua6 ua6Var, qua quaVar, ufg ufgVar, j23 j23Var) {
        Object objKeySet;
        this.q = (byte) 2;
        qo6Var.getClass();
        this.t = psiVar;
        this.u = qo6Var;
        this.v = ua6Var;
        this.w = quaVar;
        this.x = ufgVar;
        this.y = j23Var;
        Map map = (Map) j23Var.d(un6.a);
        this.z = (map == null || (objKeySet = map.keySet()) == null) ? tp4.q : objKeySet;
    }

    public ty2(Context context, n33 n33Var, pck pckVar, ssb ssbVar, WorkDatabase workDatabase, bdk bdkVar, ArrayList arrayList) {
        this.q = (byte) 5;
        context.getClass();
        ssbVar.getClass();
        this.t = n33Var;
        this.u = pckVar;
        this.v = ssbVar;
        this.w = workDatabase;
        this.x = bdkVar;
        this.y = arrayList;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.z = applicationContext;
    }
}
