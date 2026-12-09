package defpackage;

import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.view.WindowId;
import androidx.work.impl.WorkDatabase;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tt implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ tt(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    private final Object a() {
        int i;
        long jA;
        wm6[] wm6VarArr;
        gi1 gi1Var = (gi1) this.t;
        lce lceVar = (lce) this.u;
        o1d o1dVar = new o1d();
        pm6 pm6Var = (pm6) gi1Var.u;
        synchronized (pm6Var.O) {
            synchronized (pm6Var) {
                lce lceVar2 = pm6Var.J;
                lce lceVar3 = new lce();
                lceVar2.getClass();
                for (int i2 = 0; i2 < 10; i2++) {
                    if ((lceVar2.a & (1 << i2)) != 0) {
                        lceVar3.b(i2, lceVar2.b[i2]);
                    }
                }
                for (int i3 = 0; i3 < 10; i3++) {
                    if ((lceVar.a & (1 << i3)) != 0) {
                        lceVar3.b(i3, lceVar.b[i3]);
                    }
                }
                o1dVar.q = lceVar3;
                jA = ((long) lceVar3.a()) - ((long) lceVar2.a());
                wm6VarArr = (jA == 0 || pm6Var.t.isEmpty()) ? null : (wm6[]) pm6Var.t.values().toArray(new wm6[0]);
                lce lceVar4 = (lce) o1dVar.q;
                lceVar4.getClass();
                pm6Var.J = lceVar4;
                nyg.c(pm6Var.B, pm6Var.u + " onSettings", 0L, new tt(pm6Var, o1dVar, (byte) 23), 6);
            }
            try {
                pm6Var.O.c((lce) o1dVar.q);
            } catch (IOException e) {
                zx4 zx4Var = zx4.v;
                pm6Var.c(zx4Var, zx4Var, e);
            }
        }
        if (wm6VarArr != null) {
            for (wm6 wm6Var : wm6VarArr) {
                synchronized (wm6Var) {
                    wm6Var.w += jA;
                    if (jA > 0) {
                        wm6Var.notifyAll();
                    }
                }
            }
        }
        return woi.a;
    }

    private final Object c() {
        String[] strArrNames;
        i9e i9eVar = (i9e) this.t;
        ha7 ha7Var = (ha7) this.u;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        oa7 oa7Var = ha7Var.a;
        ual.R(ha7Var, i9eVar);
        int iF = i9eVar.f();
        for (int i = 0; i < iF; i++) {
            List listI = i9eVar.i(i);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listI) {
                if (obj instanceof lb7) {
                    arrayList.add(obj);
                }
            }
            lb7 lb7Var = (lb7) ql2.l1(arrayList);
            if (lb7Var != null && (strArrNames = lb7Var.names()) != null) {
                for (String str : strArrNames) {
                    String str2 = e77.i(i9eVar.e(), n9e.E) ? "enum value" : "property";
                    if (linkedHashMap.containsKey(str)) {
                        throw new ua7(zsk.G("The suggested name '" + str + "' for " + str2 + ' ' + i9eVar.g(i) + " is already one of the names for " + str2 + ' ' + i9eVar.g(((Number) jk8.R(str, linkedHashMap)).intValue()) + " in " + i9eVar, -1, null, null, null));
                    }
                    linkedHashMap.put(str, Integer.valueOf(i));
                }
            }
        }
        return linkedHashMap.isEmpty() ? np4.q : linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [rr9] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [rr9] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [h4a] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [h4a] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v11 */
    private final Object e() {
        ci7 ci7Var = (ci7) this.t;
        o1d o1dVar = (o1d) this.u;
        aca acaVar = ci7Var.Y;
        if ((((rr9) acaVar.g).v & 8) != 0) {
            for (rr9 rr9Var = (oxg) acaVar.f; rr9Var != null; rr9Var = rr9Var.w) {
                if ((rr9Var.u & 8) != 0) {
                    ?? K = rr9Var;
                    ?? h4aVar = 0;
                    while (K != 0) {
                        if (K instanceof b8e) {
                            b8e b8eVar = (b8e) K;
                            if (b8eVar.Y()) {
                                w7e w7eVar = new w7e();
                                o1dVar.q = w7eVar;
                                w7eVar.v = true;
                            }
                            if (b8eVar.Z0()) {
                                ((w7e) o1dVar.q).u = true;
                            }
                            b8eVar.Y0((l8e) o1dVar.q);
                        } else if ((K.u & 8) != 0 && (K instanceof sz3)) {
                            rr9 rr9Var2 = ((sz3) K).H;
                            int i = 0;
                            K = K;
                            h4aVar = h4aVar;
                            while (rr9Var2 != null) {
                                if ((rr9Var2.u & 8) != 0) {
                                    i++;
                                    h4aVar = h4aVar;
                                    if (i == 1) {
                                        K = rr9Var2;
                                    } else {
                                        if (h4aVar == 0) {
                                            h4aVar = new h4a(0, new rr9[16]);
                                        }
                                        if (K != 0) {
                                            h4aVar.b(K);
                                            K = 0;
                                        }
                                        h4aVar.b(rr9Var2);
                                    }
                                }
                                rr9Var2 = rr9Var2.x;
                                K = K;
                                h4aVar = h4aVar;
                            }
                            if (i != 1) {
                            }
                        }
                        K = rn3.K(h4aVar);
                    }
                }
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x02a2 A[Catch: all -> 0x04be, LOOP:5: B:126:0x029c->B:128:0x02a2, LOOP_END, TryCatch #3 {all -> 0x04be, blocks: (B:52:0x0169, B:54:0x016d, B:56:0x0171, B:57:0x01b1, B:59:0x01b5, B:61:0x01b9, B:65:0x01c2, B:68:0x01ca, B:70:0x01ce, B:72:0x01d4, B:73:0x01d8, B:75:0x01de, B:77:0x01ef, B:80:0x01f7, B:85:0x0202, B:88:0x0213, B:90:0x0219, B:91:0x021d, B:93:0x0223, B:95:0x022d, B:98:0x0234, B:99:0x0237, B:100:0x0239, B:103:0x023f, B:104:0x0246, B:106:0x024a, B:108:0x0250, B:109:0x0254, B:110:0x0259, B:112:0x0263, B:114:0x026c, B:116:0x0272, B:118:0x0276, B:129:0x02b4, B:130:0x02ba, B:132:0x02c0, B:133:0x02d2, B:135:0x02dc, B:137:0x02e0, B:138:0x02e4, B:140:0x02f1, B:142:0x02f9, B:144:0x02ff, B:146:0x030b, B:147:0x0319, B:149:0x031f, B:151:0x032f, B:153:0x0341, B:154:0x0349, B:157:0x0355, B:159:0x0372, B:161:0x0380, B:162:0x038a, B:164:0x0390, B:167:0x0397, B:169:0x039d, B:174:0x03c3, B:177:0x03cd, B:180:0x03d5, B:183:0x03dd, B:187:0x03e7, B:189:0x03ec, B:192:0x03fb, B:195:0x0405, B:217:0x0484, B:219:0x048a, B:221:0x04a0, B:222:0x04a2, B:224:0x04aa, B:196:0x0427, B:198:0x042f, B:200:0x0433, B:202:0x0439, B:204:0x043d, B:206:0x0441, B:209:0x0448, B:213:0x0451, B:215:0x0455, B:216:0x047c, B:225:0x04b2, B:120:0x027c, B:121:0x0280, B:123:0x0286, B:125:0x0296, B:126:0x029c, B:128:0x02a2), top: B:323:0x0169 }] */
    /* JADX WARN: Code duplicated, block: B:216:0x047c A[Catch: all -> 0x04be, TryCatch #3 {all -> 0x04be, blocks: (B:52:0x0169, B:54:0x016d, B:56:0x0171, B:57:0x01b1, B:59:0x01b5, B:61:0x01b9, B:65:0x01c2, B:68:0x01ca, B:70:0x01ce, B:72:0x01d4, B:73:0x01d8, B:75:0x01de, B:77:0x01ef, B:80:0x01f7, B:85:0x0202, B:88:0x0213, B:90:0x0219, B:91:0x021d, B:93:0x0223, B:95:0x022d, B:98:0x0234, B:99:0x0237, B:100:0x0239, B:103:0x023f, B:104:0x0246, B:106:0x024a, B:108:0x0250, B:109:0x0254, B:110:0x0259, B:112:0x0263, B:114:0x026c, B:116:0x0272, B:118:0x0276, B:129:0x02b4, B:130:0x02ba, B:132:0x02c0, B:133:0x02d2, B:135:0x02dc, B:137:0x02e0, B:138:0x02e4, B:140:0x02f1, B:142:0x02f9, B:144:0x02ff, B:146:0x030b, B:147:0x0319, B:149:0x031f, B:151:0x032f, B:153:0x0341, B:154:0x0349, B:157:0x0355, B:159:0x0372, B:161:0x0380, B:162:0x038a, B:164:0x0390, B:167:0x0397, B:169:0x039d, B:174:0x03c3, B:177:0x03cd, B:180:0x03d5, B:183:0x03dd, B:187:0x03e7, B:189:0x03ec, B:192:0x03fb, B:195:0x0405, B:217:0x0484, B:219:0x048a, B:221:0x04a0, B:222:0x04a2, B:224:0x04aa, B:196:0x0427, B:198:0x042f, B:200:0x0433, B:202:0x0439, B:204:0x043d, B:206:0x0441, B:209:0x0448, B:213:0x0451, B:215:0x0455, B:216:0x047c, B:225:0x04b2, B:120:0x027c, B:121:0x0280, B:123:0x0286, B:125:0x0296, B:126:0x029c, B:128:0x02a2), top: B:323:0x0169 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01c7  */
    @Override // defpackage.et5
    public final Object b() {
        boolean z;
        dh7 dh7VarK1;
        Iterator it;
        long j;
        b1d b1dVar;
        b1d b1dVarC;
        dh7 dh7VarT;
        boolean z2;
        List list;
        byte b = 4;
        byte b2 = 2;
        boolean z3 = false;
        switch (this.q) {
            case 0:
                ((ConnectivityManager) this.t).unregisterNetworkCallback((ut) this.u);
                return woi.a;
            case 1:
                la0 la0Var = (la0) this.t;
                ((e4a) this.u).setValue(Boolean.TRUE);
                i53.A(la0Var.b, null, null, new k6(la0Var, (ja3) null, b), 3);
                return woi.a;
            case 2:
                ((a03) this.t).c = (et5) this.u;
                return woi.a;
            case 3:
                f21 f21Var = (f21) this.t;
                ei7 ei7Var = (ei7) this.u;
                f21Var.O = f21Var.J.a(ei7Var.q.i(), ei7Var.getLayoutDirection(), ei7Var);
                return woi.a;
            case 4:
                ((ju1) this.t).J.j((ku1) this.u);
                return woi.a;
            case 5:
                String str = (String) this.t;
                gck gckVar = (gck) this.u;
                str.getClass();
                WorkDatabase workDatabase = gckVar.c;
                workDatabase.getClass();
                workDatabase.o(new dy1(workDatabase, str, gckVar, (byte) 0));
                pod.b(gckVar.b, workDatabase, gckVar.e);
                return woi.a;
            case 6:
                bch bchVar = (bch) this.t;
                x01 x01Var = (x01) this.u;
                if (bchVar != null) {
                    bchVar.d(g85.Q);
                }
                x01Var.getClass();
                i53.A(e9e.r(x01Var), null, null, new lg0(x01Var, (ja3) null, b2), 3);
                return woi.a;
            case 7:
                return bn1.N(new k3b((la5) this.t, (kg2) this.u));
            case 8:
                fj3 fj3Var = (fj3) this.t;
                String str2 = ((za8) this.u).b;
                fj3Var.getClass();
                str2.getClass();
                i53.A(e9e.r(fj3Var), null, null, new bj3(fj3Var, str2, null, (byte) 0), 3);
                return woi.a;
            case 9:
                ((m64) this.t).d((d64) this.u);
                return woi.a;
            case 10:
                m64 m64Var = (m64) this.t;
                tt ttVar = (tt) this.u;
                f64 f64Var = m64Var.b;
                synchronized (f64Var) {
                    z = ((double) f64Var.x.e("RevenueCat/diagnostics/diagnostic_entries.jsonl").length()) / 1024.0d > 500.0d;
                }
                if (z) {
                    se8 se8Var = se8.VERBOSE;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        Log.v("[Purchases] - " + se8Var.name(), "Diagnostics file is too big. Deleting it.");
                    }
                    m64Var.c.G();
                    m64Var.d(new d64(e64.MAX_EVENTS_STORED_LIMIT_REACHED, m64Var.g, m64Var.e));
                }
                ttVar.b();
                return woi.a;
            case 11:
                xs4 xs4Var = (xs4) this.t;
                String str3 = (String) this.u;
                ts4 ts4Var = (ts4) xs4Var.c;
                if (ts4Var == null) {
                    Enum[] enumArr = (Enum[]) xs4Var.b;
                    ts4Var = new ts4(str3, enumArr.length);
                    for (Enum r0 : enumArr) {
                        ts4Var.l(r0.name(), false);
                    }
                }
                return ts4Var;
            case 12:
                vz4 vz4Var = (vz4) this.t;
                lz3 lz3Var = (lz3) this.u;
                woi woiVar = woi.a;
                if (vz4Var.f.getAndSet(true)) {
                    se8 se8Var2 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var2) <= 0) {
                        q8k.i(se8Var2, new StringBuilder("[Purchases] - "), "Flush already in progress.");
                    }
                } else {
                    vz4Var.b(1, lz3Var);
                    if (!vz4Var.h) {
                        vz4Var.h = true;
                        gy0 gy0Var = vz4Var.a;
                        if (gy0Var != null) {
                            vz4.a(vz4Var, new tt(vz4Var, gy0Var, (byte) 13));
                        }
                    }
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                vz4 vz4Var2 = (vz4) this.t;
                gy0 gy0Var2 = (gy0) this.u;
                woi woiVar2 = woi.a;
                vz4Var2.getClass();
                o1d o1dVar = new o1d();
                o1dVar.q = mp4.q;
                gy0 gy0Var3 = vz4Var2.a;
                if (gy0Var3 != null) {
                    gy0Var3.E(new sz4(o1dVar, (byte) 0));
                }
                List list2 = (List) o1dVar.q;
                List listI0 = ql2.I0(list2);
                ArrayList arrayList = new ArrayList(rl2.t0(listI0, 10));
                ArrayList arrayList2 = (ArrayList) listI0;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    jab jabVar = (jab) obj;
                    y9b y9bVar = jabVar.a;
                    hy0 hy0VarR0 = aab.r0(y9bVar.a());
                    String string = y9bVar.b().b().toString();
                    string.getClass();
                    String strB = y9bVar.d().b();
                    String str4 = jabVar.b;
                    String string2 = y9bVar.c().m().toString();
                    string2.getClass();
                    String strA = y9bVar.c().k().a();
                    String strI = y9bVar.c().i();
                    int iJ = y9bVar.c().j();
                    long time = y9bVar.b().a().getTime();
                    String strB2 = y9bVar.c().b();
                    boolean zA = y9bVar.c().a();
                    String strG = y9bVar.c().g();
                    String strP = y9bVar.c().p();
                    ux0 ux0Var = vx0.Companion;
                    hqb hqbVarK = y9bVar.c().k();
                    String strI2 = y9bVar.c().i();
                    String strP2 = y9bVar.c().p();
                    woi woiVar3 = woiVar2;
                    String strO = y9bVar.c().o();
                    ux0Var.getClass();
                    vx0 vx0VarA = ux0.a(hqbVarK, strI2, strP2, strO);
                    d15 d15VarE = y9bVar.c().e();
                    arrayList.add(new d01(new sx0(string, strB, str4, string2, strA, strI, iJ, time, strB2, zA, strG, strP, vx0VarA, d15VarE != null ? d15VarE.b() : null, y9bVar.c().f(), y9bVar.c().h(), y9bVar.c().l(), y9bVar.c().c(), y9bVar.c().d(), hy0VarR0.b(), hy0VarR0.a(), hy0VarR0.d(), hy0VarR0.c(), hy0VarR0.o(), hy0VarR0.k(), hy0VarR0.n(), hy0VarR0.j(), hy0VarR0.g(), hy0VarR0.p(), hy0VarR0.l(), hy0VarR0.h(), hy0VarR0.q(), hy0VarR0.m(), hy0VarR0.i(), hy0VarR0.e(), hy0VarR0.r(), hy0VarR0.f(), hy0VarR0.s())));
                    woiVar2 = woiVar3;
                }
                woi woiVar4 = woiVar2;
                boolean zIsEmpty = arrayList2.isEmpty();
                se8 se8Var3 = se8.VERBOSE;
                if (!zIsEmpty) {
                    if (m23.a.compareTo(se8Var3) <= 0) {
                        Log.v(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), "Legacy event flush: posting " + arrayList.size() + " events.");
                    }
                    zjc zjcVar = vz4Var2.d;
                    ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList, 10));
                    int size2 = arrayList.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        arrayList3.add(h8e.V((d01) obj2));
                    }
                    zjcVar.n(new yz4(arrayList3), lz3.LONG, new u01((Object) vz4Var2, (Object) gy0Var2, (Object) list2, (byte) 20), new yd3(vz4Var2, gy0Var2, list2, (byte) 12));
                } else if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.v("[Purchases] - " + se8Var3.name(), "No legacy events to sync. Skipping legacy flush.");
                }
                return woiVar4;
            case 14:
                uu5 uu5Var = (uu5) this.t;
                ut9 ut9Var = (ut9) this.u;
                uu5Var.J(ut9Var.a, ut9Var.g, ut9Var.b, true);
                return woi.a;
            case 15:
                j1d j1dVar = (j1d) this.t;
                c96 c96Var = (c96) this.u;
                zj7 zj7Var = c96Var.N0;
                i96 i96Var = i96.a;
                Trace.beginSection("HazeEffectNode-updateGeometry");
                try {
                    if (c96Var.F) {
                        if (c96Var.K == i96Var) {
                            c96Var.E1().g.setValue(new ysf(c96Var.t0));
                            ((f4b) c96Var.E1().a.q).setValue(new rma(c96Var.p0));
                            ((f4b) c96Var.E1().a.t).setValue(new rma(c96Var.p0));
                            c96Var.E1().k = c96Var.x0;
                        }
                        ea6 ea6Var = c96Var.J;
                        if (ea6Var != null) {
                            dh7 dh7Var = c96Var.d0;
                            if (dh7Var == null) {
                                dh7VarT = null;
                            } else {
                                if (!dh7Var.w()) {
                                    dh7Var = null;
                                }
                                if (dh7Var != null) {
                                    dh7VarT = i53.t(dh7Var);
                                } else {
                                    dh7VarT = null;
                                }
                            }
                            if (dh7VarT == null || ((list = c96Var.C0) != null && list.isEmpty())) {
                                z2 = false;
                            } else {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        s76 s76Var = (s76) it2.next();
                                        s76Var.f.h();
                                        dh7 dh7Var2 = s76Var.b;
                                        dh7 dh7Var3 = s76Var.c;
                                        if (dh7Var2 != null && dh7Var2.w() && dh7Var3 != null && dh7Var3.w() && dh7Var3 != dh7VarT) {
                                            z2 = true;
                                        }
                                    } else {
                                        z2 = false;
                                    }
                                }
                            }
                            r96 r96Var = r96.u;
                            List list3 = c96Var.C0;
                            WindowId windowId = c96Var.x0;
                            list3.getClass();
                            if (l96.a[2] == 1) {
                                if (z2) {
                                    r96Var = r96.t;
                                } else {
                                    if (!list3.isEmpty()) {
                                        Iterator it3 = list3.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                WindowId windowId2 = ((s76) it3.next()).k;
                                                if (windowId2 != null && !windowId2.equals(windowId)) {
                                                    r96Var = r96.t;
                                                }
                                            }
                                        }
                                    }
                                    r96Var = r96.q;
                                }
                            }
                            r96 r96Var2 = c96Var.y0;
                            if (r96Var2 != r96Var) {
                                if (r96Var != r96Var2) {
                                    c96Var.I |= 1;
                                    c96Var.y0 = r96Var;
                                }
                                dh7 dh7Var4 = c96Var.d0;
                                if (dh7Var4 == null || !dh7Var4.w()) {
                                    c96Var.G1();
                                } else {
                                    c96Var.f2(dh7Var4);
                                }
                            }
                        }
                        if (zsk.f(c96Var.I, 21)) {
                            dh7VarK1 = c96Var.K1();
                            c96Var.e2(dh7VarK1);
                        } else {
                            dh7VarK1 = null;
                        }
                        char c = ' ';
                        if (Build.VERSION.SDK_INT < 32) {
                            it = c96Var.C0.iterator();
                            while (it.hasNext()) {
                                ((s76) it.next()).l.add((voa) zj7Var.getValue());
                            }
                        } else {
                            List list4 = c96Var.C0;
                            if (list4 == null || !list4.isEmpty()) {
                                Iterator it4 = list4.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        if (!e77.i(((s76) it4.next()).k, c96Var.x0)) {
                                            it = c96Var.C0.iterator();
                                            while (it.hasNext()) {
                                                ((s76) it.next()).l.add((voa) zj7Var.getValue());
                                            }
                                        }
                                    }
                                }
                            }
                            Iterator it5 = c96Var.C0.iterator();
                            while (it5.hasNext()) {
                                ((s76) it5.next()).l.remove((voa) zj7Var.getValue());
                            }
                        }
                        if (zsk.f(c96Var.I, 415)) {
                            c96Var.V = false;
                            if (dh7VarK1 == null) {
                                dh7VarK1 = c96Var.K1();
                            }
                            b1d b1dVarU1 = c96Var.U1(dh7VarK1);
                            long j2 = 9205357640488583168L;
                            if (ea6Var == null || c96Var.C0.isEmpty() || c96Var.t0 == 9205357640488583168L || (c96Var.p0 & 9223372034707292159L) == 9205357640488583168L) {
                                j = 9205357640488583168L;
                                if (!c96Var.Z1()) {
                                    if (c96Var.K != i96Var || c96Var.t0 == 9205357640488583168L) {
                                        c96Var.Y1(c96Var.t0);
                                        c96Var.X1(0L);
                                    } else {
                                        e96 e96Var = c96Var.H0;
                                        if (e96Var != null) {
                                            f96 f96Var = e96Var instanceof f96 ? (f96) e96Var : null;
                                            if (f96Var != null && f96Var.k()) {
                                                z3 = true;
                                            }
                                        }
                                        if (z3 || !c96Var.L0) {
                                            c96Var.Y1(c96Var.t0);
                                            c96Var.X1(0L);
                                        } else {
                                            b1d b1dVarG = qgl.g(0L, c96Var.t0);
                                            b1d b1dVarX1 = c96Var.x1(b1dVarG, rn3.S(c96Var).R);
                                            c96Var.Y1(b1dVarX1.f());
                                            c96Var.X1(rma.h(b1dVarG.g(), b1dVarX1.g()));
                                        }
                                    }
                                }
                            } else {
                                float fMax = Float.NEGATIVE_INFINITY;
                                float fMin = Float.POSITIVE_INFINITY;
                                float fMin2 = Float.POSITIVE_INFINITY;
                                float fMax2 = Float.NEGATIVE_INFINITY;
                                for (s76 s76Var2 : c96Var.C0) {
                                    if (s76Var2.c() != j2) {
                                        float[] fArrA2 = c96Var.a2(s76Var2);
                                        b1d b1dVarG2 = (b1d) s76Var2.o.getValue();
                                        if (b1dVarG2 == null) {
                                            b1dVarG2 = qgl.g(0L, s76Var2.c());
                                        }
                                        b1dVarC = vl8.c(fArrA2, b1dVarG2);
                                    } else {
                                        b1dVarC = null;
                                    }
                                    if (b1dVarC != null) {
                                        fMin = Math.min(fMin, b1dVarC.a);
                                        fMin2 = Math.min(fMin2, b1dVarC.b);
                                        fMax2 = Math.max(fMax2, b1dVarC.c);
                                        fMax = Math.max(fMax, b1dVarC.d);
                                    }
                                    c = c;
                                    j2 = j2;
                                }
                                char c2 = c;
                                j = j2;
                                b1d b1dVarG3 = qgl.g(0L, c96Var.t0);
                                if (c96Var.L0) {
                                    b1dVarG3 = c96Var.x1(b1dVarG3, rn3.S(c96Var).R);
                                }
                                e96 e96Var2 = c96Var.H0;
                                f96 f96Var2 = e96Var2 instanceof f96 ? (f96) e96Var2 : null;
                                if (f96Var2 != null && f96Var2.e()) {
                                    b1dVarG3 = new b1d(Math.max(b1dVarG3.a, fMin), Math.max(b1dVarG3.b, fMin2), Math.min(b1dVarG3.c, fMax2), Math.min(b1dVarG3.d, fMax));
                                }
                                if (fMin > fMax2 || fMin2 > fMax) {
                                    b1dVar = b1dVarU1;
                                } else {
                                    if (fMin > b1dVarU1.a) {
                                        fMin = Float.NEGATIVE_INFINITY;
                                    }
                                    if (fMin2 > b1dVarU1.b) {
                                        fMin2 = Float.NEGATIVE_INFINITY;
                                    }
                                    if (fMax2 < b1dVarU1.c) {
                                        fMax2 = Float.POSITIVE_INFINITY;
                                    }
                                    b1dVar = new b1d(fMin, fMin2, fMax2, fMax >= b1dVarU1.d ? fMax : Float.POSITIVE_INFINITY);
                                }
                                b1d b1dVarI = b1dVarG3.i(b1dVar);
                                float f = b1dVarI.c - b1dVarI.a;
                                if (f < 0.0f) {
                                    f = 0.0f;
                                }
                                float f2 = b1dVarI.d - b1dVarI.b;
                                c96Var.Y1((((long) Float.floatToRawIntBits(f)) << c2) | (((long) Float.floatToRawIntBits(f2 >= 0.0f ? f2 : 0.0f)) & 4294967295L));
                                c96Var.X1(rma.h(0L, b1dVarI.g()));
                            }
                            if (c96Var.u0 != j) {
                                b1d b1dVarI2 = qgl.g(rma.h(0L, c96Var.v0), c96Var.u0).i(b1dVarU1);
                                if (b1dVarI2.j()) {
                                    b1dVarI2 = b1d.e;
                                }
                                if (!b1dVarI2.equals(c96Var.w0)) {
                                    c96Var.I |= 512;
                                    c96Var.w0 = b1dVarI2;
                                }
                            }
                        }
                        c96Var.G1();
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    Trace.endSection();
                    j1dVar.q = z3;
                    return woi.a;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            case 16:
                j1d j1dVar2 = (j1d) this.t;
                x96 x96Var = (x96) this.u;
                j1dVar2.q = !x96Var.I.b.isEmpty();
                if (x96Var.G.l.isEmpty()) {
                    x96Var.t1();
                } else {
                    x96Var.u1();
                }
                return woi.a;
            case 17:
                tj6 tj6Var = (tj6) this.t;
                e4a e4aVar = (e4a) this.u;
                int iOrdinal = tj6Var.ordinal();
                if (iOrdinal == 0) {
                    e4aVar.setValue(rm1.v);
                } else if (iOrdinal == 1) {
                    e4aVar.setValue(rm1.w);
                } else if (iOrdinal == 2) {
                    e4aVar.setValue(rm1.x);
                } else if (iOrdinal != 3) {
                    qp3.c();
                    return null;
                }
                return woi.a;
            case 18:
                rk6 rk6Var = (rk6) this.t;
                e4a e4aVar2 = (e4a) this.u;
                rk6Var.C(vg6.a);
                e4aVar2.setValue(rm1.C);
                return woi.a;
            case 19:
                ((rk6) this.t).w = (dwg) this.u;
                return woi.a;
            case 20:
                return (tj6) ql2.N0(((c4b) ((qx3) this.u).e.u).h(), (List) this.t);
            case 21:
                pm6 pm6Var = (pm6) this.t;
                wm6 wm6Var = (wm6) this.u;
                try {
                    pm6Var.q.b(wm6Var);
                    break;
                } catch (IOException e) {
                    yib yibVar = yib.a;
                    yib.a.j(4, "Http2Connection.Listener failure for " + pm6Var.u, e);
                    try {
                        wm6Var.d(zx4.v, e);
                        break;
                    } catch (IOException unused) {
                    }
                }
                return woi.a;
            case 22:
                return a();
            case 23:
                pm6 pm6Var2 = (pm6) this.t;
                pm6Var2.q.a(pm6Var2, (lce) ((o1d) this.u).q);
                return woi.a;
            case 24:
                return c();
            case 25:
                return e();
            case 26:
                m14 m14Var = (m14) this.t;
                ml7 ml7Var = (ml7) this.u;
                nk7 nk7Var = (nk7) m14Var.getValue();
                return new ok7(ml7Var, nk7Var, new px6((u47) ((qm7) ml7Var.c.e).getValue(), nk7Var));
            case 27:
                m14 m14Var2 = (m14) this.t;
                u2b u2bVar = (u2b) this.u;
                g2b g2bVar = (g2b) m14Var2.getValue();
                return new h2b(u2bVar, g2bVar, new px6((u47) ((qm7) u2bVar.e.x).getValue(), g2bVar));
            case 28:
                return new ho7((hkd) this.t, np4.q, (ekd) this.u);
            default:
                kpe kpeVar = (kpe) this.t;
                et5 et5Var = (et5) this.u;
                kpeVar.a();
                et5Var.b();
                return woi.a;
        }
    }
}
