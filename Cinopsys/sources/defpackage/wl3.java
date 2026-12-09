package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wl3 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ wl3(am3 am3Var, String str, boolean z, vl3 vl3Var) {
        this.q = (byte) 0;
        this.v = am3Var;
        this.u = str;
        this.t = z;
        this.w = vl3Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03fc A[Catch: all -> 0x0750, TryCatch #0 {, blocks: (B:58:0x022a, B:59:0x0244, B:60:0x0247, B:61:0x024c, B:62:0x024d, B:97:0x03e5, B:98:0x03f6, B:100:0x03fc, B:102:0x040e, B:103:0x041a, B:63:0x025a, B:65:0x0264, B:66:0x027f, B:67:0x028c, B:69:0x0296, B:70:0x02b1, B:72:0x02bb, B:73:0x02d6, B:75:0x02e0, B:96:0x03e2, B:76:0x02f8, B:78:0x0302, B:79:0x031a, B:81:0x0324, B:82:0x033f, B:83:0x034c, B:85:0x0356, B:86:0x036e, B:88:0x0378, B:89:0x0392, B:91:0x039c, B:92:0x03b6, B:93:0x03c2, B:95:0x03cc), top: B:264:0x022a }] */
    /* JADX WARN: Code duplicated, block: B:318:0x040e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x03f6 A[SYNTHETIC] */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String strL;
        String str;
        String str2;
        String str3;
        LinkedHashMap linkedHashMap;
        List listY1;
        String strL2;
        String str4;
        String strL3;
        Object objB;
        switch (this.q) {
            case 0:
                am3 am3Var = (am3) this.v;
                String str5 = (String) this.u;
                boolean z = this.t;
                final vl3 vl3Var = (vl3) this.w;
                bng bngVar = (bng) obj;
                bngVar.getClass();
                if (!(bngVar instanceof ang)) {
                    if (bngVar instanceof ymg) {
                        final byte b = 1;
                        am3Var.c(new gt5() { // from class: rl3
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) {
                                byte b2 = b;
                                woi woiVar = woi.a;
                                vl3 vl3Var2 = vl3Var;
                                ccd ccdVar = (ccd) obj2;
                                switch (b2) {
                                    case 0:
                                        ccdVar.getClass();
                                        if (vl3Var2 != null) {
                                            vl3Var2.j(new ql3(ccdVar, Boolean.FALSE));
                                        }
                                        break;
                                    case 1:
                                        ccdVar.getClass();
                                        if (vl3Var2 != null) {
                                            vl3Var2.j(new ql3(ccdVar, Boolean.TRUE));
                                        }
                                        break;
                                    default:
                                        ccdVar.getClass();
                                        if (vl3Var2 != null) {
                                            vl3Var2.j(new ql3(ccdVar));
                                        }
                                        break;
                                }
                                return woiVar;
                            }
                        }, str5, z);
                    } else if (bngVar instanceof xmg) {
                        final byte b2 = 2;
                        am3Var.c(new gt5() { // from class: rl3
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) {
                                byte b3 = b2;
                                woi woiVar = woi.a;
                                vl3 vl3Var2 = vl3Var;
                                ccd ccdVar = (ccd) obj2;
                                switch (b3) {
                                    case 0:
                                        ccdVar.getClass();
                                        if (vl3Var2 != null) {
                                            vl3Var2.j(new ql3(ccdVar, Boolean.FALSE));
                                        }
                                        break;
                                    case 1:
                                        ccdVar.getClass();
                                        if (vl3Var2 != null) {
                                            vl3Var2.j(new ql3(ccdVar, Boolean.TRUE));
                                        }
                                        break;
                                    default:
                                        ccdVar.getClass();
                                        if (vl3Var2 != null) {
                                            vl3Var2.j(new ql3(ccdVar));
                                        }
                                        break;
                                }
                                return woiVar;
                            }
                        }, str5, z);
                    } else {
                        if (!(bngVar instanceof zmg)) {
                            qp3.c();
                            return null;
                        }
                        final byte b3 = 0;
                        am3Var.c(new gt5() { // from class: rl3
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) {
                                byte b4 = b3;
                                woi woiVar = woi.a;
                                vl3 vl3Var2 = vl3Var;
                                ccd ccdVar = (ccd) obj2;
                                switch (b4) {
                                    case 0:
                                        ccdVar.getClass();
                                        if (vl3Var2 != null) {
                                            vl3Var2.j(new ql3(ccdVar, Boolean.FALSE));
                                        }
                                        break;
                                    case 1:
                                        ccdVar.getClass();
                                        if (vl3Var2 != null) {
                                            vl3Var2.j(new ql3(ccdVar, Boolean.TRUE));
                                        }
                                        break;
                                    default:
                                        ccdVar.getClass();
                                        if (vl3Var2 != null) {
                                            vl3Var2.j(new ql3(ccdVar));
                                        }
                                        break;
                                }
                                return woiVar;
                            }
                        }, str5, z);
                    }
                    return woi.a;
                }
                qe8 qe8Var = qe8.RC_SUCCESS;
                ec ecVar = new ec(qe8Var, (byte) 15);
                switch (ye8.a[qe8Var.ordinal()]) {
                    case 1:
                        se8 se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        am3Var.a(new m12(vl3Var, bngVar, (byte) 12));
                        return woi.a;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        am3Var.a(new m12(vl3Var, bngVar, (byte) 12));
                        return woi.a;
                    case 3:
                        se8 se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        am3Var.a(new m12(vl3Var, bngVar, (byte) 12));
                        return woi.a;
                    case 4:
                        se8 se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        am3Var.a(new m12(vl3Var, bngVar, (byte) 12));
                        return woi.a;
                    case 5:
                        se8 se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        am3Var.a(new m12(vl3Var, bngVar, (byte) 12));
                        return woi.a;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        am3Var.a(new m12(vl3Var, bngVar, (byte) 12));
                        return woi.a;
                    case 7:
                        se8 se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        am3Var.a(new m12(vl3Var, bngVar, (byte) 12));
                        return woi.a;
                    case 8:
                        se8 se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        am3Var.a(new m12(vl3Var, bngVar, (byte) 12));
                        return woi.a;
                    case 9:
                        se8 se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        am3Var.a(new m12(vl3Var, bngVar, (byte) 12));
                        return woi.a;
                    case 10:
                        se8 se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        am3Var.a(new m12(vl3Var, bngVar, (byte) 12));
                        return woi.a;
                    case 11:
                        se8 se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        am3Var.a(new m12(vl3Var, bngVar, (byte) 12));
                        return woi.a;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        am3Var.a(new m12(vl3Var, bngVar, (byte) 12));
                        return woi.a;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        am3Var.a(new m12(vl3Var, bngVar, (byte) 12));
                        return woi.a;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        am3Var.a(new m12(vl3Var, bngVar, (byte) 12));
                        return woi.a;
                    default:
                        qp3.c();
                        return null;
                }
            case 1:
                final ty2 ty2Var = (ty2) this.v;
                boolean z2 = this.t;
                String str6 = (String) this.u;
                wl3 wl3Var = (wl3) this.w;
                Map map = (Map) obj;
                map.getClass();
                Iterator it = map.entrySet().iterator();
                while (true) {
                    byte b4 = 16;
                    if (!it.hasNext()) {
                        u54 u54Var = (u54) ty2Var.u;
                        Set setKeySet = map.keySet();
                        synchronized (u54Var) {
                            setKeySet.getClass();
                            qe8 qe8Var2 = qe8.DEBUG;
                            ec ecVar2 = new ec(qe8Var2, (byte) 16);
                            switch (ye8.a[qe8Var2.ordinal()]) {
                                case 1:
                                    se8 se8Var11 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var11) <= 0) {
                                        str2 = "[Purchases] - " + se8Var11.name();
                                        str3 = (String) ecVar2.b();
                                        Log.d(str2, str3);
                                    }
                                    Map mapR = u54Var.r();
                                    linkedHashMap = new LinkedHashMap();
                                    for (Map.Entry entry : mapR.entrySet()) {
                                        if (setKeySet.contains((String) entry.getKey())) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    u54Var.v(linkedHashMap);
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ecVar2.b());
                                    Map mapR2 = u54Var.r();
                                    linkedHashMap = new LinkedHashMap();
                                    while (r0.hasNext()) {
                                        if (setKeySet.contains((String) entry.getKey())) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    u54Var.v(linkedHashMap);
                                    break;
                                case 3:
                                    se8 se8Var12 = se8.WARN;
                                    if (m23.a.compareTo(se8Var12) <= 0) {
                                        Log.w("[Purchases] - " + se8Var12.name(), (String) ecVar2.b());
                                    }
                                    Map mapR3 = u54Var.r();
                                    linkedHashMap = new LinkedHashMap();
                                    while (r0.hasNext()) {
                                        if (setKeySet.contains((String) entry.getKey())) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    u54Var.v(linkedHashMap);
                                    break;
                                case 4:
                                    se8 se8Var13 = se8.INFO;
                                    if (m23.a.compareTo(se8Var13) <= 0) {
                                        Log.i("[Purchases] - " + se8Var13.name(), (String) ecVar2.b());
                                    }
                                    Map mapR4 = u54Var.r();
                                    linkedHashMap = new LinkedHashMap();
                                    while (r0.hasNext()) {
                                        if (setKeySet.contains((String) entry.getKey())) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    u54Var.v(linkedHashMap);
                                    break;
                                case 5:
                                    se8 se8Var14 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var14) <= 0) {
                                        str2 = "[Purchases] - " + se8Var14.name();
                                        str3 = (String) ecVar2.b();
                                        Log.d(str2, str3);
                                    }
                                    Map mapR5 = u54Var.r();
                                    linkedHashMap = new LinkedHashMap();
                                    while (r0.hasNext()) {
                                        if (setKeySet.contains((String) entry.getKey())) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    u54Var.v(linkedHashMap);
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ecVar2.b());
                                    Map mapR6 = u54Var.r();
                                    linkedHashMap = new LinkedHashMap();
                                    while (r0.hasNext()) {
                                        if (setKeySet.contains((String) entry.getKey())) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    u54Var.v(linkedHashMap);
                                    break;
                                case 7:
                                    se8 se8Var15 = se8.INFO;
                                    if (m23.a.compareTo(se8Var15) <= 0) {
                                        Log.i("[Purchases] - " + se8Var15.name(), (String) ecVar2.b());
                                    }
                                    Map mapR7 = u54Var.r();
                                    linkedHashMap = new LinkedHashMap();
                                    while (r0.hasNext()) {
                                        if (setKeySet.contains((String) entry.getKey())) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    u54Var.v(linkedHashMap);
                                    break;
                                case 8:
                                    se8 se8Var16 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var16) <= 0) {
                                        str2 = "[Purchases] - " + se8Var16.name();
                                        str3 = (String) ecVar2.b();
                                        Log.d(str2, str3);
                                    }
                                    Map mapR8 = u54Var.r();
                                    linkedHashMap = new LinkedHashMap();
                                    while (r0.hasNext()) {
                                        if (setKeySet.contains((String) entry.getKey())) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    u54Var.v(linkedHashMap);
                                    break;
                                case 9:
                                    se8 se8Var17 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var17) <= 0) {
                                        str2 = "[Purchases] - " + se8Var17.name();
                                        str3 = (String) ecVar2.b();
                                        Log.d(str2, str3);
                                    }
                                    Map mapR9 = u54Var.r();
                                    linkedHashMap = new LinkedHashMap();
                                    while (r0.hasNext()) {
                                        if (setKeySet.contains((String) entry.getKey())) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    u54Var.v(linkedHashMap);
                                    break;
                                case 10:
                                    se8 se8Var18 = se8.WARN;
                                    if (m23.a.compareTo(se8Var18) <= 0) {
                                        Log.w("[Purchases] - " + se8Var18.name(), (String) ecVar2.b());
                                    }
                                    Map mapR10 = u54Var.r();
                                    linkedHashMap = new LinkedHashMap();
                                    while (r0.hasNext()) {
                                        if (setKeySet.contains((String) entry.getKey())) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    u54Var.v(linkedHashMap);
                                    break;
                                case 11:
                                    se8 se8Var19 = se8.WARN;
                                    if (m23.a.compareTo(se8Var19) <= 0) {
                                        Log.w("[Purchases] - " + se8Var19.name(), (String) ecVar2.b());
                                    }
                                    Map mapR11 = u54Var.r();
                                    linkedHashMap = new LinkedHashMap();
                                    while (r0.hasNext()) {
                                        if (setKeySet.contains((String) entry.getKey())) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    u54Var.v(linkedHashMap);
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ecVar2.b());
                                    Map mapR12 = u54Var.r();
                                    linkedHashMap = new LinkedHashMap();
                                    while (r0.hasNext()) {
                                        if (setKeySet.contains((String) entry.getKey())) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    u54Var.v(linkedHashMap);
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8 se8Var20 = se8.WARN;
                                    if (m23.a.compareTo(se8Var20) <= 0) {
                                        Log.w("[Purchases] - " + se8Var20.name(), (String) ecVar2.b());
                                    }
                                    Map mapR13 = u54Var.r();
                                    linkedHashMap = new LinkedHashMap();
                                    while (r0.hasNext()) {
                                        if (setKeySet.contains((String) entry.getKey())) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    u54Var.v(linkedHashMap);
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ecVar2.b());
                                    Map mapR14 = u54Var.r();
                                    linkedHashMap = new LinkedHashMap();
                                    while (r0.hasNext()) {
                                        if (setKeySet.contains((String) entry.getKey())) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    u54Var.v(linkedHashMap);
                                    break;
                                default:
                                    throw new wv2();
                            }
                        }
                        List listI = ((u54) ty2Var.u).i(map);
                        u54 u54Var2 = (u54) ty2Var.u;
                        synchronized (u54Var2) {
                            Map mapR15 = u54Var2.r();
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            for (Map.Entry entry2 : map.entrySet()) {
                                String str7 = (String) entry2.getKey();
                                wag wagVar = (wag) entry2.getValue();
                                voh vohVar = (voh) mapR15.get(str7);
                                if (vohVar != null && vohVar.a != null && wagVar.h() != null && !e77.i(wagVar.h(), vohVar.a)) {
                                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                                }
                            }
                            listY1 = ql2.y1(linkedHashMap2.values());
                        }
                        ArrayList arrayList = new ArrayList(rl2.t0(listY1, 10));
                        Iterator it2 = listY1.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(ual.b0(((wag) it2.next()).e()));
                        }
                        Map mapU = jk8.U(map, ql2.D1(arrayList));
                        u54 u54Var3 = (u54) ty2Var.u;
                        synchronized (u54Var3) {
                            LinkedHashMap linkedHashMapD0 = jk8.d0(u54Var3.r());
                            boolean z3 = false;
                            for (Map.Entry entry3 : mapU.entrySet()) {
                                String str8 = (String) entry3.getKey();
                                wag wagVar2 = (wag) entry3.getValue();
                                voh vohVar2 = (voh) linkedHashMapD0.get(str8);
                                if (vohVar2 != null && wagVar2.h() != null && !e77.i(vohVar2.a, wagVar2.h())) {
                                    linkedHashMapD0.put(str8, new voh(wagVar2.h()));
                                    z3 = true;
                                }
                            }
                            if (z3) {
                                u54Var3.v(linkedHashMapD0);
                            }
                            break;
                        }
                        ArrayList arrayListF1 = ql2.f1(listI, listY1);
                        HashSet hashSet = new HashSet();
                        final ArrayList arrayList2 = new ArrayList();
                        int size = arrayListF1.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayListF1.get(i);
                            i++;
                            if (hashSet.add(((wag) obj2).e())) {
                                arrayList2.add(obj2);
                            }
                        }
                        Collection collectionValues = map.values();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : collectionValues) {
                            if (((wag) obj3).c() == hjc.PENDING) {
                                arrayList3.add(obj3);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
                        int size2 = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj4 = arrayList3.get(i2);
                            i2++;
                            arrayList4.add(((wag) obj4).e());
                        }
                        Set setD1 = ql2.D1(arrayList4);
                        gv1 gv1Var = new gv1(ty2Var, str6, z2, setD1, wl3Var);
                        final dob dobVar = new dob(ty2Var, str6, z2, setD1, wl3Var, (byte) 0);
                        final dob dobVar2 = new dob(ty2Var, str6, z2, setD1, wl3Var, (byte) 1);
                        if (arrayList2.isEmpty()) {
                            qe8 qe8Var3 = qe8.DEBUG;
                            ec ecVar3 = new ec(qe8Var3, (byte) 22);
                            switch (ye8.a[qe8Var3.ordinal()]) {
                                case 1:
                                    se8 se8Var21 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var21) <= 0) {
                                        strL2 = bjb.l(se8Var21, new StringBuilder("[Purchases] - "));
                                        str4 = (String) ecVar3.b();
                                        Log.d(strL2, str4);
                                    }
                                    gv1Var.b();
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ecVar3.b());
                                    gv1Var.b();
                                    break;
                                case 3:
                                    se8 se8Var22 = se8.WARN;
                                    if (m23.a.compareTo(se8Var22) <= 0) {
                                        Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) ecVar3.b());
                                    }
                                    gv1Var.b();
                                    break;
                                case 4:
                                    se8 se8Var23 = se8.INFO;
                                    if (m23.a.compareTo(se8Var23) <= 0) {
                                        Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) ecVar3.b());
                                    }
                                    gv1Var.b();
                                    break;
                                case 5:
                                    se8 se8Var24 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var24) <= 0) {
                                        strL2 = bjb.l(se8Var24, new StringBuilder("[Purchases] - "));
                                        str4 = (String) ecVar3.b();
                                        Log.d(strL2, str4);
                                    }
                                    gv1Var.b();
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ecVar3.b());
                                    gv1Var.b();
                                    break;
                                case 7:
                                    se8 se8Var25 = se8.INFO;
                                    if (m23.a.compareTo(se8Var25) <= 0) {
                                        Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) ecVar3.b());
                                    }
                                    gv1Var.b();
                                    break;
                                case 8:
                                    se8 se8Var26 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var26) <= 0) {
                                        strL2 = bjb.l(se8Var26, new StringBuilder("[Purchases] - "));
                                        str4 = (String) ecVar3.b();
                                        Log.d(strL2, str4);
                                    }
                                    gv1Var.b();
                                    break;
                                case 9:
                                    se8 se8Var27 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var27) <= 0) {
                                        strL2 = bjb.l(se8Var27, new StringBuilder("[Purchases] - "));
                                        str4 = (String) ecVar3.b();
                                        Log.d(strL2, str4);
                                    }
                                    gv1Var.b();
                                    break;
                                case 10:
                                    se8 se8Var28 = se8.WARN;
                                    if (m23.a.compareTo(se8Var28) <= 0) {
                                        Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) ecVar3.b());
                                    }
                                    gv1Var.b();
                                    break;
                                case 11:
                                    se8 se8Var29 = se8.WARN;
                                    if (m23.a.compareTo(se8Var29) <= 0) {
                                        Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) ecVar3.b());
                                    }
                                    gv1Var.b();
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ecVar3.b());
                                    gv1Var.b();
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8 se8Var30 = se8.WARN;
                                    if (m23.a.compareTo(se8Var30) <= 0) {
                                        Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) ecVar3.b());
                                    }
                                    gv1Var.b();
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ecVar3.b());
                                    gv1Var.b();
                                    break;
                                default:
                                    qp3.c();
                                    break;
                            }
                        } else {
                            final ArrayList arrayList5 = new ArrayList();
                            pq6 pq6Var = (pq6) ty2Var.y;
                            kob kobVar = kob.UNSYNCED_ACTIVE_PURCHASES;
                            final byte b5 = 0;
                            ut5 ut5Var = new ut5(arrayList5, ty2Var, arrayList2, dobVar, dobVar2, b5) { // from class: eob
                                public final /* synthetic */ byte q;
                                public final /* synthetic */ ArrayList t;
                                public final /* synthetic */ ArrayList u;
                                public final /* synthetic */ dob v;
                                public final /* synthetic */ dob w;

                                {
                                    this.q = b5;
                                    this.u = arrayList2;
                                    this.v = dobVar;
                                    this.w = dobVar2;
                                }

                                @Override // defpackage.ut5
                                public final Object p(Object obj5, Object obj6) {
                                    byte b6 = this.q;
                                    woi woiVar = woi.a;
                                    dob dobVar3 = this.w;
                                    dob dobVar4 = this.v;
                                    ArrayList arrayList6 = this.u;
                                    ArrayList arrayList7 = this.t;
                                    wag wagVar3 = (wag) obj5;
                                    switch (b6) {
                                        case 0:
                                            pl3 pl3Var = (pl3) obj6;
                                            wagVar3.getClass();
                                            pl3Var.getClass();
                                            arrayList7.add(new bcd(pl3Var));
                                            ty2.h(arrayList6, arrayList7, dobVar4, dobVar3);
                                            break;
                                        default:
                                            ujc ujcVar = (ujc) obj6;
                                            wagVar3.getClass();
                                            ujcVar.getClass();
                                            arrayList7.add(new zbd(ujcVar));
                                            ty2.h(arrayList6, arrayList7, dobVar4, dobVar3);
                                            break;
                                    }
                                    return woiVar;
                                }
                            };
                            final byte b6 = 1;
                            pq6Var.E(arrayList2, z2, str6, kobVar, false, ut5Var, new ut5(arrayList5, ty2Var, arrayList2, dobVar, dobVar2, b6) { // from class: eob
                                public final /* synthetic */ byte q;
                                public final /* synthetic */ ArrayList t;
                                public final /* synthetic */ ArrayList u;
                                public final /* synthetic */ dob v;
                                public final /* synthetic */ dob w;

                                {
                                    this.q = b6;
                                    this.u = arrayList2;
                                    this.v = dobVar;
                                    this.w = dobVar2;
                                }

                                @Override // defpackage.ut5
                                public final Object p(Object obj5, Object obj6) {
                                    byte b7 = this.q;
                                    woi woiVar = woi.a;
                                    dob dobVar3 = this.w;
                                    dob dobVar4 = this.v;
                                    ArrayList arrayList6 = this.u;
                                    ArrayList arrayList7 = this.t;
                                    wag wagVar3 = (wag) obj5;
                                    switch (b7) {
                                        case 0:
                                            pl3 pl3Var = (pl3) obj6;
                                            wagVar3.getClass();
                                            pl3Var.getClass();
                                            arrayList7.add(new bcd(pl3Var));
                                            ty2.h(arrayList6, arrayList7, dobVar4, dobVar3);
                                            break;
                                        default:
                                            ujc ujcVar = (ujc) obj6;
                                            wagVar3.getClass();
                                            ujcVar.getClass();
                                            arrayList7.add(new zbd(ujcVar));
                                            ty2.h(arrayList6, arrayList7, dobVar4, dobVar3);
                                            break;
                                    }
                                    return woiVar;
                                }
                            });
                        }
                        return woi.a;
                    }
                    Map.Entry entry4 = (Map.Entry) it.next();
                    String str9 = (String) entry4.getKey();
                    wag wagVar3 = (wag) entry4.getValue();
                    qe8 qe8Var4 = qe8.DEBUG;
                    ah0 ah0Var = new ah0(qe8Var4, wagVar3, str9, b4);
                    switch (ye8.a[qe8Var4.ordinal()]) {
                        case 1:
                            se8 se8Var31 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var31) <= 0) {
                                strL3 = bjb.l(se8Var31, new StringBuilder("[Purchases] - "));
                                objB = ah0Var.b();
                                Log.d(strL3, (String) objB);
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                            break;
                        case 3:
                            se8 se8Var32 = se8.WARN;
                            if (m23.a.compareTo(se8Var32) <= 0) {
                                Log.w(bjb.l(se8Var32, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                            }
                            break;
                        case 4:
                            se8 se8Var33 = se8.INFO;
                            if (m23.a.compareTo(se8Var33) <= 0) {
                                Log.i(bjb.l(se8Var33, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                            }
                            break;
                        case 5:
                            se8 se8Var34 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var34) <= 0) {
                                strL3 = bjb.l(se8Var34, new StringBuilder("[Purchases] - "));
                                objB = ah0Var.b();
                                Log.d(strL3, (String) objB);
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                            break;
                        case 7:
                            se8 se8Var35 = se8.INFO;
                            if (m23.a.compareTo(se8Var35) <= 0) {
                                Log.i(bjb.l(se8Var35, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                            }
                            break;
                        case 8:
                            se8 se8Var36 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var36) <= 0) {
                                strL3 = bjb.l(se8Var36, new StringBuilder("[Purchases] - "));
                                objB = ah0Var.b();
                                Log.d(strL3, (String) objB);
                            }
                            break;
                        case 9:
                            se8 se8Var37 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var37) <= 0) {
                                strL3 = bjb.l(se8Var37, new StringBuilder("[Purchases] - "));
                                objB = ah0Var.b();
                                Log.d(strL3, (String) objB);
                            }
                            break;
                        case 10:
                            se8 se8Var38 = se8.WARN;
                            if (m23.a.compareTo(se8Var38) <= 0) {
                                Log.w(bjb.l(se8Var38, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                            }
                            break;
                        case 11:
                            se8 se8Var39 = se8.WARN;
                            if (m23.a.compareTo(se8Var39) <= 0) {
                                Log.w(bjb.l(se8Var39, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8 se8Var40 = se8.WARN;
                            if (m23.a.compareTo(se8Var40) <= 0) {
                                Log.w(bjb.l(se8Var40, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                return null;
            case 2:
                return new xqe((Set) this.v, (et5) this.u, (yqe) obj, (gt5) this.w, this.t);
            default:
                o78 o78Var = (o78) this.v;
                boolean z4 = this.t;
                String str10 = (String) this.u;
                vdk vdkVar = (vdk) this.w;
                Throwable th = (Throwable) obj;
                if (th instanceof ldk) {
                    o78Var.c.compareAndSet(-256, ((ldk) th).q);
                }
                if (z4 && str10 != null) {
                    d26.t(vdkVar.a.hashCode(), str10);
                }
                return woi.a;
        }
    }

    public /* synthetic */ wl3(Object obj, boolean z, String str, Object obj2, byte b) {
        this.q = b;
        this.v = obj;
        this.t = z;
        this.u = str;
        this.w = obj2;
    }

    public /* synthetic */ wl3(Set set, et5 et5Var, et5 et5Var2, gt5 gt5Var, boolean z) {
        this.q = (byte) 2;
        this.v = set;
        this.u = et5Var;
        this.w = gt5Var;
        this.t = z;
    }
}
