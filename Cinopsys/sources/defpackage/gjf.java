package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class gjf {
    public final vof a;
    public final mhf b;
    public final yy0 c;
    public final ate d;
    public final rud e;
    public final wu4 f;
    public final mv9 g;
    public final sc6 h;
    public final qb9 i;
    public final aea j;
    public final w1j k;
    public final utg l;
    public final vgf m;
    public final q0b n;
    public final v2j o;
    public final ef8 p;

    public gjf(vof vofVar, mhf mhfVar, cof cofVar, yy0 yy0Var, ate ateVar, rud rudVar, wu4 wu4Var, mv9 mv9Var, sc6 sc6Var, qb9 qb9Var, aea aeaVar, w1j w1jVar, utg utgVar, vgf vgfVar, q0b q0bVar, v2j v2jVar) {
        vofVar.getClass();
        mhfVar.getClass();
        cofVar.getClass();
        yy0Var.getClass();
        ateVar.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        mv9Var.getClass();
        sc6Var.getClass();
        qb9Var.getClass();
        aeaVar.getClass();
        w1jVar.getClass();
        utgVar.getClass();
        vgfVar.getClass();
        q0bVar.getClass();
        v2jVar.getClass();
        this.a = vofVar;
        this.b = mhfVar;
        this.c = yy0Var;
        this.d = ateVar;
        this.e = rudVar;
        this.f = wu4Var;
        this.g = mv9Var;
        this.h = sc6Var;
        this.i = qb9Var;
        this.j = aeaVar;
        this.k = w1jVar;
        this.l = utgVar;
        this.m = vgfVar;
        this.n = q0bVar;
        this.o = v2jVar;
        this.p = new ef8("SimklPullRepository");
    }

    public static ArrayList g(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                bn1.b0();
                throw null;
            }
            x1j x1jVar = (x1j) obj;
            if (((Number) ((i < 0 || i >= list2.size()) ? -1L : list2.get(i))).longValue() != -1) {
                z1d z1dVar = iaf.a;
                if (iaf.e(x1jVar.b)) {
                    arrayList.add(obj);
                }
            }
            i = i2;
        }
        return arrayList;
    }

    public static Map h(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                bn1.b0();
                throw null;
            }
            x1j x1jVar = (x1j) obj;
            if (((Number) ((i < 0 || i >= list2.size()) ? -1L : list2.get(i))).longValue() != -1) {
                z1d z1dVar = iaf.a;
                if (iaf.f(x1jVar.b)) {
                    arrayList.add(obj);
                }
            }
            i = i2;
        }
        return dr4.y(new htb(arrayList, (byte) 2));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object A(rb9 rb9Var, la3 la3Var) {
        fjf fjfVar;
        rb9 rb9Var2 = rb9Var;
        if (la3Var instanceof fjf) {
            fjfVar = (fjf) la3Var;
            int i = fjfVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                fjfVar.y = i - Integer.MIN_VALUE;
            } else {
                fjfVar = new fjf(this, la3Var);
            }
        } else {
            fjfVar = new fjf(this, la3Var);
        }
        Object obj = fjfVar.w;
        int i2 = fjfVar.y;
        woi woiVar = woi.a;
        qb9 qb9Var = this.i;
        jc3 jc3Var = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                rb9Var2 = fjfVar.v;
                d26.N(obj);
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
        }
        d26.N(obj);
        fjfVar.v = rb9Var2;
        fjfVar.y = 1;
        if (qb9Var.d(rb9Var2, fjfVar) == jc3Var) {
            return jc3Var;
        }
        String strB = rb9Var2.b();
        wh9 wh9VarJ = rb9Var2.j();
        String strQ = rb9Var2.q();
        Integer numU = rb9Var2.u();
        Integer numR = rb9Var2.r();
        String strI = rb9Var2.i();
        Integer numS = rb9Var2.s();
        String strF = rb9Var2.f();
        String strO = rb9Var2.o();
        String strN = rb9Var2.n();
        Integer numP = rb9Var2.p();
        long jC = rb9Var2.c();
        fjfVar.v = null;
        fjfVar.y = 2;
        Object objM0 = leg.M0(fjfVar, new pb9(strQ, numU, numR, strI, numS, strF, strO, strN, numP, jC, strB, qb9Var, wh9VarJ, null), qb9Var.a, false, true);
        if (objM0 != jc3Var) {
            objM0 = woiVar;
        }
        return objM0 == jc3Var ? jc3Var : woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(de6 de6Var, wh9 wh9Var, ArrayList arrayList, Set set, Set set2, la3 la3Var) {
        cif cifVar;
        de6 de6Var2;
        Iterator it;
        wh9 wh9Var2;
        if (la3Var instanceof cif) {
            cifVar = (cif) la3Var;
            int i = cifVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                cifVar.A = i - Integer.MIN_VALUE;
            } else {
                cifVar = new cif(this, la3Var);
            }
        } else {
            cifVar = new cif(this, la3Var);
        }
        Object obj = cifVar.y;
        int i2 = cifVar.A;
        if (i2 == 0) {
            ArrayList arrayListV = tb2.v(obj);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                String str = (String) obj2;
                if (set.contains(str) && !set2.contains(str)) {
                    arrayListV.add(obj2);
                }
            }
            de6Var2 = de6Var;
            it = ql2.D0(arrayListV, 900).iterator();
            wh9Var2 = wh9Var;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = cifVar.x;
            wh9 wh9Var3 = cifVar.w;
            de6 de6Var3 = cifVar.v;
            d26.N(obj);
            wh9Var2 = wh9Var3;
            de6Var2 = de6Var3;
        }
        while (it.hasNext()) {
            List list = (List) it.next();
            cifVar.v = de6Var2;
            cifVar.w = wh9Var2;
            cifVar.x = it;
            cifVar.A = 1;
            Object objC = this.h.c(de6Var2, wh9Var2, list, cifVar);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0203  */
    /* JADX WARN: Code duplicated, block: B:37:0x0245  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v25, types: [java.lang.Object, java.lang.String, java.util.ArrayList, java.util.Set] */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48, types: [ja3, java.lang.Object, java.lang.String, java.util.ArrayList, java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v58, types: [int] */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v69 */
    /* JADX WARN: Type inference failed for: r3v74 */
    /* JADX WARN: Type inference failed for: r3v79 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v56, types: [java.lang.Object, java.lang.String, java.util.ArrayList, java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0245 -> B:38:0x0248). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0295 -> B:44:0x0297). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x02e4 -> B:50:0x02e6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0335 -> B:56:0x0337). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(defpackage.la3 r19, java.lang.String r20, java.util.ArrayList r21) {
        /*
            Method dump skipped, instruction units count: 1418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gjf.b(la3, java.lang.String, java.util.ArrayList):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object c(String str, String str2, emf emfVar, la3 la3Var) {
        eif eifVar;
        String str3 = this.p.a;
        if (la3Var instanceof eif) {
            eifVar = (eif) la3Var;
            int i = eifVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                eifVar.y = i - Integer.MIN_VALUE;
            } else {
                eifVar = new eif(this, la3Var);
            }
        } else {
            eifVar = new eif(this, la3Var);
        }
        Object objC = eifVar.w;
        int i2 = eifVar.y;
        try {
            if (i2 == 0) {
                d26.N(objC);
                vof vofVar = this.a;
                String str4 = emfVar == emf.q ? null : "yes";
                eifVar.v = str;
                eifVar.y = 1;
                objC = vof.c(vofVar, str, str2, str4, eifVar);
                jc3 jc3Var = jc3.q;
                if (objC == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = eifVar.v;
                d26.N(objC);
            }
            pbd pbdVar = (pbd) objC;
            boolean zA = pbdVar.a();
            int i3 = pbdVar.a;
            if (zA) {
                return new zhf(str, (x3f) pbdVar.d);
            }
            leg.X0(str3, null, "Simkl pull failed for " + str + ": HTTP " + i3, false);
            return new yhf(str, "HTTP " + i3);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(str3, "fetchTypePayload failed for " + str, e2);
            return new yhf(str, e2.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:103:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:106:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:113:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:118:0x0303  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x0282 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x02f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x02ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:73:0x023c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0246  */
    /* JADX WARN: Code duplicated, block: B:78:0x024c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0279  */
    /* JADX WARN: Code duplicated, block: B:86:0x0288  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:93:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:97:0x02b5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [emf, java.util.List, java.util.Map, java.util.Set] */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r2v31, types: [tp4] */
    /* JADX WARN: Type inference failed for: r2v32, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    public final Object d(List list, boolean z, emf emfVar, la3 la3Var) {
        fif fifVar;
        k3b k3bVar;
        List list2;
        Map mapY;
        boolean z2;
        List list3;
        emf emfVar2;
        LinkedHashMap linkedHashMap;
        obf obfVarA;
        Long lG;
        LinkedHashMap linkedHashMap2;
        Map map;
        Set set;
        List list4;
        List list5;
        emf emfVar3;
        List list6;
        boolean z3;
        Set set2;
        Object objO;
        boolean z4;
        List list7;
        Set set3;
        emf emfVar4;
        Map map2;
        Set set4;
        LinkedHashMap linkedHashMap3;
        List list8;
        ?? r15;
        Object objB;
        jc3 jc3Var;
        LinkedHashMap linkedHashMap4;
        List list9;
        ?? r16;
        List list10;
        ?? D1;
        ?? r2;
        ?? r9;
        List list11;
        ?? D2;
        ArrayList arrayList;
        Iterator it;
        scf scfVarD;
        ?? ValueOf;
        obf obfVarA2;
        Long lG2;
        ArrayList arrayList2;
        Iterator it2;
        scf scfVarD2;
        ?? ValueOf2;
        obf obfVarA3;
        Long lG3;
        List list12 = list;
        if (la3Var instanceof fif) {
            fifVar = (fif) la3Var;
            int i = fifVar.G;
            if ((i & Integer.MIN_VALUE) != 0) {
                fifVar.G = i - Integer.MIN_VALUE;
            } else {
                fifVar = new fif(this, la3Var);
            }
        } else {
            fifVar = new fif(this, la3Var);
        }
        fif fifVar2 = fifVar;
        Object objI = fifVar2.E;
        int i2 = fifVar2.G;
        q0b q0bVar = this.n;
        jc3 jc3Var2 = jc3.q;
        if (i2 == 0) {
            d26.N(objI);
            if (list12.isEmpty()) {
                return new vhf();
            }
            if (emfVar != emf.q) {
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : list12) {
                    if (e77.i(((pcf) obj).h(), Boolean.TRUE)) {
                        arrayList3.add(obj);
                    } else {
                        arrayList4.add(obj);
                    }
                }
                k3bVar = new k3b(arrayList3, arrayList4);
            } else {
                k3bVar = new k3b(mp4.q, list12);
            }
            list2 = (List) k3bVar.q;
            List list13 = (List) k3bVar.t;
            ArrayList arrayList5 = new ArrayList();
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                scf scfVarD3 = ((pcf) it3.next()).d();
                String strValueOf = (scfVarD3 == null || (obfVarA = scfVarD3.a()) == null || (lG = obfVarA.g()) == null) ? null : String.valueOf(lG.longValue());
                if (strValueOf != null) {
                    arrayList5.add(strValueOf);
                }
            }
            mapY = dr4.y(new vc0(arrayList5, (byte) 3));
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            for (Object obj2 : list13) {
                String strF = ((pcf) obj2).f();
                if (strF == null) {
                    strF = "completed";
                }
                String str = strF;
                Object objU = linkedHashMap5.get(str);
                if (objU == null) {
                    objU = cg5.u(str, linkedHashMap5);
                }
                ((List) objU).add(obj2);
            }
            wh9 wh9Var = wh9.t;
            fifVar2.v = list12;
            fifVar2.w = emfVar;
            fifVar2.x = list2;
            fifVar2.y = list13;
            fifVar2.z = mapY;
            fifVar2.A = linkedHashMap5;
            z2 = z;
            fifVar2.D = z2;
            fifVar2.G = 1;
            Object objI2 = q0bVar.i(wh9Var, fifVar2);
            if (objI2 != jc3Var2) {
                list3 = list13;
                objI = objI2;
                emfVar2 = emfVar;
                linkedHashMap = linkedHashMap5;
            }
            return jc3Var2;
        }
        if (i2 == 1) {
            boolean z5 = fifVar2.D;
            linkedHashMap = fifVar2.A;
            mapY = fifVar2.z;
            list3 = fifVar2.y;
            list2 = fifVar2.x;
            emfVar2 = fifVar2.w;
            List list14 = fifVar2.v;
            d26.N(objI);
            z2 = z5;
            list12 = list14;
        } else {
            if (i2 == 2) {
                z3 = fifVar2.D;
                Set set5 = fifVar2.B;
                LinkedHashMap linkedHashMap6 = fifVar2.A;
                Map map3 = fifVar2.z;
                list4 = fifVar2.y;
                list5 = fifVar2.x;
                emfVar3 = fifVar2.w;
                list6 = fifVar2.v;
                d26.N(objI);
                set = set5;
                map = map3;
                linkedHashMap2 = linkedHashMap6;
                set2 = (Set) objI;
                wh9 wh9Var2 = wh9.t;
                fifVar2.v = list6;
                fifVar2.w = emfVar3;
                fifVar2.x = list5;
                fifVar2.y = list4;
                fifVar2.z = map;
                fifVar2.A = linkedHashMap2;
                fifVar2.B = set;
                fifVar2.C = set2;
                fifVar2.D = z3;
                fifVar2.G = 3;
                objO = this.l.o(rmg.u, wh9Var2, fifVar2);
                if (objO != jc3Var2) {
                    z4 = z3;
                    list7 = list5;
                    set3 = set;
                    emfVar4 = emfVar3;
                    map2 = map;
                    set4 = set2;
                    objI = objO;
                    Set setD1 = ql2.D1((Iterable) objI);
                    wv0 wv0Var = wv0.v;
                    Set set6 = set4;
                    linkedHashMap3 = linkedHashMap2;
                    list8 = list4;
                    r15 = 0;
                    gif gifVar = new gif(linkedHashMap3, list8, emfVar4, list7, this, setD1, list6, set3, z4, set6, map2, null);
                    fifVar2.v = null;
                    fifVar2.w = null;
                    fifVar2.x = null;
                    fifVar2.y = list8;
                    fifVar2.z = null;
                    fifVar2.A = linkedHashMap3;
                    fifVar2.B = null;
                    fifVar2.C = null;
                    fifVar2.D = z4;
                    fifVar2.G = 4;
                    objB = this.c.b(wv0Var, gifVar, fifVar2);
                    jc3Var = jc3Var2;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                    objI = objB;
                    linkedHashMap4 = linkedHashMap3;
                    list9 = list8;
                    if (((woi) objI) == null) {
                        return new vhf();
                    }
                    fifVar2.v = r15;
                    fifVar2.w = r15;
                    fifVar2.x = r15;
                    fifVar2.y = list9;
                    fifVar2.z = r15;
                    fifVar2.A = linkedHashMap4;
                    fifVar2.B = r15;
                    fifVar2.C = r15;
                    fifVar2.D = z4;
                    fifVar2.G = 5;
                    objI = this.k.i(fifVar2);
                    r16 = r15;
                    if (objI == jc3Var) {
                        return jc3Var;
                    }
                }
                return jc3Var2;
            }
            if (i2 == 3) {
                boolean z6 = fifVar2.D;
                set4 = fifVar2.C;
                Set set7 = fifVar2.B;
                linkedHashMap2 = fifVar2.A;
                Map map4 = fifVar2.z;
                list4 = fifVar2.y;
                List list15 = fifVar2.x;
                emf emfVar5 = fifVar2.w;
                list6 = fifVar2.v;
                d26.N(objI);
                z4 = z6;
                list7 = list15;
                set3 = set7;
                emfVar4 = emfVar5;
                map2 = map4;
                Set setD2 = ql2.D1((Iterable) objI);
                wv0 wv0Var2 = wv0.v;
                Set set8 = set4;
                linkedHashMap3 = linkedHashMap2;
                list8 = list4;
                r15 = 0;
                gif gifVar2 = new gif(linkedHashMap3, list8, emfVar4, list7, this, setD2, list6, set3, z4, set8, map2, null);
                fifVar2.v = null;
                fifVar2.w = null;
                fifVar2.x = null;
                fifVar2.y = list8;
                fifVar2.z = null;
                fifVar2.A = linkedHashMap3;
                fifVar2.B = null;
                fifVar2.C = null;
                fifVar2.D = z4;
                fifVar2.G = 4;
                objB = this.c.b(wv0Var2, gifVar2, fifVar2);
                jc3Var = jc3Var2;
                if (objB == jc3Var) {
                    return jc3Var;
                }
                objI = objB;
                linkedHashMap4 = linkedHashMap3;
                list9 = list8;
                if (((woi) objI) == null) {
                    return new vhf();
                }
                fifVar2.v = r15;
                fifVar2.w = r15;
                fifVar2.x = r15;
                fifVar2.y = list9;
                fifVar2.z = r15;
                fifVar2.A = linkedHashMap4;
                fifVar2.B = r15;
                fifVar2.C = r15;
                fifVar2.D = z4;
                fifVar2.G = 5;
                objI = this.k.i(fifVar2);
                r16 = r15;
                if (objI == jc3Var) {
                    return jc3Var;
                }
            } else if (i2 == 4) {
                boolean z7 = fifVar2.D;
                Set set9 = fifVar2.C;
                Set set10 = fifVar2.B;
                LinkedHashMap linkedHashMap7 = fifVar2.A;
                List list16 = fifVar2.y;
                d26.N(objI);
                r15 = 0;
                z4 = z7;
                linkedHashMap4 = linkedHashMap7;
                list9 = list16;
                jc3Var = jc3Var2;
                if (((woi) objI) == null) {
                    return new vhf();
                }
                fifVar2.v = r15;
                fifVar2.w = r15;
                fifVar2.x = r15;
                fifVar2.y = list9;
                fifVar2.z = r15;
                fifVar2.A = linkedHashMap4;
                fifVar2.B = r15;
                fifVar2.C = r15;
                fifVar2.D = z4;
                fifVar2.G = 5;
                objI = this.k.i(fifVar2);
                r16 = r15;
                if (objI == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Set set11 = fifVar2.C;
                Set set12 = fifVar2.B;
                linkedHashMap4 = fifVar2.A;
                list9 = fifVar2.y;
                d26.N(objI);
                r16 = 0;
            }
        }
        ((Number) objI).intValue();
        list10 = (List) linkedHashMap4.get("plantowatch");
        if (list10 != null) {
            arrayList2 = new ArrayList();
            it2 = list10.iterator();
            while (it2.hasNext()) {
                scfVarD2 = ((pcf) it2.next()).d();
                if (scfVarD2 != null || (obfVarA3 = scfVarD2.a()) == null || (lG3 = obfVarA3.g()) == null) {
                    ValueOf2 = r16;
                } else {
                    ValueOf2 = String.valueOf(lG3.longValue());
                }
                if (ValueOf2 != 0) {
                    arrayList2.add(ValueOf2);
                }
            }
            D1 = ql2.D1(arrayList2);
        } else {
            D1 = r16;
        }
        r2 = tp4.q;
        r9 = D1;
        if (D1 == 0) {
            r9 = r2;
        }
        list11 = (List) linkedHashMap4.get("dropped");
        D2 = r16;
        if (list11 != null) {
            arrayList = new ArrayList();
            it = list11.iterator();
            while (it.hasNext()) {
                scfVarD = ((pcf) it.next()).d();
                if (scfVarD != null || (obfVarA2 = scfVarD.a()) == null || (lG2 = obfVarA2.g()) == null) {
                    ValueOf = r16;
                } else {
                    ValueOf = String.valueOf(lG2.longValue());
                }
                if (ValueOf != 0) {
                    arrayList.add(ValueOf);
                }
            }
            D2 = ql2.D1(arrayList);
        }
        if (D2 != 0) {
            r2 = D2;
        }
        return new vhf(list9.size(), r9, r2);
        Set set13 = (Set) objI;
        wh9 wh9Var3 = wh9.t;
        fifVar2.v = list12;
        fifVar2.w = emfVar2;
        fifVar2.x = list2;
        fifVar2.y = list3;
        fifVar2.z = mapY;
        fifVar2.A = linkedHashMap;
        fifVar2.B = set13;
        fifVar2.D = z2;
        fifVar2.G = 2;
        Object objE = q0bVar.e(de6.t, wh9Var3, fifVar2);
        if (objE != jc3Var2) {
            linkedHashMap2 = linkedHashMap;
            map = mapY;
            set = set13;
            objI = objE;
            list4 = list3;
            list5 = list2;
            emfVar3 = emfVar2;
            list6 = list12;
            z3 = z2;
            set2 = (Set) objI;
            wh9 wh9Var4 = wh9.t;
            fifVar2.v = list6;
            fifVar2.w = emfVar3;
            fifVar2.x = list5;
            fifVar2.y = list4;
            fifVar2.z = map;
            fifVar2.A = linkedHashMap2;
            fifVar2.B = set;
            fifVar2.C = set2;
            fifVar2.D = z3;
            fifVar2.G = 3;
            objO = this.l.o(rmg.u, wh9Var4, fifVar2);
            if (objO != jc3Var2) {
                z4 = z3;
                list7 = list5;
                set3 = set;
                emfVar4 = emfVar3;
                map2 = map;
                set4 = set2;
                objI = objO;
                Set setD3 = ql2.D1((Iterable) objI);
                wv0 wv0Var3 = wv0.v;
                Set set14 = set4;
                linkedHashMap3 = linkedHashMap2;
                list8 = list4;
                r15 = 0;
                gif gifVar3 = new gif(linkedHashMap3, list8, emfVar4, list7, this, setD3, list6, set3, z4, set14, map2, null);
                fifVar2.v = null;
                fifVar2.w = null;
                fifVar2.x = null;
                fifVar2.y = list8;
                fifVar2.z = null;
                fifVar2.A = linkedHashMap3;
                fifVar2.B = null;
                fifVar2.C = null;
                fifVar2.D = z4;
                fifVar2.G = 4;
                objB = this.c.b(wv0Var3, gifVar3, fifVar2);
                jc3Var = jc3Var2;
                if (objB == jc3Var) {
                    return jc3Var;
                }
                objI = objB;
                linkedHashMap4 = linkedHashMap3;
                list9 = list8;
                if (((woi) objI) == null) {
                    return new vhf();
                }
                fifVar2.v = r15;
                fifVar2.w = r15;
                fifVar2.x = r15;
                fifVar2.y = list9;
                fifVar2.z = r15;
                fifVar2.A = linkedHashMap4;
                fifVar2.B = r15;
                fifVar2.C = r15;
                fifVar2.D = z4;
                fifVar2.G = 5;
                objI = this.k.i(fifVar2);
                r16 = r15;
                if (objI == jc3Var) {
                    return jc3Var;
                }
                ((Number) objI).intValue();
                list10 = (List) linkedHashMap4.get("plantowatch");
                if (list10 != null) {
                    arrayList2 = new ArrayList();
                    it2 = list10.iterator();
                    while (it2.hasNext()) {
                        scfVarD2 = ((pcf) it2.next()).d();
                        if (scfVarD2 != null) {
                            ValueOf2 = r16;
                        } else {
                            ValueOf2 = r16;
                        }
                        if (ValueOf2 != 0) {
                            arrayList2.add(ValueOf2);
                        }
                    }
                    D1 = ql2.D1(arrayList2);
                } else {
                    D1 = r16;
                }
                r2 = tp4.q;
                r9 = D1;
                if (D1 == 0) {
                    r9 = r2;
                }
                list11 = (List) linkedHashMap4.get("dropped");
                D2 = r16;
                if (list11 != null) {
                    arrayList = new ArrayList();
                    it = list11.iterator();
                    while (it.hasNext()) {
                        scfVarD = ((pcf) it.next()).d();
                        if (scfVarD != null) {
                            ValueOf = r16;
                        } else {
                            ValueOf = r16;
                        }
                        if (ValueOf != 0) {
                            arrayList.add(ValueOf);
                        }
                    }
                    D2 = ql2.D1(arrayList);
                }
                if (D2 != 0) {
                    r2 = D2;
                }
                return new vhf(list9.size(), r9, r2);
            }
        }
        return jc3Var2;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:105:0x0414  */
    /* JADX WARN: Code duplicated, block: B:109:0x0438  */
    /* JADX WARN: Code duplicated, block: B:111:0x0446  */
    /* JADX WARN: Code duplicated, block: B:115:0x045f  */
    /* JADX WARN: Code duplicated, block: B:117:0x046d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0488  */
    /* JADX WARN: Code duplicated, block: B:124:0x048d  */
    /* JADX WARN: Code duplicated, block: B:129:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:132:0x0535  */
    /* JADX WARN: Code duplicated, block: B:135:0x053f  */
    /* JADX WARN: Code duplicated, block: B:137:0x0545  */
    /* JADX WARN: Code duplicated, block: B:142:0x057d  */
    /* JADX WARN: Code duplicated, block: B:145:0x058c  */
    /* JADX WARN: Code duplicated, block: B:147:0x0598  */
    /* JADX WARN: Code duplicated, block: B:152:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:156:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:159:0x05be  */
    /* JADX WARN: Code duplicated, block: B:162:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:165:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:167:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:172:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:176:0x0605  */
    /* JADX WARN: Code duplicated, block: B:178:0x0608  */
    /* JADX WARN: Code duplicated, block: B:181:0x0613  */
    /* JADX WARN: Code duplicated, block: B:184:0x0622  */
    /* JADX WARN: Code duplicated, block: B:186:0x062e  */
    /* JADX WARN: Code duplicated, block: B:191:0x0643  */
    /* JADX WARN: Code duplicated, block: B:195:0x064f  */
    /* JADX WARN: Code duplicated, block: B:197:0x0652  */
    /* JADX WARN: Code duplicated, block: B:201:0x05b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x0586 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x05fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x05d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x0646 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x061c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x044c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0449 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x0490 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0363  */
    /* JADX WARN: Code duplicated, block: B:99:0x0394  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r2v17, types: [tp4] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v34, types: [emf, java.util.LinkedHashSet, java.util.List, java.util.Map, java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r4v77 */
    /* JADX WARN: Type inference failed for: r4v78 */
    /* JADX WARN: Type inference failed for: r4v79, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v80 */
    /* JADX WARN: Type inference failed for: r4v86 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    public final Object e(List list, boolean z, boolean z2, emf emfVar, la3 la3Var) {
        hif hifVar;
        k3b k3bVar;
        boolean z3;
        boolean z4;
        List list2;
        Map map;
        List list3;
        List list4;
        LinkedHashMap linkedHashMap;
        mp4 mp4Var;
        Iterator it;
        k3b k3bVar2;
        obf obfVarB;
        Long lG;
        Set set;
        Object objE;
        List list5;
        emf emfVar2;
        boolean z5;
        List list6;
        boolean z6;
        List list7;
        Set set2;
        Set set3;
        Object objE2;
        List list8;
        emf emfVar3;
        List list9;
        List list10;
        Map map2;
        LinkedHashMap linkedHashMap2;
        Set set4;
        Set set5;
        Set set6;
        gjf gjfVar;
        boolean z7;
        Object objG;
        Set set7;
        Set set8;
        Object obj;
        boolean z8;
        Set setD1;
        boolean z9;
        boolean z10;
        Object objN;
        Object obj2;
        List list11;
        List list12;
        Set set9;
        List list13;
        LinkedHashMap linkedHashMap3;
        Set set10;
        Set set11;
        Map map3;
        Set set12;
        boolean z11;
        Set set13;
        ArrayList arrayList;
        Iterator it2;
        Set set14;
        LinkedHashSet linkedHashSet;
        Set set15;
        int size;
        Set set16;
        int i;
        Object objN2;
        Set set17;
        boolean z12;
        LinkedHashSet linkedHashSet2;
        List list14;
        Set set18;
        Set set19;
        List list15;
        Map map4;
        emf emfVar4;
        Set set20;
        List list16;
        boolean z13;
        LinkedHashMap linkedHashMap4;
        Set set21;
        fdf fdfVarF;
        String strValueOf;
        obf obfVarB2;
        Long lG2;
        Object next;
        hif hifVar2;
        ?? r3;
        Object objB;
        jc3 jc3Var;
        Object obj3;
        LinkedHashMap linkedHashMap5;
        List list17;
        Object objI;
        ?? r4;
        List list18;
        ?? D1;
        ?? r2;
        ?? r8;
        List list19;
        ?? D2;
        List list20;
        ?? D3;
        ArrayList arrayList2;
        Iterator it3;
        fdf fdfVarF2;
        ?? ValueOf;
        obf obfVarB3;
        Long lG3;
        ArrayList arrayList3;
        Iterator it4;
        fdf fdfVarF3;
        ?? ValueOf2;
        obf obfVarB4;
        Long lG4;
        ArrayList arrayList4;
        Iterator it5;
        fdf fdfVarF4;
        ?? ValueOf3;
        obf obfVarB5;
        Long lG5;
        gjf gjfVar2 = this;
        emf emfVar5 = emfVar;
        if (la3Var instanceof hif) {
            hifVar = (hif) la3Var;
            int i2 = hifVar.L;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hifVar.L = i2 - Integer.MIN_VALUE;
            } else {
                hifVar = new hif(gjfVar2, la3Var);
            }
        } else {
            hifVar = new hif(gjfVar2, la3Var);
        }
        hif hifVar3 = hifVar;
        Object obj4 = hifVar3.J;
        int i3 = hifVar3.L;
        de6 de6Var = de6.u;
        q0b q0bVar = gjfVar2.n;
        jc3 jc3Var2 = jc3.q;
        switch (i3) {
            case 0:
                d26.N(obj4);
                if (list.isEmpty()) {
                    return new whf();
                }
                emf emfVar6 = emf.q;
                mp4 mp4Var2 = mp4.q;
                if (emfVar5 != emfVar6) {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj5 : list) {
                        if (e77.i(((cdf) obj5).m(), Boolean.TRUE)) {
                            arrayList5.add(obj5);
                        } else {
                            arrayList6.add(obj5);
                        }
                    }
                    k3bVar = new k3b(arrayList5, arrayList6);
                } else {
                    k3bVar = new k3b(mp4Var2, list);
                }
                List list21 = (List) k3bVar.q;
                List list22 = (List) k3bVar.t;
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                for (Object obj6 : list21) {
                    fdf fdfVarF5 = ((cdf) obj6).f();
                    String strValueOf2 = (fdfVarF5 == null || (obfVarB = fdfVarF5.b()) == null || (lG = obfVarB.g()) == null) ? null : String.valueOf(lG.longValue());
                    Object objU = linkedHashMap6.get(strValueOf2);
                    if (objU == null) {
                        objU = cg5.u(strValueOf2, linkedHashMap6);
                    }
                    ((List) objU).add(obj6);
                }
                ArrayList arrayList7 = new ArrayList();
                Iterator it6 = linkedHashMap6.entrySet().iterator();
                while (it6.hasNext()) {
                    Map.Entry entry = (Map.Entry) it6.next();
                    String str = (String) entry.getKey();
                    List list23 = (List) entry.getValue();
                    if (str != null) {
                        mp4Var = mp4Var2;
                        ArrayList arrayList8 = new ArrayList(rl2.t0(list23, 10));
                        Iterator it7 = list23.iterator();
                        while (it7.hasNext()) {
                            List listH = ((cdf) it7.next()).h();
                            if (listH == null) {
                                listH = mp4Var;
                            }
                            ArrayList arrayList9 = new ArrayList();
                            Iterator it8 = listH.iterator();
                            while (it8.hasNext()) {
                                zcf zcfVar = (zcf) it8.next();
                                List listA = zcfVar.a();
                                Iterator it9 = it7;
                                List list24 = listA == null ? mp4Var : listA;
                                Iterator it10 = it6;
                                Iterator it11 = it8;
                                ArrayList arrayList10 = new ArrayList(rl2.t0(list24, 10));
                                for (Iterator it12 = list24.iterator(); it12.hasNext(); it12 = it12) {
                                    arrayList10.add(new k3b(Integer.valueOf(zcfVar.b()), Integer.valueOf(((ibf) it12.next()).b())));
                                }
                                vl2.x0(arrayList9, arrayList10);
                                it6 = it10;
                                it7 = it9;
                                it8 = it11;
                            }
                            arrayList8.add(arrayList9);
                        }
                        it = it6;
                        k3bVar2 = new k3b(str, arrayList8);
                    } else {
                        mp4Var = mp4Var2;
                        it = it6;
                        k3bVar2 = null;
                    }
                    if (k3bVar2 != null) {
                        arrayList7.add(k3bVar2);
                    }
                    mp4Var2 = mp4Var;
                    it6 = it;
                }
                Map mapB0 = jk8.b0(arrayList7);
                LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                for (Object obj7 : list22) {
                    String strI = ((cdf) obj7).i();
                    if (strI == null) {
                        strI = "watching";
                    }
                    Object objU2 = linkedHashMap7.get(strI);
                    if (objU2 == null) {
                        objU2 = cg5.u(strI, linkedHashMap7);
                    }
                    ((List) objU2).add(obj7);
                }
                wh9 wh9Var = wh9.u;
                hifVar3.v = list;
                hifVar3.w = emfVar5;
                hifVar3.x = list21;
                hifVar3.y = list22;
                hifVar3.z = mapB0;
                hifVar3.A = linkedHashMap7;
                z3 = z;
                hifVar3.H = z3;
                z4 = z2;
                hifVar3.I = z4;
                hifVar3.L = 1;
                Object objI2 = q0bVar.i(wh9Var, hifVar3);
                if (objI2 != jc3Var2) {
                    list2 = list21;
                    obj4 = objI2;
                    map = mapB0;
                    list3 = list;
                    list4 = list22;
                    linkedHashMap = linkedHashMap7;
                    set = (Set) obj4;
                    wh9 wh9Var2 = wh9.u;
                    hifVar3.v = list3;
                    hifVar3.w = emfVar5;
                    hifVar3.x = list2;
                    hifVar3.y = list4;
                    hifVar3.z = map;
                    hifVar3.A = linkedHashMap;
                    hifVar3.B = set;
                    hifVar3.H = z3;
                    hifVar3.I = z4;
                    hifVar3.L = 2;
                    objE = q0bVar.e(de6Var, wh9Var2, hifVar3);
                    if (objE != jc3Var2) {
                        list5 = list3;
                        emfVar2 = emfVar5;
                        z5 = z3;
                        list6 = list4;
                        z6 = z4;
                        list7 = list2;
                        set2 = set;
                        obj4 = objE;
                        set3 = (Set) obj4;
                        wh9 wh9Var3 = wh9.u;
                        hifVar3.v = list5;
                        hifVar3.w = emfVar2;
                        hifVar3.x = list7;
                        hifVar3.y = list6;
                        hifVar3.z = map;
                        hifVar3.A = linkedHashMap;
                        hifVar3.B = set2;
                        hifVar3.C = set3;
                        hifVar3.H = z5;
                        hifVar3.I = z6;
                        hifVar3.L = 3;
                        objE2 = q0bVar.e(de6.v, wh9Var3, hifVar3);
                        if (objE2 != jc3Var2) {
                            list8 = list5;
                            emfVar3 = emfVar2;
                            list9 = list7;
                            list10 = list6;
                            map2 = map;
                            linkedHashMap2 = linkedHashMap;
                            set4 = set2;
                            set5 = set3;
                            obj4 = objE2;
                            set6 = (Set) obj4;
                            wh9 wh9Var4 = wh9.u;
                            hifVar3.v = list8;
                            hifVar3.w = emfVar3;
                            hifVar3.x = list9;
                            hifVar3.y = list10;
                            hifVar3.z = map2;
                            hifVar3.A = linkedHashMap2;
                            hifVar3.B = set4;
                            hifVar3.C = set5;
                            hifVar3.D = set6;
                            hifVar3.H = z5;
                            hifVar3.I = z6;
                            hifVar3.L = 4;
                            gjfVar = this;
                            z7 = z6;
                            objG = gjfVar.h.g(de6Var, wh9Var4, hifVar3);
                            if (objG != jc3Var2) {
                                set7 = set6;
                                set8 = set5;
                                obj = objG;
                                z8 = z7;
                                setD1 = ql2.D1((Iterable) obj);
                                hifVar3.v = list8;
                                hifVar3.w = emfVar3;
                                hifVar3.x = list9;
                                hifVar3.y = list10;
                                hifVar3.z = map2;
                                hifVar3.A = linkedHashMap2;
                                hifVar3.B = set4;
                                hifVar3.C = set8;
                                hifVar3.D = set7;
                                hifVar3.E = setD1;
                                hifVar3.H = z5;
                                hifVar3.I = z8;
                                hifVar3.L = 5;
                                z9 = z8;
                                z10 = z5;
                                objN = q0bVar.n(900000L, hifVar3);
                                if (objN != jc3Var2) {
                                    Set set22 = set7;
                                    obj2 = objN;
                                    list11 = list8;
                                    list12 = list10;
                                    set9 = set4;
                                    list13 = list9;
                                    linkedHashMap3 = linkedHashMap2;
                                    set10 = set22;
                                    Map map5 = map2;
                                    set11 = set8;
                                    map3 = map5;
                                    set12 = setD1;
                                    z11 = z10;
                                    set13 = (Set) obj2;
                                    arrayList = new ArrayList();
                                    it2 = list12.iterator();
                                    while (true) {
                                        set14 = set12;
                                        if (!it2.hasNext()) {
                                            next = it2.next();
                                            if (((cdf) next).i() != null) {
                                                arrayList.add(next);
                                            }
                                            set12 = set14;
                                        } else {
                                            linkedHashSet = new LinkedHashSet();
                                            set15 = set10;
                                            size = arrayList.size();
                                            set16 = set11;
                                            i = 0;
                                            while (i < size) {
                                                Object obj8 = arrayList.get(i);
                                                i++;
                                                fdfVarF = ((cdf) obj8).f();
                                                if (fdfVarF != null || (obfVarB2 = fdfVarF.b()) == null || (lG2 = obfVarB2.g()) == null) {
                                                    strValueOf = null;
                                                } else {
                                                    strValueOf = String.valueOf(lG2.longValue());
                                                }
                                                if (strValueOf != null) {
                                                    linkedHashSet.add(strValueOf);
                                                }
                                                arrayList = arrayList;
                                            }
                                            hifVar3.v = list11;
                                            hifVar3.w = emfVar3;
                                            hifVar3.x = list13;
                                            hifVar3.y = list12;
                                            hifVar3.z = map3;
                                            hifVar3.A = linkedHashMap3;
                                            hifVar3.B = set9;
                                            hifVar3.C = set16;
                                            hifVar3.D = set15;
                                            hifVar3.E = set14;
                                            hifVar3.F = set13;
                                            hifVar3.G = linkedHashSet;
                                            hifVar3.H = z11;
                                            hifVar3.I = z9;
                                            hifVar3.L = 6;
                                            objN2 = gjfVar.l.n(rmg.u, hifVar3);
                                            if (objN2 != jc3Var2) {
                                                set17 = set13;
                                                z12 = z9;
                                                linkedHashSet2 = linkedHashSet;
                                                list14 = list13;
                                                set18 = set9;
                                                set19 = set14;
                                                list15 = list11;
                                                map4 = map3;
                                                emfVar4 = emfVar3;
                                                set20 = set15;
                                                list16 = list12;
                                                z13 = z11;
                                                linkedHashMap4 = linkedHashMap3;
                                                set21 = set16;
                                                Set setD2 = ql2.D1((Iterable) objN2);
                                                emf emfVar7 = emfVar4;
                                                wv0 wv0Var = wv0.v;
                                                gjfVar2 = gjfVar;
                                                iif iifVar = new iif(linkedHashMap4, list16, emfVar7, list14, gjfVar2, setD2, list15, set18, set19, set17, z12, map4, set21, set20, z13, linkedHashSet2, null);
                                                hifVar2 = hifVar3;
                                                r3 = 0;
                                                hifVar2.v = null;
                                                hifVar2.w = null;
                                                hifVar2.x = null;
                                                hifVar2.y = list16;
                                                hifVar2.z = null;
                                                hifVar2.A = linkedHashMap4;
                                                hifVar2.B = null;
                                                hifVar2.C = null;
                                                hifVar2.D = null;
                                                hifVar2.E = null;
                                                hifVar2.F = null;
                                                hifVar2.G = null;
                                                hifVar2.H = z13;
                                                hifVar2.I = z12;
                                                hifVar2.L = 7;
                                                objB = gjfVar2.c.b(wv0Var, iifVar, hifVar2);
                                                jc3Var = jc3Var2;
                                                if (objB == jc3Var) {
                                                    return jc3Var;
                                                }
                                                List list25 = list16;
                                                obj3 = objB;
                                                linkedHashMap5 = linkedHashMap4;
                                                list17 = list25;
                                                if (((woi) obj3) == null) {
                                                    return new whf();
                                                }
                                                hifVar2.v = r3;
                                                hifVar2.w = r3;
                                                hifVar2.x = r3;
                                                hifVar2.y = list17;
                                                hifVar2.z = r3;
                                                hifVar2.A = linkedHashMap5;
                                                hifVar2.B = r3;
                                                hifVar2.C = r3;
                                                hifVar2.D = r3;
                                                hifVar2.E = r3;
                                                hifVar2.F = r3;
                                                hifVar2.G = r3;
                                                hifVar2.H = z13;
                                                hifVar2.I = z12;
                                                hifVar2.L = 8;
                                                objI = gjfVar2.k.i(hifVar2);
                                                r4 = r3;
                                                if (objI == jc3Var) {
                                                    return jc3Var;
                                                }
                                                ((Number) objI).intValue();
                                                list18 = (List) linkedHashMap5.get("plantowatch");
                                                if (list18 != null) {
                                                    arrayList4 = new ArrayList();
                                                    it5 = list18.iterator();
                                                    while (it5.hasNext()) {
                                                        fdfVarF4 = ((cdf) it5.next()).f();
                                                        if (fdfVarF4 != null || (obfVarB5 = fdfVarF4.b()) == null || (lG5 = obfVarB5.g()) == null) {
                                                            ValueOf3 = r4;
                                                        } else {
                                                            ValueOf3 = String.valueOf(lG5.longValue());
                                                        }
                                                        if (ValueOf3 != 0) {
                                                            arrayList4.add(ValueOf3);
                                                        }
                                                    }
                                                    D1 = ql2.D1(arrayList4);
                                                } else {
                                                    D1 = r4;
                                                }
                                                r2 = tp4.q;
                                                r8 = D1;
                                                if (D1 == 0) {
                                                    r8 = r2;
                                                }
                                                list19 = (List) linkedHashMap5.get("hold");
                                                if (list19 != null) {
                                                    arrayList3 = new ArrayList();
                                                    it4 = list19.iterator();
                                                    while (it4.hasNext()) {
                                                        fdfVarF3 = ((cdf) it4.next()).f();
                                                        if (fdfVarF3 != null || (obfVarB4 = fdfVarF3.b()) == null || (lG4 = obfVarB4.g()) == null) {
                                                            ValueOf2 = r4;
                                                        } else {
                                                            ValueOf2 = String.valueOf(lG4.longValue());
                                                        }
                                                        if (ValueOf2 != 0) {
                                                            arrayList3.add(ValueOf2);
                                                        }
                                                    }
                                                    D2 = ql2.D1(arrayList3);
                                                } else {
                                                    D2 = r4;
                                                }
                                                if (D2 == 0) {
                                                    D2 = r2;
                                                }
                                                list20 = (List) linkedHashMap5.get("dropped");
                                                if (list20 != null) {
                                                    arrayList2 = new ArrayList();
                                                    it3 = list20.iterator();
                                                    while (it3.hasNext()) {
                                                        fdfVarF2 = ((cdf) it3.next()).f();
                                                        if (fdfVarF2 != null || (obfVarB3 = fdfVarF2.b()) == null || (lG3 = obfVarB3.g()) == null) {
                                                            ValueOf = r4;
                                                        } else {
                                                            ValueOf = String.valueOf(lG3.longValue());
                                                        }
                                                        if (ValueOf != 0) {
                                                            arrayList2.add(ValueOf);
                                                        }
                                                    }
                                                    D3 = ql2.D1(arrayList2);
                                                } else {
                                                    D3 = r4;
                                                }
                                                if (D3 != 0) {
                                                    r2 = D3;
                                                }
                                                return new whf(list17.size(), r8, D2, r2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var2;
            case 1:
                boolean z14 = hifVar3.I;
                boolean z15 = hifVar3.H;
                LinkedHashMap linkedHashMap8 = hifVar3.A;
                Map map6 = hifVar3.z;
                List list26 = hifVar3.y;
                List list27 = hifVar3.x;
                emf emfVar8 = hifVar3.w;
                list3 = hifVar3.v;
                d26.N(obj4);
                z4 = z14;
                list4 = list26;
                map = map6;
                linkedHashMap = linkedHashMap8;
                list2 = list27;
                z3 = z15;
                emfVar5 = emfVar8;
                set = (Set) obj4;
                wh9 wh9Var5 = wh9.u;
                hifVar3.v = list3;
                hifVar3.w = emfVar5;
                hifVar3.x = list2;
                hifVar3.y = list4;
                hifVar3.z = map;
                hifVar3.A = linkedHashMap;
                hifVar3.B = set;
                hifVar3.H = z3;
                hifVar3.I = z4;
                hifVar3.L = 2;
                objE = q0bVar.e(de6Var, wh9Var5, hifVar3);
                if (objE != jc3Var2) {
                    list5 = list3;
                    emfVar2 = emfVar5;
                    z5 = z3;
                    list6 = list4;
                    z6 = z4;
                    list7 = list2;
                    set2 = set;
                    obj4 = objE;
                    set3 = (Set) obj4;
                    wh9 wh9Var6 = wh9.u;
                    hifVar3.v = list5;
                    hifVar3.w = emfVar2;
                    hifVar3.x = list7;
                    hifVar3.y = list6;
                    hifVar3.z = map;
                    hifVar3.A = linkedHashMap;
                    hifVar3.B = set2;
                    hifVar3.C = set3;
                    hifVar3.H = z5;
                    hifVar3.I = z6;
                    hifVar3.L = 3;
                    objE2 = q0bVar.e(de6.v, wh9Var6, hifVar3);
                    if (objE2 != jc3Var2) {
                        list8 = list5;
                        emfVar3 = emfVar2;
                        list9 = list7;
                        list10 = list6;
                        map2 = map;
                        linkedHashMap2 = linkedHashMap;
                        set4 = set2;
                        set5 = set3;
                        obj4 = objE2;
                        set6 = (Set) obj4;
                        wh9 wh9Var7 = wh9.u;
                        hifVar3.v = list8;
                        hifVar3.w = emfVar3;
                        hifVar3.x = list9;
                        hifVar3.y = list10;
                        hifVar3.z = map2;
                        hifVar3.A = linkedHashMap2;
                        hifVar3.B = set4;
                        hifVar3.C = set5;
                        hifVar3.D = set6;
                        hifVar3.H = z5;
                        hifVar3.I = z6;
                        hifVar3.L = 4;
                        gjfVar = this;
                        z7 = z6;
                        objG = gjfVar.h.g(de6Var, wh9Var7, hifVar3);
                        if (objG != jc3Var2) {
                            set7 = set6;
                            set8 = set5;
                            obj = objG;
                            z8 = z7;
                            setD1 = ql2.D1((Iterable) obj);
                            hifVar3.v = list8;
                            hifVar3.w = emfVar3;
                            hifVar3.x = list9;
                            hifVar3.y = list10;
                            hifVar3.z = map2;
                            hifVar3.A = linkedHashMap2;
                            hifVar3.B = set4;
                            hifVar3.C = set8;
                            hifVar3.D = set7;
                            hifVar3.E = setD1;
                            hifVar3.H = z5;
                            hifVar3.I = z8;
                            hifVar3.L = 5;
                            z9 = z8;
                            z10 = z5;
                            objN = q0bVar.n(900000L, hifVar3);
                            if (objN != jc3Var2) {
                                Set set23 = set7;
                                obj2 = objN;
                                list11 = list8;
                                list12 = list10;
                                set9 = set4;
                                list13 = list9;
                                linkedHashMap3 = linkedHashMap2;
                                set10 = set23;
                                Map map7 = map2;
                                set11 = set8;
                                map3 = map7;
                                set12 = setD1;
                                z11 = z10;
                                set13 = (Set) obj2;
                                arrayList = new ArrayList();
                                it2 = list12.iterator();
                                while (true) {
                                    set14 = set12;
                                    if (!it2.hasNext()) {
                                        next = it2.next();
                                        if (((cdf) next).i() != null) {
                                            arrayList.add(next);
                                        }
                                        set12 = set14;
                                    } else {
                                        linkedHashSet = new LinkedHashSet();
                                        set15 = set10;
                                        size = arrayList.size();
                                        set16 = set11;
                                        i = 0;
                                        while (i < size) {
                                            Object obj9 = arrayList.get(i);
                                            i++;
                                            fdfVarF = ((cdf) obj9).f();
                                            if (fdfVarF != null) {
                                                strValueOf = null;
                                            } else {
                                                strValueOf = null;
                                            }
                                            if (strValueOf != null) {
                                                linkedHashSet.add(strValueOf);
                                            }
                                            arrayList = arrayList;
                                        }
                                        hifVar3.v = list11;
                                        hifVar3.w = emfVar3;
                                        hifVar3.x = list13;
                                        hifVar3.y = list12;
                                        hifVar3.z = map3;
                                        hifVar3.A = linkedHashMap3;
                                        hifVar3.B = set9;
                                        hifVar3.C = set16;
                                        hifVar3.D = set15;
                                        hifVar3.E = set14;
                                        hifVar3.F = set13;
                                        hifVar3.G = linkedHashSet;
                                        hifVar3.H = z11;
                                        hifVar3.I = z9;
                                        hifVar3.L = 6;
                                        objN2 = gjfVar.l.n(rmg.u, hifVar3);
                                        if (objN2 != jc3Var2) {
                                            set17 = set13;
                                            z12 = z9;
                                            linkedHashSet2 = linkedHashSet;
                                            list14 = list13;
                                            set18 = set9;
                                            set19 = set14;
                                            list15 = list11;
                                            map4 = map3;
                                            emfVar4 = emfVar3;
                                            set20 = set15;
                                            list16 = list12;
                                            z13 = z11;
                                            linkedHashMap4 = linkedHashMap3;
                                            set21 = set16;
                                            Set setD3 = ql2.D1((Iterable) objN2);
                                            emf emfVar9 = emfVar4;
                                            wv0 wv0Var2 = wv0.v;
                                            gjfVar2 = gjfVar;
                                            iif iifVar2 = new iif(linkedHashMap4, list16, emfVar9, list14, gjfVar2, setD3, list15, set18, set19, set17, z12, map4, set21, set20, z13, linkedHashSet2, null);
                                            hifVar2 = hifVar3;
                                            r3 = 0;
                                            hifVar2.v = null;
                                            hifVar2.w = null;
                                            hifVar2.x = null;
                                            hifVar2.y = list16;
                                            hifVar2.z = null;
                                            hifVar2.A = linkedHashMap4;
                                            hifVar2.B = null;
                                            hifVar2.C = null;
                                            hifVar2.D = null;
                                            hifVar2.E = null;
                                            hifVar2.F = null;
                                            hifVar2.G = null;
                                            hifVar2.H = z13;
                                            hifVar2.I = z12;
                                            hifVar2.L = 7;
                                            objB = gjfVar2.c.b(wv0Var2, iifVar2, hifVar2);
                                            jc3Var = jc3Var2;
                                            if (objB == jc3Var) {
                                                return jc3Var;
                                            }
                                            List list28 = list16;
                                            obj3 = objB;
                                            linkedHashMap5 = linkedHashMap4;
                                            list17 = list28;
                                            if (((woi) obj3) == null) {
                                                return new whf();
                                            }
                                            hifVar2.v = r3;
                                            hifVar2.w = r3;
                                            hifVar2.x = r3;
                                            hifVar2.y = list17;
                                            hifVar2.z = r3;
                                            hifVar2.A = linkedHashMap5;
                                            hifVar2.B = r3;
                                            hifVar2.C = r3;
                                            hifVar2.D = r3;
                                            hifVar2.E = r3;
                                            hifVar2.F = r3;
                                            hifVar2.G = r3;
                                            hifVar2.H = z13;
                                            hifVar2.I = z12;
                                            hifVar2.L = 8;
                                            objI = gjfVar2.k.i(hifVar2);
                                            r4 = r3;
                                            if (objI == jc3Var) {
                                                return jc3Var;
                                            }
                                            ((Number) objI).intValue();
                                            list18 = (List) linkedHashMap5.get("plantowatch");
                                            if (list18 != null) {
                                                arrayList4 = new ArrayList();
                                                it5 = list18.iterator();
                                                while (it5.hasNext()) {
                                                    fdfVarF4 = ((cdf) it5.next()).f();
                                                    if (fdfVarF4 != null) {
                                                        ValueOf3 = r4;
                                                    } else {
                                                        ValueOf3 = r4;
                                                    }
                                                    if (ValueOf3 != 0) {
                                                        arrayList4.add(ValueOf3);
                                                    }
                                                }
                                                D1 = ql2.D1(arrayList4);
                                            } else {
                                                D1 = r4;
                                            }
                                            r2 = tp4.q;
                                            r8 = D1;
                                            if (D1 == 0) {
                                                r8 = r2;
                                            }
                                            list19 = (List) linkedHashMap5.get("hold");
                                            if (list19 != null) {
                                                arrayList3 = new ArrayList();
                                                it4 = list19.iterator();
                                                while (it4.hasNext()) {
                                                    fdfVarF3 = ((cdf) it4.next()).f();
                                                    if (fdfVarF3 != null) {
                                                        ValueOf2 = r4;
                                                    } else {
                                                        ValueOf2 = r4;
                                                    }
                                                    if (ValueOf2 != 0) {
                                                        arrayList3.add(ValueOf2);
                                                    }
                                                }
                                                D2 = ql2.D1(arrayList3);
                                            } else {
                                                D2 = r4;
                                            }
                                            if (D2 == 0) {
                                                D2 = r2;
                                            }
                                            list20 = (List) linkedHashMap5.get("dropped");
                                            if (list20 != null) {
                                                arrayList2 = new ArrayList();
                                                it3 = list20.iterator();
                                                while (it3.hasNext()) {
                                                    fdfVarF2 = ((cdf) it3.next()).f();
                                                    if (fdfVarF2 != null) {
                                                        ValueOf = r4;
                                                    } else {
                                                        ValueOf = r4;
                                                    }
                                                    if (ValueOf != 0) {
                                                        arrayList2.add(ValueOf);
                                                    }
                                                }
                                                D3 = ql2.D1(arrayList2);
                                            } else {
                                                D3 = r4;
                                            }
                                            if (D3 != 0) {
                                                r2 = D3;
                                            }
                                            return new whf(list17.size(), r8, D2, r2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var2;
            case 2:
                z6 = hifVar3.I;
                z5 = hifVar3.H;
                set2 = hifVar3.B;
                linkedHashMap = hifVar3.A;
                map = hifVar3.z;
                list6 = hifVar3.y;
                list7 = hifVar3.x;
                emfVar2 = hifVar3.w;
                list5 = hifVar3.v;
                d26.N(obj4);
                set3 = (Set) obj4;
                wh9 wh9Var8 = wh9.u;
                hifVar3.v = list5;
                hifVar3.w = emfVar2;
                hifVar3.x = list7;
                hifVar3.y = list6;
                hifVar3.z = map;
                hifVar3.A = linkedHashMap;
                hifVar3.B = set2;
                hifVar3.C = set3;
                hifVar3.H = z5;
                hifVar3.I = z6;
                hifVar3.L = 3;
                objE2 = q0bVar.e(de6.v, wh9Var8, hifVar3);
                if (objE2 != jc3Var2) {
                    list8 = list5;
                    emfVar3 = emfVar2;
                    list9 = list7;
                    list10 = list6;
                    map2 = map;
                    linkedHashMap2 = linkedHashMap;
                    set4 = set2;
                    set5 = set3;
                    obj4 = objE2;
                    set6 = (Set) obj4;
                    wh9 wh9Var9 = wh9.u;
                    hifVar3.v = list8;
                    hifVar3.w = emfVar3;
                    hifVar3.x = list9;
                    hifVar3.y = list10;
                    hifVar3.z = map2;
                    hifVar3.A = linkedHashMap2;
                    hifVar3.B = set4;
                    hifVar3.C = set5;
                    hifVar3.D = set6;
                    hifVar3.H = z5;
                    hifVar3.I = z6;
                    hifVar3.L = 4;
                    gjfVar = this;
                    z7 = z6;
                    objG = gjfVar.h.g(de6Var, wh9Var9, hifVar3);
                    if (objG != jc3Var2) {
                        set7 = set6;
                        set8 = set5;
                        obj = objG;
                        z8 = z7;
                        setD1 = ql2.D1((Iterable) obj);
                        hifVar3.v = list8;
                        hifVar3.w = emfVar3;
                        hifVar3.x = list9;
                        hifVar3.y = list10;
                        hifVar3.z = map2;
                        hifVar3.A = linkedHashMap2;
                        hifVar3.B = set4;
                        hifVar3.C = set8;
                        hifVar3.D = set7;
                        hifVar3.E = setD1;
                        hifVar3.H = z5;
                        hifVar3.I = z8;
                        hifVar3.L = 5;
                        z9 = z8;
                        z10 = z5;
                        objN = q0bVar.n(900000L, hifVar3);
                        if (objN != jc3Var2) {
                            Set set24 = set7;
                            obj2 = objN;
                            list11 = list8;
                            list12 = list10;
                            set9 = set4;
                            list13 = list9;
                            linkedHashMap3 = linkedHashMap2;
                            set10 = set24;
                            Map map8 = map2;
                            set11 = set8;
                            map3 = map8;
                            set12 = setD1;
                            z11 = z10;
                            set13 = (Set) obj2;
                            arrayList = new ArrayList();
                            it2 = list12.iterator();
                            while (true) {
                                set14 = set12;
                                if (!it2.hasNext()) {
                                    next = it2.next();
                                    if (((cdf) next).i() != null) {
                                        arrayList.add(next);
                                    }
                                    set12 = set14;
                                } else {
                                    linkedHashSet = new LinkedHashSet();
                                    set15 = set10;
                                    size = arrayList.size();
                                    set16 = set11;
                                    i = 0;
                                    while (i < size) {
                                        Object obj10 = arrayList.get(i);
                                        i++;
                                        fdfVarF = ((cdf) obj10).f();
                                        if (fdfVarF != null) {
                                            strValueOf = null;
                                        } else {
                                            strValueOf = null;
                                        }
                                        if (strValueOf != null) {
                                            linkedHashSet.add(strValueOf);
                                        }
                                        arrayList = arrayList;
                                    }
                                    hifVar3.v = list11;
                                    hifVar3.w = emfVar3;
                                    hifVar3.x = list13;
                                    hifVar3.y = list12;
                                    hifVar3.z = map3;
                                    hifVar3.A = linkedHashMap3;
                                    hifVar3.B = set9;
                                    hifVar3.C = set16;
                                    hifVar3.D = set15;
                                    hifVar3.E = set14;
                                    hifVar3.F = set13;
                                    hifVar3.G = linkedHashSet;
                                    hifVar3.H = z11;
                                    hifVar3.I = z9;
                                    hifVar3.L = 6;
                                    objN2 = gjfVar.l.n(rmg.u, hifVar3);
                                    if (objN2 != jc3Var2) {
                                        set17 = set13;
                                        z12 = z9;
                                        linkedHashSet2 = linkedHashSet;
                                        list14 = list13;
                                        set18 = set9;
                                        set19 = set14;
                                        list15 = list11;
                                        map4 = map3;
                                        emfVar4 = emfVar3;
                                        set20 = set15;
                                        list16 = list12;
                                        z13 = z11;
                                        linkedHashMap4 = linkedHashMap3;
                                        set21 = set16;
                                        Set setD4 = ql2.D1((Iterable) objN2);
                                        emf emfVar10 = emfVar4;
                                        wv0 wv0Var3 = wv0.v;
                                        gjfVar2 = gjfVar;
                                        iif iifVar3 = new iif(linkedHashMap4, list16, emfVar10, list14, gjfVar2, setD4, list15, set18, set19, set17, z12, map4, set21, set20, z13, linkedHashSet2, null);
                                        hifVar2 = hifVar3;
                                        r3 = 0;
                                        hifVar2.v = null;
                                        hifVar2.w = null;
                                        hifVar2.x = null;
                                        hifVar2.y = list16;
                                        hifVar2.z = null;
                                        hifVar2.A = linkedHashMap4;
                                        hifVar2.B = null;
                                        hifVar2.C = null;
                                        hifVar2.D = null;
                                        hifVar2.E = null;
                                        hifVar2.F = null;
                                        hifVar2.G = null;
                                        hifVar2.H = z13;
                                        hifVar2.I = z12;
                                        hifVar2.L = 7;
                                        objB = gjfVar2.c.b(wv0Var3, iifVar3, hifVar2);
                                        jc3Var = jc3Var2;
                                        if (objB == jc3Var) {
                                            return jc3Var;
                                        }
                                        List list29 = list16;
                                        obj3 = objB;
                                        linkedHashMap5 = linkedHashMap4;
                                        list17 = list29;
                                        if (((woi) obj3) == null) {
                                            return new whf();
                                        }
                                        hifVar2.v = r3;
                                        hifVar2.w = r3;
                                        hifVar2.x = r3;
                                        hifVar2.y = list17;
                                        hifVar2.z = r3;
                                        hifVar2.A = linkedHashMap5;
                                        hifVar2.B = r3;
                                        hifVar2.C = r3;
                                        hifVar2.D = r3;
                                        hifVar2.E = r3;
                                        hifVar2.F = r3;
                                        hifVar2.G = r3;
                                        hifVar2.H = z13;
                                        hifVar2.I = z12;
                                        hifVar2.L = 8;
                                        objI = gjfVar2.k.i(hifVar2);
                                        r4 = r3;
                                        if (objI == jc3Var) {
                                            return jc3Var;
                                        }
                                        ((Number) objI).intValue();
                                        list18 = (List) linkedHashMap5.get("plantowatch");
                                        if (list18 != null) {
                                            arrayList4 = new ArrayList();
                                            it5 = list18.iterator();
                                            while (it5.hasNext()) {
                                                fdfVarF4 = ((cdf) it5.next()).f();
                                                if (fdfVarF4 != null) {
                                                    ValueOf3 = r4;
                                                } else {
                                                    ValueOf3 = r4;
                                                }
                                                if (ValueOf3 != 0) {
                                                    arrayList4.add(ValueOf3);
                                                }
                                            }
                                            D1 = ql2.D1(arrayList4);
                                        } else {
                                            D1 = r4;
                                        }
                                        r2 = tp4.q;
                                        r8 = D1;
                                        if (D1 == 0) {
                                            r8 = r2;
                                        }
                                        list19 = (List) linkedHashMap5.get("hold");
                                        if (list19 != null) {
                                            arrayList3 = new ArrayList();
                                            it4 = list19.iterator();
                                            while (it4.hasNext()) {
                                                fdfVarF3 = ((cdf) it4.next()).f();
                                                if (fdfVarF3 != null) {
                                                    ValueOf2 = r4;
                                                } else {
                                                    ValueOf2 = r4;
                                                }
                                                if (ValueOf2 != 0) {
                                                    arrayList3.add(ValueOf2);
                                                }
                                            }
                                            D2 = ql2.D1(arrayList3);
                                        } else {
                                            D2 = r4;
                                        }
                                        if (D2 == 0) {
                                            D2 = r2;
                                        }
                                        list20 = (List) linkedHashMap5.get("dropped");
                                        if (list20 != null) {
                                            arrayList2 = new ArrayList();
                                            it3 = list20.iterator();
                                            while (it3.hasNext()) {
                                                fdfVarF2 = ((cdf) it3.next()).f();
                                                if (fdfVarF2 != null) {
                                                    ValueOf = r4;
                                                } else {
                                                    ValueOf = r4;
                                                }
                                                if (ValueOf != 0) {
                                                    arrayList2.add(ValueOf);
                                                }
                                            }
                                            D3 = ql2.D1(arrayList2);
                                        } else {
                                            D3 = r4;
                                        }
                                        if (D3 != 0) {
                                            r2 = D3;
                                        }
                                        return new whf(list17.size(), r8, D2, r2);
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var2;
            case 3:
                z6 = hifVar3.I;
                z5 = hifVar3.H;
                set5 = hifVar3.C;
                set4 = hifVar3.B;
                linkedHashMap2 = hifVar3.A;
                map2 = hifVar3.z;
                list10 = hifVar3.y;
                list9 = hifVar3.x;
                emfVar3 = hifVar3.w;
                list8 = hifVar3.v;
                d26.N(obj4);
                set6 = (Set) obj4;
                wh9 wh9Var10 = wh9.u;
                hifVar3.v = list8;
                hifVar3.w = emfVar3;
                hifVar3.x = list9;
                hifVar3.y = list10;
                hifVar3.z = map2;
                hifVar3.A = linkedHashMap2;
                hifVar3.B = set4;
                hifVar3.C = set5;
                hifVar3.D = set6;
                hifVar3.H = z5;
                hifVar3.I = z6;
                hifVar3.L = 4;
                gjfVar = this;
                z7 = z6;
                objG = gjfVar.h.g(de6Var, wh9Var10, hifVar3);
                if (objG != jc3Var2) {
                    set7 = set6;
                    set8 = set5;
                    obj = objG;
                    z8 = z7;
                    setD1 = ql2.D1((Iterable) obj);
                    hifVar3.v = list8;
                    hifVar3.w = emfVar3;
                    hifVar3.x = list9;
                    hifVar3.y = list10;
                    hifVar3.z = map2;
                    hifVar3.A = linkedHashMap2;
                    hifVar3.B = set4;
                    hifVar3.C = set8;
                    hifVar3.D = set7;
                    hifVar3.E = setD1;
                    hifVar3.H = z5;
                    hifVar3.I = z8;
                    hifVar3.L = 5;
                    z9 = z8;
                    z10 = z5;
                    objN = q0bVar.n(900000L, hifVar3);
                    if (objN != jc3Var2) {
                        Set set25 = set7;
                        obj2 = objN;
                        list11 = list8;
                        list12 = list10;
                        set9 = set4;
                        list13 = list9;
                        linkedHashMap3 = linkedHashMap2;
                        set10 = set25;
                        Map map9 = map2;
                        set11 = set8;
                        map3 = map9;
                        set12 = setD1;
                        z11 = z10;
                        set13 = (Set) obj2;
                        arrayList = new ArrayList();
                        it2 = list12.iterator();
                        while (true) {
                            set14 = set12;
                            if (!it2.hasNext()) {
                                next = it2.next();
                                if (((cdf) next).i() != null) {
                                    arrayList.add(next);
                                }
                                set12 = set14;
                            } else {
                                linkedHashSet = new LinkedHashSet();
                                set15 = set10;
                                size = arrayList.size();
                                set16 = set11;
                                i = 0;
                                while (i < size) {
                                    Object obj11 = arrayList.get(i);
                                    i++;
                                    fdfVarF = ((cdf) obj11).f();
                                    if (fdfVarF != null) {
                                        strValueOf = null;
                                    } else {
                                        strValueOf = null;
                                    }
                                    if (strValueOf != null) {
                                        linkedHashSet.add(strValueOf);
                                    }
                                    arrayList = arrayList;
                                }
                                hifVar3.v = list11;
                                hifVar3.w = emfVar3;
                                hifVar3.x = list13;
                                hifVar3.y = list12;
                                hifVar3.z = map3;
                                hifVar3.A = linkedHashMap3;
                                hifVar3.B = set9;
                                hifVar3.C = set16;
                                hifVar3.D = set15;
                                hifVar3.E = set14;
                                hifVar3.F = set13;
                                hifVar3.G = linkedHashSet;
                                hifVar3.H = z11;
                                hifVar3.I = z9;
                                hifVar3.L = 6;
                                objN2 = gjfVar.l.n(rmg.u, hifVar3);
                                if (objN2 != jc3Var2) {
                                    set17 = set13;
                                    z12 = z9;
                                    linkedHashSet2 = linkedHashSet;
                                    list14 = list13;
                                    set18 = set9;
                                    set19 = set14;
                                    list15 = list11;
                                    map4 = map3;
                                    emfVar4 = emfVar3;
                                    set20 = set15;
                                    list16 = list12;
                                    z13 = z11;
                                    linkedHashMap4 = linkedHashMap3;
                                    set21 = set16;
                                    Set setD5 = ql2.D1((Iterable) objN2);
                                    emf emfVar11 = emfVar4;
                                    wv0 wv0Var4 = wv0.v;
                                    gjfVar2 = gjfVar;
                                    iif iifVar4 = new iif(linkedHashMap4, list16, emfVar11, list14, gjfVar2, setD5, list15, set18, set19, set17, z12, map4, set21, set20, z13, linkedHashSet2, null);
                                    hifVar2 = hifVar3;
                                    r3 = 0;
                                    hifVar2.v = null;
                                    hifVar2.w = null;
                                    hifVar2.x = null;
                                    hifVar2.y = list16;
                                    hifVar2.z = null;
                                    hifVar2.A = linkedHashMap4;
                                    hifVar2.B = null;
                                    hifVar2.C = null;
                                    hifVar2.D = null;
                                    hifVar2.E = null;
                                    hifVar2.F = null;
                                    hifVar2.G = null;
                                    hifVar2.H = z13;
                                    hifVar2.I = z12;
                                    hifVar2.L = 7;
                                    objB = gjfVar2.c.b(wv0Var4, iifVar4, hifVar2);
                                    jc3Var = jc3Var2;
                                    if (objB == jc3Var) {
                                        return jc3Var;
                                    }
                                    List list210 = list16;
                                    obj3 = objB;
                                    linkedHashMap5 = linkedHashMap4;
                                    list17 = list210;
                                    if (((woi) obj3) == null) {
                                        return new whf();
                                    }
                                    hifVar2.v = r3;
                                    hifVar2.w = r3;
                                    hifVar2.x = r3;
                                    hifVar2.y = list17;
                                    hifVar2.z = r3;
                                    hifVar2.A = linkedHashMap5;
                                    hifVar2.B = r3;
                                    hifVar2.C = r3;
                                    hifVar2.D = r3;
                                    hifVar2.E = r3;
                                    hifVar2.F = r3;
                                    hifVar2.G = r3;
                                    hifVar2.H = z13;
                                    hifVar2.I = z12;
                                    hifVar2.L = 8;
                                    objI = gjfVar2.k.i(hifVar2);
                                    r4 = r3;
                                    if (objI == jc3Var) {
                                        return jc3Var;
                                    }
                                    ((Number) objI).intValue();
                                    list18 = (List) linkedHashMap5.get("plantowatch");
                                    if (list18 != null) {
                                        arrayList4 = new ArrayList();
                                        it5 = list18.iterator();
                                        while (it5.hasNext()) {
                                            fdfVarF4 = ((cdf) it5.next()).f();
                                            if (fdfVarF4 != null) {
                                                ValueOf3 = r4;
                                            } else {
                                                ValueOf3 = r4;
                                            }
                                            if (ValueOf3 != 0) {
                                                arrayList4.add(ValueOf3);
                                            }
                                        }
                                        D1 = ql2.D1(arrayList4);
                                    } else {
                                        D1 = r4;
                                    }
                                    r2 = tp4.q;
                                    r8 = D1;
                                    if (D1 == 0) {
                                        r8 = r2;
                                    }
                                    list19 = (List) linkedHashMap5.get("hold");
                                    if (list19 != null) {
                                        arrayList3 = new ArrayList();
                                        it4 = list19.iterator();
                                        while (it4.hasNext()) {
                                            fdfVarF3 = ((cdf) it4.next()).f();
                                            if (fdfVarF3 != null) {
                                                ValueOf2 = r4;
                                            } else {
                                                ValueOf2 = r4;
                                            }
                                            if (ValueOf2 != 0) {
                                                arrayList3.add(ValueOf2);
                                            }
                                        }
                                        D2 = ql2.D1(arrayList3);
                                    } else {
                                        D2 = r4;
                                    }
                                    if (D2 == 0) {
                                        D2 = r2;
                                    }
                                    list20 = (List) linkedHashMap5.get("dropped");
                                    if (list20 != null) {
                                        arrayList2 = new ArrayList();
                                        it3 = list20.iterator();
                                        while (it3.hasNext()) {
                                            fdfVarF2 = ((cdf) it3.next()).f();
                                            if (fdfVarF2 != null) {
                                                ValueOf = r4;
                                            } else {
                                                ValueOf = r4;
                                            }
                                            if (ValueOf != 0) {
                                                arrayList2.add(ValueOf);
                                            }
                                        }
                                        D3 = ql2.D1(arrayList2);
                                    } else {
                                        D3 = r4;
                                    }
                                    if (D3 != 0) {
                                        r2 = D3;
                                    }
                                    return new whf(list17.size(), r8, D2, r2);
                                }
                            }
                        }
                    }
                }
                return jc3Var2;
            case 4:
                z8 = hifVar3.I;
                z5 = hifVar3.H;
                Set set26 = hifVar3.D;
                set8 = hifVar3.C;
                set4 = hifVar3.B;
                linkedHashMap2 = hifVar3.A;
                map2 = hifVar3.z;
                list10 = hifVar3.y;
                list9 = hifVar3.x;
                emfVar3 = hifVar3.w;
                list8 = hifVar3.v;
                d26.N(obj4);
                obj = obj4;
                gjfVar = gjfVar2;
                set7 = set26;
                setD1 = ql2.D1((Iterable) obj);
                hifVar3.v = list8;
                hifVar3.w = emfVar3;
                hifVar3.x = list9;
                hifVar3.y = list10;
                hifVar3.z = map2;
                hifVar3.A = linkedHashMap2;
                hifVar3.B = set4;
                hifVar3.C = set8;
                hifVar3.D = set7;
                hifVar3.E = setD1;
                hifVar3.H = z5;
                hifVar3.I = z8;
                hifVar3.L = 5;
                z9 = z8;
                z10 = z5;
                objN = q0bVar.n(900000L, hifVar3);
                if (objN != jc3Var2) {
                    Set set27 = set7;
                    obj2 = objN;
                    list11 = list8;
                    list12 = list10;
                    set9 = set4;
                    list13 = list9;
                    linkedHashMap3 = linkedHashMap2;
                    set10 = set27;
                    Map map10 = map2;
                    set11 = set8;
                    map3 = map10;
                    set12 = setD1;
                    z11 = z10;
                    set13 = (Set) obj2;
                    arrayList = new ArrayList();
                    it2 = list12.iterator();
                    while (true) {
                        set14 = set12;
                        if (!it2.hasNext()) {
                            next = it2.next();
                            if (((cdf) next).i() != null) {
                                arrayList.add(next);
                            }
                            set12 = set14;
                        } else {
                            linkedHashSet = new LinkedHashSet();
                            set15 = set10;
                            size = arrayList.size();
                            set16 = set11;
                            i = 0;
                            while (i < size) {
                                Object obj12 = arrayList.get(i);
                                i++;
                                fdfVarF = ((cdf) obj12).f();
                                if (fdfVarF != null) {
                                    strValueOf = null;
                                } else {
                                    strValueOf = null;
                                }
                                if (strValueOf != null) {
                                    linkedHashSet.add(strValueOf);
                                }
                                arrayList = arrayList;
                            }
                            hifVar3.v = list11;
                            hifVar3.w = emfVar3;
                            hifVar3.x = list13;
                            hifVar3.y = list12;
                            hifVar3.z = map3;
                            hifVar3.A = linkedHashMap3;
                            hifVar3.B = set9;
                            hifVar3.C = set16;
                            hifVar3.D = set15;
                            hifVar3.E = set14;
                            hifVar3.F = set13;
                            hifVar3.G = linkedHashSet;
                            hifVar3.H = z11;
                            hifVar3.I = z9;
                            hifVar3.L = 6;
                            objN2 = gjfVar.l.n(rmg.u, hifVar3);
                            if (objN2 != jc3Var2) {
                                set17 = set13;
                                z12 = z9;
                                linkedHashSet2 = linkedHashSet;
                                list14 = list13;
                                set18 = set9;
                                set19 = set14;
                                list15 = list11;
                                map4 = map3;
                                emfVar4 = emfVar3;
                                set20 = set15;
                                list16 = list12;
                                z13 = z11;
                                linkedHashMap4 = linkedHashMap3;
                                set21 = set16;
                                Set setD6 = ql2.D1((Iterable) objN2);
                                emf emfVar12 = emfVar4;
                                wv0 wv0Var5 = wv0.v;
                                gjfVar2 = gjfVar;
                                iif iifVar5 = new iif(linkedHashMap4, list16, emfVar12, list14, gjfVar2, setD6, list15, set18, set19, set17, z12, map4, set21, set20, z13, linkedHashSet2, null);
                                hifVar2 = hifVar3;
                                r3 = 0;
                                hifVar2.v = null;
                                hifVar2.w = null;
                                hifVar2.x = null;
                                hifVar2.y = list16;
                                hifVar2.z = null;
                                hifVar2.A = linkedHashMap4;
                                hifVar2.B = null;
                                hifVar2.C = null;
                                hifVar2.D = null;
                                hifVar2.E = null;
                                hifVar2.F = null;
                                hifVar2.G = null;
                                hifVar2.H = z13;
                                hifVar2.I = z12;
                                hifVar2.L = 7;
                                objB = gjfVar2.c.b(wv0Var5, iifVar5, hifVar2);
                                jc3Var = jc3Var2;
                                if (objB == jc3Var) {
                                    return jc3Var;
                                }
                                List list211 = list16;
                                obj3 = objB;
                                linkedHashMap5 = linkedHashMap4;
                                list17 = list211;
                                if (((woi) obj3) == null) {
                                    return new whf();
                                }
                                hifVar2.v = r3;
                                hifVar2.w = r3;
                                hifVar2.x = r3;
                                hifVar2.y = list17;
                                hifVar2.z = r3;
                                hifVar2.A = linkedHashMap5;
                                hifVar2.B = r3;
                                hifVar2.C = r3;
                                hifVar2.D = r3;
                                hifVar2.E = r3;
                                hifVar2.F = r3;
                                hifVar2.G = r3;
                                hifVar2.H = z13;
                                hifVar2.I = z12;
                                hifVar2.L = 8;
                                objI = gjfVar2.k.i(hifVar2);
                                r4 = r3;
                                if (objI == jc3Var) {
                                    return jc3Var;
                                }
                                ((Number) objI).intValue();
                                list18 = (List) linkedHashMap5.get("plantowatch");
                                if (list18 != null) {
                                    arrayList4 = new ArrayList();
                                    it5 = list18.iterator();
                                    while (it5.hasNext()) {
                                        fdfVarF4 = ((cdf) it5.next()).f();
                                        if (fdfVarF4 != null) {
                                            ValueOf3 = r4;
                                        } else {
                                            ValueOf3 = r4;
                                        }
                                        if (ValueOf3 != 0) {
                                            arrayList4.add(ValueOf3);
                                        }
                                    }
                                    D1 = ql2.D1(arrayList4);
                                } else {
                                    D1 = r4;
                                }
                                r2 = tp4.q;
                                r8 = D1;
                                if (D1 == 0) {
                                    r8 = r2;
                                }
                                list19 = (List) linkedHashMap5.get("hold");
                                if (list19 != null) {
                                    arrayList3 = new ArrayList();
                                    it4 = list19.iterator();
                                    while (it4.hasNext()) {
                                        fdfVarF3 = ((cdf) it4.next()).f();
                                        if (fdfVarF3 != null) {
                                            ValueOf2 = r4;
                                        } else {
                                            ValueOf2 = r4;
                                        }
                                        if (ValueOf2 != 0) {
                                            arrayList3.add(ValueOf2);
                                        }
                                    }
                                    D2 = ql2.D1(arrayList3);
                                } else {
                                    D2 = r4;
                                }
                                if (D2 == 0) {
                                    D2 = r2;
                                }
                                list20 = (List) linkedHashMap5.get("dropped");
                                if (list20 != null) {
                                    arrayList2 = new ArrayList();
                                    it3 = list20.iterator();
                                    while (it3.hasNext()) {
                                        fdfVarF2 = ((cdf) it3.next()).f();
                                        if (fdfVarF2 != null) {
                                            ValueOf = r4;
                                        } else {
                                            ValueOf = r4;
                                        }
                                        if (ValueOf != 0) {
                                            arrayList2.add(ValueOf);
                                        }
                                    }
                                    D3 = ql2.D1(arrayList2);
                                } else {
                                    D3 = r4;
                                }
                                if (D3 != 0) {
                                    r2 = D3;
                                }
                                return new whf(list17.size(), r8, D2, r2);
                            }
                        }
                    }
                }
                return jc3Var2;
            case 5:
                boolean z16 = hifVar3.I;
                z11 = hifVar3.H;
                Set set28 = hifVar3.E;
                Set set29 = hifVar3.D;
                Set set30 = hifVar3.C;
                Set set31 = hifVar3.B;
                LinkedHashMap linkedHashMap9 = hifVar3.A;
                Map map11 = hifVar3.z;
                List list30 = hifVar3.y;
                List list31 = hifVar3.x;
                emfVar3 = hifVar3.w;
                List list32 = hifVar3.v;
                d26.N(obj4);
                z9 = z16;
                list11 = list32;
                list12 = list30;
                set9 = set31;
                list13 = list31;
                linkedHashMap3 = linkedHashMap9;
                set10 = set29;
                map3 = map11;
                set11 = set30;
                set12 = set28;
                obj2 = obj4;
                gjfVar = gjfVar2;
                set13 = (Set) obj2;
                arrayList = new ArrayList();
                it2 = list12.iterator();
                while (true) {
                    set14 = set12;
                    if (!it2.hasNext()) {
                        linkedHashSet = new LinkedHashSet();
                        set15 = set10;
                        size = arrayList.size();
                        set16 = set11;
                        i = 0;
                        while (i < size) {
                            Object obj13 = arrayList.get(i);
                            i++;
                            fdfVarF = ((cdf) obj13).f();
                            if (fdfVarF != null) {
                                strValueOf = null;
                            } else {
                                strValueOf = null;
                            }
                            if (strValueOf != null) {
                                linkedHashSet.add(strValueOf);
                            }
                            arrayList = arrayList;
                        }
                        hifVar3.v = list11;
                        hifVar3.w = emfVar3;
                        hifVar3.x = list13;
                        hifVar3.y = list12;
                        hifVar3.z = map3;
                        hifVar3.A = linkedHashMap3;
                        hifVar3.B = set9;
                        hifVar3.C = set16;
                        hifVar3.D = set15;
                        hifVar3.E = set14;
                        hifVar3.F = set13;
                        hifVar3.G = linkedHashSet;
                        hifVar3.H = z11;
                        hifVar3.I = z9;
                        hifVar3.L = 6;
                        objN2 = gjfVar.l.n(rmg.u, hifVar3);
                        if (objN2 != jc3Var2) {
                            set17 = set13;
                            z12 = z9;
                            linkedHashSet2 = linkedHashSet;
                            list14 = list13;
                            set18 = set9;
                            set19 = set14;
                            list15 = list11;
                            map4 = map3;
                            emfVar4 = emfVar3;
                            set20 = set15;
                            list16 = list12;
                            z13 = z11;
                            linkedHashMap4 = linkedHashMap3;
                            set21 = set16;
                            Set setD7 = ql2.D1((Iterable) objN2);
                            emf emfVar13 = emfVar4;
                            wv0 wv0Var6 = wv0.v;
                            gjfVar2 = gjfVar;
                            iif iifVar6 = new iif(linkedHashMap4, list16, emfVar13, list14, gjfVar2, setD7, list15, set18, set19, set17, z12, map4, set21, set20, z13, linkedHashSet2, null);
                            hifVar2 = hifVar3;
                            r3 = 0;
                            hifVar2.v = null;
                            hifVar2.w = null;
                            hifVar2.x = null;
                            hifVar2.y = list16;
                            hifVar2.z = null;
                            hifVar2.A = linkedHashMap4;
                            hifVar2.B = null;
                            hifVar2.C = null;
                            hifVar2.D = null;
                            hifVar2.E = null;
                            hifVar2.F = null;
                            hifVar2.G = null;
                            hifVar2.H = z13;
                            hifVar2.I = z12;
                            hifVar2.L = 7;
                            objB = gjfVar2.c.b(wv0Var6, iifVar6, hifVar2);
                            jc3Var = jc3Var2;
                            if (objB == jc3Var) {
                                return jc3Var;
                            }
                            List list212 = list16;
                            obj3 = objB;
                            linkedHashMap5 = linkedHashMap4;
                            list17 = list212;
                            if (((woi) obj3) == null) {
                                return new whf();
                            }
                            hifVar2.v = r3;
                            hifVar2.w = r3;
                            hifVar2.x = r3;
                            hifVar2.y = list17;
                            hifVar2.z = r3;
                            hifVar2.A = linkedHashMap5;
                            hifVar2.B = r3;
                            hifVar2.C = r3;
                            hifVar2.D = r3;
                            hifVar2.E = r3;
                            hifVar2.F = r3;
                            hifVar2.G = r3;
                            hifVar2.H = z13;
                            hifVar2.I = z12;
                            hifVar2.L = 8;
                            objI = gjfVar2.k.i(hifVar2);
                            r4 = r3;
                            if (objI == jc3Var) {
                                return jc3Var;
                            }
                            ((Number) objI).intValue();
                            list18 = (List) linkedHashMap5.get("plantowatch");
                            if (list18 != null) {
                                arrayList4 = new ArrayList();
                                it5 = list18.iterator();
                                while (it5.hasNext()) {
                                    fdfVarF4 = ((cdf) it5.next()).f();
                                    if (fdfVarF4 != null) {
                                        ValueOf3 = r4;
                                    } else {
                                        ValueOf3 = r4;
                                    }
                                    if (ValueOf3 != 0) {
                                        arrayList4.add(ValueOf3);
                                    }
                                }
                                D1 = ql2.D1(arrayList4);
                            } else {
                                D1 = r4;
                            }
                            r2 = tp4.q;
                            r8 = D1;
                            if (D1 == 0) {
                                r8 = r2;
                            }
                            list19 = (List) linkedHashMap5.get("hold");
                            if (list19 != null) {
                                arrayList3 = new ArrayList();
                                it4 = list19.iterator();
                                while (it4.hasNext()) {
                                    fdfVarF3 = ((cdf) it4.next()).f();
                                    if (fdfVarF3 != null) {
                                        ValueOf2 = r4;
                                    } else {
                                        ValueOf2 = r4;
                                    }
                                    if (ValueOf2 != 0) {
                                        arrayList3.add(ValueOf2);
                                    }
                                }
                                D2 = ql2.D1(arrayList3);
                            } else {
                                D2 = r4;
                            }
                            if (D2 == 0) {
                                D2 = r2;
                            }
                            list20 = (List) linkedHashMap5.get("dropped");
                            if (list20 != null) {
                                arrayList2 = new ArrayList();
                                it3 = list20.iterator();
                                while (it3.hasNext()) {
                                    fdfVarF2 = ((cdf) it3.next()).f();
                                    if (fdfVarF2 != null) {
                                        ValueOf = r4;
                                    } else {
                                        ValueOf = r4;
                                    }
                                    if (ValueOf != 0) {
                                        arrayList2.add(ValueOf);
                                    }
                                }
                                D3 = ql2.D1(arrayList2);
                            } else {
                                D3 = r4;
                            }
                            if (D3 != 0) {
                                r2 = D3;
                            }
                            return new whf(list17.size(), r8, D2, r2);
                        }
                        return jc3Var2;
                    }
                    next = it2.next();
                    if (((cdf) next).i() != null) {
                        arrayList.add(next);
                    }
                    set12 = set14;
                }
                break;
            case 6:
                boolean z17 = hifVar3.I;
                boolean z18 = hifVar3.H;
                LinkedHashSet linkedHashSet3 = hifVar3.G;
                Set set32 = hifVar3.F;
                Set set33 = hifVar3.E;
                Set set34 = hifVar3.D;
                Set set35 = hifVar3.C;
                Set set36 = hifVar3.B;
                LinkedHashMap linkedHashMap10 = hifVar3.A;
                Map map12 = hifVar3.z;
                List list33 = hifVar3.y;
                List list34 = hifVar3.x;
                emf emfVar14 = hifVar3.w;
                List list35 = hifVar3.v;
                d26.N(obj4);
                list15 = list35;
                emfVar4 = emfVar14;
                set19 = set33;
                z13 = z18;
                linkedHashMap4 = linkedHashMap10;
                set21 = set35;
                z12 = z17;
                linkedHashSet2 = linkedHashSet3;
                list14 = list34;
                set18 = set36;
                map4 = map12;
                set20 = set34;
                set17 = set32;
                list16 = list33;
                objN2 = obj4;
                gjfVar = gjfVar2;
                Set setD8 = ql2.D1((Iterable) objN2);
                emf emfVar15 = emfVar4;
                wv0 wv0Var7 = wv0.v;
                gjfVar2 = gjfVar;
                iif iifVar7 = new iif(linkedHashMap4, list16, emfVar15, list14, gjfVar2, setD8, list15, set18, set19, set17, z12, map4, set21, set20, z13, linkedHashSet2, null);
                hifVar2 = hifVar3;
                r3 = 0;
                hifVar2.v = null;
                hifVar2.w = null;
                hifVar2.x = null;
                hifVar2.y = list16;
                hifVar2.z = null;
                hifVar2.A = linkedHashMap4;
                hifVar2.B = null;
                hifVar2.C = null;
                hifVar2.D = null;
                hifVar2.E = null;
                hifVar2.F = null;
                hifVar2.G = null;
                hifVar2.H = z13;
                hifVar2.I = z12;
                hifVar2.L = 7;
                objB = gjfVar2.c.b(wv0Var7, iifVar7, hifVar2);
                jc3Var = jc3Var2;
                if (objB == jc3Var) {
                    return jc3Var;
                }
                List list213 = list16;
                obj3 = objB;
                linkedHashMap5 = linkedHashMap4;
                list17 = list213;
                if (((woi) obj3) == null) {
                    return new whf();
                }
                hifVar2.v = r3;
                hifVar2.w = r3;
                hifVar2.x = r3;
                hifVar2.y = list17;
                hifVar2.z = r3;
                hifVar2.A = linkedHashMap5;
                hifVar2.B = r3;
                hifVar2.C = r3;
                hifVar2.D = r3;
                hifVar2.E = r3;
                hifVar2.F = r3;
                hifVar2.G = r3;
                hifVar2.H = z13;
                hifVar2.I = z12;
                hifVar2.L = 8;
                objI = gjfVar2.k.i(hifVar2);
                r4 = r3;
                if (objI == jc3Var) {
                    return jc3Var;
                }
                ((Number) objI).intValue();
                list18 = (List) linkedHashMap5.get("plantowatch");
                if (list18 != null) {
                    arrayList4 = new ArrayList();
                    it5 = list18.iterator();
                    while (it5.hasNext()) {
                        fdfVarF4 = ((cdf) it5.next()).f();
                        if (fdfVarF4 != null) {
                            ValueOf3 = r4;
                        } else {
                            ValueOf3 = r4;
                        }
                        if (ValueOf3 != 0) {
                            arrayList4.add(ValueOf3);
                        }
                    }
                    D1 = ql2.D1(arrayList4);
                } else {
                    D1 = r4;
                }
                r2 = tp4.q;
                r8 = D1;
                if (D1 == 0) {
                    r8 = r2;
                }
                list19 = (List) linkedHashMap5.get("hold");
                if (list19 != null) {
                    arrayList3 = new ArrayList();
                    it4 = list19.iterator();
                    while (it4.hasNext()) {
                        fdfVarF3 = ((cdf) it4.next()).f();
                        if (fdfVarF3 != null) {
                            ValueOf2 = r4;
                        } else {
                            ValueOf2 = r4;
                        }
                        if (ValueOf2 != 0) {
                            arrayList3.add(ValueOf2);
                        }
                    }
                    D2 = ql2.D1(arrayList3);
                } else {
                    D2 = r4;
                }
                if (D2 == 0) {
                    D2 = r2;
                }
                list20 = (List) linkedHashMap5.get("dropped");
                if (list20 != null) {
                    arrayList2 = new ArrayList();
                    it3 = list20.iterator();
                    while (it3.hasNext()) {
                        fdfVarF2 = ((cdf) it3.next()).f();
                        if (fdfVarF2 != null) {
                            ValueOf = r4;
                        } else {
                            ValueOf = r4;
                        }
                        if (ValueOf != 0) {
                            arrayList2.add(ValueOf);
                        }
                    }
                    D3 = ql2.D1(arrayList2);
                } else {
                    D3 = r4;
                }
                if (D3 != 0) {
                    r2 = D3;
                }
                return new whf(list17.size(), r8, D2, r2);
            case 7:
                boolean z19 = hifVar3.I;
                boolean z20 = hifVar3.H;
                Set set37 = hifVar3.F;
                Set set38 = hifVar3.E;
                Set set39 = hifVar3.D;
                Set set40 = hifVar3.C;
                Set set41 = hifVar3.B;
                LinkedHashMap linkedHashMap11 = hifVar3.A;
                List list36 = hifVar3.y;
                d26.N(obj4);
                z12 = z19;
                z13 = z20;
                linkedHashMap5 = linkedHashMap11;
                list17 = list36;
                jc3Var = jc3Var2;
                hifVar2 = hifVar3;
                obj3 = obj4;
                r3 = 0;
                if (((woi) obj3) == null) {
                    return new whf();
                }
                hifVar2.v = r3;
                hifVar2.w = r3;
                hifVar2.x = r3;
                hifVar2.y = list17;
                hifVar2.z = r3;
                hifVar2.A = linkedHashMap5;
                hifVar2.B = r3;
                hifVar2.C = r3;
                hifVar2.D = r3;
                hifVar2.E = r3;
                hifVar2.F = r3;
                hifVar2.G = r3;
                hifVar2.H = z13;
                hifVar2.I = z12;
                hifVar2.L = 8;
                objI = gjfVar2.k.i(hifVar2);
                r4 = r3;
                if (objI == jc3Var) {
                    return jc3Var;
                }
                ((Number) objI).intValue();
                list18 = (List) linkedHashMap5.get("plantowatch");
                if (list18 != null) {
                    arrayList4 = new ArrayList();
                    it5 = list18.iterator();
                    while (it5.hasNext()) {
                        fdfVarF4 = ((cdf) it5.next()).f();
                        if (fdfVarF4 != null) {
                            ValueOf3 = r4;
                        } else {
                            ValueOf3 = r4;
                        }
                        if (ValueOf3 != 0) {
                            arrayList4.add(ValueOf3);
                        }
                    }
                    D1 = ql2.D1(arrayList4);
                } else {
                    D1 = r4;
                }
                r2 = tp4.q;
                r8 = D1;
                if (D1 == 0) {
                    r8 = r2;
                }
                list19 = (List) linkedHashMap5.get("hold");
                if (list19 != null) {
                    arrayList3 = new ArrayList();
                    it4 = list19.iterator();
                    while (it4.hasNext()) {
                        fdfVarF3 = ((cdf) it4.next()).f();
                        if (fdfVarF3 != null) {
                            ValueOf2 = r4;
                        } else {
                            ValueOf2 = r4;
                        }
                        if (ValueOf2 != 0) {
                            arrayList3.add(ValueOf2);
                        }
                    }
                    D2 = ql2.D1(arrayList3);
                } else {
                    D2 = r4;
                }
                if (D2 == 0) {
                    D2 = r2;
                }
                list20 = (List) linkedHashMap5.get("dropped");
                if (list20 != null) {
                    arrayList2 = new ArrayList();
                    it3 = list20.iterator();
                    while (it3.hasNext()) {
                        fdfVarF2 = ((cdf) it3.next()).f();
                        if (fdfVarF2 != null) {
                            ValueOf = r4;
                        } else {
                            ValueOf = r4;
                        }
                        if (ValueOf != 0) {
                            arrayList2.add(ValueOf);
                        }
                    }
                    D3 = ql2.D1(arrayList2);
                } else {
                    D3 = r4;
                }
                if (D3 != 0) {
                    r2 = D3;
                }
                return new whf(list17.size(), r8, D2, r2);
            case 8:
                Set set42 = hifVar3.F;
                Set set43 = hifVar3.E;
                Set set44 = hifVar3.D;
                Set set45 = hifVar3.C;
                Set set46 = hifVar3.B;
                linkedHashMap5 = hifVar3.A;
                list17 = hifVar3.y;
                d26.N(obj4);
                objI = obj4;
                r4 = 0;
                ((Number) objI).intValue();
                list18 = (List) linkedHashMap5.get("plantowatch");
                if (list18 != null) {
                    arrayList4 = new ArrayList();
                    it5 = list18.iterator();
                    while (it5.hasNext()) {
                        fdfVarF4 = ((cdf) it5.next()).f();
                        if (fdfVarF4 != null) {
                            ValueOf3 = r4;
                        } else {
                            ValueOf3 = r4;
                        }
                        if (ValueOf3 != 0) {
                            arrayList4.add(ValueOf3);
                        }
                    }
                    D1 = ql2.D1(arrayList4);
                } else {
                    D1 = r4;
                }
                r2 = tp4.q;
                r8 = D1;
                if (D1 == 0) {
                    r8 = r2;
                }
                list19 = (List) linkedHashMap5.get("hold");
                if (list19 != null) {
                    arrayList3 = new ArrayList();
                    it4 = list19.iterator();
                    while (it4.hasNext()) {
                        fdfVarF3 = ((cdf) it4.next()).f();
                        if (fdfVarF3 != null) {
                            ValueOf2 = r4;
                        } else {
                            ValueOf2 = r4;
                        }
                        if (ValueOf2 != 0) {
                            arrayList3.add(ValueOf2);
                        }
                    }
                    D2 = ql2.D1(arrayList3);
                } else {
                    D2 = r4;
                }
                if (D2 == 0) {
                    D2 = r2;
                }
                list20 = (List) linkedHashMap5.get("dropped");
                if (list20 != null) {
                    arrayList2 = new ArrayList();
                    it3 = list20.iterator();
                    while (it3.hasNext()) {
                        fdfVarF2 = ((cdf) it3.next()).f();
                        if (fdfVarF2 != null) {
                            ValueOf = r4;
                        } else {
                            ValueOf = r4;
                        }
                        if (ValueOf != 0) {
                            arrayList2.add(ValueOf);
                        }
                    }
                    D3 = ql2.D1(arrayList2);
                } else {
                    D3 = r4;
                }
                if (D3 != 0) {
                    r2 = D3;
                }
                return new whf(list17.size(), r8, D2, r2);
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0105  */
    /* JADX WARN: Code duplicated, block: B:58:0x011d  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object f(aif aifVar, boolean z, emf emfVar, la3 la3Var) {
        jif jifVar;
        String strB;
        boolean z2;
        emf emfVar2;
        x3f x3fVar;
        whf whfVar;
        boolean z3;
        x3f x3fVar2;
        whf whfVar2;
        List listB;
        Object objD;
        whf whfVar3;
        aif aifVar2;
        String str;
        gjf gjfVar = this;
        aif aifVar3 = aifVar;
        if (la3Var instanceof jif) {
            jifVar = (jif) la3Var;
            int i = jifVar.E;
            if ((i & Integer.MIN_VALUE) != 0) {
                jifVar.E = i - Integer.MIN_VALUE;
            } else {
                jifVar = new jif(gjfVar, la3Var);
            }
        } else {
            jifVar = new jif(gjfVar, la3Var);
        }
        jif jifVar2 = jifVar;
        Object obj = jifVar2.C;
        int i2 = jifVar2.E;
        List list = mp4.q;
        jc3 jc3Var = jc3.q;
        try {
            try {
                try {
                    if (i2 == 0) {
                        d26.N(obj);
                        if (aifVar3 instanceof yhf) {
                            yhf yhfVar = (yhf) aifVar3;
                            return new bif(yhfVar.b(), 0, false, yhfVar.a(), null, 16);
                        }
                        if (!(aifVar3 instanceof zhf)) {
                            qp3.c();
                            return null;
                        }
                        strB = ((zhf) aifVar3).b();
                        x3f x3fVarA = ((zhf) aifVar3).a();
                        if (x3fVarA == null) {
                            return new bif(strB, 0, true, null, null, 24);
                        }
                        List listC = x3fVarA.c();
                        if (listC == null) {
                            listC = list;
                        }
                        jifVar2.v = aifVar3;
                        jifVar2.w = emfVar;
                        jifVar2.x = strB;
                        jifVar2.y = x3fVarA;
                        jifVar2.B = z;
                        jifVar2.E = 1;
                        Object objE = gjfVar.e(listC, false, z, emfVar, jifVar2);
                        if (objE != jc3Var) {
                            z2 = z;
                            emfVar2 = emfVar;
                            x3fVar = x3fVarA;
                            obj = objE;
                        }
                        return jc3Var;
                    }
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            whfVar3 = jifVar2.A;
                            whfVar = jifVar2.z;
                            String str2 = jifVar2.x;
                            aifVar2 = jifVar2.v;
                            try {
                                d26.N(obj);
                                str = str2;
                                vhf vhfVar = (vhf) obj;
                                return new bif(str, whfVar.a() + whfVar3.a() + vhfVar.a(), true, null, new uhf(cce.n0(whfVar.d(), whfVar3.d()), cce.n0(whfVar.c(), whfVar3.c()), cce.n0(whfVar.b(), whfVar3.b()), vhfVar.c(), vhfVar.b()), 8);
                            } catch (Exception e) {
                                e = e;
                                aifVar3 = aifVar2;
                                zhf zhfVar = (zhf) aifVar3;
                                leg.g0(gjfVar.p.a, bjb.p("ingestTypePayload failed for ", zhfVar.b()), e);
                                return new bif(zhfVar.b(), 0, false, e.getMessage(), null, 16);
                            }
                        }
                        z3 = jifVar2.B;
                        whfVar = jifVar2.z;
                        x3fVar2 = jifVar2.y;
                        String str3 = jifVar2.x;
                        emf emfVar3 = jifVar2.w;
                        aif aifVar4 = jifVar2.v;
                        try {
                            d26.N(obj);
                            strB = str3;
                            emfVar2 = emfVar3;
                            aifVar3 = aifVar4;
                            whfVar2 = (whf) obj;
                            listB = x3fVar2.b();
                            if (listB != null) {
                                list = listB;
                            }
                            jifVar2.v = aifVar3;
                            jifVar2.w = null;
                            jifVar2.x = strB;
                            jifVar2.y = null;
                            jifVar2.z = whfVar;
                            jifVar2.A = whfVar2;
                            jifVar2.B = z3;
                            jifVar2.E = 3;
                            objD = gjfVar.d(list, z3, emfVar2, jifVar2);
                            if (objD != jc3Var) {
                                whfVar3 = whfVar2;
                                obj = objD;
                                aifVar2 = aifVar3;
                                str = strB;
                                vhf vhfVar2 = (vhf) obj;
                                return new bif(str, whfVar.a() + whfVar3.a() + vhfVar2.a(), true, null, new uhf(cce.n0(whfVar.d(), whfVar3.d()), cce.n0(whfVar.c(), whfVar3.c()), cce.n0(whfVar.b(), whfVar3.b()), vhfVar2.c(), vhfVar2.b()), 8);
                            }
                            return jc3Var;
                        } catch (Exception e2) {
                            e = e2;
                            aifVar3 = aifVar4;
                            zhf zhfVar2 = (zhf) aifVar3;
                            leg.g0(gjfVar.p.a, bjb.p("ingestTypePayload failed for ", zhfVar2.b()), e);
                            return new bif(zhfVar2.b(), 0, false, e.getMessage(), null, 16);
                        }
                    }
                    boolean z4 = jifVar2.B;
                    x3f x3fVar3 = jifVar2.y;
                    String str4 = jifVar2.x;
                    emfVar2 = jifVar2.w;
                    aifVar3 = jifVar2.v;
                    d26.N(obj);
                    x3fVar = x3fVar3;
                    strB = str4;
                    z2 = z4;
                    whf whfVar4 = (whf) obj;
                    List listA = x3fVar.a();
                    List list2 = listA == null ? list : listA;
                    jifVar2.v = aifVar3;
                    jifVar2.w = emfVar2;
                    jifVar2.x = strB;
                    jifVar2.y = x3fVar;
                    jifVar2.z = whfVar4;
                    jifVar2.B = z2;
                    jifVar2.E = 2;
                    gjfVar = this;
                    Object objE2 = gjfVar.e(list2, true, z2, emfVar2, jifVar2);
                    if (objE2 != jc3Var) {
                        whfVar = whfVar4;
                        obj = objE2;
                        z3 = z2;
                        x3fVar2 = x3fVar;
                        whfVar2 = (whf) obj;
                        listB = x3fVar2.b();
                        if (listB != null) {
                            list = listB;
                        }
                        jifVar2.v = aifVar3;
                        jifVar2.w = null;
                        jifVar2.x = strB;
                        jifVar2.y = null;
                        jifVar2.z = whfVar;
                        jifVar2.A = whfVar2;
                        jifVar2.B = z3;
                        jifVar2.E = 3;
                        objD = gjfVar.d(list, z3, emfVar2, jifVar2);
                        if (objD != jc3Var) {
                            whfVar3 = whfVar2;
                            obj = objD;
                            aifVar2 = aifVar3;
                            str = strB;
                            vhf vhfVar3 = (vhf) obj;
                            return new bif(str, whfVar.a() + whfVar3.a() + vhfVar3.a(), true, null, new uhf(cce.n0(whfVar.d(), whfVar3.d()), cce.n0(whfVar.c(), whfVar3.c()), cce.n0(whfVar.b(), whfVar3.b()), vhfVar3.c(), vhfVar3.b()), 8);
                        }
                    }
                    return jc3Var;
                } catch (Exception e3) {
                    e = e3;
                    gjfVar = this;
                    zhf zhfVar3 = (zhf) aifVar3;
                    leg.g0(gjfVar.p.a, bjb.p("ingestTypePayload failed for ", zhfVar3.b()), e);
                    return new bif(zhfVar3.b(), 0, false, e.getMessage(), null, 16);
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (CancellationException e5) {
            throw e5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0082  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00c0 -> B:25:0x00c5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object i(java.util.ArrayList r18, java.util.Set r19, java.util.Set r20, defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gjf.i(java.util.ArrayList, java.util.Set, java.util.Set, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(List list, Set set, Set set2, la3 la3Var) {
        lif lifVar;
        Iterator it;
        if (la3Var instanceof lif) {
            lifVar = (lif) la3Var;
            int i = lifVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                lifVar.y = i - Integer.MIN_VALUE;
            } else {
                lifVar = new lif(this, la3Var);
            }
        } else {
            lifVar = new lif(this, la3Var);
        }
        Object obj = lifVar.w;
        int i2 = lifVar.y;
        if (i2 == 0) {
            ArrayList arrayListV = tb2.v(obj);
            for (Object obj2 : list) {
                String str = (String) obj2;
                if (!set.contains(str) && !ql2.E0(set2, iaf.l(str))) {
                    arrayListV.add(obj2);
                }
            }
            if (!arrayListV.isEmpty()) {
                it = ql2.D0(arrayListV, 900).iterator();
            }
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        it = lifVar.v;
        d26.N(obj);
        while (it.hasNext()) {
            List list2 = (List) it.next();
            lifVar.v = it;
            lifVar.y = 1;
            Object objF = this.k.f(list2, lifVar);
            jc3 jc3Var = jc3.q;
            if (objF == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0083  */
    /* JADX WARN: Code duplicated, block: B:24:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00d2 -> B:25:0x00d7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object k(java.util.ArrayList r19, java.util.Set r20, java.util.Set r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gjf.k(java.util.ArrayList, java.util.Set, java.util.Set, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00e3 A[PHI: r1 r3 r6 r10 r11 r12
      0x00e3: PHI (r1v13 boolean) = (r1v3 boolean), (r1v18 boolean) binds: [B:36:0x00d0, B:59:0x01ba] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r3v6 short) = (r3v2 short), (r3v7 short) binds: [B:36:0x00d0, B:59:0x01ba] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r6v10 java.util.Iterator) = (r6v5 java.util.Iterator), (r6v11 java.util.Iterator) binds: [B:36:0x00d0, B:59:0x01ba] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r10v9 m1d) = (r10v1 m1d), (r10v10 m1d) binds: [B:36:0x00d0, B:59:0x01ba] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r11v6 java.util.LinkedHashSet) = (r11v0 java.util.LinkedHashSet), (r11v7 java.util.LinkedHashSet) binds: [B:36:0x00d0, B:59:0x01ba] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r12v7 java.util.LinkedHashSet) = (r12v0 java.util.LinkedHashSet), (r12v8 java.util.LinkedHashSet) binds: [B:36:0x00d0, B:59:0x01ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:43:0x0138  */
    /* JADX WARN: Code duplicated, block: B:52:0x018c  */
    /* JADX WARN: Code duplicated, block: B:60:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:68:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0186 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x01a7 -> B:58:0x01b6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x01e0 -> B:64:0x01e9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object l(java.util.List r21, boolean r22, java.util.Set r23, defpackage.la3 r24) {
        /*
            Method dump skipped, instruction units count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gjf.l(java.util.List, boolean, java.util.Set, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:111:0x0320  */
    /* JADX WARN: Code duplicated, block: B:115:0x0333  */
    /* JADX WARN: Code duplicated, block: B:121:0x0352 A[PHI: r1 r2 r3 r4 r12 r14 r48
      0x0352: PHI (r1v22 ??) = (r1v13 ??), (r1v13 ??), (r1v26 ??) binds: [B:103:0x02cf, B:105:0x02d5, B:120:0x034a] A[DONT_GENERATE, DONT_INLINE]
      0x0352: PHI (r2v15 boolean) = (r2v3 boolean), (r2v3 boolean), (r2v21 boolean) binds: [B:103:0x02cf, B:105:0x02d5, B:120:0x034a] A[DONT_GENERATE, DONT_INLINE]
      0x0352: PHI (r3v31 boolean) = (r3v5 boolean), (r3v5 boolean), (r3v34 boolean) binds: [B:103:0x02cf, B:105:0x02d5, B:120:0x034a] A[DONT_GENERATE, DONT_INLINE]
      0x0352: PHI (r4v8 boolean) = (r4v4 boolean), (r4v4 boolean), (r4v10 boolean) binds: [B:103:0x02cf, B:105:0x02d5, B:120:0x034a] A[DONT_GENERATE, DONT_INLINE]
      0x0352: PHI (r12v7 jc3) = (r12v3 jc3), (r12v3 jc3), (r12v8 jc3) binds: [B:103:0x02cf, B:105:0x02d5, B:120:0x034a] A[DONT_GENERATE, DONT_INLINE]
      0x0352: PHI (r14v15 boolean) = (r14v9 boolean), (r14v9 boolean), (r14v17 boolean) binds: [B:103:0x02cf, B:105:0x02d5, B:120:0x034a] A[DONT_GENERATE, DONT_INLINE]
      0x0352: PHI (r48v1 java.util.List) = (r48v0 java.util.List), (r48v0 java.util.List), (r48v2 java.util.List) binds: [B:103:0x02cf, B:105:0x02d5, B:120:0x034a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:123:0x0358  */
    /* JADX WARN: Code duplicated, block: B:129:0x0398  */
    /* JADX WARN: Code duplicated, block: B:132:0x039e  */
    /* JADX WARN: Code duplicated, block: B:134:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:136:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:139:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:143:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:145:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:146:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:150:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:152:0x0412  */
    /* JADX WARN: Code duplicated, block: B:163:0x0445  */
    /* JADX WARN: Code duplicated, block: B:164:0x044c  */
    /* JADX WARN: Code duplicated, block: B:167:0x0458  */
    /* JADX WARN: Code duplicated, block: B:168:0x045f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0474  */
    /* JADX WARN: Code duplicated, block: B:180:0x0495  */
    /* JADX WARN: Code duplicated, block: B:183:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:184:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:187:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:188:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:194:0x0502  */
    /* JADX WARN: Code duplicated, block: B:197:0x0516  */
    /* JADX WARN: Code duplicated, block: B:199:0x051c  */
    /* JADX WARN: Code duplicated, block: B:200:0x0523  */
    /* JADX WARN: Code duplicated, block: B:202:0x0526  */
    /* JADX WARN: Code duplicated, block: B:204:0x052f  */
    /* JADX WARN: Code duplicated, block: B:207:0x0553  */
    /* JADX WARN: Code duplicated, block: B:211:0x056e  */
    /* JADX WARN: Code duplicated, block: B:218:0x0591  */
    /* JADX WARN: Code duplicated, block: B:225:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:234:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:238:0x060b  */
    /* JADX WARN: Code duplicated, block: B:247:0x0632  */
    /* JADX WARN: Code duplicated, block: B:254:0x0675  */
    /* JADX WARN: Code duplicated, block: B:258:0x067c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0103  */
    /* JADX WARN: Code duplicated, block: B:261:0x0618 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x0605 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0340 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x032d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0123  */
    /* JADX WARN: Code duplicated, block: B:282:0x0286 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x02c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x0298 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x03f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x0556 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x0594 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x056c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0129  */
    /* JADX WARN: Code duplicated, block: B:31:0x012f  */
    /* JADX WARN: Code duplicated, block: B:33:0x013b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0141  */
    /* JADX WARN: Code duplicated, block: B:39:0x0157  */
    /* JADX WARN: Code duplicated, block: B:45:0x017b  */
    /* JADX WARN: Code duplicated, block: B:82:0x027a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0283  */
    /* JADX WARN: Code duplicated, block: B:88:0x029a  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:95:0x02bd  */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x0103, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v36, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r53v3, types: [java.util.List] */
    public final Object m(String str, String str2, boolean z, boolean z2, boolean z3, la3 la3Var) {
        oif oifVar;
        boolean z4;
        boolean z5;
        jc3 jc3Var;
        Throwable th;
        Object obj;
        boolean z6;
        pbd pbdVar;
        x3f x3fVar;
        zaf zafVar;
        yaf yafVar;
        mhf mhfVar;
        List list;
        List listC;
        List listA;
        ArrayList arrayListF1;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i;
        boolean z7;
        ArrayList arrayList3;
        int size2;
        int i2;
        boolean z8;
        ArrayList arrayList4;
        int size3;
        int i3;
        boolean z9;
        boolean z10;
        List list2;
        boolean z11;
        List list3;
        boolean z12;
        boolean z13;
        boolean z14;
        fdf fdfVarF;
        String strValueOf;
        obf obfVarB;
        Long lG;
        cdf cdfVar;
        fdf fdfVarF2;
        obf obfVarB2;
        Long lG2;
        String strValueOf2;
        Integer numK;
        String strI;
        Integer numG0;
        String strJ;
        Integer numG1;
        String strF;
        String str3;
        zkf zkfVarD;
        Double dA;
        boolean z15;
        String strI2;
        Integer numG2;
        String strJ2;
        Integer numG3;
        String strF2;
        String str4;
        long jA;
        qkf qkfVar;
        String strI3;
        Integer numG4;
        String strA;
        vkf vkfVarA;
        String strA2;
        Object obj2;
        List listB;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ?? arrayList7;
        int size4;
        int i4;
        ArrayList arrayList8;
        int size5;
        int i5;
        boolean z16;
        ?? r14;
        boolean z17;
        boolean z18;
        List list4;
        boolean z19;
        boolean z20;
        scf scfVarD;
        String strValueOf3;
        obf obfVarA;
        Long lG3;
        scf scfVarD2;
        pkf pkfVar;
        obf obfVarA2;
        Long lG4;
        String strValueOf4;
        Integer numG;
        String strA3;
        vkf vkfVarA2;
        String strA4;
        Set setD1;
        boolean z21;
        Object objP;
        boolean z22;
        ?? r53;
        List list5;
        Object obj3;
        ?? r3;
        boolean z23;
        ?? r15;
        String str5;
        Set setD2;
        boolean z24;
        Object objP2;
        boolean z25;
        List list6;
        List list7;
        List list8;
        List list9;
        boolean z26;
        List list10;
        String str6;
        String str7 = str;
        if (la3Var instanceof oif) {
            oifVar = (oif) la3Var;
            int i6 = oifVar.G;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                oifVar.G = i6 - Integer.MIN_VALUE;
            } else {
                oifVar = new oif(this, la3Var);
            }
        } else {
            oifVar = new oif(this, la3Var);
        }
        oif oifVar2 = oifVar;
        Object objB = oifVar2.E;
        int i7 = oifVar2.G;
        yy0 yy0Var = this.c;
        q0b q0bVar = this.n;
        jc3 jc3Var2 = jc3.q;
        switch (i7) {
            case 0:
                d26.N(objB);
                oifVar2.v = str7;
                z4 = z;
                oifVar2.A = z4;
                z5 = z2;
                oifVar2.B = z5;
                oifVar2.C = z3;
                oifVar2.G = 1;
                bm2 bm2Var = this.a.a;
                jc3Var = jc3Var2;
                th = null;
                Object objE = bm2Var.e(qo6.b, "sync/ratings/{type}", new sq3(str7, str2, (byte) 18), new dff(bm2Var, (byte) 19), oifVar2);
                if (objE != jc3Var) {
                    obj = objE;
                    z6 = z3;
                    pbdVar = (pbd) obj;
                    if (!pbdVar.a()) {
                        leg.X0(this.p.a, th, "Simkl ratings pull failed for " + str7 + ": HTTP " + pbdVar.a, false);
                        return th;
                    }
                    x3fVar = (x3f) pbdVar.d;
                    if (x3fVar == null) {
                        return new xhf(0, false);
                    }
                    zafVar = zaf.t;
                    yafVar = yaf.t;
                    mhfVar = this.b;
                    list = mp4.q;
                    if (!z4) {
                        listB = x3fVar.b();
                        if (listB == null) {
                            listB = list;
                        }
                        arrayList5 = new ArrayList();
                        arrayList6 = new ArrayList();
                        for (Object obj4 : listB) {
                            if (((pcf) obj4).g() != null) {
                                arrayList5.add(obj4);
                            } else {
                                arrayList6.add(obj4);
                            }
                        }
                        arrayList7 = new ArrayList();
                        size4 = arrayList5.size();
                        i4 = 0;
                        while (i4 < size4) {
                            Object obj5 = arrayList5.get(i4);
                            int i8 = i4 + 1;
                            pcf pcfVar = (pcf) obj5;
                            mhfVar.getClass();
                            pcfVar.getClass();
                            scfVarD2 = pcfVar.d();
                            if (scfVarD2 != null || (obfVarA2 = scfVarD2.a()) == null || (lG4 = obfVarA2.g()) == null || (strValueOf4 = String.valueOf(lG4.longValue())) == null || (numG = pcfVar.g()) == null) {
                                pkfVar = null;
                            } else {
                                String strI4 = obfVarA2.i();
                                Integer numG5 = strI4 != null ? edg.G0(10, strI4) : null;
                                String strD = obfVarA2.d();
                                String strH = obfVarA2.h();
                                String strF3 = scfVarD2.f();
                                String str8 = (strF3 == null || (strA4 = wl6.a(strF3)) == null) ? "Unknown" : strA4;
                                Integer numG6 = scfVarD2.g();
                                String strE = pcfVar.e();
                                Integer numE = scfVarD2.e();
                                zkf zkfVarC = scfVarD2.c();
                                n0a n0aVar = new n0a(strValueOf4, numG5, strD, strH, str8, numG6, (d3j) null, numG, (Double) null, (String) null, (String) null, strE, 0L, numE, (zkfVarC == null || (vkfVarA2 = zkfVarC.a()) == null) ? null : vkfVarA2.a(), scfVarD2.d(), (Long) null, 0, false, false, 1977985);
                                String strI5 = obfVarA2.i();
                                Integer numG7 = strI5 != null ? edg.G0(10, strI5) : null;
                                String strD2 = obfVarA2.d();
                                wh9 wh9Var = wh9.t;
                                String strF4 = scfVarD2.f();
                                pkfVar = new pkf(n0aVar, new rb9(strValueOf4, numG7, strD2, null, wh9Var, (strF4 == null || (strA3 = wl6.a(strF4)) == null) ? "Unknown" : strA3, scfVarD2.g(), null, null, scfVarD2.d(), null, c6e.Y(yafVar, scfVarD2.b(), zafVar), null, scfVarD2.e(), null, null, null, 0L, 764689));
                            }
                            if (pkfVar != null) {
                                arrayList7.add(pkfVar);
                            }
                            size4 = size4;
                            i4 = i8;
                            arrayList5 = arrayList5;
                        }
                        arrayList8 = new ArrayList();
                        size5 = arrayList6.size();
                        i5 = 0;
                        while (i5 < size5) {
                            Object obj6 = arrayList6.get(i5);
                            i5++;
                            scfVarD = ((pcf) obj6).d();
                            if (scfVarD != null || (obfVarA = scfVarD.a()) == null || (lG3 = obfVarA.g()) == null) {
                                strValueOf3 = null;
                            } else {
                                strValueOf3 = String.valueOf(lG3.longValue());
                            }
                            if (strValueOf3 != null) {
                                arrayList8.add(strValueOf3);
                            }
                        }
                        if (!z6 || arrayList8.isEmpty()) {
                            z16 = false;
                        } else {
                            z16 = true;
                        }
                        if (z6 || arrayList8.isEmpty()) {
                            if (!arrayList7.isEmpty() && list.isEmpty()) {
                                return new xhf(0, z16);
                            }
                            wv0 wv0Var = wv0.v;
                            r53 = arrayList7;
                            List list11 = list;
                            pif pifVar = new pif(r53, this, list11, null, (byte) 0);
                            list5 = list11;
                            obj3 = null;
                            oifVar2.v = null;
                            oifVar2.w = r53;
                            oifVar2.x = null;
                            oifVar2.y = list5;
                            oifVar2.A = z4;
                            oifVar2.B = z5;
                            oifVar2.C = z6;
                            oifVar2.D = z16;
                            oifVar2.G = 4;
                            objB = yy0Var.b(wv0Var, pifVar, oifVar2);
                            if (objB != jc3Var) {
                                r3 = r53;
                                z23 = z16;
                                if (((woi) objB) != null) {
                                    return new xhf(list5.size() + r3.size(), z23);
                                }
                                return obj3;
                            }
                        } else {
                            oifVar2.v = null;
                            oifVar2.w = arrayList7;
                            oifVar2.x = arrayList8;
                            oifVar2.A = z4;
                            oifVar2.B = z5;
                            oifVar2.C = z6;
                            oifVar2.D = z16;
                            oifVar2.G = 2;
                            Object objG = this.g.g(oifVar2);
                            if (objG != jc3Var) {
                                boolean z27 = z16;
                                r14 = arrayList7;
                                z17 = z27;
                                z18 = z4;
                                list4 = arrayList8;
                                objB = objG;
                                z19 = z5;
                                z20 = z6;
                                setD1 = ql2.D1((Iterable) objB);
                                oifVar2.v = null;
                                oifVar2.w = r14;
                                oifVar2.x = list4;
                                oifVar2.y = setD1;
                                oifVar2.A = z18;
                                oifVar2.B = z19;
                                oifVar2.C = z20;
                                oifVar2.D = z17;
                                oifVar2.G = 3;
                                z21 = z19;
                                objP = q0bVar.p(21600000L, oifVar2);
                                if (objP != jc3Var) {
                                    z22 = z21;
                                    objB = objP;
                                    r15 = r14;
                                    Set set = (Set) objB;
                                    ArrayList arrayList9 = new ArrayList();
                                    for (Object obj7 : list4) {
                                        str5 = (String) obj7;
                                        if (!setD1.contains(str5) && !set.contains(str5)) {
                                            arrayList9.add(obj7);
                                        }
                                    }
                                    ?? r2 = r15;
                                    z16 = z17;
                                    arrayList7 = r2;
                                    list = arrayList9;
                                    z4 = z18;
                                    z6 = z20;
                                    z5 = z22;
                                    if (!arrayList7.isEmpty()) {
                                    }
                                    wv0 wv0Var2 = wv0.v;
                                    r53 = arrayList7;
                                    List list12 = list;
                                    pif pifVar2 = new pif(r53, this, list12, null, (byte) 0);
                                    list5 = list12;
                                    obj3 = null;
                                    oifVar2.v = null;
                                    oifVar2.w = r53;
                                    oifVar2.x = null;
                                    oifVar2.y = list5;
                                    oifVar2.A = z4;
                                    oifVar2.B = z5;
                                    oifVar2.C = z6;
                                    oifVar2.D = z16;
                                    oifVar2.G = 4;
                                    objB = yy0Var.b(wv0Var2, pifVar2, oifVar2);
                                    if (objB != jc3Var) {
                                        r3 = r53;
                                        z23 = z16;
                                        if (((woi) objB) != null) {
                                            return new xhf(list5.size() + r3.size(), z23);
                                        }
                                        return obj3;
                                    }
                                }
                            }
                        }
                    } else {
                        listC = x3fVar.c();
                        if (listC == null) {
                            listC = list;
                        }
                        listA = x3fVar.a();
                        if (listA == null) {
                            listA = list;
                        }
                        arrayListF1 = ql2.f1(listC, listA);
                        arrayList = new ArrayList();
                        arrayList2 = new ArrayList();
                        size = arrayListF1.size();
                        i = 0;
                        while (true) {
                            z7 = z5;
                            if (i < size) {
                                obj2 = arrayListF1.get(i);
                                i++;
                                if (((cdf) obj2).k() != null) {
                                    arrayList.add(obj2);
                                } else {
                                    arrayList2.add(obj2);
                                }
                                z5 = z7;
                            } else {
                                arrayList3 = new ArrayList();
                                size2 = arrayList.size();
                                i2 = 0;
                                while (i2 < size2) {
                                    Object obj8 = arrayList.get(i2);
                                    int i9 = i2 + 1;
                                    cdfVar = (cdf) obj8;
                                    mhfVar.getClass();
                                    cdfVar.getClass();
                                    fdfVarF2 = cdfVar.f();
                                    int i10 = size2;
                                    if (fdfVarF2 != null || (obfVarB2 = fdfVarF2.b()) == null || (lG2 = obfVarB2.g()) == null || (strValueOf2 = String.valueOf(lG2.longValue())) == null || (numK = cdfVar.k()) == null) {
                                        z15 = z7;
                                        qkfVar = null;
                                    } else {
                                        strI = obfVarB2.i();
                                        if (strI != null) {
                                            numG0 = edg.G0(10, strI);
                                        } else {
                                            numG0 = null;
                                        }
                                        String strD3 = obfVarB2.d();
                                        strJ = obfVarB2.j();
                                        if (strJ != null) {
                                            numG1 = edg.G0(10, strJ);
                                        } else {
                                            numG1 = null;
                                        }
                                        String strH2 = obfVarB2.h();
                                        strF = fdfVarF2.f();
                                        if (strF != null || (strA2 = wl6.a(strF)) == null) {
                                            str3 = "Unknown";
                                        } else {
                                            str3 = strA2;
                                        }
                                        Integer numH = fdfVarF2.h();
                                        String strA5 = fdfVarF2.a();
                                        String strG = cdfVar.g();
                                        zkfVarD = fdfVarF2.d();
                                        if (zkfVarD != null || (vkfVarA = zkfVarD.a()) == null) {
                                            dA = null;
                                        } else {
                                            dA = vkfVarA.a();
                                        }
                                        cze czeVar = new cze(strValueOf2, numG0, strD3, numG1, strH2, str3, numH, strA5, false, z7, numK, null, null, null, 0, null, null, strG, null, 0L, null, null, dA, 0, fdfVarF2.e(), null, mhfVar.a(obfVarB2), false, 1472150657, 3);
                                        z15 = z7;
                                        strI2 = obfVarB2.i();
                                        if (strI2 != null) {
                                            numG2 = edg.G0(10, strI2);
                                        } else {
                                            numG2 = null;
                                        }
                                        String strD4 = obfVarB2.d();
                                        strJ2 = obfVarB2.j();
                                        if (strJ2 != null) {
                                            numG3 = edg.G0(10, strJ2);
                                        } else {
                                            numG3 = null;
                                        }
                                        wh9 wh9Var2 = wh9.u;
                                        strF2 = fdfVarF2.f();
                                        if (strF2 != null || (strA = wl6.a(strF2)) == null) {
                                            str4 = "Unknown";
                                        } else {
                                            str4 = strA;
                                        }
                                        Integer numH2 = fdfVarF2.h();
                                        String strA6 = fdfVarF2.a();
                                        String strY = c6e.Y(yafVar, fdfVarF2.c(), zafVar);
                                        if (z15) {
                                            strI3 = obfVarB2.i();
                                            if (strI3 != null) {
                                                numG4 = edg.G0(10, strI3);
                                            } else {
                                                numG4 = null;
                                            }
                                            if (numG4 == null) {
                                                gu3 gu3Var = gu3.a;
                                                jA = gu3.A();
                                            } else {
                                                jA = 0;
                                            }
                                        } else {
                                            jA = 0;
                                        }
                                        qkfVar = new qkf(czeVar, new rb9(strValueOf2, numG2, strD4, numG3, wh9Var2, str4, numH2, null, null, null, strA6, strY, null, null, null, null, null, jA, 780033));
                                    }
                                    if (qkfVar != null) {
                                        arrayList3.add(qkfVar);
                                    }
                                    size2 = i10;
                                    z7 = z15;
                                    i2 = i9;
                                    arrayList = arrayList;
                                }
                                z8 = z7;
                                arrayList4 = new ArrayList();
                                size3 = arrayList2.size();
                                i3 = 0;
                                while (i3 < size3) {
                                    Object obj9 = arrayList2.get(i3);
                                    i3++;
                                    fdfVarF = ((cdf) obj9).f();
                                    if (fdfVarF != null || (obfVarB = fdfVarF.b()) == null || (lG = obfVarB.g()) == null) {
                                        strValueOf = null;
                                    } else {
                                        strValueOf = String.valueOf(lG.longValue());
                                    }
                                    if (strValueOf != null) {
                                        arrayList4.add(strValueOf);
                                    }
                                }
                                if (!z6 || arrayList4.isEmpty()) {
                                    z9 = false;
                                } else {
                                    z9 = true;
                                }
                                if (z6 || arrayList4.isEmpty()) {
                                    z10 = z8;
                                    list6 = arrayList3;
                                    if (!list6.isEmpty() && list.isEmpty()) {
                                        return new xhf(0, z9);
                                    }
                                    wv0 wv0Var3 = wv0.v;
                                    list7 = list6;
                                    List list13 = list;
                                    pif pifVar3 = new pif(list7, this, list13, null, (byte) 1);
                                    list8 = list13;
                                    obj3 = null;
                                    oifVar2.v = null;
                                    oifVar2.w = null;
                                    oifVar2.x = list7;
                                    oifVar2.y = null;
                                    oifVar2.z = list8;
                                    oifVar2.A = z4;
                                    oifVar2.B = z10;
                                    oifVar2.C = z6;
                                    oifVar2.D = z9;
                                    oifVar2.G = 7;
                                    objB = yy0Var.b(wv0Var3, pifVar3, oifVar2);
                                    if (objB != jc3Var) {
                                        list9 = list7;
                                        z26 = z9;
                                        if (((woi) objB) != null) {
                                            return new xhf(list8.size() + list9.size(), z26);
                                        }
                                        return obj3;
                                    }
                                } else {
                                    oifVar2.v = null;
                                    oifVar2.w = null;
                                    oifVar2.x = arrayList3;
                                    oifVar2.y = arrayList4;
                                    oifVar2.A = z4;
                                    oifVar2.B = z8;
                                    oifVar2.C = z6;
                                    oifVar2.D = z9;
                                    oifVar2.G = 5;
                                    Object objM = this.d.m(oifVar2);
                                    if (objM != jc3Var) {
                                        boolean z28 = z9;
                                        list2 = arrayList3;
                                        z11 = z28;
                                        list3 = arrayList4;
                                        z12 = z6;
                                        z13 = z8;
                                        z14 = z4;
                                        objB = objM;
                                        setD2 = ql2.D1((Iterable) objB);
                                        oifVar2.v = null;
                                        oifVar2.w = null;
                                        oifVar2.x = list2;
                                        oifVar2.y = list3;
                                        oifVar2.z = setD2;
                                        oifVar2.A = z14;
                                        oifVar2.B = z13;
                                        oifVar2.C = z12;
                                        oifVar2.D = z11;
                                        oifVar2.G = 6;
                                        z24 = z13;
                                        objP2 = q0bVar.p(21600000L, oifVar2);
                                        if (objP2 != jc3Var) {
                                            z25 = z24;
                                            objB = objP2;
                                            list10 = list2;
                                            Set set2 = (Set) objB;
                                            ArrayList arrayList10 = new ArrayList();
                                            for (Object obj10 : list3) {
                                                str6 = (String) obj10;
                                                if (!setD2.contains(str6) && !set2.contains(str6)) {
                                                    arrayList10.add(obj10);
                                                }
                                            }
                                            List list14 = list10;
                                            z9 = z11;
                                            list6 = list14;
                                            list = arrayList10;
                                            z4 = z14;
                                            z6 = z12;
                                            z10 = z25;
                                            if (!list6.isEmpty()) {
                                            }
                                            wv0 wv0Var4 = wv0.v;
                                            list7 = list6;
                                            List list15 = list;
                                            pif pifVar4 = new pif(list7, this, list15, null, (byte) 1);
                                            list8 = list15;
                                            obj3 = null;
                                            oifVar2.v = null;
                                            oifVar2.w = null;
                                            oifVar2.x = list7;
                                            oifVar2.y = null;
                                            oifVar2.z = list8;
                                            oifVar2.A = z4;
                                            oifVar2.B = z10;
                                            oifVar2.C = z6;
                                            oifVar2.D = z9;
                                            oifVar2.G = 7;
                                            objB = yy0Var.b(wv0Var4, pifVar4, oifVar2);
                                            if (objB != jc3Var) {
                                                list9 = list7;
                                                z26 = z9;
                                                if (((woi) objB) != null) {
                                                    return new xhf(list8.size() + list9.size(), z26);
                                                }
                                                return obj3;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 1:
                boolean z29 = oifVar2.C;
                z5 = oifVar2.B;
                boolean z30 = oifVar2.A;
                String str9 = oifVar2.v;
                d26.N(objB);
                z6 = z29;
                jc3Var = jc3Var2;
                str7 = str9;
                th = null;
                obj = objB;
                z4 = z30;
                pbdVar = (pbd) obj;
                if (!pbdVar.a()) {
                    leg.X0(this.p.a, th, "Simkl ratings pull failed for " + str7 + ": HTTP " + pbdVar.a, false);
                    return th;
                }
                x3fVar = (x3f) pbdVar.d;
                if (x3fVar == null) {
                    return new xhf(0, false);
                }
                zafVar = zaf.t;
                yafVar = yaf.t;
                mhfVar = this.b;
                list = mp4.q;
                if (!z4) {
                    listC = x3fVar.c();
                    if (listC == null) {
                        listC = list;
                    }
                    listA = x3fVar.a();
                    if (listA == null) {
                        listA = list;
                    }
                    arrayListF1 = ql2.f1(listC, listA);
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    size = arrayListF1.size();
                    i = 0;
                    while (true) {
                        z7 = z5;
                        if (i < size) {
                            obj2 = arrayListF1.get(i);
                            i++;
                            if (((cdf) obj2).k() != null) {
                                arrayList.add(obj2);
                            } else {
                                arrayList2.add(obj2);
                            }
                            z5 = z7;
                        } else {
                            arrayList3 = new ArrayList();
                            size2 = arrayList.size();
                            i2 = 0;
                            while (i2 < size2) {
                                Object obj11 = arrayList.get(i2);
                                int i11 = i2 + 1;
                                cdfVar = (cdf) obj11;
                                mhfVar.getClass();
                                cdfVar.getClass();
                                fdfVarF2 = cdfVar.f();
                                int i12 = size2;
                                if (fdfVarF2 != null) {
                                    z15 = z7;
                                    qkfVar = null;
                                } else {
                                    strI = obfVarB2.i();
                                    if (strI != null) {
                                        numG0 = edg.G0(10, strI);
                                    } else {
                                        numG0 = null;
                                    }
                                    String strD5 = obfVarB2.d();
                                    strJ = obfVarB2.j();
                                    if (strJ != null) {
                                        numG1 = edg.G0(10, strJ);
                                    } else {
                                        numG1 = null;
                                    }
                                    String strH3 = obfVarB2.h();
                                    strF = fdfVarF2.f();
                                    if (strF != null) {
                                        str3 = "Unknown";
                                    } else {
                                        str3 = "Unknown";
                                    }
                                    Integer numH3 = fdfVarF2.h();
                                    String strA7 = fdfVarF2.a();
                                    String strG2 = cdfVar.g();
                                    zkfVarD = fdfVarF2.d();
                                    if (zkfVarD != null) {
                                        dA = null;
                                    } else {
                                        dA = null;
                                    }
                                    cze czeVar2 = new cze(strValueOf2, numG0, strD5, numG1, strH3, str3, numH3, strA7, false, z7, numK, null, null, null, 0, null, null, strG2, null, 0L, null, null, dA, 0, fdfVarF2.e(), null, mhfVar.a(obfVarB2), false, 1472150657, 3);
                                    z15 = z7;
                                    strI2 = obfVarB2.i();
                                    if (strI2 != null) {
                                        numG2 = edg.G0(10, strI2);
                                    } else {
                                        numG2 = null;
                                    }
                                    String strD6 = obfVarB2.d();
                                    strJ2 = obfVarB2.j();
                                    if (strJ2 != null) {
                                        numG3 = edg.G0(10, strJ2);
                                    } else {
                                        numG3 = null;
                                    }
                                    wh9 wh9Var3 = wh9.u;
                                    strF2 = fdfVarF2.f();
                                    if (strF2 != null) {
                                        str4 = "Unknown";
                                    } else {
                                        str4 = "Unknown";
                                    }
                                    Integer numH4 = fdfVarF2.h();
                                    String strA8 = fdfVarF2.a();
                                    String strY2 = c6e.Y(yafVar, fdfVarF2.c(), zafVar);
                                    if (z15) {
                                        jA = 0;
                                    } else {
                                        strI3 = obfVarB2.i();
                                        if (strI3 != null) {
                                            numG4 = edg.G0(10, strI3);
                                        } else {
                                            numG4 = null;
                                        }
                                        if (numG4 == null) {
                                            gu3 gu3Var2 = gu3.a;
                                            jA = gu3.A();
                                        } else {
                                            jA = 0;
                                        }
                                    }
                                    qkfVar = new qkf(czeVar2, new rb9(strValueOf2, numG2, strD6, numG3, wh9Var3, str4, numH4, null, null, null, strA8, strY2, null, null, null, null, null, jA, 780033));
                                }
                                if (qkfVar != null) {
                                    arrayList3.add(qkfVar);
                                }
                                size2 = i12;
                                z7 = z15;
                                i2 = i11;
                                arrayList = arrayList;
                            }
                            z8 = z7;
                            arrayList4 = new ArrayList();
                            size3 = arrayList2.size();
                            i3 = 0;
                            while (i3 < size3) {
                                Object obj12 = arrayList2.get(i3);
                                i3++;
                                fdfVarF = ((cdf) obj12).f();
                                if (fdfVarF != null) {
                                    strValueOf = null;
                                } else {
                                    strValueOf = null;
                                }
                                if (strValueOf != null) {
                                    arrayList4.add(strValueOf);
                                }
                            }
                            if (z6) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            if (z6) {
                            }
                            z10 = z8;
                            list6 = arrayList3;
                            if (!list6.isEmpty()) {
                            }
                            wv0 wv0Var5 = wv0.v;
                            list7 = list6;
                            List list16 = list;
                            pif pifVar5 = new pif(list7, this, list16, null, (byte) 1);
                            list8 = list16;
                            obj3 = null;
                            oifVar2.v = null;
                            oifVar2.w = null;
                            oifVar2.x = list7;
                            oifVar2.y = null;
                            oifVar2.z = list8;
                            oifVar2.A = z4;
                            oifVar2.B = z10;
                            oifVar2.C = z6;
                            oifVar2.D = z9;
                            oifVar2.G = 7;
                            objB = yy0Var.b(wv0Var5, pifVar5, oifVar2);
                            if (objB != jc3Var) {
                                list9 = list7;
                                z26 = z9;
                                if (((woi) objB) != null) {
                                    return new xhf(list8.size() + list9.size(), z26);
                                }
                                return obj3;
                            }
                        }
                        break;
                    }
                } else {
                    listB = x3fVar.b();
                    if (listB == null) {
                        listB = list;
                    }
                    arrayList5 = new ArrayList();
                    arrayList6 = new ArrayList();
                    while (r1.hasNext()) {
                        if (((pcf) obj4).g() != null) {
                            arrayList5.add(obj4);
                        } else {
                            arrayList6.add(obj4);
                        }
                    }
                    arrayList7 = new ArrayList();
                    size4 = arrayList5.size();
                    i4 = 0;
                    while (i4 < size4) {
                        Object obj13 = arrayList5.get(i4);
                        int i13 = i4 + 1;
                        pcf pcfVar2 = (pcf) obj13;
                        mhfVar.getClass();
                        pcfVar2.getClass();
                        scfVarD2 = pcfVar2.d();
                        if (scfVarD2 != null) {
                            pkfVar = null;
                        } else {
                            pkfVar = null;
                        }
                        if (pkfVar != null) {
                            arrayList7.add(pkfVar);
                        }
                        size4 = size4;
                        i4 = i13;
                        arrayList5 = arrayList5;
                    }
                    arrayList8 = new ArrayList();
                    size5 = arrayList6.size();
                    i5 = 0;
                    while (i5 < size5) {
                        Object obj14 = arrayList6.get(i5);
                        i5++;
                        scfVarD = ((pcf) obj14).d();
                        if (scfVarD != null) {
                            strValueOf3 = null;
                        } else {
                            strValueOf3 = null;
                        }
                        if (strValueOf3 != null) {
                            arrayList8.add(strValueOf3);
                        }
                    }
                    if (z6) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (z6) {
                        if (!arrayList7.isEmpty()) {
                        }
                        wv0 wv0Var6 = wv0.v;
                        r53 = arrayList7;
                        List list17 = list;
                        pif pifVar6 = new pif(r53, this, list17, null, (byte) 0);
                        list5 = list17;
                        obj3 = null;
                        oifVar2.v = null;
                        oifVar2.w = r53;
                        oifVar2.x = null;
                        oifVar2.y = list5;
                        oifVar2.A = z4;
                        oifVar2.B = z5;
                        oifVar2.C = z6;
                        oifVar2.D = z16;
                        oifVar2.G = 4;
                        objB = yy0Var.b(wv0Var6, pifVar6, oifVar2);
                        if (objB != jc3Var) {
                            r3 = r53;
                            z23 = z16;
                            if (((woi) objB) != null) {
                                return new xhf(list5.size() + r3.size(), z23);
                            }
                            return obj3;
                        }
                    } else {
                        if (!arrayList7.isEmpty()) {
                        }
                        wv0 wv0Var7 = wv0.v;
                        r53 = arrayList7;
                        List list18 = list;
                        pif pifVar7 = new pif(r53, this, list18, null, (byte) 0);
                        list5 = list18;
                        obj3 = null;
                        oifVar2.v = null;
                        oifVar2.w = r53;
                        oifVar2.x = null;
                        oifVar2.y = list5;
                        oifVar2.A = z4;
                        oifVar2.B = z5;
                        oifVar2.C = z6;
                        oifVar2.D = z16;
                        oifVar2.G = 4;
                        objB = yy0Var.b(wv0Var7, pifVar7, oifVar2);
                        if (objB != jc3Var) {
                            r3 = r53;
                            z23 = z16;
                            if (((woi) objB) != null) {
                                return new xhf(list5.size() + r3.size(), z23);
                            }
                            return obj3;
                        }
                    }
                }
                return jc3Var;
            case 2:
                z17 = oifVar2.D;
                z20 = oifVar2.C;
                z19 = oifVar2.B;
                z18 = oifVar2.A;
                List list19 = oifVar2.x;
                List list20 = oifVar2.w;
                d26.N(objB);
                jc3Var = jc3Var2;
                list4 = list19;
                r14 = list20;
                setD1 = ql2.D1((Iterable) objB);
                oifVar2.v = null;
                oifVar2.w = r14;
                oifVar2.x = list4;
                oifVar2.y = setD1;
                oifVar2.A = z18;
                oifVar2.B = z19;
                oifVar2.C = z20;
                oifVar2.D = z17;
                oifVar2.G = 3;
                z21 = z19;
                objP = q0bVar.p(21600000L, oifVar2);
                if (objP != jc3Var) {
                    z22 = z21;
                    objB = objP;
                    r15 = r14;
                    Set set3 = (Set) objB;
                    ArrayList arrayList11 = new ArrayList();
                    while (r5.hasNext()) {
                        str5 = (String) obj7;
                        if (!setD1.contains(str5)) {
                        }
                    }
                    ?? r4 = r15;
                    z16 = z17;
                    arrayList7 = r4;
                    list = arrayList11;
                    z4 = z18;
                    z6 = z20;
                    z5 = z22;
                    if (!arrayList7.isEmpty()) {
                    }
                    wv0 wv0Var8 = wv0.v;
                    r53 = arrayList7;
                    List list110 = list;
                    pif pifVar8 = new pif(r53, this, list110, null, (byte) 0);
                    list5 = list110;
                    obj3 = null;
                    oifVar2.v = null;
                    oifVar2.w = r53;
                    oifVar2.x = null;
                    oifVar2.y = list5;
                    oifVar2.A = z4;
                    oifVar2.B = z5;
                    oifVar2.C = z6;
                    oifVar2.D = z16;
                    oifVar2.G = 4;
                    objB = yy0Var.b(wv0Var8, pifVar8, oifVar2);
                    if (objB != jc3Var) {
                        r3 = r53;
                        z23 = z16;
                        if (((woi) objB) != null) {
                            return new xhf(list5.size() + r3.size(), z23);
                        }
                        return obj3;
                    }
                    break;
                }
                return jc3Var;
            case 3:
                z17 = oifVar2.D;
                z20 = oifVar2.C;
                z22 = oifVar2.B;
                z18 = oifVar2.A;
                setD1 = (Set) oifVar2.y;
                list4 = oifVar2.x;
                List list21 = oifVar2.w;
                d26.N(objB);
                r15 = list21;
                jc3Var = jc3Var2;
                Set set4 = (Set) objB;
                ArrayList arrayList12 = new ArrayList();
                while (r5.hasNext()) {
                    str5 = (String) obj7;
                    if (!setD1.contains(str5)) {
                    }
                }
                ?? r5 = r15;
                z16 = z17;
                arrayList7 = r5;
                list = arrayList12;
                z4 = z18;
                z6 = z20;
                z5 = z22;
                if (!arrayList7.isEmpty()) {
                    break;
                }
                wv0 wv0Var9 = wv0.v;
                r53 = arrayList7;
                List list111 = list;
                pif pifVar9 = new pif(r53, this, list111, null, (byte) 0);
                list5 = list111;
                obj3 = null;
                oifVar2.v = null;
                oifVar2.w = r53;
                oifVar2.x = null;
                oifVar2.y = list5;
                oifVar2.A = z4;
                oifVar2.B = z5;
                oifVar2.C = z6;
                oifVar2.D = z16;
                oifVar2.G = 4;
                objB = yy0Var.b(wv0Var9, pifVar9, oifVar2);
                if (objB != jc3Var) {
                    r3 = r53;
                    z23 = z16;
                    if (((woi) objB) != null) {
                        return new xhf(list5.size() + r3.size(), z23);
                    }
                    return obj3;
                }
                return jc3Var;
            case 4:
                z23 = oifVar2.D;
                list5 = (List) oifVar2.y;
                List list22 = oifVar2.w;
                d26.N(objB);
                obj3 = null;
                r3 = list22;
                if (((woi) objB) != null) {
                    return new xhf(list5.size() + r3.size(), z23);
                }
                return obj3;
            case 5:
                z11 = oifVar2.D;
                z12 = oifVar2.C;
                z13 = oifVar2.B;
                z14 = oifVar2.A;
                List list23 = (List) oifVar2.y;
                List list24 = oifVar2.x;
                d26.N(objB);
                jc3Var = jc3Var2;
                list3 = list23;
                list2 = list24;
                setD2 = ql2.D1((Iterable) objB);
                oifVar2.v = null;
                oifVar2.w = null;
                oifVar2.x = list2;
                oifVar2.y = list3;
                oifVar2.z = setD2;
                oifVar2.A = z14;
                oifVar2.B = z13;
                oifVar2.C = z12;
                oifVar2.D = z11;
                oifVar2.G = 6;
                z24 = z13;
                objP2 = q0bVar.p(21600000L, oifVar2);
                if (objP2 != jc3Var) {
                    z25 = z24;
                    objB = objP2;
                    list10 = list2;
                    Set set5 = (Set) objB;
                    ArrayList arrayList13 = new ArrayList();
                    while (r5.hasNext()) {
                        str6 = (String) obj10;
                        if (!setD2.contains(str6)) {
                        }
                    }
                    List list112 = list10;
                    z9 = z11;
                    list6 = list112;
                    list = arrayList13;
                    z4 = z14;
                    z6 = z12;
                    z10 = z25;
                    if (!list6.isEmpty()) {
                    }
                    wv0 wv0Var10 = wv0.v;
                    list7 = list6;
                    List list113 = list;
                    pif pifVar10 = new pif(list7, this, list113, null, (byte) 1);
                    list8 = list113;
                    obj3 = null;
                    oifVar2.v = null;
                    oifVar2.w = null;
                    oifVar2.x = list7;
                    oifVar2.y = null;
                    oifVar2.z = list8;
                    oifVar2.A = z4;
                    oifVar2.B = z10;
                    oifVar2.C = z6;
                    oifVar2.D = z9;
                    oifVar2.G = 7;
                    objB = yy0Var.b(wv0Var10, pifVar10, oifVar2);
                    if (objB != jc3Var) {
                        list9 = list7;
                        z26 = z9;
                        if (((woi) objB) != null) {
                            return new xhf(list8.size() + list9.size(), z26);
                        }
                        return obj3;
                    }
                    break;
                }
                return jc3Var;
            case 6:
                z11 = oifVar2.D;
                z12 = oifVar2.C;
                z25 = oifVar2.B;
                z14 = oifVar2.A;
                setD2 = (Set) oifVar2.z;
                list3 = (List) oifVar2.y;
                List list25 = oifVar2.x;
                d26.N(objB);
                list10 = list25;
                jc3Var = jc3Var2;
                Set set6 = (Set) objB;
                ArrayList arrayList14 = new ArrayList();
                while (r5.hasNext()) {
                    str6 = (String) obj10;
                    if (!setD2.contains(str6)) {
                    }
                }
                List list114 = list10;
                z9 = z11;
                list6 = list114;
                list = arrayList14;
                z4 = z14;
                z6 = z12;
                z10 = z25;
                if (!list6.isEmpty()) {
                    break;
                }
                wv0 wv0Var11 = wv0.v;
                list7 = list6;
                List list115 = list;
                pif pifVar11 = new pif(list7, this, list115, null, (byte) 1);
                list8 = list115;
                obj3 = null;
                oifVar2.v = null;
                oifVar2.w = null;
                oifVar2.x = list7;
                oifVar2.y = null;
                oifVar2.z = list8;
                oifVar2.A = z4;
                oifVar2.B = z10;
                oifVar2.C = z6;
                oifVar2.D = z9;
                oifVar2.G = 7;
                objB = yy0Var.b(wv0Var11, pifVar11, oifVar2);
                if (objB != jc3Var) {
                    list9 = list7;
                    z26 = z9;
                    if (((woi) objB) != null) {
                        return new xhf(list8.size() + list9.size(), z26);
                    }
                    return obj3;
                }
                return jc3Var;
            case 7:
                z26 = oifVar2.D;
                list8 = (List) oifVar2.z;
                List list26 = oifVar2.x;
                d26.N(objB);
                obj3 = null;
                list9 = list26;
                if (((woi) objB) != null) {
                    return new xhf(list8.size() + list9.size(), z26);
                }
                return obj3;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0103  */
    /* JADX WARN: Code duplicated, block: B:35:0x014d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0160 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:43:0x016c  */
    /* JADX WARN: Code duplicated, block: B:63:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x01e5 -> B:61:0x01e7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x01f1 -> B:31:0x00fd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object n(defpackage.w2f r18, defpackage.cof r19, boolean r20, boolean r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gjf.n(w2f, cof, boolean, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(String str, String str2, boolean z, emf emfVar, la3 la3Var) {
        rif rifVar;
        if (la3Var instanceof rif) {
            rifVar = (rif) la3Var;
            int i = rifVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                rifVar.A = i - Integer.MIN_VALUE;
            } else {
                rifVar = new rif(this, la3Var);
            }
        } else {
            rifVar = new rif(this, la3Var);
        }
        Object objC = rifVar.y;
        int i2 = rifVar.A;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objC);
            rifVar.v = emfVar;
            rifVar.w = this;
            rifVar.x = z;
            rifVar.A = 1;
            objC = c(str, str2, emfVar, rifVar);
            if (objC != jc3Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objC);
                return objC;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = rifVar.x;
        this = rifVar.w;
        emfVar = rifVar.v;
        d26.N(objC);
        rifVar.v = null;
        rifVar.w = null;
        rifVar.x = z;
        rifVar.A = 2;
        Object objF = this.f((aif) objC, z, emfVar, rifVar);
        return objF == jc3Var ? jc3Var : objF;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:52:0x0100  */
    /* JADX WARN: Code duplicated, block: B:55:0x0114  */
    /* JADX WARN: Code duplicated, block: B:58:0x0121  */
    /* JADX WARN: Code duplicated, block: B:62:0x0135  */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public final Object p(String str, boolean z, emf emfVar, la3 la3Var) {
        sif sifVar;
        boolean z2;
        x3f x3fVar;
        emf emfVar2;
        boolean z3;
        whf whfVar;
        List listA;
        List list;
        emf emfVar3;
        x3f x3fVar2;
        boolean z4;
        whf whfVar2;
        whf whfVar3;
        List listB;
        Object objD;
        whf whfVar4;
        whf whfVar5;
        gjf gjfVar = this;
        emf emfVar4 = emfVar;
        String str2 = gjfVar.p.a;
        if (la3Var instanceof sif) {
            sifVar = (sif) la3Var;
            int i = sifVar.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                sifVar.C = i - Integer.MIN_VALUE;
            } else {
                sifVar = new sif(gjfVar, la3Var);
            }
        } else {
            sifVar = new sif(gjfVar, la3Var);
        }
        Object objE = sifVar.A;
        int i2 = sifVar.C;
        List list2 = mp4.q;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objE);
                vof vofVar = gjfVar.a;
                String str3 = emfVar4 == emf.q ? null : "yes";
                sifVar.v = emfVar4;
                z2 = z;
                sifVar.z = z2;
                sifVar.C = 1;
                objE = vof.e(vofVar, str, str3, sifVar);
                if (objE != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 == 1) {
                boolean z5 = sifVar.z;
                emf emfVar5 = sifVar.v;
                d26.N(objE);
                z2 = z5;
                emfVar4 = emfVar5;
            } else {
                if (i2 == 2) {
                    boolean z6 = sifVar.z;
                    x3f x3fVar3 = sifVar.w;
                    emfVar2 = sifVar.v;
                    d26.N(objE);
                    x3fVar = x3fVar3;
                    z3 = z6;
                    whfVar = (whf) objE;
                    listA = x3fVar.a();
                    if (listA == null) {
                        list = list2;
                    } else {
                        list = listA;
                    }
                    sifVar.v = emfVar2;
                    sifVar.w = x3fVar;
                    sifVar.x = whfVar;
                    sifVar.z = z3;
                    sifVar.C = 3;
                    gjfVar = this;
                    objE = gjfVar.e(list, true, z3, emfVar2, sifVar);
                    if (objE != jc3Var) {
                        x3f x3fVar4 = x3fVar;
                        emfVar3 = emfVar2;
                        x3fVar2 = x3fVar4;
                        z4 = z3;
                        whfVar2 = whfVar;
                        whfVar3 = (whf) objE;
                        listB = x3fVar2.b();
                        if (listB != null) {
                            list2 = listB;
                        }
                        sifVar.v = null;
                        sifVar.w = null;
                        sifVar.x = whfVar2;
                        sifVar.y = whfVar3;
                        sifVar.z = z4;
                        sifVar.C = 4;
                        objD = gjfVar.d(list2, z4, emfVar3, sifVar);
                        if (objD != jc3Var) {
                            objE = objD;
                            whfVar4 = whfVar3;
                            whfVar5 = whfVar2;
                        }
                    }
                    return jc3Var;
                }
                if (i2 == 3) {
                    z4 = sifVar.z;
                    whfVar2 = sifVar.x;
                    x3fVar2 = sifVar.w;
                    emfVar3 = sifVar.v;
                    d26.N(objE);
                    whfVar3 = (whf) objE;
                    listB = x3fVar2.b();
                    if (listB != null) {
                        list2 = listB;
                    }
                    sifVar.v = null;
                    sifVar.w = null;
                    sifVar.x = whfVar2;
                    sifVar.y = whfVar3;
                    sifVar.z = z4;
                    sifVar.C = 4;
                    objD = gjfVar.d(list2, z4, emfVar3, sifVar);
                    if (objD != jc3Var) {
                        objE = objD;
                        whfVar4 = whfVar3;
                        whfVar5 = whfVar2;
                    }
                    return jc3Var;
                }
                if (i2 != 4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                whfVar4 = sifVar.y;
                whfVar5 = sifVar.x;
                d26.N(objE);
            }
            vhf vhfVar = (vhf) objE;
            return new bif("unified", whfVar5.a() + whfVar4.a() + vhfVar.a(), true, null, new uhf(cce.n0(whfVar5.d(), whfVar4.d()), cce.n0(whfVar5.c(), whfVar4.c()), cce.n0(whfVar5.b(), whfVar4.b()), vhfVar.c(), vhfVar.b()), 8);
            pbd pbdVar = (pbd) objE;
            boolean zA = pbdVar.a();
            int i3 = pbdVar.a;
            if (!zA) {
                leg.X0(str2, null, "Simkl unified pull failed: HTTP " + i3, false);
                return new bif("unified", 0, false, "HTTP " + i3, null, 16);
            }
            x3fVar = (x3f) pbdVar.d;
            if (x3fVar == null) {
                return new bif("unified", 0, true, null, null, 24);
            }
            List listC = x3fVar.c();
            if (listC == null) {
                listC = list2;
            }
            sifVar.v = emfVar4;
            sifVar.w = x3fVar;
            sifVar.z = z2;
            sifVar.C = 2;
            emfVar2 = emfVar4;
            z3 = z2;
            objE = gjfVar.e(listC, false, z3, emfVar2, sifVar);
            if (objE != jc3Var) {
                whfVar = (whf) objE;
                listA = x3fVar.a();
                if (listA == null) {
                    list = list2;
                } else {
                    list = listA;
                }
                sifVar.v = emfVar2;
                sifVar.w = x3fVar;
                sifVar.x = whfVar;
                sifVar.z = z3;
                sifVar.C = 3;
                gjfVar = this;
                objE = gjfVar.e(list, true, z3, emfVar2, sifVar);
                if (objE != jc3Var) {
                    x3f x3fVar5 = x3fVar;
                    emfVar3 = emfVar2;
                    x3fVar2 = x3fVar5;
                    z4 = z3;
                    whfVar2 = whfVar;
                    whfVar3 = (whf) objE;
                    listB = x3fVar2.b();
                    if (listB != null) {
                        list2 = listB;
                    }
                    sifVar.v = null;
                    sifVar.w = null;
                    sifVar.x = whfVar2;
                    sifVar.y = whfVar3;
                    sifVar.z = z4;
                    sifVar.C = 4;
                    objD = gjfVar.d(list2, z4, emfVar3, sifVar);
                    if (objD != jc3Var) {
                        objE = objD;
                        whfVar4 = whfVar3;
                        whfVar5 = whfVar2;
                        vhf vhfVar2 = (vhf) objE;
                        return new bif("unified", whfVar5.a() + whfVar4.a() + vhfVar2.a(), true, null, new uhf(cce.n0(whfVar5.d(), whfVar4.d()), cce.n0(whfVar5.c(), whfVar4.c()), cce.n0(whfVar5.b(), whfVar4.b()), vhfVar2.c(), vhfVar2.b()), 8);
                    }
                }
            }
            return jc3Var;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(str2, "pullUnifiedDelta failed", e2);
            return new bif("unified", 0, false, e2.getMessage(), null, 16);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0328  */
    /* JADX WARN: Code duplicated, block: B:101:0x032d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0330  */
    /* JADX WARN: Code duplicated, block: B:104:0x0334  */
    /* JADX WARN: Code duplicated, block: B:107:0x0342  */
    /* JADX WARN: Code duplicated, block: B:110:0x0357  */
    /* JADX WARN: Code duplicated, block: B:113:0x037f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0456  */
    /* JADX WARN: Code duplicated, block: B:135:0x0482  */
    /* JADX WARN: Code duplicated, block: B:138:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:156:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0291 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x02f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x02e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x02d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0175  */
    /* JADX WARN: Code duplicated, block: B:39:0x0182  */
    /* JADX WARN: Code duplicated, block: B:41:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:43:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:46:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:48:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:51:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:58:0x020f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0224  */
    /* JADX WARN: Code duplicated, block: B:64:0x0234  */
    /* JADX WARN: Code duplicated, block: B:65:0x0239  */
    /* JADX WARN: Code duplicated, block: B:68:0x0244  */
    /* JADX WARN: Code duplicated, block: B:69:0x0248 A[PHI: r21 r28
      0x0248: PHI (r21v4 java.util.ArrayList) = (r21v2 java.util.ArrayList), (r21v6 java.util.ArrayList) binds: [B:67:0x0242, B:59:0x0221] A[DONT_GENERATE, DONT_INLINE]
      0x0248: PHI (r28v5 int) = (r28v3 int), (r28v6 int) binds: [B:67:0x0242, B:59:0x0221] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x0258  */
    /* JADX WARN: Code duplicated, block: B:76:0x0263  */
    /* JADX WARN: Code duplicated, block: B:78:0x0275  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x028d  */
    /* JADX WARN: Code duplicated, block: B:85:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:87:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:90:0x02de  */
    /* JADX WARN: Code duplicated, block: B:98:0x030a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v21, types: [enf, java.lang.String, java.util.ArrayList, java.util.Set] */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v26, types: [enf, java.lang.String, java.util.ArrayList, java.util.List, java.util.Set] */
    /* JADX WARN: Type inference failed for: r14v27, types: [enf, java.lang.String, java.util.ArrayList, java.util.List, java.util.Set] */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:138:0x04ab -> B:14:0x0067). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object q(defpackage.enf r27, java.lang.String r28, defpackage.la3 r29) {
        /*
            Method dump skipped, instruction units count: 1290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gjf.q(enf, java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00be  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:0: B:34:0x00ca->B:44:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(de6 de6Var, wh9 wh9Var, Set set, la3 la3Var) {
        uif uifVar;
        List list;
        de6 de6Var2;
        Set set2;
        ArrayList arrayList;
        Iterator it;
        wh9 wh9Var2;
        de6 de6Var3;
        String str;
        List list2;
        if (la3Var instanceof uif) {
            uifVar = (uif) la3Var;
            int i = uifVar.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                uifVar.C = i - Integer.MIN_VALUE;
            } else {
                uifVar = new uif(this, la3Var);
            }
        } else {
            uifVar = new uif(this, la3Var);
        }
        Object objG = uifVar.A;
        int i2 = uifVar.C;
        sc6 sc6Var = this.h;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objG);
            uifVar.v = de6Var;
            uifVar.w = wh9Var;
            uifVar.x = set;
            uifVar.C = 1;
            objG = sc6Var.g(de6Var, wh9Var, uifVar);
            if (objG != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            set = uifVar.x;
            wh9Var = uifVar.w;
            de6Var = uifVar.v;
            d26.N(objG);
        } else {
            if (i2 == 2) {
                list = uifVar.y;
                set2 = uifVar.x;
                wh9Var = uifVar.w;
                de6Var2 = uifVar.v;
                d26.N(objG);
                Set set3 = (Set) objG;
                arrayList = new ArrayList();
                for (Object obj : list) {
                    str = (String) obj;
                    if (set2.contains(str) && !set3.contains(str)) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    it = ql2.D0(arrayList, 900).iterator();
                    wh9Var2 = wh9Var;
                    de6Var3 = de6Var2;
                }
                return woi.a;
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = uifVar.z;
            Set set4 = uifVar.x;
            wh9Var2 = uifVar.w;
            de6Var3 = uifVar.v;
            d26.N(objG);
        }
        while (it.hasNext()) {
            list2 = (List) it.next();
            uifVar.v = de6Var3;
            uifVar.w = wh9Var2;
            uifVar.x = null;
            uifVar.y = null;
            uifVar.z = it;
            uifVar.C = 3;
            if (sc6Var.c(de6Var3, wh9Var2, list2, uifVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
        List list3 = (List) objG;
        uifVar.v = de6Var;
        uifVar.w = wh9Var;
        uifVar.x = set;
        uifVar.y = list3;
        uifVar.C = 2;
        Object objN = this.n.n(21600000L, uifVar);
        if (objN != jc3Var) {
            objG = objN;
            list = list3;
            Set set5 = set;
            de6Var2 = de6Var;
            set2 = set5;
            Set set6 = (Set) objG;
            arrayList = new ArrayList();
            while (r10.hasNext()) {
                str = (String) obj;
                if (set2.contains(str)) {
                }
            }
            if (!arrayList.isEmpty()) {
                it = ql2.D0(arrayList, 900).iterator();
                wh9Var2 = wh9Var;
                de6Var3 = de6Var2;
                while (it.hasNext()) {
                    list2 = (List) it.next();
                    uifVar.v = de6Var3;
                    uifVar.w = wh9Var2;
                    uifVar.x = null;
                    uifVar.y = null;
                    uifVar.z = it;
                    uifVar.C = 3;
                    if (sc6Var.c(de6Var3, wh9Var2, list2, uifVar) == jc3Var) {
                    }
                }
            }
            return woi.a;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f5 A[PHI: r13
      0x00f5: PHI (r13v16 java.util.Set) = (r13v11 java.util.Set), (r13v20 java.util.Set) binds: [B:29:0x00f3, B:16:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x0105 A[PHI: r13 r14
      0x0105: PHI (r13v21 java.util.Set) = (r13v16 java.util.Set), (r13v26 java.util.Set) binds: [B:31:0x0103, B:15:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0105: PHI (r14v19 java.lang.Object) = (r14v18 java.lang.Object), (r14v1 java.lang.Object) binds: [B:31:0x0103, B:15:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x0120  */
    /* JADX WARN: Code duplicated, block: B:37:0x013f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0152, code lost:
    
        if (r(defpackage.de6.t, r14, r13, r0) == r8) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(java.util.Set r13, defpackage.la3 r14) {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gjf.s(java.util.Set, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00ea A[PHI: r0 r14 r15
      0x00ea: PHI (r0v7 java.util.Collection) = (r0v6 java.util.Collection), (r0v9 java.util.Collection) binds: [B:26:0x0125, B:20:0x00db] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r14v4 java.util.Set) = (r14v1 java.util.Set), (r14v7 java.util.Set) binds: [B:26:0x0125, B:20:0x00db] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r15v13 java.lang.Object) = (r15v12 java.lang.Object), (r15v1 java.lang.Object) binds: [B:26:0x0125, B:20:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x0185  */
    /* JADX WARN: Code duplicated, block: B:39:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:42:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x01c0 -> B:35:0x017f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0241 -> B:44:0x01c6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object t(java.util.Set r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gjf.t(java.util.Set, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:0: B:34:0x00bf->B:44:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(Set set, la3 la3Var) {
        yif yifVar;
        Set set2;
        ArrayList arrayList;
        Iterator it;
        String str;
        List list;
        if (la3Var instanceof yif) {
            yifVar = (yif) la3Var;
            int i = yifVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                yifVar.A = i - Integer.MIN_VALUE;
            } else {
                yifVar = new yif(this, la3Var);
            }
        } else {
            yifVar = new yif(this, la3Var);
        }
        Object objH = yifVar.y;
        int i2 = yifVar.A;
        mv9 mv9Var = this.g;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objH);
            yifVar.v = set;
            yifVar.A = 1;
            objH = mv9Var.h(yifVar);
            if (objH != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            set = yifVar.v;
            d26.N(objH);
        } else {
            if (i2 == 2) {
                set2 = yifVar.w;
                set = yifVar.v;
                d26.N(objH);
                Set set3 = (Set) objH;
                arrayList = new ArrayList();
                for (Object obj : set2) {
                    str = (String) obj;
                    if (set.contains(str) && !set3.contains(str)) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    it = ql2.D0(arrayList, 900).iterator();
                }
                return woi.a;
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = yifVar.x;
            Set set4 = yifVar.w;
            Set set5 = yifVar.v;
            d26.N(objH);
        }
        while (it.hasNext()) {
            list = (List) it.next();
            yifVar.v = null;
            yifVar.w = null;
            yifVar.x = it;
            yifVar.A = 3;
            if (mv9Var.r(list, yifVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
        Set setD1 = ql2.D1((Iterable) objH);
        yifVar.v = set;
        yifVar.w = setD1;
        yifVar.A = 2;
        Object objR = this.n.r(21600000L, yifVar);
        if (objR != jc3Var) {
            objH = objR;
            set2 = setD1;
            Set set6 = (Set) objH;
            arrayList = new ArrayList();
            while (r10.hasNext()) {
                str = (String) obj;
                if (set.contains(str)) {
                }
            }
            if (!arrayList.isEmpty()) {
                it = ql2.D0(arrayList, 900).iterator();
                while (it.hasNext()) {
                    list = (List) it.next();
                    yifVar.v = null;
                    yifVar.w = null;
                    yifVar.x = it;
                    yifVar.A = 3;
                    if (mv9Var.r(list, yifVar) == jc3Var) {
                    }
                }
            }
            return woi.a;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(uhf uhfVar, la3 la3Var) {
        zif zifVar;
        if (la3Var instanceof zif) {
            zifVar = (zif) la3Var;
            int i = zifVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                zifVar.x = i - Integer.MIN_VALUE;
            } else {
                zifVar = new zif(this, la3Var);
            }
        } else {
            zifVar = new zif(this, la3Var);
        }
        Object obj = zifVar.v;
        int i2 = zifVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            wv0 wv0Var = wv0.v;
            il2 il2Var = new il2((byte) 9, ja3Var, this, uhfVar);
            zifVar.x = 1;
            Object objB = this.c.b(wv0Var, il2Var, zifVar);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0225 A[Catch: Exception -> 0x038e, CancellationException -> 0x039e, TryCatch #0 {Exception -> 0x038e, blocks: (B:13:0x003b, B:16:0x004a, B:19:0x0060, B:22:0x007a, B:25:0x009b, B:84:0x01dc, B:86:0x01e4, B:87:0x01f7, B:89:0x0202, B:95:0x020f, B:96:0x0213, B:98:0x0219, B:100:0x0225, B:102:0x022b, B:104:0x0231, B:109:0x0248, B:113:0x0252, B:114:0x0256, B:116:0x025c, B:118:0x0268, B:120:0x026e, B:122:0x0274, B:125:0x0287, B:127:0x028d, B:131:0x0297, B:132:0x02a0, B:134:0x02a6, B:136:0x02b2, B:138:0x02b8, B:140:0x02be, B:143:0x02d0, B:145:0x02d6, B:28:0x00bb, B:58:0x017f, B:61:0x0185, B:67:0x0192, B:73:0x019f, B:80:0x01ae, B:31:0x00cf, B:55:0x0154, B:34:0x00dc, B:52:0x012d, B:37:0x00e6, B:39:0x00ec, B:41:0x00f2, B:43:0x00f8, B:45:0x00fe, B:47:0x0104, B:49:0x010a), top: B:175:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x023f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0248 A[Catch: Exception -> 0x038e, CancellationException -> 0x039e, TryCatch #0 {Exception -> 0x038e, blocks: (B:13:0x003b, B:16:0x004a, B:19:0x0060, B:22:0x007a, B:25:0x009b, B:84:0x01dc, B:86:0x01e4, B:87:0x01f7, B:89:0x0202, B:95:0x020f, B:96:0x0213, B:98:0x0219, B:100:0x0225, B:102:0x022b, B:104:0x0231, B:109:0x0248, B:113:0x0252, B:114:0x0256, B:116:0x025c, B:118:0x0268, B:120:0x026e, B:122:0x0274, B:125:0x0287, B:127:0x028d, B:131:0x0297, B:132:0x02a0, B:134:0x02a6, B:136:0x02b2, B:138:0x02b8, B:140:0x02be, B:143:0x02d0, B:145:0x02d6, B:28:0x00bb, B:58:0x017f, B:61:0x0185, B:67:0x0192, B:73:0x019f, B:80:0x01ae, B:31:0x00cf, B:55:0x0154, B:34:0x00dc, B:52:0x012d, B:37:0x00e6, B:39:0x00ec, B:41:0x00f2, B:43:0x00f8, B:45:0x00fe, B:47:0x0104, B:49:0x010a), top: B:175:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x024d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0250  */
    /* JADX WARN: Code duplicated, block: B:116:0x025c A[Catch: Exception -> 0x038e, CancellationException -> 0x039e, TryCatch #0 {Exception -> 0x038e, blocks: (B:13:0x003b, B:16:0x004a, B:19:0x0060, B:22:0x007a, B:25:0x009b, B:84:0x01dc, B:86:0x01e4, B:87:0x01f7, B:89:0x0202, B:95:0x020f, B:96:0x0213, B:98:0x0219, B:100:0x0225, B:102:0x022b, B:104:0x0231, B:109:0x0248, B:113:0x0252, B:114:0x0256, B:116:0x025c, B:118:0x0268, B:120:0x026e, B:122:0x0274, B:125:0x0287, B:127:0x028d, B:131:0x0297, B:132:0x02a0, B:134:0x02a6, B:136:0x02b2, B:138:0x02b8, B:140:0x02be, B:143:0x02d0, B:145:0x02d6, B:28:0x00bb, B:58:0x017f, B:61:0x0185, B:67:0x0192, B:73:0x019f, B:80:0x01ae, B:31:0x00cf, B:55:0x0154, B:34:0x00dc, B:52:0x012d, B:37:0x00e6, B:39:0x00ec, B:41:0x00f2, B:43:0x00f8, B:45:0x00fe, B:47:0x0104, B:49:0x010a), top: B:175:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0268 A[Catch: Exception -> 0x038e, CancellationException -> 0x039e, TryCatch #0 {Exception -> 0x038e, blocks: (B:13:0x003b, B:16:0x004a, B:19:0x0060, B:22:0x007a, B:25:0x009b, B:84:0x01dc, B:86:0x01e4, B:87:0x01f7, B:89:0x0202, B:95:0x020f, B:96:0x0213, B:98:0x0219, B:100:0x0225, B:102:0x022b, B:104:0x0231, B:109:0x0248, B:113:0x0252, B:114:0x0256, B:116:0x025c, B:118:0x0268, B:120:0x026e, B:122:0x0274, B:125:0x0287, B:127:0x028d, B:131:0x0297, B:132:0x02a0, B:134:0x02a6, B:136:0x02b2, B:138:0x02b8, B:140:0x02be, B:143:0x02d0, B:145:0x02d6, B:28:0x00bb, B:58:0x017f, B:61:0x0185, B:67:0x0192, B:73:0x019f, B:80:0x01ae, B:31:0x00cf, B:55:0x0154, B:34:0x00dc, B:52:0x012d, B:37:0x00e6, B:39:0x00ec, B:41:0x00f2, B:43:0x00f8, B:45:0x00fe, B:47:0x0104, B:49:0x010a), top: B:175:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0282  */
    /* JADX WARN: Code duplicated, block: B:127:0x028d A[Catch: Exception -> 0x038e, CancellationException -> 0x039e, TryCatch #0 {Exception -> 0x038e, blocks: (B:13:0x003b, B:16:0x004a, B:19:0x0060, B:22:0x007a, B:25:0x009b, B:84:0x01dc, B:86:0x01e4, B:87:0x01f7, B:89:0x0202, B:95:0x020f, B:96:0x0213, B:98:0x0219, B:100:0x0225, B:102:0x022b, B:104:0x0231, B:109:0x0248, B:113:0x0252, B:114:0x0256, B:116:0x025c, B:118:0x0268, B:120:0x026e, B:122:0x0274, B:125:0x0287, B:127:0x028d, B:131:0x0297, B:132:0x02a0, B:134:0x02a6, B:136:0x02b2, B:138:0x02b8, B:140:0x02be, B:143:0x02d0, B:145:0x02d6, B:28:0x00bb, B:58:0x017f, B:61:0x0185, B:67:0x0192, B:73:0x019f, B:80:0x01ae, B:31:0x00cf, B:55:0x0154, B:34:0x00dc, B:52:0x012d, B:37:0x00e6, B:39:0x00ec, B:41:0x00f2, B:43:0x00f8, B:45:0x00fe, B:47:0x0104, B:49:0x010a), top: B:175:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0292  */
    /* JADX WARN: Code duplicated, block: B:130:0x0295  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a6 A[Catch: Exception -> 0x038e, CancellationException -> 0x039e, TryCatch #0 {Exception -> 0x038e, blocks: (B:13:0x003b, B:16:0x004a, B:19:0x0060, B:22:0x007a, B:25:0x009b, B:84:0x01dc, B:86:0x01e4, B:87:0x01f7, B:89:0x0202, B:95:0x020f, B:96:0x0213, B:98:0x0219, B:100:0x0225, B:102:0x022b, B:104:0x0231, B:109:0x0248, B:113:0x0252, B:114:0x0256, B:116:0x025c, B:118:0x0268, B:120:0x026e, B:122:0x0274, B:125:0x0287, B:127:0x028d, B:131:0x0297, B:132:0x02a0, B:134:0x02a6, B:136:0x02b2, B:138:0x02b8, B:140:0x02be, B:143:0x02d0, B:145:0x02d6, B:28:0x00bb, B:58:0x017f, B:61:0x0185, B:67:0x0192, B:73:0x019f, B:80:0x01ae, B:31:0x00cf, B:55:0x0154, B:34:0x00dc, B:52:0x012d, B:37:0x00e6, B:39:0x00ec, B:41:0x00f2, B:43:0x00f8, B:45:0x00fe, B:47:0x0104, B:49:0x010a), top: B:175:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x02b2 A[Catch: Exception -> 0x038e, CancellationException -> 0x039e, TryCatch #0 {Exception -> 0x038e, blocks: (B:13:0x003b, B:16:0x004a, B:19:0x0060, B:22:0x007a, B:25:0x009b, B:84:0x01dc, B:86:0x01e4, B:87:0x01f7, B:89:0x0202, B:95:0x020f, B:96:0x0213, B:98:0x0219, B:100:0x0225, B:102:0x022b, B:104:0x0231, B:109:0x0248, B:113:0x0252, B:114:0x0256, B:116:0x025c, B:118:0x0268, B:120:0x026e, B:122:0x0274, B:125:0x0287, B:127:0x028d, B:131:0x0297, B:132:0x02a0, B:134:0x02a6, B:136:0x02b2, B:138:0x02b8, B:140:0x02be, B:143:0x02d0, B:145:0x02d6, B:28:0x00bb, B:58:0x017f, B:61:0x0185, B:67:0x0192, B:73:0x019f, B:80:0x01ae, B:31:0x00cf, B:55:0x0154, B:34:0x00dc, B:52:0x012d, B:37:0x00e6, B:39:0x00ec, B:41:0x00f2, B:43:0x00f8, B:45:0x00fe, B:47:0x0104, B:49:0x010a), top: B:175:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:143:0x02d0 A[Catch: Exception -> 0x038e, CancellationException -> 0x039e, TryCatch #0 {Exception -> 0x038e, blocks: (B:13:0x003b, B:16:0x004a, B:19:0x0060, B:22:0x007a, B:25:0x009b, B:84:0x01dc, B:86:0x01e4, B:87:0x01f7, B:89:0x0202, B:95:0x020f, B:96:0x0213, B:98:0x0219, B:100:0x0225, B:102:0x022b, B:104:0x0231, B:109:0x0248, B:113:0x0252, B:114:0x0256, B:116:0x025c, B:118:0x0268, B:120:0x026e, B:122:0x0274, B:125:0x0287, B:127:0x028d, B:131:0x0297, B:132:0x02a0, B:134:0x02a6, B:136:0x02b2, B:138:0x02b8, B:140:0x02be, B:143:0x02d0, B:145:0x02d6, B:28:0x00bb, B:58:0x017f, B:61:0x0185, B:67:0x0192, B:73:0x019f, B:80:0x01ae, B:31:0x00cf, B:55:0x0154, B:34:0x00dc, B:52:0x012d, B:37:0x00e6, B:39:0x00ec, B:41:0x00f2, B:43:0x00f8, B:45:0x00fe, B:47:0x0104, B:49:0x010a), top: B:175:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x031a  */
    /* JADX WARN: Code duplicated, block: B:153:0x0326 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x0328 A[Catch: Exception -> 0x038c, CancellationException -> 0x039e, TryCatch #1 {Exception -> 0x038c, blocks: (B:161:0x036a, B:158:0x034a, B:150:0x0320, B:154:0x0328, B:147:0x02fb), top: B:176:0x02fb }] */
    /* JADX WARN: Code duplicated, block: B:158:0x034a A[Catch: Exception -> 0x038c, CancellationException -> 0x039e, TryCatch #1 {Exception -> 0x038c, blocks: (B:161:0x036a, B:158:0x034a, B:150:0x0320, B:154:0x0328, B:147:0x02fb), top: B:176:0x02fb }] */
    /* JADX WARN: Code duplicated, block: B:161:0x036a A[Catch: Exception -> 0x038c, CancellationException -> 0x039e, TRY_LEAVE, TryCatch #1 {Exception -> 0x038c, blocks: (B:161:0x036a, B:158:0x034a, B:150:0x0320, B:154:0x0328, B:147:0x02fb), top: B:176:0x02fb }] */
    /* JADX WARN: Code duplicated, block: B:186:0x02d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x014c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0178  */
    /* JADX WARN: Code duplicated, block: B:60:0x0183 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:64:0x018d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0190 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x019a  */
    /* JADX WARN: Code duplicated, block: B:72:0x019d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e4 A[Catch: Exception -> 0x038e, CancellationException -> 0x039e, TryCatch #0 {Exception -> 0x038e, blocks: (B:13:0x003b, B:16:0x004a, B:19:0x0060, B:22:0x007a, B:25:0x009b, B:84:0x01dc, B:86:0x01e4, B:87:0x01f7, B:89:0x0202, B:95:0x020f, B:96:0x0213, B:98:0x0219, B:100:0x0225, B:102:0x022b, B:104:0x0231, B:109:0x0248, B:113:0x0252, B:114:0x0256, B:116:0x025c, B:118:0x0268, B:120:0x026e, B:122:0x0274, B:125:0x0287, B:127:0x028d, B:131:0x0297, B:132:0x02a0, B:134:0x02a6, B:136:0x02b2, B:138:0x02b8, B:140:0x02be, B:143:0x02d0, B:145:0x02d6, B:28:0x00bb, B:58:0x017f, B:61:0x0185, B:67:0x0192, B:73:0x019f, B:80:0x01ae, B:31:0x00cf, B:55:0x0154, B:34:0x00dc, B:52:0x012d, B:37:0x00e6, B:39:0x00ec, B:41:0x00f2, B:43:0x00f8, B:45:0x00fe, B:47:0x0104, B:49:0x010a), top: B:175:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01f7 A[Catch: Exception -> 0x038e, CancellationException -> 0x039e, TryCatch #0 {Exception -> 0x038e, blocks: (B:13:0x003b, B:16:0x004a, B:19:0x0060, B:22:0x007a, B:25:0x009b, B:84:0x01dc, B:86:0x01e4, B:87:0x01f7, B:89:0x0202, B:95:0x020f, B:96:0x0213, B:98:0x0219, B:100:0x0225, B:102:0x022b, B:104:0x0231, B:109:0x0248, B:113:0x0252, B:114:0x0256, B:116:0x025c, B:118:0x0268, B:120:0x026e, B:122:0x0274, B:125:0x0287, B:127:0x028d, B:131:0x0297, B:132:0x02a0, B:134:0x02a6, B:136:0x02b2, B:138:0x02b8, B:140:0x02be, B:143:0x02d0, B:145:0x02d6, B:28:0x00bb, B:58:0x017f, B:61:0x0185, B:67:0x0192, B:73:0x019f, B:80:0x01ae, B:31:0x00cf, B:55:0x0154, B:34:0x00dc, B:52:0x012d, B:37:0x00e6, B:39:0x00ec, B:41:0x00f2, B:43:0x00f8, B:45:0x00fe, B:47:0x0104, B:49:0x010a), top: B:175:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0202 A[Catch: Exception -> 0x038e, CancellationException -> 0x039e, TRY_LEAVE, TryCatch #0 {Exception -> 0x038e, blocks: (B:13:0x003b, B:16:0x004a, B:19:0x0060, B:22:0x007a, B:25:0x009b, B:84:0x01dc, B:86:0x01e4, B:87:0x01f7, B:89:0x0202, B:95:0x020f, B:96:0x0213, B:98:0x0219, B:100:0x0225, B:102:0x022b, B:104:0x0231, B:109:0x0248, B:113:0x0252, B:114:0x0256, B:116:0x025c, B:118:0x0268, B:120:0x026e, B:122:0x0274, B:125:0x0287, B:127:0x028d, B:131:0x0297, B:132:0x02a0, B:134:0x02a6, B:136:0x02b2, B:138:0x02b8, B:140:0x02be, B:143:0x02d0, B:145:0x02d6, B:28:0x00bb, B:58:0x017f, B:61:0x0185, B:67:0x0192, B:73:0x019f, B:80:0x01ae, B:31:0x00cf, B:55:0x0154, B:34:0x00dc, B:52:0x012d, B:37:0x00e6, B:39:0x00ec, B:41:0x00f2, B:43:0x00f8, B:45:0x00fe, B:47:0x0104, B:49:0x010a), top: B:175:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0207  */
    /* JADX WARN: Code duplicated, block: B:94:0x020d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0219 A[Catch: Exception -> 0x038e, CancellationException -> 0x039e, TryCatch #0 {Exception -> 0x038e, blocks: (B:13:0x003b, B:16:0x004a, B:19:0x0060, B:22:0x007a, B:25:0x009b, B:84:0x01dc, B:86:0x01e4, B:87:0x01f7, B:89:0x0202, B:95:0x020f, B:96:0x0213, B:98:0x0219, B:100:0x0225, B:102:0x022b, B:104:0x0231, B:109:0x0248, B:113:0x0252, B:114:0x0256, B:116:0x025c, B:118:0x0268, B:120:0x026e, B:122:0x0274, B:125:0x0287, B:127:0x028d, B:131:0x0297, B:132:0x02a0, B:134:0x02a6, B:136:0x02b2, B:138:0x02b8, B:140:0x02be, B:143:0x02d0, B:145:0x02d6, B:28:0x00bb, B:58:0x017f, B:61:0x0185, B:67:0x0192, B:73:0x019f, B:80:0x01ae, B:31:0x00cf, B:55:0x0154, B:34:0x00dc, B:52:0x012d, B:37:0x00e6, B:39:0x00ec, B:41:0x00f2, B:43:0x00f8, B:45:0x00fe, B:47:0x0104, B:49:0x010a), top: B:175:0x0032 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:86:0x01e4, please report this as an issue */
    public final Object w(w2f w2fVar, cof cofVar, la3 la3Var) {
        ajf ajfVar;
        ef8 ef8Var;
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        Object objV;
        cof cofVar2;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        Object objV2;
        String str10;
        String str11;
        String str12;
        String str13;
        boolean z2;
        boolean z3;
        boolean z4;
        String str14;
        Object objD;
        boolean z5;
        boolean z6;
        boolean z7;
        String str15;
        cof cofVar3;
        String str16;
        pbd pbdVar;
        x3f x3fVar;
        List listC;
        List list;
        Iterator it;
        boolean z8;
        List listA;
        Iterator it2;
        ybe ybeVarF;
        List listB;
        ArrayList arrayList;
        Iterator it3;
        cof cofVar4;
        jc3 jc3Var;
        boolean z9;
        Object objB;
        boolean z10;
        cof cofVar5;
        String str17;
        boolean z11;
        String str18;
        scf scfVarD;
        String strValueOf;
        obf obfVarA;
        Long lG;
        fdf fdfVarF;
        obf obfVarB;
        Long lG2;
        fdf fdfVarF2;
        obf obfVarB2;
        Long lG3;
        String str19;
        cof cofVar6;
        cof cofVar7 = cofVar;
        if (la3Var instanceof ajf) {
            ajfVar = (ajf) la3Var;
            int i = ajfVar.G;
            if ((i & Integer.MIN_VALUE) != 0) {
                ajfVar.G = i - Integer.MIN_VALUE;
            } else {
                ajfVar = new ajf(this, la3Var);
            }
        } else {
            ajfVar = new ajf(this, la3Var);
        }
        ajf ajfVar2 = ajfVar;
        Object obj = ajfVar2.E;
        int i2 = ajfVar2.G;
        ef8 ef8Var2 = this.p;
        String str20 = "movies";
        String str21 = "anime";
        jc3 jc3Var2 = jc3.q;
        try {
            try {
                switch (i2) {
                    case 0:
                        d26.N(obj);
                        mqf mqfVarD = w2fVar.d();
                        String strC = mqfVarD != null ? mqfVarD.c() : null;
                        a4f a4fVarA = w2fVar.a();
                        String strC2 = a4fVarA != null ? a4fVarA.c() : null;
                        rgf rgfVarC = w2fVar.c();
                        String strC3 = rgfVarC != null ? rgfVarC.c() : null;
                        ajfVar2.v = cofVar7;
                        ajfVar2.w = strC;
                        ajfVar2.x = strC2;
                        ajfVar2.y = strC3;
                        ajfVar2.G = 1;
                        Object objV3 = bf3.v(new qnf(cofVar7.a.b(), cofVar7, "shows", (byte) 2), ajfVar2);
                        if (objV3 != jc3Var2) {
                            String str22 = strC3;
                            str = strC;
                            obj = objV3;
                            str2 = strC2;
                            str3 = str22;
                            str4 = (String) obj;
                            ajfVar2.v = cofVar7;
                            ajfVar2.w = str;
                            ajfVar2.x = str2;
                            ajfVar2.y = str3;
                            ajfVar2.z = str4;
                            ajfVar2.G = 2;
                            objV = bf3.v(new qnf(cofVar7.a.b(), cofVar7, "anime", (byte) 2), ajfVar2);
                            if (objV != jc3Var2) {
                                String str23 = str2;
                                cofVar2 = cofVar7;
                                str5 = str4;
                                obj = objV;
                                str6 = str;
                                str7 = str23;
                                str8 = (String) obj;
                                ajfVar2.v = cofVar2;
                                ajfVar2.w = str6;
                                ajfVar2.x = str7;
                                ajfVar2.y = str3;
                                ajfVar2.z = str5;
                                ajfVar2.A = str8;
                                ajfVar2.G = 3;
                                str9 = str5;
                                objV2 = bf3.v(new qnf(cofVar2.a.b(), cofVar2, "movies", (byte) 2), ajfVar2);
                                if (objV2 != jc3Var2) {
                                    obj = objV2;
                                    str10 = str8;
                                    str11 = str7;
                                    str12 = str3;
                                    str13 = str9;
                                    String str24 = (String) obj;
                                    if (str6 != null || (str13 != null && str13.compareTo(str6) >= 0)) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    if (str11 != null || (str10 != null && str10.compareTo(str11) >= 0)) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    if (str12 != null || (str24 != null && str24.compareTo(str12) >= 0)) {
                                        z4 = false;
                                    } else {
                                        z4 = true;
                                    }
                                    if (!z2 || z3 || z4) {
                                        vof vofVar = this.a;
                                        ajfVar2.v = cofVar2;
                                        ajfVar2.w = str6;
                                        ajfVar2.x = str11;
                                        ajfVar2.y = str12;
                                        str14 = str11;
                                        ajfVar2.z = null;
                                        ajfVar2.A = null;
                                        ajfVar2.B = z2;
                                        ajfVar2.C = z3;
                                        ajfVar2.D = z4;
                                        ajfVar2.G = 4;
                                        objD = vof.d(vofVar, ajfVar2);
                                        if (objD != jc3Var2) {
                                            boolean z12 = z2;
                                            z5 = z3;
                                            z6 = z12;
                                            z7 = z4;
                                            obj = objD;
                                            cof cofVar8 = cofVar2;
                                            str15 = str12;
                                            cofVar3 = cofVar8;
                                            str16 = str14;
                                            pbdVar = (pbd) obj;
                                            if (pbdVar.a()) {
                                                x3fVar = (x3f) pbdVar.d;
                                                ybe ybeVar = new ybe();
                                                if (x3fVar != null) {
                                                    listC = x3fVar.c();
                                                } else {
                                                    listC = null;
                                                }
                                                list = mp4.q;
                                                if (listC == null) {
                                                    listC = list;
                                                }
                                                it = listC.iterator();
                                                while (it.hasNext()) {
                                                    fdfVarF2 = ((cdf) it.next()).f();
                                                    if (fdfVarF2 == null && (obfVarB2 = fdfVarF2.b()) != null && (lG3 = obfVarB2.g()) != null) {
                                                        ybeVar.add(String.valueOf(lG3.longValue()));
                                                    }
                                                    z6 = z6;
                                                }
                                                z8 = z6;
                                                if (x3fVar != null) {
                                                    listA = x3fVar.a();
                                                } else {
                                                    listA = null;
                                                }
                                                if (listA == null) {
                                                    listA = list;
                                                }
                                                for (it2 = listA.iterator(); it2.hasNext(); it2 = it2) {
                                                    fdfVarF = ((cdf) it2.next()).f();
                                                    if (fdfVarF == null && (obfVarB = fdfVarF.b()) != null && (lG2 = obfVarB.g()) != null) {
                                                        ybeVar.add(String.valueOf(lG2.longValue()));
                                                    }
                                                }
                                                ybeVarF = ual.f(ybeVar);
                                                if (x3fVar != null) {
                                                    listB = x3fVar.b();
                                                } else {
                                                    listB = null;
                                                }
                                                if (listB != null) {
                                                    list = listB;
                                                }
                                                arrayList = new ArrayList();
                                                it3 = list.iterator();
                                                while (it3.hasNext()) {
                                                    scfVarD = ((pcf) it3.next()).d();
                                                    if (scfVarD != null || (obfVarA = scfVarD.a()) == null || (lG = obfVarA.g()) == null) {
                                                        strValueOf = null;
                                                    } else {
                                                        strValueOf = String.valueOf(lG.longValue());
                                                    }
                                                    if (strValueOf != null) {
                                                        arrayList.add(strValueOf);
                                                    }
                                                    ybeVarF = ybeVarF;
                                                }
                                                ybe ybeVar2 = ybeVarF;
                                                Set setD1 = ql2.D1(arrayList);
                                                yy0 yy0Var = this.c;
                                                wv0 wv0Var = wv0.v;
                                                cofVar4 = cofVar3;
                                                ef8Var = ef8Var2;
                                                jc3Var = jc3Var2;
                                                z9 = z5;
                                                try {
                                                    bjf bjfVar = new bjf(z8, z9, this, ybeVar2, z7, setD1, null);
                                                    ajfVar2.v = cofVar4;
                                                    ajfVar2.w = str6;
                                                    ajfVar2.x = str16;
                                                    ajfVar2.y = str15;
                                                    ajfVar2.z = null;
                                                    ajfVar2.A = null;
                                                    ajfVar2.B = z8;
                                                    ajfVar2.C = z9;
                                                    ajfVar2.D = z7;
                                                    ajfVar2.G = 5;
                                                    objB = yy0Var.b(wv0Var, bjfVar, ajfVar2);
                                                    if (objB == jc3Var) {
                                                        return jc3Var;
                                                    }
                                                    z10 = z8;
                                                    cofVar5 = cofVar4;
                                                    str17 = str15;
                                                    obj = objB;
                                                    z11 = z7;
                                                    str18 = str16;
                                                    if (((woi) obj) != null) {
                                                        if (z10) {
                                                            ajfVar2.v = cofVar5;
                                                            ajfVar2.w = null;
                                                            ajfVar2.x = str18;
                                                            ajfVar2.y = str17;
                                                            ajfVar2.z = null;
                                                            ajfVar2.A = null;
                                                            ajfVar2.B = z10;
                                                            ajfVar2.C = z9;
                                                            ajfVar2.D = z11;
                                                            ajfVar2.G = 6;
                                                            if (cofVar5.g("shows", str6, ajfVar2) == jc3Var) {
                                                                return jc3Var;
                                                            }
                                                        }
                                                        str19 = str18;
                                                        cofVar6 = cofVar5;
                                                        if (z9) {
                                                            ajfVar2.v = cofVar6;
                                                            ajfVar2.w = null;
                                                            ajfVar2.x = null;
                                                            ajfVar2.y = str17;
                                                            ajfVar2.z = null;
                                                            ajfVar2.A = null;
                                                            ajfVar2.B = z10;
                                                            ajfVar2.C = z9;
                                                            ajfVar2.D = z11;
                                                            ajfVar2.G = 7;
                                                            if (cofVar6.g(str21, str19, ajfVar2) == jc3Var) {
                                                                return jc3Var;
                                                            }
                                                        }
                                                        if (z11) {
                                                            ajfVar2.v = null;
                                                            ajfVar2.w = null;
                                                            ajfVar2.x = null;
                                                            ajfVar2.y = null;
                                                            ajfVar2.z = null;
                                                            ajfVar2.A = null;
                                                            ajfVar2.B = z10;
                                                            ajfVar2.C = z9;
                                                            ajfVar2.D = z11;
                                                            ajfVar2.G = 8;
                                                            if (cofVar6.g(str20, str17, ajfVar2) == jc3Var) {
                                                                return jc3Var;
                                                            }
                                                        }
                                                        z = true;
                                                    }
                                                } catch (Exception e) {
                                                    e = e;
                                                    ef8Var.c("reconcileRemovalsIfNeeded failed", e);
                                                }
                                            } else {
                                                ef8Var2.d("reconcileRemovalsIfNeeded: HTTP " + pbdVar.a);
                                            }
                                            z = false;
                                        }
                                    } else {
                                        z = true;
                                    }
                                    return Boolean.valueOf(z);
                                }
                            }
                        }
                        return jc3Var2;
                    case 1:
                        String str25 = ajfVar2.y;
                        String str26 = ajfVar2.x;
                        str = ajfVar2.w;
                        cof cofVar9 = ajfVar2.v;
                        d26.N(obj);
                        str2 = str26;
                        str3 = str25;
                        cofVar7 = cofVar9;
                        str4 = (String) obj;
                        ajfVar2.v = cofVar7;
                        ajfVar2.w = str;
                        ajfVar2.x = str2;
                        ajfVar2.y = str3;
                        ajfVar2.z = str4;
                        ajfVar2.G = 2;
                        objV = bf3.v(new qnf(cofVar7.a.b(), cofVar7, "anime", (byte) 2), ajfVar2);
                        if (objV != jc3Var2) {
                            String str27 = str2;
                            cofVar2 = cofVar7;
                            str5 = str4;
                            obj = objV;
                            str6 = str;
                            str7 = str27;
                            str8 = (String) obj;
                            ajfVar2.v = cofVar2;
                            ajfVar2.w = str6;
                            ajfVar2.x = str7;
                            ajfVar2.y = str3;
                            ajfVar2.z = str5;
                            ajfVar2.A = str8;
                            ajfVar2.G = 3;
                            str9 = str5;
                            objV2 = bf3.v(new qnf(cofVar2.a.b(), cofVar2, "movies", (byte) 2), ajfVar2);
                            if (objV2 != jc3Var2) {
                                obj = objV2;
                                str10 = str8;
                                str11 = str7;
                                str12 = str3;
                                str13 = str9;
                                String str28 = (String) obj;
                                if (str6 != null) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                if (str11 != null) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                if (str12 != null) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (z2) {
                                }
                                vof vofVar2 = this.a;
                                ajfVar2.v = cofVar2;
                                ajfVar2.w = str6;
                                ajfVar2.x = str11;
                                ajfVar2.y = str12;
                                str14 = str11;
                                ajfVar2.z = null;
                                ajfVar2.A = null;
                                ajfVar2.B = z2;
                                ajfVar2.C = z3;
                                ajfVar2.D = z4;
                                ajfVar2.G = 4;
                                objD = vof.d(vofVar2, ajfVar2);
                                if (objD != jc3Var2) {
                                    boolean z13 = z2;
                                    z5 = z3;
                                    z6 = z13;
                                    z7 = z4;
                                    obj = objD;
                                    cof cofVar10 = cofVar2;
                                    str15 = str12;
                                    cofVar3 = cofVar10;
                                    str16 = str14;
                                    pbdVar = (pbd) obj;
                                    if (pbdVar.a()) {
                                        ef8Var2.d("reconcileRemovalsIfNeeded: HTTP " + pbdVar.a);
                                    } else {
                                        x3fVar = (x3f) pbdVar.d;
                                        ybe ybeVar3 = new ybe();
                                        if (x3fVar != null) {
                                            listC = x3fVar.c();
                                        } else {
                                            listC = null;
                                        }
                                        list = mp4.q;
                                        if (listC == null) {
                                            listC = list;
                                        }
                                        it = listC.iterator();
                                        while (it.hasNext()) {
                                            fdfVarF2 = ((cdf) it.next()).f();
                                            if (fdfVarF2 == null) {
                                            }
                                            z6 = z6;
                                        }
                                        z8 = z6;
                                        if (x3fVar != null) {
                                            listA = x3fVar.a();
                                        } else {
                                            listA = null;
                                        }
                                        if (listA == null) {
                                            listA = list;
                                        }
                                        while (it2.hasNext()) {
                                            fdfVarF = ((cdf) it2.next()).f();
                                            if (fdfVarF == null) {
                                            }
                                        }
                                        ybeVarF = ual.f(ybeVar3);
                                        if (x3fVar != null) {
                                            listB = x3fVar.b();
                                        } else {
                                            listB = null;
                                        }
                                        if (listB != null) {
                                            list = listB;
                                        }
                                        arrayList = new ArrayList();
                                        it3 = list.iterator();
                                        while (it3.hasNext()) {
                                            scfVarD = ((pcf) it3.next()).d();
                                            if (scfVarD != null) {
                                                strValueOf = null;
                                            } else {
                                                strValueOf = null;
                                            }
                                            if (strValueOf != null) {
                                                arrayList.add(strValueOf);
                                            }
                                            ybeVarF = ybeVarF;
                                        }
                                        ybe ybeVar4 = ybeVarF;
                                        Set setD2 = ql2.D1(arrayList);
                                        yy0 yy0Var2 = this.c;
                                        wv0 wv0Var2 = wv0.v;
                                        cofVar4 = cofVar3;
                                        ef8Var = ef8Var2;
                                        jc3Var = jc3Var2;
                                        z9 = z5;
                                        bjf bjfVar2 = new bjf(z8, z9, this, ybeVar4, z7, setD2, null);
                                        ajfVar2.v = cofVar4;
                                        ajfVar2.w = str6;
                                        ajfVar2.x = str16;
                                        ajfVar2.y = str15;
                                        ajfVar2.z = null;
                                        ajfVar2.A = null;
                                        ajfVar2.B = z8;
                                        ajfVar2.C = z9;
                                        ajfVar2.D = z7;
                                        ajfVar2.G = 5;
                                        objB = yy0Var2.b(wv0Var2, bjfVar2, ajfVar2);
                                        if (objB == jc3Var) {
                                            return jc3Var;
                                        }
                                        z10 = z8;
                                        cofVar5 = cofVar4;
                                        str17 = str15;
                                        obj = objB;
                                        z11 = z7;
                                        str18 = str16;
                                        if (((woi) obj) != null) {
                                            if (z10) {
                                                ajfVar2.v = cofVar5;
                                                ajfVar2.w = null;
                                                ajfVar2.x = str18;
                                                ajfVar2.y = str17;
                                                ajfVar2.z = null;
                                                ajfVar2.A = null;
                                                ajfVar2.B = z10;
                                                ajfVar2.C = z9;
                                                ajfVar2.D = z11;
                                                ajfVar2.G = 6;
                                                if (cofVar5.g("shows", str6, ajfVar2) == jc3Var) {
                                                    return jc3Var;
                                                }
                                            }
                                            str19 = str18;
                                            cofVar6 = cofVar5;
                                            if (z9) {
                                                ajfVar2.v = cofVar6;
                                                ajfVar2.w = null;
                                                ajfVar2.x = null;
                                                ajfVar2.y = str17;
                                                ajfVar2.z = null;
                                                ajfVar2.A = null;
                                                ajfVar2.B = z10;
                                                ajfVar2.C = z9;
                                                ajfVar2.D = z11;
                                                ajfVar2.G = 7;
                                                if (cofVar6.g(str21, str19, ajfVar2) == jc3Var) {
                                                    return jc3Var;
                                                }
                                            }
                                            if (z11) {
                                                ajfVar2.v = null;
                                                ajfVar2.w = null;
                                                ajfVar2.x = null;
                                                ajfVar2.y = null;
                                                ajfVar2.z = null;
                                                ajfVar2.A = null;
                                                ajfVar2.B = z10;
                                                ajfVar2.C = z9;
                                                ajfVar2.D = z11;
                                                ajfVar2.G = 8;
                                                if (cofVar6.g(str20, str17, ajfVar2) == jc3Var) {
                                                    return jc3Var;
                                                }
                                            }
                                            z = true;
                                            return Boolean.valueOf(z);
                                        }
                                    }
                                    z = false;
                                    return Boolean.valueOf(z);
                                }
                            }
                        }
                        return jc3Var2;
                    case 2:
                        str5 = ajfVar2.z;
                        str3 = ajfVar2.y;
                        str7 = ajfVar2.x;
                        str6 = ajfVar2.w;
                        cofVar2 = ajfVar2.v;
                        d26.N(obj);
                        str8 = (String) obj;
                        ajfVar2.v = cofVar2;
                        ajfVar2.w = str6;
                        ajfVar2.x = str7;
                        ajfVar2.y = str3;
                        ajfVar2.z = str5;
                        ajfVar2.A = str8;
                        ajfVar2.G = 3;
                        str9 = str5;
                        objV2 = bf3.v(new qnf(cofVar2.a.b(), cofVar2, "movies", (byte) 2), ajfVar2);
                        if (objV2 != jc3Var2) {
                            obj = objV2;
                            str10 = str8;
                            str11 = str7;
                            str12 = str3;
                            str13 = str9;
                            String str29 = (String) obj;
                            if (str6 != null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (str11 != null) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            if (str12 != null) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            if (z2) {
                            }
                            vof vofVar3 = this.a;
                            ajfVar2.v = cofVar2;
                            ajfVar2.w = str6;
                            ajfVar2.x = str11;
                            ajfVar2.y = str12;
                            str14 = str11;
                            ajfVar2.z = null;
                            ajfVar2.A = null;
                            ajfVar2.B = z2;
                            ajfVar2.C = z3;
                            ajfVar2.D = z4;
                            ajfVar2.G = 4;
                            objD = vof.d(vofVar3, ajfVar2);
                            if (objD != jc3Var2) {
                                boolean z14 = z2;
                                z5 = z3;
                                z6 = z14;
                                z7 = z4;
                                obj = objD;
                                cof cofVar11 = cofVar2;
                                str15 = str12;
                                cofVar3 = cofVar11;
                                str16 = str14;
                                pbdVar = (pbd) obj;
                                if (pbdVar.a()) {
                                    ef8Var2.d("reconcileRemovalsIfNeeded: HTTP " + pbdVar.a);
                                } else {
                                    x3fVar = (x3f) pbdVar.d;
                                    ybe ybeVar5 = new ybe();
                                    if (x3fVar != null) {
                                        listC = x3fVar.c();
                                    } else {
                                        listC = null;
                                    }
                                    list = mp4.q;
                                    if (listC == null) {
                                        listC = list;
                                    }
                                    it = listC.iterator();
                                    while (it.hasNext()) {
                                        fdfVarF2 = ((cdf) it.next()).f();
                                        if (fdfVarF2 == null) {
                                        }
                                        z6 = z6;
                                    }
                                    z8 = z6;
                                    if (x3fVar != null) {
                                        listA = x3fVar.a();
                                    } else {
                                        listA = null;
                                    }
                                    if (listA == null) {
                                        listA = list;
                                    }
                                    while (it2.hasNext()) {
                                        fdfVarF = ((cdf) it2.next()).f();
                                        if (fdfVarF == null) {
                                        }
                                    }
                                    ybeVarF = ual.f(ybeVar5);
                                    if (x3fVar != null) {
                                        listB = x3fVar.b();
                                    } else {
                                        listB = null;
                                    }
                                    if (listB != null) {
                                        list = listB;
                                    }
                                    arrayList = new ArrayList();
                                    it3 = list.iterator();
                                    while (it3.hasNext()) {
                                        scfVarD = ((pcf) it3.next()).d();
                                        if (scfVarD != null) {
                                            strValueOf = null;
                                        } else {
                                            strValueOf = null;
                                        }
                                        if (strValueOf != null) {
                                            arrayList.add(strValueOf);
                                        }
                                        ybeVarF = ybeVarF;
                                    }
                                    ybe ybeVar6 = ybeVarF;
                                    Set setD3 = ql2.D1(arrayList);
                                    yy0 yy0Var3 = this.c;
                                    wv0 wv0Var3 = wv0.v;
                                    cofVar4 = cofVar3;
                                    ef8Var = ef8Var2;
                                    jc3Var = jc3Var2;
                                    z9 = z5;
                                    bjf bjfVar3 = new bjf(z8, z9, this, ybeVar6, z7, setD3, null);
                                    ajfVar2.v = cofVar4;
                                    ajfVar2.w = str6;
                                    ajfVar2.x = str16;
                                    ajfVar2.y = str15;
                                    ajfVar2.z = null;
                                    ajfVar2.A = null;
                                    ajfVar2.B = z8;
                                    ajfVar2.C = z9;
                                    ajfVar2.D = z7;
                                    ajfVar2.G = 5;
                                    objB = yy0Var3.b(wv0Var3, bjfVar3, ajfVar2);
                                    if (objB == jc3Var) {
                                        return jc3Var;
                                    }
                                    z10 = z8;
                                    cofVar5 = cofVar4;
                                    str17 = str15;
                                    obj = objB;
                                    z11 = z7;
                                    str18 = str16;
                                    if (((woi) obj) != null) {
                                        if (z10) {
                                            ajfVar2.v = cofVar5;
                                            ajfVar2.w = null;
                                            ajfVar2.x = str18;
                                            ajfVar2.y = str17;
                                            ajfVar2.z = null;
                                            ajfVar2.A = null;
                                            ajfVar2.B = z10;
                                            ajfVar2.C = z9;
                                            ajfVar2.D = z11;
                                            ajfVar2.G = 6;
                                            if (cofVar5.g("shows", str6, ajfVar2) == jc3Var) {
                                                return jc3Var;
                                            }
                                        }
                                        str19 = str18;
                                        cofVar6 = cofVar5;
                                        if (z9) {
                                            ajfVar2.v = cofVar6;
                                            ajfVar2.w = null;
                                            ajfVar2.x = null;
                                            ajfVar2.y = str17;
                                            ajfVar2.z = null;
                                            ajfVar2.A = null;
                                            ajfVar2.B = z10;
                                            ajfVar2.C = z9;
                                            ajfVar2.D = z11;
                                            ajfVar2.G = 7;
                                            if (cofVar6.g(str21, str19, ajfVar2) == jc3Var) {
                                                return jc3Var;
                                            }
                                        }
                                        if (z11) {
                                            ajfVar2.v = null;
                                            ajfVar2.w = null;
                                            ajfVar2.x = null;
                                            ajfVar2.y = null;
                                            ajfVar2.z = null;
                                            ajfVar2.A = null;
                                            ajfVar2.B = z10;
                                            ajfVar2.C = z9;
                                            ajfVar2.D = z11;
                                            ajfVar2.G = 8;
                                            if (cofVar6.g(str20, str17, ajfVar2) == jc3Var) {
                                                return jc3Var;
                                            }
                                        }
                                        z = true;
                                        return Boolean.valueOf(z);
                                    }
                                }
                                z = false;
                                return Boolean.valueOf(z);
                            }
                        }
                        return jc3Var2;
                    case 3:
                        str10 = ajfVar2.A;
                        str13 = ajfVar2.z;
                        String str30 = ajfVar2.y;
                        String str31 = ajfVar2.x;
                        str6 = ajfVar2.w;
                        cofVar2 = ajfVar2.v;
                        d26.N(obj);
                        str12 = str30;
                        str11 = str31;
                        String str210 = (String) obj;
                        if (str6 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (str11 != null) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        if (str12 != null) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        if (z2) {
                        }
                        vof vofVar4 = this.a;
                        ajfVar2.v = cofVar2;
                        ajfVar2.w = str6;
                        ajfVar2.x = str11;
                        ajfVar2.y = str12;
                        str14 = str11;
                        ajfVar2.z = null;
                        ajfVar2.A = null;
                        ajfVar2.B = z2;
                        ajfVar2.C = z3;
                        ajfVar2.D = z4;
                        ajfVar2.G = 4;
                        objD = vof.d(vofVar4, ajfVar2);
                        if (objD != jc3Var2) {
                            boolean z15 = z2;
                            z5 = z3;
                            z6 = z15;
                            z7 = z4;
                            obj = objD;
                            cof cofVar12 = cofVar2;
                            str15 = str12;
                            cofVar3 = cofVar12;
                            str16 = str14;
                            pbdVar = (pbd) obj;
                            if (pbdVar.a()) {
                                ef8Var2.d("reconcileRemovalsIfNeeded: HTTP " + pbdVar.a);
                            } else {
                                x3fVar = (x3f) pbdVar.d;
                                ybe ybeVar7 = new ybe();
                                if (x3fVar != null) {
                                    listC = x3fVar.c();
                                } else {
                                    listC = null;
                                }
                                list = mp4.q;
                                if (listC == null) {
                                    listC = list;
                                }
                                it = listC.iterator();
                                while (it.hasNext()) {
                                    fdfVarF2 = ((cdf) it.next()).f();
                                    if (fdfVarF2 == null) {
                                    }
                                    z6 = z6;
                                }
                                z8 = z6;
                                if (x3fVar != null) {
                                    listA = x3fVar.a();
                                } else {
                                    listA = null;
                                }
                                if (listA == null) {
                                    listA = list;
                                }
                                while (it2.hasNext()) {
                                    fdfVarF = ((cdf) it2.next()).f();
                                    if (fdfVarF == null) {
                                    }
                                }
                                ybeVarF = ual.f(ybeVar7);
                                if (x3fVar != null) {
                                    listB = x3fVar.b();
                                } else {
                                    listB = null;
                                }
                                if (listB != null) {
                                    list = listB;
                                }
                                arrayList = new ArrayList();
                                it3 = list.iterator();
                                while (it3.hasNext()) {
                                    scfVarD = ((pcf) it3.next()).d();
                                    if (scfVarD != null) {
                                        strValueOf = null;
                                    } else {
                                        strValueOf = null;
                                    }
                                    if (strValueOf != null) {
                                        arrayList.add(strValueOf);
                                    }
                                    ybeVarF = ybeVarF;
                                }
                                ybe ybeVar8 = ybeVarF;
                                Set setD4 = ql2.D1(arrayList);
                                yy0 yy0Var4 = this.c;
                                wv0 wv0Var4 = wv0.v;
                                cofVar4 = cofVar3;
                                ef8Var = ef8Var2;
                                jc3Var = jc3Var2;
                                z9 = z5;
                                bjf bjfVar4 = new bjf(z8, z9, this, ybeVar8, z7, setD4, null);
                                ajfVar2.v = cofVar4;
                                ajfVar2.w = str6;
                                ajfVar2.x = str16;
                                ajfVar2.y = str15;
                                ajfVar2.z = null;
                                ajfVar2.A = null;
                                ajfVar2.B = z8;
                                ajfVar2.C = z9;
                                ajfVar2.D = z7;
                                ajfVar2.G = 5;
                                objB = yy0Var4.b(wv0Var4, bjfVar4, ajfVar2);
                                if (objB == jc3Var) {
                                    return jc3Var;
                                }
                                z10 = z8;
                                cofVar5 = cofVar4;
                                str17 = str15;
                                obj = objB;
                                z11 = z7;
                                str18 = str16;
                                if (((woi) obj) != null) {
                                    if (z10) {
                                        ajfVar2.v = cofVar5;
                                        ajfVar2.w = null;
                                        ajfVar2.x = str18;
                                        ajfVar2.y = str17;
                                        ajfVar2.z = null;
                                        ajfVar2.A = null;
                                        ajfVar2.B = z10;
                                        ajfVar2.C = z9;
                                        ajfVar2.D = z11;
                                        ajfVar2.G = 6;
                                        if (cofVar5.g("shows", str6, ajfVar2) == jc3Var) {
                                            return jc3Var;
                                        }
                                    }
                                    str19 = str18;
                                    cofVar6 = cofVar5;
                                    if (z9) {
                                        ajfVar2.v = cofVar6;
                                        ajfVar2.w = null;
                                        ajfVar2.x = null;
                                        ajfVar2.y = str17;
                                        ajfVar2.z = null;
                                        ajfVar2.A = null;
                                        ajfVar2.B = z10;
                                        ajfVar2.C = z9;
                                        ajfVar2.D = z11;
                                        ajfVar2.G = 7;
                                        if (cofVar6.g(str21, str19, ajfVar2) == jc3Var) {
                                            return jc3Var;
                                        }
                                    }
                                    if (z11) {
                                        ajfVar2.v = null;
                                        ajfVar2.w = null;
                                        ajfVar2.x = null;
                                        ajfVar2.y = null;
                                        ajfVar2.z = null;
                                        ajfVar2.A = null;
                                        ajfVar2.B = z10;
                                        ajfVar2.C = z9;
                                        ajfVar2.D = z11;
                                        ajfVar2.G = 8;
                                        if (cofVar6.g(str20, str17, ajfVar2) == jc3Var) {
                                            return jc3Var;
                                        }
                                    }
                                    z = true;
                                    return Boolean.valueOf(z);
                                }
                            }
                            z = false;
                            return Boolean.valueOf(z);
                        }
                        return jc3Var2;
                    case 4:
                        boolean z16 = ajfVar2.D;
                        z5 = ajfVar2.C;
                        boolean z17 = ajfVar2.B;
                        String str32 = ajfVar2.y;
                        String str33 = ajfVar2.x;
                        String str34 = ajfVar2.w;
                        cof cofVar13 = ajfVar2.v;
                        d26.N(obj);
                        z7 = z16;
                        z6 = z17;
                        str15 = str32;
                        cofVar3 = cofVar13;
                        str16 = str33;
                        str6 = str34;
                        pbdVar = (pbd) obj;
                        if (pbdVar.a()) {
                            ef8Var2.d("reconcileRemovalsIfNeeded: HTTP " + pbdVar.a);
                        } else {
                            x3fVar = (x3f) pbdVar.d;
                            ybe ybeVar9 = new ybe();
                            if (x3fVar != null) {
                                listC = x3fVar.c();
                            } else {
                                listC = null;
                            }
                            list = mp4.q;
                            if (listC == null) {
                                listC = list;
                            }
                            it = listC.iterator();
                            while (it.hasNext()) {
                                fdfVarF2 = ((cdf) it.next()).f();
                                if (fdfVarF2 == null) {
                                }
                                z6 = z6;
                            }
                            z8 = z6;
                            if (x3fVar != null) {
                                listA = x3fVar.a();
                            } else {
                                listA = null;
                            }
                            if (listA == null) {
                                listA = list;
                            }
                            while (it2.hasNext()) {
                                fdfVarF = ((cdf) it2.next()).f();
                                if (fdfVarF == null) {
                                }
                            }
                            ybeVarF = ual.f(ybeVar9);
                            if (x3fVar != null) {
                                listB = x3fVar.b();
                            } else {
                                listB = null;
                            }
                            if (listB != null) {
                                list = listB;
                            }
                            arrayList = new ArrayList();
                            it3 = list.iterator();
                            while (it3.hasNext()) {
                                scfVarD = ((pcf) it3.next()).d();
                                if (scfVarD != null) {
                                    strValueOf = null;
                                } else {
                                    strValueOf = null;
                                }
                                if (strValueOf != null) {
                                    arrayList.add(strValueOf);
                                }
                                ybeVarF = ybeVarF;
                            }
                            ybe ybeVar10 = ybeVarF;
                            Set setD5 = ql2.D1(arrayList);
                            yy0 yy0Var5 = this.c;
                            wv0 wv0Var5 = wv0.v;
                            cofVar4 = cofVar3;
                            ef8Var = ef8Var2;
                            jc3Var = jc3Var2;
                            z9 = z5;
                            bjf bjfVar5 = new bjf(z8, z9, this, ybeVar10, z7, setD5, null);
                            ajfVar2.v = cofVar4;
                            ajfVar2.w = str6;
                            ajfVar2.x = str16;
                            ajfVar2.y = str15;
                            ajfVar2.z = null;
                            ajfVar2.A = null;
                            ajfVar2.B = z8;
                            ajfVar2.C = z9;
                            ajfVar2.D = z7;
                            ajfVar2.G = 5;
                            objB = yy0Var5.b(wv0Var5, bjfVar5, ajfVar2);
                            if (objB == jc3Var) {
                                return jc3Var;
                            }
                            z10 = z8;
                            cofVar5 = cofVar4;
                            str17 = str15;
                            obj = objB;
                            z11 = z7;
                            str18 = str16;
                            if (((woi) obj) != null) {
                                if (z10) {
                                    ajfVar2.v = cofVar5;
                                    ajfVar2.w = null;
                                    ajfVar2.x = str18;
                                    ajfVar2.y = str17;
                                    ajfVar2.z = null;
                                    ajfVar2.A = null;
                                    ajfVar2.B = z10;
                                    ajfVar2.C = z9;
                                    ajfVar2.D = z11;
                                    ajfVar2.G = 6;
                                    if (cofVar5.g("shows", str6, ajfVar2) == jc3Var) {
                                        return jc3Var;
                                    }
                                }
                                str19 = str18;
                                cofVar6 = cofVar5;
                                if (z9) {
                                    ajfVar2.v = cofVar6;
                                    ajfVar2.w = null;
                                    ajfVar2.x = null;
                                    ajfVar2.y = str17;
                                    ajfVar2.z = null;
                                    ajfVar2.A = null;
                                    ajfVar2.B = z10;
                                    ajfVar2.C = z9;
                                    ajfVar2.D = z11;
                                    ajfVar2.G = 7;
                                    if (cofVar6.g(str21, str19, ajfVar2) == jc3Var) {
                                        return jc3Var;
                                    }
                                }
                                if (z11) {
                                    ajfVar2.v = null;
                                    ajfVar2.w = null;
                                    ajfVar2.x = null;
                                    ajfVar2.y = null;
                                    ajfVar2.z = null;
                                    ajfVar2.A = null;
                                    ajfVar2.B = z10;
                                    ajfVar2.C = z9;
                                    ajfVar2.D = z11;
                                    ajfVar2.G = 8;
                                    if (cofVar6.g(str20, str17, ajfVar2) == jc3Var) {
                                        return jc3Var;
                                    }
                                }
                                z = true;
                                return Boolean.valueOf(z);
                            }
                        }
                        z = false;
                        return Boolean.valueOf(z);
                    case 5:
                        z11 = ajfVar2.D;
                        z9 = ajfVar2.C;
                        z10 = ajfVar2.B;
                        str17 = ajfVar2.y;
                        str18 = ajfVar2.x;
                        String str35 = ajfVar2.w;
                        cof cofVar14 = ajfVar2.v;
                        d26.N(obj);
                        str6 = str35;
                        cofVar5 = cofVar14;
                        ef8Var = ef8Var2;
                        jc3Var = jc3Var2;
                        if (((woi) obj) != null) {
                            if (z10) {
                                ajfVar2.v = cofVar5;
                                ajfVar2.w = null;
                                ajfVar2.x = str18;
                                ajfVar2.y = str17;
                                ajfVar2.z = null;
                                ajfVar2.A = null;
                                ajfVar2.B = z10;
                                ajfVar2.C = z9;
                                ajfVar2.D = z11;
                                ajfVar2.G = 6;
                                if (cofVar5.g("shows", str6, ajfVar2) == jc3Var) {
                                    return jc3Var;
                                }
                            }
                            str19 = str18;
                            cofVar6 = cofVar5;
                            if (z9) {
                                ajfVar2.v = cofVar6;
                                ajfVar2.w = null;
                                ajfVar2.x = null;
                                ajfVar2.y = str17;
                                ajfVar2.z = null;
                                ajfVar2.A = null;
                                ajfVar2.B = z10;
                                ajfVar2.C = z9;
                                ajfVar2.D = z11;
                                ajfVar2.G = 7;
                                if (cofVar6.g(str21, str19, ajfVar2) == jc3Var) {
                                    return jc3Var;
                                }
                            }
                            if (z11) {
                                ajfVar2.v = null;
                                ajfVar2.w = null;
                                ajfVar2.x = null;
                                ajfVar2.y = null;
                                ajfVar2.z = null;
                                ajfVar2.A = null;
                                ajfVar2.B = z10;
                                ajfVar2.C = z9;
                                ajfVar2.D = z11;
                                ajfVar2.G = 8;
                                if (cofVar6.g(str20, str17, ajfVar2) == jc3Var) {
                                    return jc3Var;
                                }
                            }
                            z = true;
                            return Boolean.valueOf(z);
                        }
                        z = false;
                        return Boolean.valueOf(z);
                    case 6:
                        z11 = ajfVar2.D;
                        z9 = ajfVar2.C;
                        z10 = ajfVar2.B;
                        str17 = ajfVar2.y;
                        str18 = ajfVar2.x;
                        cofVar5 = ajfVar2.v;
                        d26.N(obj);
                        jc3Var = jc3Var2;
                        ef8Var = ef8Var2;
                        str20 = "movies";
                        str21 = "anime";
                        str19 = str18;
                        cofVar6 = cofVar5;
                        if (z9) {
                            ajfVar2.v = cofVar6;
                            ajfVar2.w = null;
                            ajfVar2.x = null;
                            ajfVar2.y = str17;
                            ajfVar2.z = null;
                            ajfVar2.A = null;
                            ajfVar2.B = z10;
                            ajfVar2.C = z9;
                            ajfVar2.D = z11;
                            ajfVar2.G = 7;
                            if (cofVar6.g(str21, str19, ajfVar2) == jc3Var) {
                                return jc3Var;
                            }
                        }
                        if (z11) {
                            ajfVar2.v = null;
                            ajfVar2.w = null;
                            ajfVar2.x = null;
                            ajfVar2.y = null;
                            ajfVar2.z = null;
                            ajfVar2.A = null;
                            ajfVar2.B = z10;
                            ajfVar2.C = z9;
                            ajfVar2.D = z11;
                            ajfVar2.G = 8;
                            if (cofVar6.g(str20, str17, ajfVar2) == jc3Var) {
                                return jc3Var;
                            }
                        }
                        z = true;
                        return Boolean.valueOf(z);
                    case 7:
                        z11 = ajfVar2.D;
                        z9 = ajfVar2.C;
                        z10 = ajfVar2.B;
                        str17 = ajfVar2.y;
                        cofVar6 = ajfVar2.v;
                        d26.N(obj);
                        jc3Var = jc3Var2;
                        ef8Var = ef8Var2;
                        str20 = "movies";
                        if (z11) {
                            ajfVar2.v = null;
                            ajfVar2.w = null;
                            ajfVar2.x = null;
                            ajfVar2.y = null;
                            ajfVar2.z = null;
                            ajfVar2.A = null;
                            ajfVar2.B = z10;
                            ajfVar2.C = z9;
                            ajfVar2.D = z11;
                            ajfVar2.G = 8;
                            if (cofVar6.g(str20, str17, ajfVar2) == jc3Var) {
                                return jc3Var;
                            }
                        }
                        z = true;
                        return Boolean.valueOf(z);
                    case 8:
                        d26.N(obj);
                        z = true;
                        return Boolean.valueOf(z);
                    default:
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Exception e2) {
                e = e2;
                ef8Var = ef8Var2;
            }
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0074 A[PHI: r14 r15
      0x0074: PHI (r14v18 ybe) = (r14v14 ybe), (r14v22 ybe) binds: [B:33:0x00f0, B:16:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x0074: PHI (r15v12 java.lang.Object) = (r15v11 java.lang.Object), (r15v1 java.lang.Object) binds: [B:33:0x00f0, B:16:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e6 A[PHI: r14
      0x00e6: PHI (r14v14 ybe) = (r14v10 ybe), (r14v17 ybe) binds: [B:31:0x00e4, B:18:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x010b A[PHI: r1 r14 r15
      0x010b: PHI (r1v9 ybe) = (r1v8 ybe), (r1v12 ybe) binds: [B:36:0x0109, B:15:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x010b: PHI (r14v23 java.util.Set) = (r14v19 java.util.Set), (r14v28 java.util.Set) binds: [B:36:0x0109, B:15:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x010b: PHI (r15v18 java.lang.Object) = (r15v17 java.lang.Object), (r15v1 java.lang.Object) binds: [B:36:0x0109, B:15:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x0123  */
    /* JADX WARN: Code duplicated, block: B:42:0x0138 A[PHI: r14
      0x0138: PHI (r14v35 ybe) = (r14v29 ybe), (r14v40 ybe) binds: [B:41:0x0136, B:13:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x014a, code lost:
    
        if (r(defpackage.de6.v, r15, r14, r0) == r9) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(defpackage.ybe r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gjf.x(ybe, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0093  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b0, code lost:
    
        if (b(r0, "removed on Simkl", r1) == r6) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object y(defpackage.ybe r10, defpackage.la3 r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.djf
            if (r0 == 0) goto L13
            r0 = r11
            djf r0 = (defpackage.djf) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            djf r0 = new djf
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.x
            int r1 = r0.z
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L49
            if (r1 == r4) goto L43
            if (r1 == r3) goto L39
            if (r1 != r2) goto L33
            java.util.Set r9 = r0.w
            java.util.Set r9 = (java.util.Set) r9
            defpackage.d26.N(r11)
            goto Lb3
        L33:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r5
        L39:
            java.util.Set r10 = r0.w
            java.util.Set r10 = (java.util.Set) r10
            ybe r1 = r0.v
            defpackage.d26.N(r11)
            goto L78
        L43:
            ybe r10 = r0.v
            defpackage.d26.N(r11)
            goto L58
        L49:
            defpackage.d26.N(r11)
            r0.v = r10
            r0.z = r4
            q0b r11 = r9.n
            java.lang.Object r11 = r11.v(r0)
            if (r11 == r6) goto Lb2
        L58:
            java.util.Set r11 = (java.util.Set) r11
            r0.v = r10
            r1 = r11
            java.util.Set r1 = (java.util.Set) r1
            r0.w = r1
            r0.z = r3
            ate r1 = r9.d
            tgd r1 = r1.a
            pse r3 = new pse
            r7 = 7
            r3.<init>(r5, r7)
            r7 = 0
            java.lang.Object r1 = defpackage.leg.M0(r0, r3, r1, r4, r7)
            if (r1 == r6) goto Lb2
            r8 = r1
            r1 = r10
            r10 = r11
            r11 = r8
        L78:
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Set r11 = defpackage.ql2.D1(r11)
            java.util.Set r11 = defpackage.cce.l0(r11, r1)
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r11 = r11.iterator()
        L8d:
            boolean r3 = r11.hasNext()
            if (r3 == 0) goto La4
            java.lang.Object r3 = r11.next()
            r4 = r3
            java.lang.String r4 = (java.lang.String) r4
            boolean r4 = r10.contains(r4)
            if (r4 != 0) goto L8d
            r1.add(r3)
            goto L8d
        La4:
            r0.v = r5
            r0.w = r5
            r0.z = r2
            java.lang.String r10 = "removed on Simkl"
            java.lang.Object r9 = r9.b(r0, r10, r1)
            if (r9 != r6) goto Lb3
        Lb2:
            return r6
        Lb3:
            woi r9 = defpackage.woi.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gjf.y(ybe, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:0: B:34:0x00bf->B:44:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(Set set, la3 la3Var) {
        ejf ejfVar;
        Set set2;
        ArrayList arrayList;
        Iterator it;
        String str;
        List list;
        if (la3Var instanceof ejf) {
            ejfVar = (ejf) la3Var;
            int i = ejfVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                ejfVar.A = i - Integer.MIN_VALUE;
            } else {
                ejfVar = new ejf(this, la3Var);
            }
        } else {
            ejfVar = new ejf(this, la3Var);
        }
        Object objN = ejfVar.y;
        int i2 = ejfVar.A;
        ate ateVar = this.d;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objN);
            ejfVar.v = set;
            ejfVar.A = 1;
            objN = ateVar.n(ejfVar);
            if (objN != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            set = ejfVar.v;
            d26.N(objN);
        } else {
            if (i2 == 2) {
                set2 = ejfVar.w;
                set = ejfVar.v;
                d26.N(objN);
                Set set3 = (Set) objN;
                arrayList = new ArrayList();
                for (Object obj : set2) {
                    str = (String) obj;
                    if (set.contains(str) && !set3.contains(str)) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    it = ql2.D0(arrayList, 900).iterator();
                }
                return woi.a;
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = ejfVar.x;
            Set set4 = ejfVar.w;
            Set set5 = ejfVar.v;
            d26.N(objN);
        }
        while (it.hasNext()) {
            list = (List) it.next();
            ejfVar.v = null;
            ejfVar.w = null;
            ejfVar.x = it;
            ejfVar.A = 3;
            if (ateVar.z(list, ejfVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
        Set setD1 = ql2.D1((Iterable) objN);
        ejfVar.v = set;
        ejfVar.w = setD1;
        ejfVar.A = 2;
        Object objR = this.n.r(21600000L, ejfVar);
        if (objR != jc3Var) {
            objN = objR;
            set2 = setD1;
            Set set6 = (Set) objN;
            arrayList = new ArrayList();
            while (r10.hasNext()) {
                str = (String) obj;
                if (set.contains(str)) {
                }
            }
            if (!arrayList.isEmpty()) {
                it = ql2.D0(arrayList, 900).iterator();
                while (it.hasNext()) {
                    list = (List) it.next();
                    ejfVar.v = null;
                    ejfVar.w = null;
                    ejfVar.x = it;
                    ejfVar.A = 3;
                    if (ateVar.z(list, ejfVar) == jc3Var) {
                    }
                }
            }
            return woi.a;
        }
        return jc3Var;
    }
}
