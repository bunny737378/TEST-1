package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class ixj {
    public static final List r = bn1.O("error_wetrakr_refused", "error_wetrakr_plan_limit");
    public static final Set s = ze0.f1(new Integer[]{408, 409});
    public static final List t = bn1.O(rmg.u, rmg.v, rmg.w, rmg.q, rmg.t, rmg.J, rmg.K, rmg.x, rmg.y, rmg.L, rmg.M, rmg.N, rmg.U, rmg.V, rmg.d0);
    public final n2k a;
    public final fzj b;
    public final ha7 c;
    public final j4e d;
    public final mbj e;
    public final rza f;
    public final utg g;
    public final ate h;
    public final mv9 i;
    public final rud j;
    public final wu4 k;
    public final sc6 l;
    public final m45 m;
    public final w1j n;
    public final ikj o;
    public final ef8 p;
    public final v4a q;

    public ixj(n2k n2kVar, fzj fzjVar, ha7 ha7Var, j4e j4eVar, mbj mbjVar, rza rzaVar, utg utgVar, ate ateVar, mv9 mv9Var, rud rudVar, wu4 wu4Var, sc6 sc6Var, m45 m45Var, w1j w1jVar, ikj ikjVar) {
        n2kVar.getClass();
        fzjVar.getClass();
        ha7Var.getClass();
        j4eVar.getClass();
        mbjVar.getClass();
        rzaVar.getClass();
        utgVar.getClass();
        ateVar.getClass();
        mv9Var.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        sc6Var.getClass();
        m45Var.getClass();
        w1jVar.getClass();
        ikjVar.getClass();
        this.a = n2kVar;
        this.b = fzjVar;
        this.c = ha7Var;
        this.d = j4eVar;
        this.e = mbjVar;
        this.f = rzaVar;
        this.g = utgVar;
        this.h = ateVar;
        this.i = mv9Var;
        this.j = rudVar;
        this.k = wu4Var;
        this.l = sc6Var;
        this.m = m45Var;
        this.n = w1jVar;
        this.o = ikjVar;
        this.p = new ef8("WetrakrPush");
        this.q = new v4a();
    }

    public static /* synthetic */ Object A(ixj ixjVar, String str, List list, gt5 gt5Var, ut5 ut5Var, vt5 vt5Var, twj twjVar, int i) {
        boolean z = (i & 8) != 0;
        if ((i & 16) != 0) {
            ut5Var = null;
        }
        return ixjVar.z(str, list, gt5Var, z, ut5Var, vt5Var, twjVar);
    }

    public static List l(List list, wh9 wh9Var) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((vtg) obj).j() == wh9Var) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((vtg) obj2).b());
        }
        return ql2.y1(ql2.C1(arrayList2));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0260 A[LOOP:3: B:98:0x025a->B:100:0x0260, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:103:0x028d  */
    /* JADX WARN: Code duplicated, block: B:105:0x028f A[PHI: r0 r2 r3 r6 r10 r12 r14 r17
      0x028f: PHI (r0v7 boolean) = (r0v5 boolean), (r0v8 boolean) binds: [B:96:0x0249, B:104:0x028e] A[DONT_GENERATE, DONT_INLINE]
      0x028f: PHI (r2v4 java.util.List) = (r2v2 java.util.List), (r2v5 java.util.List) binds: [B:96:0x0249, B:104:0x028e] A[DONT_GENERATE, DONT_INLINE]
      0x028f: PHI (r3v4 java.util.ArrayList) = (r3v2 java.util.ArrayList), (r3v5 java.util.ArrayList) binds: [B:96:0x0249, B:104:0x028e] A[DONT_GENERATE, DONT_INLINE]
      0x028f: PHI (r6v28 java.util.List) = (r6v26 java.util.List), (r6v29 java.util.List) binds: [B:96:0x0249, B:104:0x028e] A[DONT_GENERATE, DONT_INLINE]
      0x028f: PHI (r10v15 ut5) = (r10v13 ut5), (r10v16 ut5) binds: [B:96:0x0249, B:104:0x028e] A[DONT_GENERATE, DONT_INLINE]
      0x028f: PHI (r12v3 java.util.List) = (r12v1 java.util.List), (r12v4 java.util.List) binds: [B:96:0x0249, B:104:0x028e] A[DONT_GENERATE, DONT_INLINE]
      0x028f: PHI (r14v8 z6k) = (r14v6 z6k), (r14v9 z6k) binds: [B:96:0x0249, B:104:0x028e] A[DONT_GENERATE, DONT_INLINE]
      0x028f: PHI (r17v4 java.lang.Throwable) = (r17v2 java.lang.Throwable), (r17v5 java.lang.Throwable) binds: [B:96:0x0249, B:104:0x028e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:107:0x0296 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x0298  */
    /* JADX WARN: Code duplicated, block: B:110:0x02b1 A[PHI: r0 r2 r3 r6 r12 r13
      0x02b1: PHI (r0v10 boolean) = (r0v7 boolean), (r0v7 boolean), (r0v11 boolean) binds: [B:107:0x0296, B:109:0x02af, B:19:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x02b1: PHI (r2v7 java.util.List) = (r2v4 java.util.List), (r2v4 java.util.List), (r2v8 java.util.List) binds: [B:107:0x0296, B:109:0x02af, B:19:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x02b1: PHI (r3v7 java.util.ArrayList) = (r3v4 java.util.ArrayList), (r3v4 java.util.ArrayList), (r3v8 java.util.ArrayList) binds: [B:107:0x0296, B:109:0x02af, B:19:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x02b1: PHI (r6v31 java.util.List) = (r6v28 java.util.List), (r6v28 java.util.List), (r6v32 java.util.List) binds: [B:107:0x0296, B:109:0x02af, B:19:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x02b1: PHI (r12v6 java.util.List) = (r12v3 java.util.List), (r12v3 java.util.List), (r12v7 java.util.List) binds: [B:107:0x0296, B:109:0x02af, B:19:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x02b1: PHI (r13v18 z6k) = (r13v15 z6k), (r13v15 z6k), (r13v19 z6k) binds: [B:107:0x0296, B:109:0x02af, B:19:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:112:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:115:0x02e3 A[PHI: r0 r2 r3 r6 r12
      0x02e3: PHI (r0v15 boolean) = (r0v12 boolean), (r0v16 boolean) binds: [B:114:0x02e1, B:17:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x02e3: PHI (r2v12 java.util.List) = (r2v9 java.util.List), (r2v13 java.util.List) binds: [B:114:0x02e1, B:17:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x02e3: PHI (r3v12 java.util.ArrayList) = (r3v9 java.util.ArrayList), (r3v13 java.util.ArrayList) binds: [B:114:0x02e1, B:17:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x02e3: PHI (r6v36 java.util.List) = (r6v33 java.util.List), (r6v37 java.util.List) binds: [B:114:0x02e1, B:17:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x02e3: PHI (r12v11 java.util.List) = (r12v8 java.util.List), (r12v12 java.util.List) binds: [B:114:0x02e1, B:17:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:118:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:123:0x031b A[LOOP:2: B:122:0x0319->B:123:0x031b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:126:0x0343 A[PHI: r0 r2 r3 r6 r12
      0x0343: PHI (r0v14 boolean) = (r0v7 boolean), (r0v15 boolean) binds: [B:106:0x0294, B:125:0x0341] A[DONT_GENERATE, DONT_INLINE]
      0x0343: PHI (r2v11 java.util.List) = (r2v4 java.util.List), (r2v12 java.util.List) binds: [B:106:0x0294, B:125:0x0341] A[DONT_GENERATE, DONT_INLINE]
      0x0343: PHI (r3v11 java.util.ArrayList) = (r3v4 java.util.ArrayList), (r3v12 java.util.ArrayList) binds: [B:106:0x0294, B:125:0x0341] A[DONT_GENERATE, DONT_INLINE]
      0x0343: PHI (r6v35 java.util.List) = (r6v28 java.util.List), (r6v36 java.util.List) binds: [B:106:0x0294, B:125:0x0341] A[DONT_GENERATE, DONT_INLINE]
      0x0343: PHI (r12v10 java.util.List) = (r12v3 java.util.List), (r12v11 java.util.List) binds: [B:106:0x0294, B:125:0x0341] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:132:0x0374  */
    /* JADX WARN: Code duplicated, block: B:145:0x0395 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:? A[LOOP:0: B:130:0x036e->B:147:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x0305 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x02ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:97:0x024b  */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0341, code lost:
    
        if (r7.f(r4, r9, r5) != r11) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0362, code lost:
    
        if (h(r4, r5) != r11) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x023a, code lost:
    
        if (r7.g(r6, r9, r5) == r11) goto L135;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0, types: [ixj] */
    /* JADX WARN: Type inference failed for: r4v18, types: [ut5] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25, types: [ut5, z6k] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:137:0x0397 -> B:130:0x036e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(java.util.List r21, defpackage.z6k r22, boolean r23, defpackage.ut5 r24, defpackage.la3 r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 998
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ixj.B(java.util.List, z6k, boolean, ut5, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0084  */
    /* JADX WARN: Code duplicated, block: B:30:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C(List list, uij uijVar, la3 la3Var) {
        exj exjVar;
        List list2;
        wv0 wv0Var;
        j4e j4eVar;
        List listN;
        List list3;
        Object objP;
        if (la3Var instanceof exj) {
            exjVar = (exj) la3Var;
            int i = exjVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                exjVar.A = i - Integer.MIN_VALUE;
            } else {
                exjVar = new exj(this, la3Var);
            }
        } else {
            exjVar = new exj(this, la3Var);
        }
        Object obj = exjVar.y;
        int i2 = exjVar.A;
        Object obj2 = jc3.q;
        switch (i2) {
            case 0:
                d26.N(obj);
                if (uijVar instanceof qij) {
                    return new cwj(new dwj(0, 0, 0, 0, 0, 47));
                }
                if (uijVar instanceof pij) {
                    wv0 wv0Var2 = wv0.x;
                    exjVar.v = list;
                    j4e j4eVar2 = this.d;
                    exjVar.w = j4eVar2;
                    exjVar.x = wv0Var2;
                    exjVar.A = 1;
                    Object objQ = q(exjVar);
                    if (objQ != obj2) {
                        list2 = list;
                        wv0Var = wv0Var2;
                        j4eVar = j4eVar2;
                        obj = objQ;
                        listN = bn1.N(obj);
                        exjVar.v = list2;
                        exjVar.w = null;
                        exjVar.x = null;
                        exjVar.A = 2;
                        if (j4eVar.f(wv0Var, listN, exjVar) != obj2) {
                            list3 = list2;
                            exjVar.v = null;
                            exjVar.A = 3;
                            objP = p(exjVar, "error_wetrakr_plan_limit", list3);
                            if (objP != obj2) {
                                return objP;
                            }
                        }
                    }
                } else if (uijVar instanceof rij) {
                    rij rijVar = (rij) uijVar;
                    if (s.contains(new Integer(rijVar.b()))) {
                        String strC = bjb.C(rijVar.b(), "HTTP ");
                        exjVar.v = null;
                        exjVar.A = 4;
                        Object objX = x(exjVar, strC, list);
                        if (objX != obj2) {
                            return objX;
                        }
                    } else if (e77.i(rijVar.a(), "IDEMPOTENCY_KEY_REUSED")) {
                        this.p.b("Idempotency key reused with a different body (client bug), " + list.size() + " rows parked");
                        exjVar.v = null;
                        exjVar.A = 5;
                        Object objP2 = p(exjVar, "error_wetrakr_refused", list);
                        if (objP2 != obj2) {
                            return objP2;
                        }
                    } else if (rijVar.c()) {
                        exjVar.v = null;
                        exjVar.A = 6;
                        Object objP3 = p(exjVar, "error_wetrakr_refused", list);
                        if (objP3 != obj2) {
                            return objP3;
                        }
                    } else {
                        int iB = rijVar.b();
                        String strA = rijVar.a();
                        if (strA == null) {
                            strA = "";
                        }
                        String string = xcg.y1("HTTP " + iB + " " + strA).toString();
                        exjVar.v = null;
                        exjVar.A = 7;
                        Object objX2 = x(exjVar, string, list);
                        if (objX2 != obj2) {
                            return objX2;
                        }
                    }
                } else {
                    if (!(uijVar instanceof tij) && !(uijVar instanceof sij)) {
                        qp3.c();
                        return null;
                    }
                    String strC2 = bjb.C(uijVar.b(), "HTTP ");
                    exjVar.v = null;
                    exjVar.A = 8;
                    Object objX3 = x(exjVar, strC2, list);
                    if (objX3 != obj2) {
                        return objX3;
                    }
                }
                return obj2;
            case 1:
                wv0Var = exjVar.x;
                j4eVar = exjVar.w;
                list2 = exjVar.v;
                d26.N(obj);
                listN = bn1.N(obj);
                exjVar.v = list2;
                exjVar.w = null;
                exjVar.x = null;
                exjVar.A = 2;
                if (j4eVar.f(wv0Var, listN, exjVar) != obj2) {
                    list3 = list2;
                    exjVar.v = null;
                    exjVar.A = 3;
                    objP = p(exjVar, "error_wetrakr_plan_limit", list3);
                    if (objP != obj2) {
                        return objP;
                    }
                }
                return obj2;
            case 2:
                list3 = exjVar.v;
                d26.N(obj);
                exjVar.v = null;
                exjVar.A = 3;
                objP = p(exjVar, "error_wetrakr_plan_limit", list3);
                if (objP != obj2) {
                    return objP;
                }
                return obj2;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                d26.N(obj);
                return obj;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0128  */
    /* JADX WARN: Code duplicated, block: B:40:0x0136  */
    /* JADX WARN: Code duplicated, block: B:41:0x0138  */
    /* JADX WARN: Code duplicated, block: B:43:0x013e  */
    /* JADX WARN: Code duplicated, block: B:45:0x016d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x016e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0173  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0201 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x022a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x022b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object D(String str, zbj zbjVar, gt5 gt5Var, boolean z, ut5 ut5Var, vt5 vt5Var, la3 la3Var) throws Throwable {
        fxj fxjVar;
        zvj zvjVar;
        ut5 ut5Var2;
        vt5 vt5Var2;
        zbj zbjVar2;
        boolean z2;
        gt5 gt5Var2;
        ArrayList arrayList;
        String str2;
        Object obj;
        String str3;
        boolean z3;
        zbj zbjVar3;
        Object objG;
        ut5 ut5Var3;
        vt5 vt5Var3;
        String str4;
        Object objX;
        Object objX2;
        pbd pbdVar;
        uij uijVarB;
        boolean z4;
        Object objC;
        Object objB;
        String str5 = str;
        if (la3Var instanceof fxj) {
            fxjVar = (fxj) la3Var;
            int i = fxjVar.H;
            if ((i & Integer.MIN_VALUE) != 0) {
                fxjVar.H = i - Integer.MIN_VALUE;
            } else {
                fxjVar = new fxj(this, la3Var);
            }
        } else {
            fxjVar = new fxj(this, la3Var);
        }
        fxj fxjVar2 = fxjVar;
        Object obj2 = fxjVar2.F;
        int i2 = fxjVar2.H;
        Object obj3 = jc3.q;
        switch (i2) {
            case 0:
                d26.N(obj2);
                String strC = this.c.c(o6k.Companion.serializer(), zbjVar.a());
                zvjVar = zvj.a;
                List listB = zbjVar.b();
                ArrayList arrayList2 = new ArrayList(rl2.t0(listB, 10));
                Iterator it = listB.iterator();
                while (it.hasNext()) {
                    bjb.x(((vtg) it.next()).g(), arrayList2);
                }
                fxjVar2.v = str5;
                fxjVar2.w = zbjVar;
                fxjVar2.x = gt5Var;
                ut5Var2 = ut5Var;
                fxjVar2.y = ut5Var2;
                vt5Var2 = vt5Var;
                fxjVar2.z = vt5Var2;
                fxjVar2.A = zvjVar;
                fxjVar2.B = str5;
                fxjVar2.C = arrayList2;
                fxjVar2.D = strC;
                fxjVar2.E = z;
                fxjVar2.H = 1;
                Object objF = F(fxjVar2);
                if (objF != obj3) {
                    zbjVar2 = zbjVar;
                    z2 = z;
                    gt5Var2 = gt5Var;
                    arrayList = arrayList2;
                    str2 = strC;
                    obj = objF;
                    str3 = str5;
                    int iIntValue = ((Number) obj).intValue();
                    zvjVar.getClass();
                    Object objE = zvj.e(iIntValue, str5, str2, arrayList);
                    try {
                        o6k o6kVarA = zbjVar2.a();
                        fxjVar2.v = str3;
                        fxjVar2.w = zbjVar2;
                        fxjVar2.x = gt5Var2;
                        fxjVar2.y = ut5Var2;
                        fxjVar2.z = vt5Var2;
                        fxjVar2.A = null;
                        fxjVar2.B = null;
                        fxjVar2.C = null;
                        fxjVar2.D = null;
                        fxjVar2.E = z2;
                        fxjVar2.H = 2;
                        objG = vt5Var2.g(o6kVarA, objE, fxjVar2);
                        if (objG != obj3) {
                            z3 = z2;
                            ut5Var3 = ut5Var2;
                            vt5Var3 = vt5Var2;
                            zbjVar3 = zbjVar2;
                            str4 = str3;
                            obj2 = objG;
                            try {
                                pbdVar = (pbd) obj2;
                                if (pbdVar.a()) {
                                    uijVarB = null;
                                } else {
                                    uijVarB = wij.b(pbdVar);
                                }
                                if (uijVarB == null) {
                                    List listB2 = zbjVar3.b();
                                    z6k z6kVar = (z6k) pbdVar.d;
                                    fxjVar2.v = null;
                                    fxjVar2.w = null;
                                    fxjVar2.x = null;
                                    fxjVar2.y = null;
                                    fxjVar2.z = null;
                                    fxjVar2.A = null;
                                    fxjVar2.B = null;
                                    fxjVar2.C = null;
                                    fxjVar2.E = z3;
                                    fxjVar2.H = 5;
                                    objB = B(listB2, z6kVar, z3, ut5Var3, fxjVar2);
                                    if (objB != obj3) {
                                        return objB;
                                    }
                                } else {
                                    z4 = z3;
                                    if ((uijVarB instanceof rij) || !((rij) uijVarB).c() || zbjVar3.b().size() <= 1) {
                                        List listB3 = zbjVar3.b();
                                        fxjVar2.v = null;
                                        fxjVar2.w = null;
                                        fxjVar2.x = null;
                                        fxjVar2.y = null;
                                        fxjVar2.z = null;
                                        fxjVar2.A = null;
                                        fxjVar2.B = null;
                                        fxjVar2.C = null;
                                        fxjVar2.E = z4;
                                        fxjVar2.H = 7;
                                        objC = C(listB3, uijVarB, fxjVar2);
                                        if (objC != obj3) {
                                            return objC;
                                        }
                                    } else {
                                        fxjVar2.v = null;
                                        fxjVar2.w = null;
                                        fxjVar2.x = null;
                                        fxjVar2.y = null;
                                        fxjVar2.z = null;
                                        fxjVar2.A = null;
                                        fxjVar2.B = null;
                                        fxjVar2.C = null;
                                        fxjVar2.E = z4;
                                        fxjVar2.H = 6;
                                        Object objB2 = b(str4, zbjVar3, gt5Var2, z4, ut5Var3, vt5Var3, fxjVar2);
                                        if (objB2 != obj3) {
                                            return objB2;
                                        }
                                    }
                                }
                            } catch (IOException e) {
                                e = e;
                                z3 = z3;
                                List listB4 = zbjVar3.b();
                                String message = e.getMessage();
                                fxjVar2.v = null;
                                fxjVar2.w = null;
                                fxjVar2.x = null;
                                fxjVar2.y = null;
                                fxjVar2.z = null;
                                fxjVar2.A = null;
                                fxjVar2.B = null;
                                fxjVar2.C = null;
                                fxjVar2.D = null;
                                fxjVar2.E = z3;
                                fxjVar2.H = 3;
                                objX2 = x(fxjVar2, message, listB4);
                                if (objX2 != obj3) {
                                    return objX2;
                                }
                            } catch (o9e e2) {
                                e = e2;
                                z3 = z3;
                                List listB5 = zbjVar3.b();
                                String strP = bjb.p("unreadable response: ", e.getMessage());
                                fxjVar2.v = null;
                                fxjVar2.w = null;
                                fxjVar2.x = null;
                                fxjVar2.y = null;
                                fxjVar2.z = null;
                                fxjVar2.A = null;
                                fxjVar2.B = null;
                                fxjVar2.C = null;
                                fxjVar2.D = null;
                                fxjVar2.E = z3;
                                fxjVar2.H = 4;
                                objX = x(fxjVar2, strP, listB5);
                                if (objX != obj3) {
                                    return objX;
                                }
                            }
                        }
                    } catch (IOException e3) {
                        e = e3;
                        z3 = z2;
                        zbjVar3 = zbjVar2;
                        List listB6 = zbjVar3.b();
                        String message2 = e.getMessage();
                        fxjVar2.v = null;
                        fxjVar2.w = null;
                        fxjVar2.x = null;
                        fxjVar2.y = null;
                        fxjVar2.z = null;
                        fxjVar2.A = null;
                        fxjVar2.B = null;
                        fxjVar2.C = null;
                        fxjVar2.D = null;
                        fxjVar2.E = z3;
                        fxjVar2.H = 3;
                        objX2 = x(fxjVar2, message2, listB6);
                        if (objX2 != obj3) {
                            return obj3;
                        }
                        return objX2;
                    } catch (o9e e4) {
                        e = e4;
                        z3 = z2;
                        zbjVar3 = zbjVar2;
                        List listB7 = zbjVar3.b();
                        String strP2 = bjb.p("unreadable response: ", e.getMessage());
                        fxjVar2.v = null;
                        fxjVar2.w = null;
                        fxjVar2.x = null;
                        fxjVar2.y = null;
                        fxjVar2.z = null;
                        fxjVar2.A = null;
                        fxjVar2.B = null;
                        fxjVar2.C = null;
                        fxjVar2.D = null;
                        fxjVar2.E = z3;
                        fxjVar2.H = 4;
                        objX = x(fxjVar2, strP2, listB7);
                        if (objX != obj3) {
                            return objX;
                        }
                        return obj3;
                    }
                }
                return obj3;
            case 1:
                boolean z5 = fxjVar2.E;
                String str6 = fxjVar2.D;
                ArrayList arrayList3 = fxjVar2.C;
                String str7 = fxjVar2.B;
                zvjVar = fxjVar2.A;
                vt5 vt5Var4 = fxjVar2.z;
                ut5 ut5Var4 = fxjVar2.y;
                gt5Var2 = fxjVar2.x;
                zbjVar2 = fxjVar2.w;
                str3 = fxjVar2.v;
                d26.N(obj2);
                z2 = z5;
                str5 = str7;
                arrayList = arrayList3;
                str2 = str6;
                obj = obj2;
                vt5Var2 = vt5Var4;
                ut5Var2 = ut5Var4;
                int iIntValue2 = ((Number) obj).intValue();
                zvjVar.getClass();
                Object objE2 = zvj.e(iIntValue2, str5, str2, arrayList);
                o6k o6kVarA2 = zbjVar2.a();
                fxjVar2.v = str3;
                fxjVar2.w = zbjVar2;
                fxjVar2.x = gt5Var2;
                fxjVar2.y = ut5Var2;
                fxjVar2.z = vt5Var2;
                fxjVar2.A = null;
                fxjVar2.B = null;
                fxjVar2.C = null;
                fxjVar2.D = null;
                fxjVar2.E = z2;
                fxjVar2.H = 2;
                objG = vt5Var2.g(o6kVarA2, objE2, fxjVar2);
                if (objG != obj3) {
                    z3 = z2;
                    ut5Var3 = ut5Var2;
                    vt5Var3 = vt5Var2;
                    zbjVar3 = zbjVar2;
                    str4 = str3;
                    obj2 = objG;
                    pbdVar = (pbd) obj2;
                    if (pbdVar.a()) {
                        uijVarB = null;
                    } else {
                        uijVarB = wij.b(pbdVar);
                    }
                    if (uijVarB == null) {
                        List listB8 = zbjVar3.b();
                        z6k z6kVar2 = (z6k) pbdVar.d;
                        fxjVar2.v = null;
                        fxjVar2.w = null;
                        fxjVar2.x = null;
                        fxjVar2.y = null;
                        fxjVar2.z = null;
                        fxjVar2.A = null;
                        fxjVar2.B = null;
                        fxjVar2.C = null;
                        fxjVar2.E = z3;
                        fxjVar2.H = 5;
                        objB = B(listB8, z6kVar2, z3, ut5Var3, fxjVar2);
                        if (objB != obj3) {
                            return objB;
                        }
                    } else {
                        z4 = z3;
                        if (uijVarB instanceof rij) {
                            List listB9 = zbjVar3.b();
                            fxjVar2.v = null;
                            fxjVar2.w = null;
                            fxjVar2.x = null;
                            fxjVar2.y = null;
                            fxjVar2.z = null;
                            fxjVar2.A = null;
                            fxjVar2.B = null;
                            fxjVar2.C = null;
                            fxjVar2.E = z4;
                            fxjVar2.H = 7;
                            objC = C(listB9, uijVarB, fxjVar2);
                            if (objC != obj3) {
                                return objC;
                            }
                        } else {
                            List listB10 = zbjVar3.b();
                            fxjVar2.v = null;
                            fxjVar2.w = null;
                            fxjVar2.x = null;
                            fxjVar2.y = null;
                            fxjVar2.z = null;
                            fxjVar2.A = null;
                            fxjVar2.B = null;
                            fxjVar2.C = null;
                            fxjVar2.E = z4;
                            fxjVar2.H = 7;
                            objC = C(listB10, uijVarB, fxjVar2);
                            if (objC != obj3) {
                                return objC;
                            }
                        }
                    }
                }
                return obj3;
            case 2:
                z3 = fxjVar2.E;
                vt5 vt5Var5 = fxjVar2.z;
                ut5Var3 = fxjVar2.y;
                gt5 gt5Var3 = fxjVar2.x;
                zbjVar3 = fxjVar2.w;
                str4 = fxjVar2.v;
                try {
                    d26.N(obj2);
                    gt5Var2 = gt5Var3;
                    vt5Var3 = vt5Var5;
                    pbdVar = (pbd) obj2;
                    if (pbdVar.a()) {
                        uijVarB = null;
                    } else {
                        uijVarB = wij.b(pbdVar);
                    }
                    if (uijVarB == null) {
                        List listB11 = zbjVar3.b();
                        z6k z6kVar3 = (z6k) pbdVar.d;
                        fxjVar2.v = null;
                        fxjVar2.w = null;
                        fxjVar2.x = null;
                        fxjVar2.y = null;
                        fxjVar2.z = null;
                        fxjVar2.A = null;
                        fxjVar2.B = null;
                        fxjVar2.C = null;
                        fxjVar2.E = z3;
                        fxjVar2.H = 5;
                        objB = B(listB11, z6kVar3, z3, ut5Var3, fxjVar2);
                        if (objB != obj3) {
                            return objB;
                        }
                    } else {
                        z4 = z3;
                        if (uijVarB instanceof rij) {
                            List listB12 = zbjVar3.b();
                            fxjVar2.v = null;
                            fxjVar2.w = null;
                            fxjVar2.x = null;
                            fxjVar2.y = null;
                            fxjVar2.z = null;
                            fxjVar2.A = null;
                            fxjVar2.B = null;
                            fxjVar2.C = null;
                            fxjVar2.E = z4;
                            fxjVar2.H = 7;
                            objC = C(listB12, uijVarB, fxjVar2);
                            if (objC != obj3) {
                                return objC;
                            }
                        } else {
                            List listB13 = zbjVar3.b();
                            fxjVar2.v = null;
                            fxjVar2.w = null;
                            fxjVar2.x = null;
                            fxjVar2.y = null;
                            fxjVar2.z = null;
                            fxjVar2.A = null;
                            fxjVar2.B = null;
                            fxjVar2.C = null;
                            fxjVar2.E = z4;
                            fxjVar2.H = 7;
                            objC = C(listB13, uijVarB, fxjVar2);
                            if (objC != obj3) {
                                return objC;
                            }
                        }
                    }
                } catch (IOException e5) {
                    e = e5;
                    List listB14 = zbjVar3.b();
                    String message3 = e.getMessage();
                    fxjVar2.v = null;
                    fxjVar2.w = null;
                    fxjVar2.x = null;
                    fxjVar2.y = null;
                    fxjVar2.z = null;
                    fxjVar2.A = null;
                    fxjVar2.B = null;
                    fxjVar2.C = null;
                    fxjVar2.D = null;
                    fxjVar2.E = z3;
                    fxjVar2.H = 3;
                    objX2 = x(fxjVar2, message3, listB14);
                    if (objX2 != obj3) {
                        return obj3;
                    }
                    return objX2;
                } catch (o9e e6) {
                    e = e6;
                    List listB15 = zbjVar3.b();
                    String strP3 = bjb.p("unreadable response: ", e.getMessage());
                    fxjVar2.v = null;
                    fxjVar2.w = null;
                    fxjVar2.x = null;
                    fxjVar2.y = null;
                    fxjVar2.z = null;
                    fxjVar2.A = null;
                    fxjVar2.B = null;
                    fxjVar2.C = null;
                    fxjVar2.D = null;
                    fxjVar2.E = z3;
                    fxjVar2.H = 4;
                    objX = x(fxjVar2, strP3, listB15);
                    if (objX != obj3) {
                        return objX;
                    }
                    return obj3;
                }
                return obj3;
            case 3:
                d26.N(obj2);
                return obj2;
            case 4:
                d26.N(obj2);
                return obj2;
            case 5:
            case 6:
            case 7:
                d26.N(obj2);
                return obj2;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E(List list, la3 la3Var) {
        gxj gxjVar;
        if (la3Var instanceof gxj) {
            gxjVar = (gxj) la3Var;
            int i = gxjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                gxjVar.y = i - Integer.MIN_VALUE;
            } else {
                gxjVar = new gxj(this, la3Var);
            }
        } else {
            gxjVar = new gxj(this, la3Var);
        }
        Object objA = gxjVar.w;
        int i2 = gxjVar.y;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objA);
            gxjVar.y = 1;
            objA = this.g.a(list, gxjVar);
            if (objA != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj2 = gxjVar.v;
            d26.N(objA);
            return obj2;
        }
        d26.N(objA);
        if (((Number) objA).intValue() > 0) {
            gxjVar.v = objA;
            gxjVar.y = 2;
            if (c(gxjVar) == obj) {
                return obj;
            }
        }
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object F(la3 la3Var) {
        hxj hxjVar;
        if (la3Var instanceof hxj) {
            hxjVar = (hxj) la3Var;
            int i = hxjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                hxjVar.x = i - Integer.MIN_VALUE;
            } else {
                hxjVar = new hxj(this, la3Var);
            }
        } else {
            hxjVar = new hxj(this, la3Var);
        }
        Object objI = hxjVar.v;
        int i2 = hxjVar.x;
        if (i2 == 0) {
            d26.N(objI);
            wv0 wv0Var = wv0.x;
            hxjVar.x = 1;
            objI = this.d.i(wv0Var, hxjVar);
            Object obj = jc3.q;
            if (objI == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objI);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) objI).iterator();
        while (it.hasNext()) {
            Integer numG0 = edg.G0(10, xcg.f1((String) it.next(), "WETRAKR_UNPARK_EPOCH:"));
            if (numG0 != null) {
                arrayList.add(numG0);
            }
        }
        Integer num = (Integer) ql2.U0(arrayList);
        return new Integer(num != null ? num.intValue() : 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00b3 -> B:23:0x0049). Please report as a decompilation issue!!! */
    public final Object a(z6k z6kVar, la3 la3Var) {
        ewj ewjVar;
        Iterator it;
        w6k w6kVar;
        if (la3Var instanceof ewj) {
            ewjVar = (ewj) la3Var;
            int i = ewjVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ewjVar.z = i - Integer.MIN_VALUE;
            } else {
                ewjVar = new ewj(this, la3Var);
            }
        } else {
            ewjVar = new ewj(this, la3Var);
        }
        Object obj = ewjVar.x;
        int i2 = ewjVar.z;
        if (i2 == 0) {
            d26.N(obj);
            Iterable iterableD = z6kVar != null ? z6kVar.d() : null;
            if (iterableD == null) {
                iterableD = mp4.q;
            }
            it = iterableD.iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w6kVar = ewjVar.w;
            it = ewjVar.v;
            try {
                d26.N(obj);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                leg.X0(this.p.a, null, cg5.n("play id ", w6kVar.b(), " not bound: ", e2.getMessage()), false);
            }
        }
        while (it.hasNext()) {
            w6kVar = (w6k) it.next();
            String strD = w6kVar.d();
            if (strD != null) {
                String strX1 = xcg.x1(19, strD);
                String str = strX1.length() == 19 ? strX1 : null;
                if (str != null && (w6kVar.c().equals("movie") || w6kVar.c().equals("episode"))) {
                    w1j w1jVar = this.n;
                    String strB = w6kVar.b();
                    String strC = w6kVar.c();
                    String strValueOf = String.valueOf(w6kVar.a());
                    ewjVar.v = it;
                    ewjVar.w = w6kVar;
                    ewjVar.z = 1;
                    Object objM0 = leg.M0(ewjVar, new y53((byte) 12, (ja3) null, (Object) strB, (Object) strC, (Object) strValueOf, str), w1jVar.a, false, true);
                    jc3 jc3Var = jc3.q;
                    if (objM0 == jc3Var) {
                        return jc3Var;
                    }
                }
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0099  */
    /* JADX WARN: Code duplicated, block: B:19:0x00af  */
    /* JADX WARN: Code duplicated, block: B:21:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00ad -> B:27:0x00e9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00ca -> B:23:0x00d2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(java.lang.String r19, defpackage.zbj r20, defpackage.gt5 r21, boolean r22, defpackage.ut5 r23, defpackage.vt5 r24, defpackage.la3 r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ixj.b(java.lang.String, zbj, gt5, boolean, ut5, vt5, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0072, code lost:
    
        if (r1.f(r8, r9, r0) == r5) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.la3 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.gwj
            if (r0 == 0) goto L13
            r0 = r9
            gwj r0 = (defpackage.gwj) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            gwj r0 = new gwj
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.x
            int r1 = r0.z
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L39
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.d26.N(r9)
            goto L75
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r2
        L31:
            wv0 r8 = r0.w
            j4e r1 = r0.v
            defpackage.d26.N(r9)
            goto L4f
        L39:
            defpackage.d26.N(r9)
            wv0 r9 = defpackage.wv0.x
            j4e r1 = r8.d
            r0.v = r1
            r0.w = r9
            r0.z = r4
            java.lang.Object r8 = r8.F(r0)
            if (r8 == r5) goto L74
            r7 = r9
            r9 = r8
            r8 = r7
        L4f:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            int r9 = r9 + r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "WETRAKR_UNPARK_EPOCH:"
            r4.<init>(r6)
            r4.append(r9)
            java.lang.String r9 = r4.toString()
            java.util.List r9 = defpackage.bn1.N(r9)
            r0.v = r2
            r0.w = r2
            r0.z = r3
            java.lang.Object r8 = r1.f(r8, r9, r0)
            if (r8 != r5) goto L75
        L74:
            return r5
        L75:
            woi r8 = defpackage.woi.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ixj.c(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e6 A[LOOP:1: B:29:0x00e0->B:31:0x00e6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x010f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:0: B:33:0x0109->B:44:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00f4 -> B:33:0x0109). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(java.util.List r10, defpackage.ja3 r11) {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ixj.d(java.util.List, ja3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f6 A[LOOP:1: B:37:0x00f0->B:39:0x00f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x011f  */
    /* JADX WARN: Code duplicated, block: B:50:0x013f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:? A[LOOP:0: B:41:0x0119->B:52:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0104 -> B:41:0x0119). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(java.util.List r11, defpackage.ja3 r12) {
        /*
            Method dump skipped, instruction units count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ixj.e(java.util.List, ja3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0128  */
    /* JADX WARN: Code duplicated, block: B:55:0x013e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x0160  */
    /* JADX WARN: Code duplicated, block: B:61:0x0168 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x0195  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x015c -> B:15:0x003a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0166 -> B:15:0x003a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0168 -> B:15:0x003a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x016a -> B:15:0x003a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0190 -> B:66:0x0193). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(java.util.List r24, defpackage.ja3 r25) {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ixj.f(java.util.List, ja3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:? A[LOOP:0: B:27:0x00a8->B:37:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(List list, ja3 ja3Var) {
        kwj kwjVar;
        List list2;
        Iterator it;
        Iterator it2;
        List list3;
        if (ja3Var instanceof kwj) {
            kwjVar = (kwj) ja3Var;
            int i = kwjVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                kwjVar.z = i - Integer.MIN_VALUE;
            } else {
                kwjVar = new kwj(this, ja3Var);
            }
        } else {
            kwjVar = new kwj(this, ja3Var);
        }
        Object obj = kwjVar.x;
        int i2 = kwjVar.z;
        jc3 jc3Var = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                it = kwjVar.w;
                List list4 = kwjVar.v;
                d26.N(obj);
                list2 = list4;
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it2 = kwjVar.w;
                d26.N(obj);
            }
            while (it2.hasNext()) {
                list3 = (List) it2.next();
                kwjVar.v = null;
                kwjVar.w = it2;
                kwjVar.z = 2;
                if (this.i.n(list3, kwjVar) == jc3Var) {
                    return jc3Var;
                }
            }
            return woi.a;
        }
        d26.N(obj);
        wv0 wv0Var = wv0.x;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList.add(((vtg) it3.next()).b());
        }
        this.f.b(dlc.q, wv0Var, arrayList);
        list2 = list;
        it = ql2.D0(l(list, wh9.u), 900).iterator();
        while (it.hasNext()) {
            List list5 = (List) it.next();
            kwjVar.v = list2;
            kwjVar.w = it;
            kwjVar.z = 1;
            if (this.h.w(list5, kwjVar) == jc3Var) {
                return jc3Var;
            }
        }
        it2 = ql2.D0(l(list2, wh9.t), 900).iterator();
        while (it2.hasNext()) {
            list3 = (List) it2.next();
            kwjVar.v = null;
            kwjVar.w = it2;
            kwjVar.z = 2;
            if (this.i.n(list3, kwjVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(List list, la3 la3Var) {
        lwj lwjVar;
        Iterator it;
        if (la3Var instanceof lwj) {
            lwjVar = (lwj) la3Var;
            int i = lwjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                lwjVar.y = i - Integer.MIN_VALUE;
            } else {
                lwjVar = new lwj(this, la3Var);
            }
        } else {
            lwjVar = new lwj(this, la3Var);
        }
        Object obj = lwjVar.w;
        int i2 = lwjVar.y;
        if (i2 == 0) {
            d26.N(obj);
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                bjb.x(((vtg) it2.next()).g(), arrayList);
            }
            it = ql2.D0(arrayList, 900).iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = lwjVar.v;
            d26.N(obj);
        }
        while (it.hasNext()) {
            List list2 = (List) it.next();
            lwjVar.v = it;
            lwjVar.y = 1;
            Object objE = this.g.e(list2, lwjVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(uch uchVar, la3 la3Var) throws Throwable {
        mwj mwjVar;
        uch uchVar2;
        v4a v4aVar;
        Throwable th;
        v4a v4aVar2;
        if (la3Var instanceof mwj) {
            mwjVar = (mwj) la3Var;
            int i = mwjVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                mwjVar.z = i - Integer.MIN_VALUE;
            } else {
                mwjVar = new mwj(this, la3Var);
            }
        } else {
            mwjVar = new mwj(this, la3Var);
        }
        Object objJ = mwjVar.x;
        int i2 = mwjVar.z;
        Object obj = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objJ);
                mwjVar.v = uchVar;
                v4a v4aVar3 = this.q;
                mwjVar.w = v4aVar3;
                mwjVar.z = 1;
                if (v4aVar3.c(mwjVar) != obj) {
                    uchVar2 = uchVar;
                    v4aVar = v4aVar3;
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                v4aVar2 = mwjVar.w;
                try {
                    d26.N(objJ);
                    dwj dwjVar = (dwj) objJ;
                    v4aVar2.g(null);
                    return dwjVar;
                } catch (Throwable th2) {
                    th = th2;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            v4aVar = mwjVar.w;
            uchVar2 = mwjVar.v;
            d26.N(objJ);
            mwjVar.v = null;
            mwjVar.w = v4aVar;
            mwjVar.z = 2;
            objJ = j(uchVar2, mwjVar);
            if (objJ != obj) {
                v4aVar2 = v4aVar;
                dwj dwjVar2 = (dwj) objJ;
                v4aVar2.g(null);
                return dwjVar2;
            }
            return obj;
        } catch (Throwable th3) {
            v4a v4aVar4 = v4aVar;
            th = th3;
            v4aVar2 = v4aVar4;
            v4aVar2.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:34:0x0115  */
    /* JADX WARN: Code duplicated, block: B:38:0x012d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0148  */
    /* JADX WARN: Code duplicated, block: B:46:0x015b  */
    /* JADX WARN: Code duplicated, block: B:48:0x015f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0164  */
    /* JADX WARN: Code duplicated, block: B:53:0x0173  */
    /* JADX WARN: Code duplicated, block: B:55:0x0185  */
    /* JADX WARN: Code duplicated, block: B:56:0x018c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0192  */
    /* JADX WARN: Code duplicated, block: B:61:0x019e  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:86:0x021c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0243  */
    /* JADX WARN: Code duplicated, block: B:96:0x0291  */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.Iterator, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x0209 -> B:84:0x0216). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x0243 -> B:90:0x0249). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object j(defpackage.uch r27, defpackage.la3 r28) {
        /*
            Method dump skipped, instruction units count: 676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ixj.j(uch, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
    
        if (r13 != r10) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(defpackage.vtg r12, defpackage.la3 r13) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ixj.k(vtg, la3):java.lang.Object");
    }

    public final List m(List list, List list2) {
        if (list2.isEmpty()) {
            return mp4.q;
        }
        if (list.size() == 1) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            vtg vtgVar = (vtg) obj;
            if (!list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    s6k s6kVar = (s6k) it.next();
                    zvj zvjVar = zvj.a;
                    if (zvj.j(s6kVar, vtgVar)) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            leg.X0(this.p.a, null, list2.size() + " write issues named none of " + list.size() + " rows", false);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0059  */
    /* JADX WARN: Code duplicated, block: B:21:0x0071 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:29:0x009e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c8 A[PHI: r1 r5 r6 r12
      0x00c8: PHI (r1v2 java.util.Iterator) = 
      (r1v3 java.util.Iterator)
      (r1v4 java.util.Iterator)
      (r1v4 java.util.Iterator)
      (r1v4 java.util.Iterator)
      (r1v6 java.util.Iterator)
     binds: [B:25:0x008f, B:28:0x009c, B:29:0x009e, B:30:0x00a0, B:35:0x00c3] A[DONT_GENERATE, DONT_INLINE]
      0x00c8: PHI (r5v1 zi8) = (r5v2 zi8), (r5v3 zi8), (r5v3 zi8), (r5v3 zi8), (r5v5 zi8) binds: [B:25:0x008f, B:28:0x009c, B:29:0x009e, B:30:0x00a0, B:35:0x00c3] A[DONT_GENERATE, DONT_INLINE]
      0x00c8: PHI (r6v1 zi8) = (r6v2 zi8), (r6v3 zi8), (r6v3 zi8), (r6v3 zi8), (r6v5 zi8) binds: [B:25:0x008f, B:28:0x009c, B:29:0x009e, B:30:0x00a0, B:35:0x00c3] A[DONT_GENERATE, DONT_INLINE]
      0x00c8: PHI (r12v2 vtg) = (r12v3 vtg), (r12v6 vtg), (r12v6 vtg), (r12v6 vtg), (r12v9 vtg) binds: [B:25:0x008f, B:28:0x009c, B:29:0x009e, B:30:0x00a0, B:35:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0091 -> B:38:0x00c9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00be -> B:34:0x00c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00c8 -> B:38:0x00c9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable n(java.util.List r12, defpackage.la3 r13) {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ixj.n(java.util.List, la3):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0080, code lost:
    
        if (h(r10, r12) != r8) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(defpackage.vtg r10, defpackage.hr r11, defpackage.la3 r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.qwj
            if (r0 == 0) goto L14
            r0 = r12
            qwj r0 = (defpackage.qwj) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.y = r1
        L12:
            r12 = r0
            goto L1a
        L14:
            qwj r0 = new qwj
            r0.<init>(r9, r12)
            goto L12
        L1a:
            java.lang.Object r0 = r12.w
            int r1 = r12.y
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 1
            r6 = 2
            r7 = 0
            jc3 r8 = defpackage.jc3.q
            if (r1 == 0) goto L46
            if (r1 == r5) goto L40
            if (r1 == r6) goto L3c
            if (r1 == r4) goto L3c
            if (r1 == r3) goto L38
            if (r1 == r2) goto L3c
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r7
        L38:
            defpackage.d26.N(r0)
            goto L82
        L3c:
            defpackage.d26.N(r0)
            return r0
        L40:
            vtg r10 = r12.v
            defpackage.d26.N(r0)     // Catch: defpackage.o9e -> L94 java.io.IOException -> Laf
            goto L53
        L46:
            defpackage.d26.N(r0)
            r12.v = r10     // Catch: defpackage.o9e -> L94 java.io.IOException -> Laf
            r12.y = r5     // Catch: defpackage.o9e -> L94 java.io.IOException -> Laf
            java.lang.Object r0 = r11.j(r12)     // Catch: defpackage.o9e -> L94 java.io.IOException -> Laf
            if (r0 == r8) goto Lc3
        L53:
            pbd r0 = (defpackage.pbd) r0     // Catch: defpackage.o9e -> L94 java.io.IOException -> Laf
            boolean r11 = r0.a()
            if (r11 != 0) goto L74
            int r11 = r0.a
            r1 = 404(0x194, float:5.66E-43)
            if (r11 == r1) goto L74
            java.util.List r10 = defpackage.bn1.N(r10)
            uij r11 = defpackage.wij.b(r0)
            r12.v = r7
            r12.y = r2
            java.lang.Object r9 = r9.C(r10, r11, r12)
            if (r9 == r8) goto Lc3
            return r9
        L74:
            java.util.List r10 = defpackage.bn1.N(r10)
            r12.v = r7
            r12.y = r3
            java.lang.Object r9 = r9.h(r10, r12)
            if (r9 == r8) goto Lc3
        L82:
            cwj r9 = new cwj
            dwj r0 = new dwj
            r5 = 0
            r6 = 62
            r1 = 1
            r2 = 0
            r3 = 0
            r4 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r9.<init>(r0)
            return r9
        L94:
            r0 = move-exception
            r11 = r0
            java.util.List r10 = defpackage.bn1.N(r10)
            java.lang.String r11 = r11.getMessage()
            java.lang.String r0 = "unreadable response: "
            java.lang.String r11 = defpackage.bjb.p(r0, r11)
            r12.v = r7
            r12.y = r4
            java.lang.Object r9 = r9.x(r12, r11, r10)
            if (r9 == r8) goto Lc3
            return r9
        Laf:
            r0 = move-exception
            r11 = r0
            java.util.List r10 = defpackage.bn1.N(r10)
            java.lang.String r11 = r11.getMessage()
            r12.v = r7
            r12.y = r6
            java.lang.Object r9 = r9.x(r12, r11, r10)
            if (r9 != r8) goto Lc4
        Lc3:
            return r8
        Lc4:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ixj.o(vtg, hr, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(la3 la3Var, String str, List list) {
        rwj rwjVar;
        Iterator it;
        String str2;
        if (la3Var instanceof rwj) {
            rwjVar = (rwj) la3Var;
            int i = rwjVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                rwjVar.A = i - Integer.MIN_VALUE;
            } else {
                rwjVar = new rwj(this, la3Var);
            }
        } else {
            rwjVar = new rwj(this, la3Var);
        }
        Object obj = rwjVar.y;
        int i2 = rwjVar.A;
        if (i2 == 0) {
            d26.N(obj);
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                bjb.x(((vtg) it2.next()).g(), arrayList);
            }
            it = ql2.D0(arrayList, 900).iterator();
            str2 = str;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = rwjVar.x;
            String str3 = rwjVar.w;
            List list2 = rwjVar.v;
            d26.N(obj);
            str2 = str3;
            list = list2;
        }
        while (it.hasNext()) {
            List list3 = (List) it.next();
            rwjVar.v = list;
            rwjVar.w = str2;
            rwjVar.x = it;
            rwjVar.A = 1;
            Object objX = this.g.x(rwjVar, str2, list3);
            jc3 jc3Var = jc3.q;
            if (objX == jc3Var) {
                return jc3Var;
            }
        }
        return new cwj(new dwj(0, 0, 0, list.size(), 0, 55));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(la3 la3Var) {
        swj swjVar;
        if (la3Var instanceof swj) {
            swjVar = (swj) la3Var;
            int i = swjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                swjVar.x = i - Integer.MIN_VALUE;
            } else {
                swjVar = new swj(this, la3Var);
            }
        } else {
            swjVar = new swj(this, la3Var);
        }
        Object objV = swjVar.v;
        int i2 = swjVar.x;
        if (i2 == 0) {
            d26.N(objV);
            abj abjVar = this.e.w;
            swjVar.x = 1;
            objV = bf3.v(abjVar, swjVar);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objV);
        }
        String str = (String) objV;
        if (str == null) {
            str = "";
        }
        return "WETRAKR_PLAN_LIMIT:".concat(str);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0124 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0328 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x020a, code lost:
    
        if (r1 != r12) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(java.util.List r22, defpackage.la3 r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 882
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ixj.r(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    /* JADX WARN: Code duplicated, block: B:19:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0094 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0095  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0081 -> B:20:0x0084). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object s(java.util.List r11, defpackage.la3 r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof defpackage.vwj
            if (r0 == 0) goto L13
            r0 = r12
            vwj r0 = (defpackage.vwj) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            vwj r0 = new vwj
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.x
            int r1 = r0.z
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L2a
            cwj r11 = r0.w
            java.util.Iterator r1 = r0.v
            defpackage.d26.N(r12)
            r4 = r10
            goto L84
        L2a:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r10)
            r10 = 0
            return r10
        L31:
            defpackage.d26.N(r12)
            cwj r12 = new cwj
            dwj r3 = new dwj
            r8 = 0
            r9 = 63
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r12.<init>(r3)
            java.util.Iterator r11 = r11.iterator()
            r1 = r11
            r11 = r12
        L4b:
            boolean r12 = r1.hasNext()
            if (r12 == 0) goto L97
            java.lang.Object r12 = r1.next()
            r6 = r12
            vtg r6 = (defpackage.vtg) r6
            wh9 r12 = r6.j()
            java.lang.String r3 = r6.b()
            java.lang.Integer r4 = r6.q()
            java.lang.Integer r5 = r6.e()
            azj r5 = defpackage.bgd.h(r12, r3, r4, r5)
            hr r3 = new hr
            r8 = 19
            r7 = 0
            r4 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            r0.v = r1
            r0.w = r11
            r0.z = r2
            java.lang.Object r12 = r4.o(r6, r3, r0)
            jc3 r10 = defpackage.jc3.q
            if (r12 != r10) goto L84
            return r10
        L84:
            cwj r12 = (defpackage.cwj) r12
            cwj r11 = r11.c(r12)
            dwj r10 = r11.b()
            boolean r10 = r10.e()
            if (r10 == 0) goto L95
            return r11
        L95:
            r10 = r4
            goto L4b
        L97:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ixj.s(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0106 A[PHI: r1 r14
      0x0106: PHI (r1v26 java.util.Iterator) = 
      (r1v4 java.util.Iterator)
      (r1v12 java.util.Iterator)
      (r1v15 java.util.Iterator)
      (r1v18 java.util.Iterator)
      (r1v21 java.util.Iterator)
      (r1v30 java.util.Iterator)
     binds: [B:38:0x00fb, B:99:0x0106, B:100:0x0106, B:83:0x0241, B:90:0x026a, B:72:0x020f] A[DONT_GENERATE, DONT_INLINE]
      0x0106: PHI (r14v35 cwj) = (r14v4 cwj), (r14v13 cwj), (r14v15 cwj), (r14v25 cwj), (r14v30 cwj), (r14v36 cwj) binds: [B:38:0x00fb, B:99:0x0106, B:100:0x0106, B:83:0x0241, B:90:0x026a, B:72:0x020f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x010c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0128  */
    /* JADX WARN: Code duplicated, block: B:46:0x0134  */
    /* JADX WARN: Code duplicated, block: B:51:0x0155 A[LOOP:1: B:49:0x014f->B:51:0x0155, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x0186  */
    /* JADX WARN: Code duplicated, block: B:59:0x0191  */
    /* JADX WARN: Code duplicated, block: B:62:0x019b A[LOOP:2: B:60:0x0195->B:62:0x019b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00f2 -> B:37:0x00f4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0200 -> B:70:0x0201). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object t(java.util.List r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ixj.t(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x011e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0127  */
    /* JADX WARN: Code duplicated, block: B:41:0x012f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0145  */
    /* JADX WARN: Code duplicated, block: B:49:0x015b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0161  */
    /* JADX WARN: Code duplicated, block: B:52:0x0166  */
    /* JADX WARN: Code duplicated, block: B:55:0x016b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0172  */
    /* JADX WARN: Code duplicated, block: B:59:0x0177  */
    /* JADX WARN: Code duplicated, block: B:61:0x017a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0182  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:76:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:89:0x0239 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code duplicated, block: B:95:0x0256 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0140, code lost:
    
        if (r0 != r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0156, code lost:
    
        if (r0 != r3) goto L47;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x0182, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(java.util.List r11, defpackage.la3 r12) {
        /*
            Method dump skipped, instruction units count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ixj.u(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(la3 la3Var) {
        ywj ywjVar;
        if (la3Var instanceof ywj) {
            ywjVar = (ywj) la3Var;
            int i = ywjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ywjVar.x = i - Integer.MIN_VALUE;
            } else {
                ywjVar = new ywj(this, la3Var);
            }
        } else {
            ywjVar = new ywj(this, la3Var);
        }
        Object obj = ywjVar.v;
        int i2 = ywjVar.x;
        if (i2 == 0) {
            d26.N(obj);
            List listN = bn1.N("error_wetrakr_episode_date_unknown");
            ywjVar.x = 1;
            Object objE = E(listN, ywjVar);
            Object obj2 = jc3.q;
            if (objE == obj2) {
                return obj2;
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

    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(la3 la3Var) {
        zwj zwjVar;
        wv0 wv0Var;
        j4e j4eVar;
        if (la3Var instanceof zwj) {
            zwjVar = (zwj) la3Var;
            int i = zwjVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                zwjVar.z = i - Integer.MIN_VALUE;
            } else {
                zwjVar = new zwj(this, la3Var);
            }
        } else {
            zwjVar = new zwj(this, la3Var);
        }
        Object objD = zwjVar.x;
        int i2 = zwjVar.z;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objD);
            wv0Var = wv0.x;
            j4e j4eVar2 = this.d;
            zwjVar.v = j4eVar2;
            zwjVar.w = wv0Var;
            zwjVar.z = 1;
            Object objQ = q(zwjVar);
            if (objQ != obj) {
                j4eVar = j4eVar2;
                objD = objQ;
            }
            return obj;
        }
        if (i2 == 1) {
            wv0Var = zwjVar.w;
            j4eVar = zwjVar.v;
            d26.N(objD);
        } else {
            if (i2 == 2) {
                d26.N(objD);
                if (!((Boolean) objD).booleanValue()) {
                    List listN = bn1.N("error_wetrakr_plan_limit");
                    zwjVar.z = 3;
                    objD = this.g.a(listN, zwjVar);
                    if (objD != obj) {
                    }
                    return obj;
                }
                return woiVar;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    d26.N(objD);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objD);
        }
        if (((Number) objD).intValue() > 0) {
            zwjVar.z = 4;
            if (c(zwjVar) == obj) {
                return obj;
            }
        }
        return woiVar;
        zwjVar.v = null;
        zwjVar.w = null;
        zwjVar.z = 2;
        objD = j4eVar.d(wv0Var, (String) objD, zwjVar);
        if (objD != obj) {
            if (!((Boolean) objD).booleanValue()) {
                List listN2 = bn1.N("error_wetrakr_plan_limit");
                zwjVar.z = 3;
                objD = this.g.a(listN2, zwjVar);
                if (objD != obj) {
                    if (((Number) objD).intValue() > 0) {
                        zwjVar.z = 4;
                        if (c(zwjVar) == obj) {
                        }
                    }
                }
            }
            return woiVar;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(la3 la3Var, String str, List list) {
        axj axjVar;
        Iterator it;
        String str2;
        if (la3Var instanceof axj) {
            axjVar = (axj) la3Var;
            int i = axjVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                axjVar.A = i - Integer.MIN_VALUE;
            } else {
                axjVar = new axj(this, la3Var);
            }
        } else {
            axjVar = new axj(this, la3Var);
        }
        Object obj = axjVar.y;
        int i2 = axjVar.A;
        if (i2 == 0) {
            d26.N(obj);
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                bjb.x(((vtg) it2.next()).g(), arrayList);
            }
            it = ql2.D0(arrayList, 900).iterator();
            str2 = str;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = axjVar.x;
            String str3 = axjVar.w;
            List list2 = axjVar.v;
            d26.N(obj);
            str2 = str3;
            list = list2;
        }
        while (it.hasNext()) {
            List list3 = (List) it.next();
            axjVar.v = list;
            axjVar.w = str2;
            axjVar.x = it;
            axjVar.A = 1;
            Object objW = this.g.w(axjVar, str2, list3);
            jc3 jc3Var = jc3.q;
            if (objW == jc3Var) {
                return jc3Var;
            }
        }
        dwj dwjVar = new dwj(0, list.size(), 0, 0, 0, 61);
        ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            bjb.x(((vtg) it3.next()).g(), arrayList2);
        }
        return new cwj(dwjVar, ql2.D1(arrayList2));
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0124  */
    /* JADX WARN: Code duplicated, block: B:39:0x0146  */
    /* JADX WARN: Code duplicated, block: B:41:0x0149  */
    /* JADX WARN: Code duplicated, block: B:48:0x0187  */
    /* JADX WARN: Code duplicated, block: B:51:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:54:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:64:0x0207  */
    /* JADX WARN: Code duplicated, block: B:66:0x021d  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v15, types: [ate, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    public final Object y(vtg vtgVar, la3 la3Var) {
        bxj bxjVar;
        jc3 jc3Var;
        ja3 ja3Var;
        Object obj;
        vtg vtgVar2;
        Integer numQ;
        Object obj2;
        int i;
        int i2;
        Object objM0;
        String strB;
        int i3;
        jc3 jc3Var2;
        Object objM1;
        vtg vtgVar3;
        int i4;
        int i5;
        String strB2;
        String strB3;
        Object obj3;
        Object objK;
        int i6;
        vtg vtgVar4;
        Object obj4;
        String strB4;
        int i7;
        int i8;
        Object obj5;
        String strB5;
        Object objL;
        int i9;
        int i10;
        ?? r14;
        vtg vtgVar5 = vtgVar;
        if (la3Var instanceof bxj) {
            bxjVar = (bxj) la3Var;
            int i11 = bxjVar.C;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                bxjVar.C = i11 - Integer.MIN_VALUE;
            } else {
                bxjVar = new bxj(this, la3Var);
            }
        } else {
            bxjVar = new bxj(this, la3Var);
        }
        Object obj6 = bxjVar.A;
        int i12 = bxjVar.C;
        byte b = 10;
        mv9 mv9Var = this.i;
        ate ateVar = this.h;
        wu4 wu4Var = this.k;
        woi woiVar = woi.a;
        Object obj7 = null;
        boolean z = false;
        jc3 jc3Var3 = jc3.q;
        switch (i12) {
            case 0:
                d26.N(obj6);
                String strR = vtgVar5.r();
                if (strR != null) {
                    int iOrdinal = vtgVar5.j().ordinal();
                    w1j w1jVar = this.n;
                    if (iOrdinal == 0) {
                        jc3Var = jc3Var3;
                        ja3Var = null;
                        String strB6 = vtgVar5.b();
                        bxjVar.v = vtgVar5;
                        bxjVar.C = 1;
                        Object objM2 = leg.M0(bxjVar, new y7a((byte) 24, ja3Var, strB6, strR), w1jVar.a, false, true);
                        if (objM2 == jc3Var) {
                            return jc3Var;
                        }
                        obj = objM2;
                        vtgVar2 = vtgVar5;
                        if (((Number) obj).intValue() != 0) {
                            String strB7 = vtgVar2.b();
                            bxjVar.v = vtgVar2;
                            bxjVar.C = 2;
                            objM0 = leg.M0(bxjVar, new kb8(strB7, ja3Var, b), mv9Var.a, false, true);
                            if (objM0 != jc3Var) {
                                objM0 = woiVar;
                            }
                            if (objM0 == jc3Var) {
                                return jc3Var;
                            }
                            strB = vtgVar2.b();
                            bxjVar.v = vtgVar2;
                            bxjVar.C = 3;
                            if (mv9Var.p(strB, bxjVar) == jc3Var) {
                                return jc3Var;
                            }
                            vtgVar2.getClass();
                            return woiVar;
                        }
                    } else if (iOrdinal == 3 && (numQ = vtgVar5.q()) != null) {
                        int iIntValue = numQ.intValue();
                        Integer numE = vtgVar5.e();
                        if (numE != null) {
                            int iIntValue2 = numE.intValue();
                            String strB8 = vtgVar5.b();
                            bxjVar.v = vtgVar5;
                            bxjVar.y = iIntValue;
                            bxjVar.z = iIntValue2;
                            bxjVar.C = 4;
                            Object objM3 = leg.M0(bxjVar, new s44(iIntValue, strB8, strR, iIntValue2, null), w1jVar.a, false, true);
                            if (objM3 == jc3Var3) {
                                return jc3Var3;
                            }
                            obj2 = objM3;
                            i = iIntValue;
                            i2 = iIntValue2;
                            if (((Number) obj2).intValue() != 0) {
                                String strB9 = vtgVar5.b();
                                bxjVar.v = vtgVar5;
                                bxjVar.y = i;
                                bxjVar.z = i2;
                                bxjVar.C = 5;
                                i3 = i2;
                                jc3Var2 = jc3Var3;
                                objM1 = leg.M0(bxjVar, new du4(strB9, i, i3, (ja3) (z ? 1 : 0), (byte) 1), wu4Var.a, false, true);
                                if (objM1 != jc3Var2) {
                                    objM1 = woiVar;
                                }
                                if (objM1 != jc3Var2) {
                                    return jc3Var2;
                                }
                                vtgVar3 = vtgVar5;
                                i4 = i;
                                i5 = i3;
                                strB2 = vtgVar3.b();
                                bxjVar.v = vtgVar3;
                                bxjVar.y = i4;
                                bxjVar.z = i5;
                                bxjVar.C = 6;
                                if (wu4Var.w(i4, i5, bxjVar, strB2) == jc3Var2) {
                                    return jc3Var2;
                                }
                                strB3 = vtgVar3.b();
                                bxjVar.v = vtgVar3;
                                bxjVar.y = i4;
                                bxjVar.z = i5;
                                bxjVar.C = 7;
                                obj3 = obj7;
                                if (ateVar.x(strB3, bxjVar) == jc3Var2) {
                                    return jc3Var2;
                                }
                                String strB10 = vtgVar3.b();
                                bxjVar.v = vtgVar3;
                                bxjVar.y = i4;
                                bxjVar.z = i5;
                                bxjVar.C = 8;
                                objK = wu4Var.k(i4, bxjVar, strB10);
                                if (objK == jc3Var2) {
                                    return jc3Var2;
                                }
                                vtg vtgVar6 = vtgVar3;
                                i6 = i4;
                                vtgVar4 = vtgVar6;
                                obj4 = obj3;
                                strB4 = vtgVar4.b();
                                bxjVar.v = vtgVar4;
                                bxjVar.y = i6;
                                bxjVar.z = i5;
                                bxjVar.C = 9;
                                if (this.j.s(i6, bxjVar, strB4, (String) objK) != jc3Var2) {
                                    return jc3Var2;
                                }
                                i7 = i5;
                                i8 = i6;
                                obj5 = obj4;
                                strB5 = vtgVar4.b();
                                String strB11 = vtgVar4.b();
                                bxjVar.v = vtgVar4;
                                bxjVar.w = ateVar;
                                bxjVar.x = strB5;
                                bxjVar.y = i8;
                                bxjVar.z = i7;
                                bxjVar.C = 10;
                                objL = wu4Var.l(strB11, bxjVar);
                                if (objL == jc3Var2) {
                                    return jc3Var2;
                                }
                                int i13 = i8;
                                i9 = i7;
                                vtgVar2 = vtgVar4;
                                i10 = i13;
                                r14 = obj5;
                                bxjVar.v = vtgVar2;
                                bxjVar.w = r14;
                                bxjVar.x = r14;
                                bxjVar.y = i10;
                                bxjVar.z = i9;
                                bxjVar.C = 11;
                                if (ateVar.P(strB5, (String) objL, bxjVar) == jc3Var2) {
                                    return jc3Var2;
                                }
                                vtgVar2.getClass();
                                return woiVar;
                            }
                        }
                    }
                }
                return woiVar;
            case 1:
                vtgVar2 = bxjVar.v;
                d26.N(obj6);
                obj = obj6;
                jc3Var = jc3Var3;
                ja3Var = null;
                if (((Number) obj).intValue() != 0) {
                    String strB12 = vtgVar2.b();
                    bxjVar.v = vtgVar2;
                    bxjVar.C = 2;
                    objM0 = leg.M0(bxjVar, new kb8(strB12, ja3Var, b), mv9Var.a, false, true);
                    if (objM0 != jc3Var) {
                        objM0 = woiVar;
                    }
                    if (objM0 == jc3Var) {
                        return jc3Var;
                    }
                    strB = vtgVar2.b();
                    bxjVar.v = vtgVar2;
                    bxjVar.C = 3;
                    if (mv9Var.p(strB, bxjVar) == jc3Var) {
                        return jc3Var;
                    }
                    vtgVar2.getClass();
                    return woiVar;
                }
                return woiVar;
            case 2:
                vtgVar2 = bxjVar.v;
                d26.N(obj6);
                jc3Var = jc3Var3;
                strB = vtgVar2.b();
                bxjVar.v = vtgVar2;
                bxjVar.C = 3;
                if (mv9Var.p(strB, bxjVar) == jc3Var) {
                    return jc3Var;
                }
                vtgVar2.getClass();
                return woiVar;
            case 3:
            case 11:
                vtgVar2 = bxjVar.v;
                d26.N(obj6);
                vtgVar2.getClass();
                return woiVar;
            case 4:
                int i14 = bxjVar.z;
                int i15 = bxjVar.y;
                vtg vtgVar7 = bxjVar.v;
                d26.N(obj6);
                i = i15;
                obj2 = obj6;
                i2 = i14;
                vtgVar5 = vtgVar7;
                if (((Number) obj2).intValue() != 0) {
                    String strB13 = vtgVar5.b();
                    bxjVar.v = vtgVar5;
                    bxjVar.y = i;
                    bxjVar.z = i2;
                    bxjVar.C = 5;
                    i3 = i2;
                    jc3Var2 = jc3Var3;
                    objM1 = leg.M0(bxjVar, new du4(strB13, i, i3, (ja3) (z ? 1 : 0), (byte) 1), wu4Var.a, false, true);
                    if (objM1 != jc3Var2) {
                        objM1 = woiVar;
                    }
                    if (objM1 != jc3Var2) {
                        return jc3Var2;
                    }
                    vtgVar3 = vtgVar5;
                    i4 = i;
                    i5 = i3;
                    strB2 = vtgVar3.b();
                    bxjVar.v = vtgVar3;
                    bxjVar.y = i4;
                    bxjVar.z = i5;
                    bxjVar.C = 6;
                    if (wu4Var.w(i4, i5, bxjVar, strB2) == jc3Var2) {
                        return jc3Var2;
                    }
                    strB3 = vtgVar3.b();
                    bxjVar.v = vtgVar3;
                    bxjVar.y = i4;
                    bxjVar.z = i5;
                    bxjVar.C = 7;
                    obj3 = obj7;
                    if (ateVar.x(strB3, bxjVar) == jc3Var2) {
                        return jc3Var2;
                    }
                    String strB14 = vtgVar3.b();
                    bxjVar.v = vtgVar3;
                    bxjVar.y = i4;
                    bxjVar.z = i5;
                    bxjVar.C = 8;
                    objK = wu4Var.k(i4, bxjVar, strB14);
                    if (objK == jc3Var2) {
                        return jc3Var2;
                    }
                    vtg vtgVar8 = vtgVar3;
                    i6 = i4;
                    vtgVar4 = vtgVar8;
                    obj4 = obj3;
                    strB4 = vtgVar4.b();
                    bxjVar.v = vtgVar4;
                    bxjVar.y = i6;
                    bxjVar.z = i5;
                    bxjVar.C = 9;
                    if (this.j.s(i6, bxjVar, strB4, (String) objK) != jc3Var2) {
                        return jc3Var2;
                    }
                    i7 = i5;
                    i8 = i6;
                    obj5 = obj4;
                    strB5 = vtgVar4.b();
                    String strB15 = vtgVar4.b();
                    bxjVar.v = vtgVar4;
                    bxjVar.w = ateVar;
                    bxjVar.x = strB5;
                    bxjVar.y = i8;
                    bxjVar.z = i7;
                    bxjVar.C = 10;
                    objL = wu4Var.l(strB15, bxjVar);
                    if (objL == jc3Var2) {
                        return jc3Var2;
                    }
                    int i16 = i8;
                    i9 = i7;
                    vtgVar2 = vtgVar4;
                    i10 = i16;
                    r14 = obj5;
                    bxjVar.v = vtgVar2;
                    bxjVar.w = r14;
                    bxjVar.x = r14;
                    bxjVar.y = i10;
                    bxjVar.z = i9;
                    bxjVar.C = 11;
                    if (ateVar.P(strB5, (String) objL, bxjVar) == jc3Var2) {
                        return jc3Var2;
                    }
                    vtgVar2.getClass();
                    return woiVar;
                }
                return woiVar;
            case 5:
                i5 = bxjVar.z;
                i4 = bxjVar.y;
                vtgVar3 = bxjVar.v;
                d26.N(obj6);
                jc3Var2 = jc3Var3;
                strB2 = vtgVar3.b();
                bxjVar.v = vtgVar3;
                bxjVar.y = i4;
                bxjVar.z = i5;
                bxjVar.C = 6;
                if (wu4Var.w(i4, i5, bxjVar, strB2) == jc3Var2) {
                    return jc3Var2;
                }
                strB3 = vtgVar3.b();
                bxjVar.v = vtgVar3;
                bxjVar.y = i4;
                bxjVar.z = i5;
                bxjVar.C = 7;
                obj3 = obj7;
                if (ateVar.x(strB3, bxjVar) == jc3Var2) {
                    return jc3Var2;
                }
                String strB16 = vtgVar3.b();
                bxjVar.v = vtgVar3;
                bxjVar.y = i4;
                bxjVar.z = i5;
                bxjVar.C = 8;
                objK = wu4Var.k(i4, bxjVar, strB16);
                if (objK == jc3Var2) {
                    return jc3Var2;
                }
                vtg vtgVar9 = vtgVar3;
                i6 = i4;
                vtgVar4 = vtgVar9;
                obj4 = obj3;
                strB4 = vtgVar4.b();
                bxjVar.v = vtgVar4;
                bxjVar.y = i6;
                bxjVar.z = i5;
                bxjVar.C = 9;
                if (this.j.s(i6, bxjVar, strB4, (String) objK) != jc3Var2) {
                    return jc3Var2;
                }
                i7 = i5;
                i8 = i6;
                obj5 = obj4;
                strB5 = vtgVar4.b();
                String strB17 = vtgVar4.b();
                bxjVar.v = vtgVar4;
                bxjVar.w = ateVar;
                bxjVar.x = strB5;
                bxjVar.y = i8;
                bxjVar.z = i7;
                bxjVar.C = 10;
                objL = wu4Var.l(strB17, bxjVar);
                if (objL == jc3Var2) {
                    return jc3Var2;
                }
                int i17 = i8;
                i9 = i7;
                vtgVar2 = vtgVar4;
                i10 = i17;
                r14 = obj5;
                bxjVar.v = vtgVar2;
                bxjVar.w = r14;
                bxjVar.x = r14;
                bxjVar.y = i10;
                bxjVar.z = i9;
                bxjVar.C = 11;
                if (ateVar.P(strB5, (String) objL, bxjVar) == jc3Var2) {
                    return jc3Var2;
                }
                vtgVar2.getClass();
                return woiVar;
            case 6:
                i5 = bxjVar.z;
                i4 = bxjVar.y;
                vtgVar3 = bxjVar.v;
                d26.N(obj6);
                jc3Var2 = jc3Var3;
                obj7 = null;
                strB3 = vtgVar3.b();
                bxjVar.v = vtgVar3;
                bxjVar.y = i4;
                bxjVar.z = i5;
                bxjVar.C = 7;
                obj3 = obj7;
                if (ateVar.x(strB3, bxjVar) == jc3Var2) {
                    return jc3Var2;
                }
                String strB18 = vtgVar3.b();
                bxjVar.v = vtgVar3;
                bxjVar.y = i4;
                bxjVar.z = i5;
                bxjVar.C = 8;
                objK = wu4Var.k(i4, bxjVar, strB18);
                if (objK == jc3Var2) {
                    return jc3Var2;
                }
                vtg vtgVar10 = vtgVar3;
                i6 = i4;
                vtgVar4 = vtgVar10;
                obj4 = obj3;
                strB4 = vtgVar4.b();
                bxjVar.v = vtgVar4;
                bxjVar.y = i6;
                bxjVar.z = i5;
                bxjVar.C = 9;
                if (this.j.s(i6, bxjVar, strB4, (String) objK) != jc3Var2) {
                    return jc3Var2;
                }
                i7 = i5;
                i8 = i6;
                obj5 = obj4;
                strB5 = vtgVar4.b();
                String strB19 = vtgVar4.b();
                bxjVar.v = vtgVar4;
                bxjVar.w = ateVar;
                bxjVar.x = strB5;
                bxjVar.y = i8;
                bxjVar.z = i7;
                bxjVar.C = 10;
                objL = wu4Var.l(strB19, bxjVar);
                if (objL == jc3Var2) {
                    return jc3Var2;
                }
                int i18 = i8;
                i9 = i7;
                vtgVar2 = vtgVar4;
                i10 = i18;
                r14 = obj5;
                bxjVar.v = vtgVar2;
                bxjVar.w = r14;
                bxjVar.x = r14;
                bxjVar.y = i10;
                bxjVar.z = i9;
                bxjVar.C = 11;
                if (ateVar.P(strB5, (String) objL, bxjVar) == jc3Var2) {
                    return jc3Var2;
                }
                vtgVar2.getClass();
                return woiVar;
            case 7:
                i5 = bxjVar.z;
                i4 = bxjVar.y;
                vtgVar3 = bxjVar.v;
                d26.N(obj6);
                jc3Var2 = jc3Var3;
                obj3 = null;
                String strB110 = vtgVar3.b();
                bxjVar.v = vtgVar3;
                bxjVar.y = i4;
                bxjVar.z = i5;
                bxjVar.C = 8;
                objK = wu4Var.k(i4, bxjVar, strB110);
                if (objK == jc3Var2) {
                    return jc3Var2;
                }
                vtg vtgVar11 = vtgVar3;
                i6 = i4;
                vtgVar4 = vtgVar11;
                obj4 = obj3;
                strB4 = vtgVar4.b();
                bxjVar.v = vtgVar4;
                bxjVar.y = i6;
                bxjVar.z = i5;
                bxjVar.C = 9;
                if (this.j.s(i6, bxjVar, strB4, (String) objK) != jc3Var2) {
                    return jc3Var2;
                }
                i7 = i5;
                i8 = i6;
                obj5 = obj4;
                strB5 = vtgVar4.b();
                String strB111 = vtgVar4.b();
                bxjVar.v = vtgVar4;
                bxjVar.w = ateVar;
                bxjVar.x = strB5;
                bxjVar.y = i8;
                bxjVar.z = i7;
                bxjVar.C = 10;
                objL = wu4Var.l(strB111, bxjVar);
                if (objL == jc3Var2) {
                    return jc3Var2;
                }
                int i19 = i8;
                i9 = i7;
                vtgVar2 = vtgVar4;
                i10 = i19;
                r14 = obj5;
                bxjVar.v = vtgVar2;
                bxjVar.w = r14;
                bxjVar.x = r14;
                bxjVar.y = i10;
                bxjVar.z = i9;
                bxjVar.C = 11;
                if (ateVar.P(strB5, (String) objL, bxjVar) == jc3Var2) {
                    return jc3Var2;
                }
                vtgVar2.getClass();
                return woiVar;
            case 8:
                i5 = bxjVar.z;
                int i20 = bxjVar.y;
                vtg vtgVar12 = bxjVar.v;
                d26.N(obj6);
                i6 = i20;
                vtgVar4 = vtgVar12;
                objK = obj6;
                jc3Var2 = jc3Var3;
                obj4 = null;
                strB4 = vtgVar4.b();
                bxjVar.v = vtgVar4;
                bxjVar.y = i6;
                bxjVar.z = i5;
                bxjVar.C = 9;
                if (this.j.s(i6, bxjVar, strB4, (String) objK) != jc3Var2) {
                    return jc3Var2;
                }
                i7 = i5;
                i8 = i6;
                obj5 = obj4;
                strB5 = vtgVar4.b();
                String strB112 = vtgVar4.b();
                bxjVar.v = vtgVar4;
                bxjVar.w = ateVar;
                bxjVar.x = strB5;
                bxjVar.y = i8;
                bxjVar.z = i7;
                bxjVar.C = 10;
                objL = wu4Var.l(strB112, bxjVar);
                if (objL == jc3Var2) {
                    return jc3Var2;
                }
                int i110 = i8;
                i9 = i7;
                vtgVar2 = vtgVar4;
                i10 = i110;
                r14 = obj5;
                bxjVar.v = vtgVar2;
                bxjVar.w = r14;
                bxjVar.x = r14;
                bxjVar.y = i10;
                bxjVar.z = i9;
                bxjVar.C = 11;
                if (ateVar.P(strB5, (String) objL, bxjVar) == jc3Var2) {
                    return jc3Var2;
                }
                vtgVar2.getClass();
                return woiVar;
            case 9:
                i7 = bxjVar.z;
                i8 = bxjVar.y;
                vtgVar4 = bxjVar.v;
                d26.N(obj6);
                jc3Var2 = jc3Var3;
                obj5 = null;
                strB5 = vtgVar4.b();
                String strB113 = vtgVar4.b();
                bxjVar.v = vtgVar4;
                bxjVar.w = ateVar;
                bxjVar.x = strB5;
                bxjVar.y = i8;
                bxjVar.z = i7;
                bxjVar.C = 10;
                objL = wu4Var.l(strB113, bxjVar);
                if (objL == jc3Var2) {
                    return jc3Var2;
                }
                int i111 = i8;
                i9 = i7;
                vtgVar2 = vtgVar4;
                i10 = i111;
                r14 = obj5;
                bxjVar.v = vtgVar2;
                bxjVar.w = r14;
                bxjVar.x = r14;
                bxjVar.y = i10;
                bxjVar.z = i9;
                bxjVar.C = 11;
                if (ateVar.P(strB5, (String) objL, bxjVar) == jc3Var2) {
                    return jc3Var2;
                }
                vtgVar2.getClass();
                return woiVar;
            case 10:
                int i21 = bxjVar.z;
                int i22 = bxjVar.y;
                String str = bxjVar.x;
                ateVar = bxjVar.w;
                vtg vtgVar13 = bxjVar.v;
                d26.N(obj6);
                strB5 = str;
                r14 = 0;
                i10 = i22;
                i9 = i21;
                vtgVar2 = vtgVar13;
                objL = obj6;
                jc3Var2 = jc3Var3;
                bxjVar.v = vtgVar2;
                bxjVar.w = r14;
                bxjVar.x = r14;
                bxjVar.y = i10;
                bxjVar.z = i9;
                bxjVar.C = 11;
                if (ateVar.P(strB5, (String) objL, bxjVar) == jc3Var2) {
                    return jc3Var2;
                }
                vtgVar2.getClass();
                return woiVar;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0154 A[LOOP:0: B:38:0x014e->B:40:0x0154, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0175 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x0176  */
    /* JADX WARN: Code duplicated, block: B:47:0x0192  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b4, code lost:
    
        if (h(r3, r7) == r11) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0, types: [ixj] */
    /* JADX WARN: Type inference failed for: r29v0, types: [vt5] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [vt5] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object z(java.lang.String r24, java.util.List r25, defpackage.gt5 r26, boolean r27, defpackage.ut5 r28, defpackage.vt5 r29, defpackage.la3 r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ixj.z(java.lang.String, java.util.List, gt5, boolean, ut5, vt5, la3):java.lang.Object");
    }
}
