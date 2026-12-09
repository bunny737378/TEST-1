package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class ep8 implements w73 {
    public final gw0 a;
    public final zmh b;
    public final x9i c;
    public final rw8 d;
    public final eq8 e;
    public final hhi f;
    public final nd3 g;
    public final ld8 h;
    public final yy0 i;
    public final ate j;
    public final rud k;
    public final wu4 l;
    public final ne4 m;
    public final ne4 n;
    public final ef8 o;
    public final rji p;
    public final rji q;
    public final rji r;
    public final rji s;
    public final rji t;
    public final rji u;

    public ep8(gw0 gw0Var, zmh zmhVar, x9i x9iVar, rw8 rw8Var, eq8 eq8Var, hhi hhiVar, nd3 nd3Var, ld8 ld8Var, yy0 yy0Var, ate ateVar, rud rudVar, wu4 wu4Var, ne4 ne4Var, ne4 ne4Var2) {
        gw0Var.getClass();
        zmhVar.getClass();
        x9iVar.getClass();
        rw8Var.getClass();
        eq8Var.getClass();
        hhiVar.getClass();
        nd3Var.getClass();
        ld8Var.getClass();
        yy0Var.getClass();
        ateVar.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        ne4Var.getClass();
        ne4Var2.getClass();
        this.a = gw0Var;
        this.b = zmhVar;
        this.c = x9iVar;
        this.d = rw8Var;
        this.e = eq8Var;
        this.f = hhiVar;
        this.g = nd3Var;
        this.h = ld8Var;
        this.i = yy0Var;
        this.j = ateVar;
        this.k = rudVar;
        this.l = wu4Var;
        this.m = ne4Var;
        this.n = ne4Var2;
        this.o = new ef8("MdblistContentSource");
        this.p = new rji(300000L);
        this.q = new rji(300000L);
        this.r = new rji(4, 86400000L);
        this.s = new rji(4, 86400000L);
        this.t = new rji(300000L);
        this.u = new rji(300000L);
        ov0 ov0Var = wv0.Companion;
    }

    public static b3b V(int i, Integer num, Integer num2, Integer num3) {
        int iIntValue = num != null ? num.intValue() : 1;
        int iIntValue2 = num2 != null ? num2.intValue() : 1;
        if (iIntValue2 > 500) {
            iIntValue2 = 500;
        }
        return new b3b(iIntValue, i, iIntValue2, num3 != null ? num3.intValue() : i);
    }

    public static Object W(pbd pbdVar, String str) {
        if (!pbdVar.a()) {
            w46.g(pbdVar);
            return null;
        }
        Object obj = pbdVar.d;
        if (obj != null) {
            return obj;
        }
        w46.i(str, " returned an empty body", "TMDB ");
        return null;
    }

    public static ka4 c0(nu8 nu8Var) {
        String strI;
        String strValueOf = (!nu8Var.n() || (strI = nu8Var.i()) == null || xcg.X0(strI)) ? String.valueOf(nu8Var.c()) : bjb.p("official:", nu8Var.i());
        String strI2 = nu8Var.i();
        String strG = nu8Var.g();
        if (strG == null) {
            strG = "";
        }
        String str = strG;
        String strB = nu8Var.b();
        String str2 = (strB == null || xcg.X0(strB)) ? null : strB;
        String str3 = e77.i(nu8Var.o(), Boolean.FALSE) ? "public" : "private";
        Integer numD = nu8Var.d();
        int iIntValue = numD != null ? numD.intValue() : 0;
        Integer numF = nu8Var.f();
        String strK = nu8Var.k();
        List listH = nu8Var.h();
        if (listH == null) {
            listH = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (!xcg.X0((String) obj)) {
                arrayList.add(obj);
            }
        }
        return new ka4(strValueOf, strI2, str, str2, str3, iIntValue, numF, strK, null, arrayList);
    }

    @Override // defpackage.w73
    public final Object A(la3 la3Var, wh9 wh9Var, Integer num, String str) {
        return X("credits", new kl2(num, str, wh9Var, this, (ja3) null), la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object C(String str, wh9 wh9Var, boolean z, la3 la3Var) {
        po8 po8Var;
        if (la3Var instanceof po8) {
            po8Var = (po8) la3Var;
            int i = po8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                po8Var.x = i - Integer.MIN_VALUE;
            } else {
                po8Var = new po8(this, la3Var);
            }
        } else {
            po8Var = new po8(this, la3Var);
        }
        Object objX = po8Var.v;
        int i2 = po8Var.x;
        if (i2 == 0) {
            d26.N(objX);
            gt5 qo8Var = new qo8(null, this, wh9Var, str);
            po8Var.x = 1;
            objX = X("relatedMedia", qo8Var, po8Var);
            Object obj = jc3.q;
            if (objX == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objX);
        }
        List list = (List) objX;
        return list == null ? mp4.q : list;
    }

    @Override // defpackage.w73
    public final Object D(na4 na4Var, int i, ga4 ga4Var, boolean z, ja3 ja3Var) {
        wv0 wv0Var = wv0.w;
        this.a.getClass();
        ja3 ja3Var2 = null;
        if (!gw0.d(wv0Var, na4Var)) {
            return new o73(mp4.q, null);
        }
        if (na4Var == na4.t && !jq8.d(ga4Var)) {
            return e0(x73.q, i, z, (la3) ja3Var);
        }
        Map map = jq8.a;
        gu3 gu3Var = gu3.a;
        LinkedHashMap linkedHashMapF = jq8.f(na4Var, i, ga4Var, gu3.N(), this.g.a());
        return this.p.b(linkedHashMapF, z, new eo8(this, linkedHashMapF, z, ja3Var2, (byte) 0), ja3Var);
    }

    @Override // defpackage.w73
    public final Object F(int i, la3 la3Var) {
        return String.valueOf(i);
    }

    @Override // defpackage.w73
    public final Object G(String str, Integer num, ja3 ja3Var) {
        return X("nextEpisode", new hr((byte) 2, null, this, str), (la3) ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a7 A[LOOP:1: B:32:0x00a1->B:34:0x00a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f9 A[LOOP:0: B:43:0x00f3->B:45:0x00f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Serializable H(String str, x73 x73Var, la3 la3Var) {
        so8 so8Var;
        Map map;
        Map map2;
        ArrayList arrayList;
        Iterator it;
        Map map3;
        Map map4;
        ArrayList arrayList2;
        Iterator it2;
        if (la3Var instanceof so8) {
            so8Var = (so8) la3Var;
            int i = so8Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                so8Var.A = i - Integer.MIN_VALUE;
            } else {
                so8Var = new so8(this, la3Var);
            }
        } else {
            so8Var = new so8(this, la3Var);
        }
        Object objS = so8Var.y;
        int i2 = so8Var.A;
        zmh zmhVar = this.b;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objS);
            if (x73Var == x73.u || xcg.X0(str)) {
                return mp4.q;
            }
            x73 x73Var2 = x73.q;
            if (x73Var == x73Var2) {
                so8Var.v = str;
                so8Var.A = 1;
                objS = S(x73Var2, so8Var);
                if (objS != jc3Var) {
                    map = (Map) objS;
                    so8Var.v = null;
                    so8Var.w = map;
                    so8Var.x = this;
                    so8Var.A = 2;
                    objS = zmh.n(zmhVar, str, null, so8Var, 6);
                    if (objS != jc3Var) {
                        map2 = map;
                        this.getClass();
                        List listB = ((ekh) W((pbd) objS, "search movies")).b();
                        arrayList = new ArrayList(rl2.t0(listB, 10));
                        it = listB.iterator();
                        while (it.hasNext()) {
                            arrayList.add(wj7.W((yjh) it.next(), map2));
                        }
                        return arrayList;
                    }
                }
            } else {
                so8Var.v = str;
                so8Var.A = 3;
                objS = S(x73.t, so8Var);
                if (objS != jc3Var) {
                    map3 = (Map) objS;
                    so8Var.v = null;
                    so8Var.w = map3;
                    so8Var.x = this;
                    so8Var.A = 4;
                    objS = zmh.p(zmhVar, str, null, so8Var, 6);
                    if (objS != jc3Var) {
                        map4 = map3;
                        this.getClass();
                        List listB2 = ((hkh) W((pbd) objS, "search shows")).b();
                        arrayList2 = new ArrayList(rl2.t0(listB2, 10));
                        it2 = listB2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(wj7.g0((inh) it2.next(), map4));
                        }
                        return arrayList2;
                    }
                }
            }
            return jc3Var;
        }
        if (i2 == 1) {
            str = so8Var.v;
            d26.N(objS);
            map = (Map) objS;
            so8Var.v = null;
            so8Var.w = map;
            so8Var.x = this;
            so8Var.A = 2;
            objS = zmh.n(zmhVar, str, null, so8Var, 6);
            if (objS != jc3Var) {
                map2 = map;
            }
            return jc3Var;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                str = so8Var.v;
                d26.N(objS);
                map3 = (Map) objS;
                so8Var.v = null;
                so8Var.w = map3;
                so8Var.x = this;
                so8Var.A = 4;
                objS = zmh.p(zmhVar, str, null, so8Var, 6);
                if (objS != jc3Var) {
                    map4 = map3;
                }
                return jc3Var;
            }
            if (i2 != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = so8Var.x;
            map4 = so8Var.w;
            d26.N(objS);
            this.getClass();
            List listB3 = ((hkh) W((pbd) objS, "search shows")).b();
            arrayList2 = new ArrayList(rl2.t0(listB3, 10));
            it2 = listB3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(wj7.g0((inh) it2.next(), map4));
            }
            return arrayList2;
        }
        this = so8Var.x;
        map2 = so8Var.w;
        d26.N(objS);
        this.getClass();
        List listB4 = ((ekh) W((pbd) objS, "search movies")).b();
        arrayList = new ArrayList(rl2.t0(listB4, 10));
        it = listB4.iterator();
        while (it.hasNext()) {
            arrayList.add(wj7.W((yjh) it.next(), map2));
        }
        return arrayList;
    }

    @Override // defpackage.w73
    public final Object I(String str, ja3 ja3Var) {
        return X("personFilmography", new no8(str, this, (ja3) null, (byte) 1), (la3) ja3Var);
    }

    @Override // defpackage.w73
    public final Object J(String str, wh9 wh9Var, ja3 ja3Var) {
        return mp4.q;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object K(x73 x73Var, ja3 ja3Var) {
        fo8 fo8Var;
        if (ja3Var instanceof fo8) {
            fo8Var = (fo8) ja3Var;
            int i = fo8Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                fo8Var.y = i - Integer.MIN_VALUE;
            } else {
                fo8Var = new fo8(this, (la3) ja3Var);
            }
        } else {
            fo8Var = new fo8(this, (la3) ja3Var);
        }
        Object objB = fo8Var.w;
        int i2 = fo8Var.y;
        try {
            if (i2 == 0) {
                d26.N(objB);
                rji rjiVar = this.s;
                f65 f65Var = new f65(this, x73Var, null);
                fo8Var.v = x73Var;
                fo8Var.y = 1;
                objB = rjiVar.b(x73Var, false, f65Var, fo8Var);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x73Var = fo8Var.v;
                d26.N(objB);
            }
            return (List) objB;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(this.o.a, null, "discoverWatchProviders(" + x73Var + ") failed: " + e2.getMessage(), false);
            return mp4.q;
        }
    }

    @Override // defpackage.w73
    public final Object L(zs6 zs6Var, String str, boolean z, la3 la3Var) {
        return zs6Var == zs6.v ? new cmh(str) : dmh.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e1, code lost:
    
        if (r0 == r9) goto L41;
     */
    @Override // defpackage.w73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(defpackage.cte r27, defpackage.la3 r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep8.M(cte, la3):java.lang.Object");
    }

    @Override // defpackage.w73
    public final Object N(nv9 nv9Var, g0a g0aVar) {
        Object objA = ((xx8) this.n.getValue()).a(nv9Var, xuh.B(this.f, nv9Var.k()), g0aVar);
        return objA == jc3.q ? objA : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    /* JADX WARN: Code duplicated, block: B:34:0x008f  */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:54:0x0109  */
    /* JADX WARN: Code duplicated, block: B:56:0x0123  */
    /* JADX WARN: Code duplicated, block: B:57:0x0128  */
    /* JADX WARN: Code duplicated, block: B:60:0x013b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0141  */
    /* JADX WARN: Code duplicated, block: B:63:0x014a  */
    /* JADX WARN: Code duplicated, block: B:65:0x014d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0175  */
    /* JADX WARN: Code duplicated, block: B:71:0x0182  */
    /* JADX WARN: Code duplicated, block: B:79:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
    
        if (r2 != r8) goto L22;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x014d, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.w73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object O(defpackage.cte r23, defpackage.la3 r24) {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep8.O(cte, la3):java.lang.Object");
    }

    public final String Q(String str) {
        hhi hhiVar = this.f;
        return hhiVar.i() ? cg5.m(str, "@", hhiVar.k()) : str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0092, code lost:
    
        if (r13 != r8) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a9, code lost:
    
        if (r13 != r8) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object R(java.lang.String r10, java.lang.String r11, defpackage.x73 r12, defpackage.la3 r13) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep8.R(java.lang.String, java.lang.String, x73, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object S(x73 x73Var, la3 la3Var) {
        ho8 ho8Var;
        if (la3Var instanceof ho8) {
            ho8Var = (ho8) la3Var;
            int i = ho8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ho8Var.x = i - Integer.MIN_VALUE;
            } else {
                ho8Var = new ho8(this, la3Var);
            }
        } else {
            ho8Var = new ho8(this, la3Var);
        }
        Object objF = ho8Var.v;
        int i2 = ho8Var.x;
        if (i2 == 0) {
            d26.N(objF);
            ho8Var.x = 1;
            objF = f(x73Var, ho8Var);
            Object obj = jc3.q;
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objF);
        }
        ArrayList arrayList = new ArrayList();
        for (ha4 ha4Var : (Iterable) objF) {
            Integer numH0 = edg.H0(ha4Var.c());
            k3b k3bVar = numH0 != null ? new k3b(new Integer(numH0.intValue()), ha4Var.b()) : null;
            if (k3bVar != null) {
                arrayList.add(k3bVar);
            }
        }
        return jk8.b0(arrayList);
    }

    public final Object T(String str, la3 la3Var) {
        Integer numH0 = edg.H0(str);
        if (numH0 == null) {
            throw new IllegalStateException("MDBList movie id is not a TMDB id: ".concat(str).toString());
        }
        int iIntValue = numH0.intValue();
        return this.u.b(Q(str), false, new ko8(this, iIntValue, str, null, (byte) 0), la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object U(int i, la3 la3Var) {
        lo8 lo8Var;
        if (la3Var instanceof lo8) {
            lo8Var = (lo8) la3Var;
            int i2 = lo8Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lo8Var.x = i2 - Integer.MIN_VALUE;
            } else {
                lo8Var = new lo8(this, la3Var);
            }
        } else {
            lo8Var = new lo8(this, la3Var);
        }
        Object objE = lo8Var.v;
        int i3 = lo8Var.x;
        if (i3 == 0) {
            d26.N(objE);
            lo8Var.x = 1;
            objE = zmh.e(this.b, i, null, lo8Var, 2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        vjh vjhVar = (vjh) pbdVar.d;
        if (vjhVar != null) {
            if (!pbdVar.a()) {
                vjhVar = null;
            }
            if (vjhVar != null) {
                return wj7.V(vjhVar);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object X(String str, gt5 gt5Var, la3 la3Var) {
        ro8 ro8Var;
        if (la3Var instanceof ro8) {
            ro8Var = (ro8) la3Var;
            int i = ro8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ro8Var.x = i - Integer.MIN_VALUE;
            } else {
                ro8Var = new ro8(this, la3Var);
            }
        } else {
            ro8Var = new ro8(this, la3Var);
        }
        Object obj = ro8Var.v;
        int i2 = ro8Var.x;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            ro8Var.x = 1;
            Object objJ = gt5Var.j(ro8Var);
            Object obj2 = jc3.q;
            return objJ == obj2 ? obj2 : objJ;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    public final Object Y(String str, la3 la3Var) {
        Integer numH0 = edg.H0(str);
        if (numH0 == null) {
            throw new IllegalStateException("MDBList show id is not a TMDB id: ".concat(str).toString());
        }
        int iIntValue = numH0.intValue();
        return this.t.b(Q(str), false, new ko8(this, iIntValue, str, null, (byte) 1), la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Z(int i, la3 la3Var) {
        yo8 yo8Var;
        if (la3Var instanceof yo8) {
            yo8Var = (yo8) la3Var;
            int i2 = yo8Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yo8Var.x = i2 - Integer.MIN_VALUE;
            } else {
                yo8Var = new yo8(this, la3Var);
            }
        } else {
            yo8Var = new yo8(this, la3Var);
        }
        Object objJ = yo8Var.v;
        int i3 = yo8Var.x;
        if (i3 == 0) {
            d26.N(objJ);
            yo8Var.x = 1;
            objJ = this.b.j(i, yo8Var, null, null);
            jc3 jc3Var = jc3.q;
            if (objJ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objJ);
        }
        pbd pbdVar = (pbd) objJ;
        cnh cnhVar = (cnh) pbdVar.d;
        if (cnhVar != null) {
            if (!pbdVar.a()) {
                cnhVar = null;
            }
            if (cnhVar != null) {
                return wj7.f0(cnhVar);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:57:0x0109  */
    /* JADX WARN: Code duplicated, block: B:59:0x0118  */
    /* JADX WARN: Code duplicated, block: B:62:0x011f  */
    /* JADX WARN: Code duplicated, block: B:66:0x012b  */
    /* JADX WARN: Code duplicated, block: B:70:0x014d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // defpackage.w73
    public final Object a(la3 la3Var, String str, boolean z) {
        zo8 zo8Var;
        boolean z2;
        cnh cnhVar;
        pw8 pw8Var;
        cnh cnhVar2;
        String str2;
        boolean z3;
        pw8 pw8Var2;
        Object acdVar;
        cze czeVar;
        ore oreVar;
        pw8 pw8Var3;
        boolean z4;
        ore oreVar2;
        Integer numB;
        Object objD0;
        cze czeVar2;
        g gVar;
        Integer numU;
        Object objW;
        Integer num;
        pw8 pw8Var4;
        cnh cnhVar3;
        g gVar2;
        String str3 = str;
        if (la3Var instanceof zo8) {
            zo8Var = (zo8) la3Var;
            int i = zo8Var.H;
            if ((i & Integer.MIN_VALUE) != 0) {
                zo8Var.H = i - Integer.MIN_VALUE;
            } else {
                zo8Var = new zo8(this, la3Var);
            }
        } else {
            zo8Var = new zo8(this, la3Var);
        }
        Object objK = zo8Var.F;
        int i2 = zo8Var.H;
        Object obj = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objK);
                zo8Var.v = str3;
                zo8Var.E = z;
                zo8Var.H = 1;
                Object objY = Y(str3, zo8Var);
                if (objY != obj) {
                    z2 = z;
                    objK = objY;
                }
                return obj;
            }
            if (i2 == 1) {
                boolean z5 = zo8Var.E;
                String str4 = zo8Var.v;
                d26.N(objK);
                z2 = z5;
                str3 = str4;
            } else {
                if (i2 == 2) {
                    z3 = zo8Var.E;
                    pw8Var2 = zo8Var.x;
                    cnhVar2 = zo8Var.w;
                    str2 = zo8Var.v;
                    try {
                        d26.N(objK);
                        acdVar = (cze) objK;
                    } catch (Throwable th) {
                        th = th;
                        acdVar = new acd(th);
                    }
                    if (acdVar instanceof acd) {
                        acdVar = null;
                    }
                    czeVar = (cze) acdVar;
                    if (czeVar != null || (czeVar.c() == null && czeVar.d() == null && czeVar.e() == null)) {
                        oreVar = null;
                    } else {
                        oreVar = new ore(czeVar.c(), czeVar.d(), czeVar.e());
                    }
                    if (oreVar == null) {
                        if (pw8Var2 != null) {
                            numB = pw8Var2.b();
                        } else {
                            numB = null;
                        }
                        boolean z6 = czeVar != null;
                        zo8Var.v = null;
                        zo8Var.w = cnhVar2;
                        zo8Var.x = pw8Var2;
                        zo8Var.y = czeVar;
                        zo8Var.E = z3;
                        zo8Var.H = 3;
                        objD0 = d0(str2, numB, z6, zo8Var);
                        if (objD0 != obj) {
                            pw8 pw8Var5 = pw8Var2;
                            czeVar2 = czeVar;
                            objK = objD0;
                            pw8Var3 = pw8Var5;
                            boolean z7 = z3;
                            oreVar2 = (ore) objK;
                            czeVar = czeVar2;
                            z4 = z7;
                            gVar = g.P;
                            if (czeVar != null) {
                                numU = null;
                            } else {
                                numU = null;
                            }
                            zo8Var.v = null;
                            zo8Var.w = null;
                            zo8Var.x = null;
                            zo8Var.y = null;
                            zo8Var.z = gVar;
                            zo8Var.A = cnhVar2;
                            zo8Var.B = pw8Var3;
                            zo8Var.C = oreVar2;
                            zo8Var.D = numU;
                            zo8Var.E = z4;
                            zo8Var.H = 4;
                            objW = v76.W(this.h, this.g, zo8Var);
                            if (objW != obj) {
                                num = numU;
                                objK = objW;
                                pw8Var4 = pw8Var3;
                                cnhVar3 = cnhVar2;
                                gVar2 = gVar;
                            }
                        }
                    } else {
                        pw8Var3 = pw8Var2;
                        z4 = z3;
                        oreVar2 = oreVar;
                        gVar = g.P;
                        if (czeVar != null) {
                            numU = null;
                        } else {
                            numU = null;
                        }
                        zo8Var.v = null;
                        zo8Var.w = null;
                        zo8Var.x = null;
                        zo8Var.y = null;
                        zo8Var.z = gVar;
                        zo8Var.A = cnhVar2;
                        zo8Var.B = pw8Var3;
                        zo8Var.C = oreVar2;
                        zo8Var.D = numU;
                        zo8Var.E = z4;
                        zo8Var.H = 4;
                        objW = v76.W(this.h, this.g, zo8Var);
                        if (objW != obj) {
                            num = numU;
                            objK = objW;
                            pw8Var4 = pw8Var3;
                            cnhVar3 = cnhVar2;
                            gVar2 = gVar;
                        }
                    }
                    return obj;
                }
                if (i2 == 3) {
                    z3 = zo8Var.E;
                    czeVar2 = zo8Var.y;
                    pw8Var3 = zo8Var.x;
                    cnhVar2 = zo8Var.w;
                    d26.N(objK);
                    boolean z8 = z3;
                    oreVar2 = (ore) objK;
                    czeVar = czeVar2;
                    z4 = z8;
                    gVar = g.P;
                    if (czeVar != null || (numU = czeVar.u()) == null || numU.intValue() <= 0) {
                        numU = null;
                    }
                    zo8Var.v = null;
                    zo8Var.w = null;
                    zo8Var.x = null;
                    zo8Var.y = null;
                    zo8Var.z = gVar;
                    zo8Var.A = cnhVar2;
                    zo8Var.B = pw8Var3;
                    zo8Var.C = oreVar2;
                    zo8Var.D = numU;
                    zo8Var.E = z4;
                    zo8Var.H = 4;
                    objW = v76.W(this.h, this.g, zo8Var);
                    if (objW != obj) {
                        num = numU;
                        objK = objW;
                        pw8Var4 = pw8Var3;
                        cnhVar3 = cnhVar2;
                        gVar2 = gVar;
                    }
                    return obj;
                }
                if (i2 != 4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                num = zo8Var.D;
                oreVar2 = zo8Var.C;
                pw8Var4 = zo8Var.B;
                cnhVar3 = zo8Var.A;
                gVar2 = zo8Var.z;
                d26.N(objK);
            }
            gVar2.getClass();
            return g.z(cnhVar3, pw8Var4, oreVar2, num, (String) objK);
            ate ateVar = this.j;
            zo8Var.v = str3;
            zo8Var.w = cnhVar;
            zo8Var.x = pw8Var;
            zo8Var.y = null;
            zo8Var.E = z2;
            zo8Var.H = 2;
            objK = ateVar.k(str3, zo8Var);
            if (objK != obj) {
                cnhVar2 = cnhVar;
                str2 = str3;
                z3 = z2;
                pw8Var2 = pw8Var;
                acdVar = (cze) objK;
                if (acdVar instanceof acd) {
                    acdVar = null;
                }
                czeVar = (cze) acdVar;
                if (czeVar != null) {
                    oreVar = null;
                } else {
                    oreVar = null;
                }
                if (oreVar == null) {
                    if (pw8Var2 != null) {
                        numB = pw8Var2.b();
                    } else {
                        numB = null;
                    }
                    if (czeVar != null) {
                    }
                    zo8Var.v = null;
                    zo8Var.w = cnhVar2;
                    zo8Var.x = pw8Var2;
                    zo8Var.y = czeVar;
                    zo8Var.E = z3;
                    zo8Var.H = 3;
                    objD0 = d0(str2, numB, z6, zo8Var);
                    if (objD0 != obj) {
                        pw8 pw8Var6 = pw8Var2;
                        czeVar2 = czeVar;
                        objK = objD0;
                        pw8Var3 = pw8Var6;
                        boolean z9 = z3;
                        oreVar2 = (ore) objK;
                        czeVar = czeVar2;
                        z4 = z9;
                        gVar = g.P;
                        if (czeVar != null) {
                            numU = null;
                        } else {
                            numU = null;
                        }
                        zo8Var.v = null;
                        zo8Var.w = null;
                        zo8Var.x = null;
                        zo8Var.y = null;
                        zo8Var.z = gVar;
                        zo8Var.A = cnhVar2;
                        zo8Var.B = pw8Var3;
                        zo8Var.C = oreVar2;
                        zo8Var.D = numU;
                        zo8Var.E = z4;
                        zo8Var.H = 4;
                        objW = v76.W(this.h, this.g, zo8Var);
                        if (objW != obj) {
                            num = numU;
                            objK = objW;
                            pw8Var4 = pw8Var3;
                            cnhVar3 = cnhVar2;
                            gVar2 = gVar;
                            gVar2.getClass();
                            return g.z(cnhVar3, pw8Var4, oreVar2, num, (String) objK);
                        }
                    }
                } else {
                    pw8Var3 = pw8Var2;
                    z4 = z3;
                    oreVar2 = oreVar;
                    gVar = g.P;
                    if (czeVar != null) {
                        numU = null;
                    } else {
                        numU = null;
                    }
                    zo8Var.v = null;
                    zo8Var.w = null;
                    zo8Var.x = null;
                    zo8Var.y = null;
                    zo8Var.z = gVar;
                    zo8Var.A = cnhVar2;
                    zo8Var.B = pw8Var3;
                    zo8Var.C = oreVar2;
                    zo8Var.D = numU;
                    zo8Var.E = z4;
                    zo8Var.H = 4;
                    objW = v76.W(this.h, this.g, zo8Var);
                    if (objW != obj) {
                        num = numU;
                        objK = objW;
                        pw8Var4 = pw8Var3;
                        cnhVar3 = cnhVar2;
                        gVar2 = gVar;
                        gVar2.getClass();
                        return g.z(cnhVar3, pw8Var4, oreVar2, num, (String) objK);
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cnhVar2 = cnhVar;
            str2 = str3;
            z3 = z2;
            pw8Var2 = pw8Var;
            acdVar = new acd(th);
        }
        k3b k3bVar = (k3b) objK;
        cnhVar = (cnh) k3bVar.q;
        pw8Var = (pw8) k3bVar.t;
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a0(String str, x73 x73Var, la3 la3Var) {
        ap8 ap8Var;
        int iIntValue;
        if (la3Var instanceof ap8) {
            ap8Var = (ap8) la3Var;
            int i = ap8Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                ap8Var.y = i - Integer.MIN_VALUE;
            } else {
                ap8Var = new ap8(this, la3Var);
            }
        } else {
            ap8Var = new ap8(this, la3Var);
        }
        Object objU = ap8Var.w;
        int i2 = ap8Var.y;
        Object obj = jc3.q;
        if (i2 != 0) {
            if (i2 != 1 && i2 != 2) {
                if (i2 == 3) {
                    iIntValue = ap8Var.v;
                    d26.N(objU);
                } else if (i2 != 4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            d26.N(objU);
            return objU;
        }
        d26.N(objU);
        Integer numH0 = edg.H0(str);
        if (numH0 == null) {
            return null;
        }
        iIntValue = numH0.intValue();
        int i3 = x73Var == null ? -1 : bo8.a[x73Var.ordinal()];
        if (i3 == -1) {
            ap8Var.v = iIntValue;
            ap8Var.y = 3;
            objU = U(iIntValue, ap8Var);
            if (objU != obj) {
            }
        } else if (i3 == 1) {
            ap8Var.v = iIntValue;
            ap8Var.y = 1;
            Object objU2 = U(iIntValue, ap8Var);
            if (objU2 != obj) {
                return objU2;
            }
        } else if (i3 != 2) {
            if (i3 != 3) {
                qp3.c();
                return null;
            }
            ap8Var.v = iIntValue;
            ap8Var.y = 3;
            objU = U(iIntValue, ap8Var);
            if (objU != obj) {
            }
        } else {
            ap8Var.v = iIntValue;
            ap8Var.y = 2;
            Object objZ = Z(iIntValue, ap8Var);
            if (objZ != obj) {
                return objZ;
            }
        }
        qh9 qh9Var = (qh9) objU;
        if (qh9Var != null) {
            return qh9Var;
        }
        ap8Var.v = iIntValue;
        ap8Var.y = 4;
        Object objZ2 = Z(iIntValue, ap8Var);
        return objZ2 == obj ? obj : objZ2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0064, code lost:
    
        if (r10 != r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0071, code lost:
    
        if (r10 != r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0080, code lost:
    
        if (r10 == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0082, code lost:
    
        return r1;
     */
    @Override // defpackage.w73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.zs6 r7, java.lang.String r8, defpackage.x73 r9, defpackage.la3 r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof defpackage.to8
            if (r0 == 0) goto L13
            r0 = r10
            to8 r0 = (defpackage.to8) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            to8 r0 = new to8
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.w
            int r1 = r0.y
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L40
            if (r1 == r4) goto L3a
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2e
            zs6 r7 = r0.v
            defpackage.d26.N(r10)     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            goto L66
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r5
        L34:
            zs6 r7 = r0.v
            defpackage.d26.N(r10)     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            goto L83
        L3a:
            zs6 r7 = r0.v
            defpackage.d26.N(r10)     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            goto L73
        L40:
            defpackage.d26.N(r10)
            boolean r10 = defpackage.xcg.X0(r8)
            if (r10 != 0) goto L86
            int r10 = r7.ordinal()     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            jc3 r1 = defpackage.jc3.q
            switch(r10) {
                case 0: goto L86;
                case 1: goto L86;
                case 2: goto L76;
                case 3: goto L69;
                case 4: goto L58;
                case 5: goto L86;
                case 6: goto L86;
                case 7: goto L86;
                case 8: goto L86;
                case 9: goto L86;
                default: goto L52;
            }
        L52:
            wv2 r8 = new wv2     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            r8.<init>()     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            throw r8     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
        L58:
            java.lang.String r9 = "tvdb_id"
            x73 r10 = defpackage.x73.t     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            r0.v = r7     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            r0.y = r2     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            java.lang.Object r10 = r6.R(r8, r9, r10, r0)     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            if (r10 == r1) goto L82
        L66:
            qh9 r10 = (defpackage.qh9) r10     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            return r10
        L69:
            r0.v = r7     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            r0.y = r4     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            java.lang.Object r10 = r6.a0(r8, r9, r0)     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            if (r10 == r1) goto L82
        L73:
            qh9 r10 = (defpackage.qh9) r10     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            return r10
        L76:
            java.lang.String r10 = "imdb_id"
            r0.v = r7     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            r0.y = r3     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            java.lang.Object r10 = r6.R(r8, r10, r9, r0)     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            if (r10 != r1) goto L83
        L82:
            return r1
        L83:
            qh9 r10 = (defpackage.qh9) r10     // Catch: java.lang.Exception -> L87 java.util.concurrent.CancellationException -> Lab
            return r10
        L86:
            return r5
        L87:
            r8 = move-exception
            java.lang.String r8 = r8.getMessage()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "searchById("
            r9.<init>(r10)
            r9.append(r7)
            java.lang.String r7 = ") failed: "
            r9.append(r7)
            r9.append(r8)
            java.lang.String r7 = r9.toString()
            ef8 r6 = r6.o
            java.lang.String r6 = r6.a
            r8 = 0
            defpackage.leg.X0(r6, r5, r7, r8)
            return r5
        Lab:
            r6 = move-exception
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep8.b(zs6, java.lang.String, x73, la3):java.lang.Object");
    }

    public final String b0() {
        hhi hhiVar = this.f;
        String strK = hhiVar.k();
        if (hhiVar.i()) {
            return strK;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object d(ma4 ma4Var, la4 la4Var, int i, boolean z, ja3 ja3Var) {
        do8 do8Var;
        List listA;
        if (ja3Var instanceof do8) {
            do8Var = (do8) ja3Var;
            int i2 = do8Var.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                do8Var.z = i2 - Integer.MIN_VALUE;
            } else {
                do8Var = new do8(this, (la3) ja3Var);
            }
        } else {
            do8Var = new do8(this, (la3) ja3Var);
        }
        Object objA = do8Var.x;
        int i3 = do8Var.z;
        if (i3 == 0) {
            d26.N(objA);
            do8Var.v = la4Var;
            do8Var.w = i;
            do8Var.z = 1;
            objA = this.e.a(z, do8Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = do8Var.w;
            la4Var = do8Var.v;
            d26.N(objA);
        }
        xp8 xp8Var = (xp8) objA;
        int iOrdinal = la4Var.ordinal();
        if (iOrdinal == 0) {
            listA = xp8Var.a();
        } else if (iOrdinal == 1) {
            listA = xp8Var.b();
        } else {
            if (iOrdinal != 2) {
                qp3.c();
                return null;
            }
            listA = xp8Var.c();
        }
        int i4 = i >= 1 ? i : 1;
        int i5 = (i4 - 1) * 30;
        if (i5 >= listA.size()) {
            return new o73(mp4.q, null);
        }
        List listSubList = listA.subList(i5, Math.min(i5 + 30, listA.size()));
        ArrayList arrayList = new ArrayList(rl2.t0(listSubList, 10));
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(c0((nu8) it.next()));
        }
        return new o73(arrayList, new b3b(i4, 30, (listA.size() + 29) / 30, listA.size()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d0(String str, Integer num, boolean z, la3 la3Var) {
        bp8 bp8Var;
        if (la3Var instanceof bp8) {
            bp8Var = (bp8) la3Var;
            int i = bp8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                bp8Var.x = i - Integer.MIN_VALUE;
            } else {
                bp8Var = new bp8(this, la3Var);
            }
        } else {
            bp8Var = new bp8(this, la3Var);
        }
        Object objW = bp8Var.v;
        int i2 = bp8Var.x;
        try {
            if (i2 == 0) {
                d26.N(objW);
                if (num == null || num.intValue() <= 0) {
                    return null;
                }
                bi8 bi8Var = new bi8(this, num, z, str, (ja3) null);
                bp8Var.x = 1;
                objW = bv3.W(3000L, bi8Var, bp8Var);
                jc3 jc3Var = jc3.q;
                if (objW == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objW);
            }
            return (ore) objW;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object e(String str, wh9 wh9Var, boolean z, la3 la3Var) {
        dp8 dp8Var;
        if (la3Var instanceof dp8) {
            dp8Var = (dp8) la3Var;
            int i = dp8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                dp8Var.x = i - Integer.MIN_VALUE;
            } else {
                dp8Var = new dp8(this, la3Var);
            }
        } else {
            dp8Var = new dp8(this, la3Var);
        }
        Object objX = dp8Var.v;
        int i2 = dp8Var.x;
        if (i2 == 0) {
            d26.N(objX);
            gt5 f65Var = new f65((ja3) null, this, wh9Var, str);
            dp8Var.x = 1;
            objX = X("videos", f65Var, dp8Var);
            Object obj = jc3.q;
            if (objX == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objX);
        }
        List list = (List) objX;
        return list == null ? mp4.q : list;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:39:0x0124 A[LOOP:1: B:37:0x011e->B:39:0x0124, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0195  */
    /* JADX WARN: Code duplicated, block: B:52:0x01c6 A[LOOP:0: B:50:0x01c0->B:52:0x01c6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final Object e0(x73 x73Var, int i, boolean z, la3 la3Var) {
        cp8 cp8Var;
        String str;
        int i2;
        String str2;
        int i3;
        String str3;
        String str4;
        Map map;
        Object objE;
        Map map2;
        ep8 ep8Var;
        yj0 yj0Var;
        ArrayList arrayList;
        Iterator it;
        Map map3;
        Object objE2;
        Map map4;
        ep8 ep8Var2;
        yj0 yj0Var2;
        ArrayList arrayList2;
        Iterator it2;
        ep8 ep8Var3 = this;
        int i4 = i;
        boolean z2 = z;
        if (la3Var instanceof cp8) {
            cp8Var = (cp8) la3Var;
            int i5 = cp8Var.F;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                cp8Var.F = i5 - Integer.MIN_VALUE;
            } else {
                cp8Var = new cp8(ep8Var3, la3Var);
            }
        } else {
            cp8Var = new cp8(ep8Var3, la3Var);
        }
        cp8 cp8Var2 = cp8Var;
        Object obj = cp8Var2.D;
        int i6 = cp8Var2.F;
        zmh zmhVar = ep8Var3.b;
        jc3 jc3Var = jc3.q;
        if (i6 == 0) {
            d26.N(obj);
            if (x73Var == x73.u) {
                return new o73(mp4.q, null);
            }
            String str5 = z2 ? "no-cache" : null;
            Map map5 = jq8.a;
            int iU = zsk.u(i4, 1, 500);
            x73 x73Var2 = x73.q;
            if (x73Var == x73Var2) {
                cp8Var2.v = str5;
                cp8Var2.w = "week";
                cp8Var2.A = i4;
                cp8Var2.C = z2;
                cp8Var2.B = iU;
                cp8Var2.F = 1;
                Object objS = ep8Var3.S(x73Var2, cp8Var2);
                if (objS != jc3Var) {
                    String str6 = str5;
                    obj = objS;
                    i3 = iU;
                    str3 = "week";
                    str4 = str6;
                    map = (Map) obj;
                    cp8Var2.v = null;
                    cp8Var2.w = null;
                    cp8Var2.x = map;
                    cp8Var2.y = ep8Var3;
                    cp8Var2.z = ep8Var3;
                    cp8Var2.A = i4;
                    cp8Var2.C = z2;
                    cp8Var2.B = i3;
                    cp8Var2.F = 2;
                    bm2 bm2Var = zmhVar.a;
                    objE = bm2Var.e(qo6.b, "trending/movie/{time_window}", new vn8(str3, i3, str4, (byte) 6), new ymh(bm2Var, (byte) 24), cp8Var2);
                    if (objE != jc3Var) {
                        map2 = map;
                        obj = objE;
                        ep8Var = ep8Var3;
                        ep8Var.getClass();
                        ekh ekhVar = (ekh) W((pbd) obj, "trending movies");
                        yj0Var = new yj0(map2, (byte) 5);
                        ep8Var3.getClass();
                        List listB = ekhVar.b();
                        arrayList = new ArrayList(rl2.t0(listB, 10));
                        it = listB.iterator();
                        while (it.hasNext()) {
                            arrayList.add(yj0Var.j(it.next()));
                        }
                        return new o73(arrayList, V(ekhVar.b().size(), ekhVar.a(), ekhVar.c(), ekhVar.d()));
                    }
                }
            } else {
                cp8Var2.v = str5;
                cp8Var2.w = "week";
                cp8Var2.A = i4;
                cp8Var2.C = z2;
                cp8Var2.B = iU;
                cp8Var2.F = 3;
                Object objS2 = ep8Var3.S(x73.t, cp8Var2);
                if (objS2 != jc3Var) {
                    str = str5;
                    obj = objS2;
                    i2 = iU;
                    str2 = "week";
                    map3 = (Map) obj;
                    cp8Var2.v = null;
                    cp8Var2.w = null;
                    cp8Var2.x = map3;
                    cp8Var2.y = ep8Var3;
                    cp8Var2.z = ep8Var3;
                    cp8Var2.A = i4;
                    cp8Var2.C = z2;
                    cp8Var2.B = i2;
                    cp8Var2.F = 4;
                    bm2 bm2Var2 = zmhVar.a;
                    objE2 = bm2Var2.e(qo6.b, "trending/tv/{time_window}", new vn8(str2, i2, str, (byte) 5), new ymh(bm2Var2, (byte) 25), cp8Var2);
                    if (objE2 != jc3Var) {
                        map4 = map3;
                        obj = objE2;
                        ep8Var2 = ep8Var3;
                        ep8Var2.getClass();
                        hkh hkhVar = (hkh) W((pbd) obj, "trending shows");
                        yj0Var2 = new yj0(map4, (byte) 6);
                        ep8Var3.getClass();
                        List listB2 = hkhVar.b();
                        arrayList2 = new ArrayList(rl2.t0(listB2, 10));
                        it2 = listB2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(yj0Var2.j(it2.next()));
                        }
                        return new o73(arrayList2, V(hkhVar.b().size(), hkhVar.a(), hkhVar.c(), hkhVar.d()));
                    }
                }
            }
            return jc3Var;
        }
        if (i6 == 1) {
            i3 = cp8Var2.B;
            boolean z3 = cp8Var2.C;
            int i7 = cp8Var2.A;
            str3 = cp8Var2.w;
            str4 = cp8Var2.v;
            d26.N(obj);
            z2 = z3;
            i4 = i7;
            map = (Map) obj;
            cp8Var2.v = null;
            cp8Var2.w = null;
            cp8Var2.x = map;
            cp8Var2.y = ep8Var3;
            cp8Var2.z = ep8Var3;
            cp8Var2.A = i4;
            cp8Var2.C = z2;
            cp8Var2.B = i3;
            cp8Var2.F = 2;
            bm2 bm2Var3 = zmhVar.a;
            objE = bm2Var3.e(qo6.b, "trending/movie/{time_window}", new vn8(str3, i3, str4, (byte) 6), new ymh(bm2Var3, (byte) 24), cp8Var2);
            if (objE != jc3Var) {
                map2 = map;
                obj = objE;
                ep8Var = ep8Var3;
            }
            return jc3Var;
        }
        if (i6 != 2) {
            if (i6 == 3) {
                i2 = cp8Var2.B;
                boolean z4 = cp8Var2.C;
                int i8 = cp8Var2.A;
                str2 = cp8Var2.w;
                str = cp8Var2.v;
                d26.N(obj);
                z2 = z4;
                i4 = i8;
                map3 = (Map) obj;
                cp8Var2.v = null;
                cp8Var2.w = null;
                cp8Var2.x = map3;
                cp8Var2.y = ep8Var3;
                cp8Var2.z = ep8Var3;
                cp8Var2.A = i4;
                cp8Var2.C = z2;
                cp8Var2.B = i2;
                cp8Var2.F = 4;
                bm2 bm2Var4 = zmhVar.a;
                objE2 = bm2Var4.e(qo6.b, "trending/tv/{time_window}", new vn8(str2, i2, str, (byte) 5), new ymh(bm2Var4, (byte) 25), cp8Var2);
                if (objE2 != jc3Var) {
                    map4 = map3;
                    obj = objE2;
                    ep8Var2 = ep8Var3;
                }
                return jc3Var;
            }
            if (i6 != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ep8 ep8Var4 = cp8Var2.z;
            ep8 ep8Var5 = cp8Var2.y;
            map4 = cp8Var2.x;
            d26.N(obj);
            ep8Var2 = ep8Var4;
            ep8Var3 = ep8Var5;
            ep8Var2.getClass();
            hkh hkhVar2 = (hkh) W((pbd) obj, "trending shows");
            yj0Var2 = new yj0(map4, (byte) 6);
            ep8Var3.getClass();
            List listB3 = hkhVar2.b();
            arrayList2 = new ArrayList(rl2.t0(listB3, 10));
            it2 = listB3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(yj0Var2.j(it2.next()));
            }
            return new o73(arrayList2, V(hkhVar2.b().size(), hkhVar2.a(), hkhVar2.c(), hkhVar2.d()));
        }
        ep8 ep8Var6 = cp8Var2.z;
        ep8 ep8Var7 = cp8Var2.y;
        map2 = cp8Var2.x;
        d26.N(obj);
        ep8Var = ep8Var6;
        ep8Var3 = ep8Var7;
        ep8Var.getClass();
        ekh ekhVar2 = (ekh) W((pbd) obj, "trending movies");
        yj0Var = new yj0(map2, (byte) 5);
        ep8Var3.getClass();
        List listB4 = ekhVar2.b();
        arrayList = new ArrayList(rl2.t0(listB4, 10));
        it = listB4.iterator();
        while (it.hasNext()) {
            arrayList.add(yj0Var.j(it.next()));
        }
        return new o73(arrayList, V(ekhVar2.b().size(), ekhVar2.a(), ekhVar2.c(), ekhVar2.d()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object f(x73 x73Var, ja3 ja3Var) {
        co8 co8Var;
        if (ja3Var instanceof co8) {
            co8Var = (co8) ja3Var;
            int i = co8Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                co8Var.y = i - Integer.MIN_VALUE;
            } else {
                co8Var = new co8(this, (la3) ja3Var);
            }
        } else {
            co8Var = new co8(this, (la3) ja3Var);
        }
        Object objB = co8Var.w;
        int i2 = co8Var.y;
        ja3 ja3Var2 = null;
        mp4 mp4Var = mp4.q;
        try {
            if (i2 == 0) {
                d26.N(objB);
                if (x73Var == x73.u) {
                    return mp4Var;
                }
                rji rjiVar = this.r;
                il2 il2Var = new il2((byte) 2, ja3Var2, x73Var, this);
                co8Var.v = x73Var;
                co8Var.y = 1;
                objB = rjiVar.b(x73Var, false, il2Var, co8Var);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x73Var = co8Var.v;
                d26.N(objB);
            }
            return (List) objB;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(this.o.a, null, "discoverGenres(" + x73Var + ") failed: " + e2.getMessage(), false);
            return mp4Var;
        }
    }

    @Override // defpackage.w73
    public final Object h(cte cteVar, pye pyeVar) {
        Object objB = ((xx8) this.n.getValue()).b(cteVar, xuh.B(this.f, cteVar.q()), pyeVar);
        return objB == jc3.q ? objB : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object i(String str, ja3 ja3Var) {
        vo8 vo8Var;
        ep8 ep8Var;
        if9 if9Var;
        if (ja3Var instanceof vo8) {
            vo8Var = (vo8) ja3Var;
            int i = vo8Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                vo8Var.y = i - Integer.MIN_VALUE;
            } else {
                vo8Var = new vo8(this, (la3) ja3Var);
            }
        } else {
            vo8Var = new vo8(this, (la3) ja3Var);
        }
        Object objO = vo8Var.w;
        int i2 = vo8Var.y;
        try {
            if (i2 == 0) {
                d26.N(objO);
                zmh zmhVar = this.b;
                String strB0 = b0();
                vo8Var.v = this;
                vo8Var.y = 1;
                objO = zmh.o(zmhVar, str, strB0, vo8Var);
                jc3 jc3Var = jc3.q;
                if (objO == jc3Var) {
                    return jc3Var;
                }
                ep8Var = this;
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ep8Var = vo8Var.v;
                d26.N(objO);
            }
            ep8Var.getClass();
            List<zkh> listA = ((clh) W((pbd) objO, "person search")).a();
            ArrayList arrayList = new ArrayList();
            for (zkh zkhVar : listA) {
                String strC = zkhVar.c();
                if (strC == null) {
                    if9Var = null;
                } else {
                    String str2 = !xcg.X0(strC) ? strC : null;
                    if (str2 != null) {
                        String strValueOf = String.valueOf(zkhVar.a());
                        String strB = zkhVar.b();
                        String str3 = (strB == null || xcg.X0(strB)) ? null : strB;
                        String strD = zkhVar.d();
                        if9Var = new if9(strValueOf, str2, str3, strD != null ? "https://image.tmdb.org/t/p/w185" + strD : null, (String) null, new Integer(zkhVar.a()), 16);
                    } else {
                        if9Var = null;
                    }
                }
                if (if9Var != null) {
                    arrayList.add(if9Var);
                }
            }
            return arrayList;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(this.o.a, null, bjb.p("searchPeople failed: ", e2.getMessage()), false);
            return mp4.q;
        }
    }

    @Override // defpackage.w73
    public final boolean k(ty1 ty1Var) {
        wv0 wv0Var = wv0.w;
        Set set = gw0.b;
        return this.a.b(wv0Var, ty1Var, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object l(String str, ja3 ja3Var) {
        uo8 uo8Var;
        if (ja3Var instanceof uo8) {
            uo8Var = (uo8) ja3Var;
            int i = uo8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                uo8Var.x = i - Integer.MIN_VALUE;
            } else {
                uo8Var = new uo8(this, (la3) ja3Var);
            }
        } else {
            uo8Var = new uo8(this, (la3) ja3Var);
        }
        Object objD = uo8Var.v;
        int i2 = uo8Var.x;
        if (i2 == 0) {
            d26.N(objD);
            uo8Var.x = 1;
            objD = this.e.d(str, uo8Var);
            Object obj = jc3.q;
            if (objD == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objD);
        }
        Iterable iterable = (Iterable) objD;
        ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(c0((nu8) it.next()));
        }
        return arrayList;
    }

    @Override // defpackage.w73
    public final Object m(zb4 zb4Var, int i, ga4 ga4Var, boolean z, ja3 ja3Var) {
        wv0 wv0Var = wv0.w;
        this.a.getClass();
        ja3 ja3Var2 = null;
        if (!gw0.e(wv0Var, zb4Var)) {
            return new o73(mp4.q, null);
        }
        if (zb4Var == zb4.t && !jq8.d(ga4Var)) {
            return e0(x73.t, i, z, (la3) ja3Var);
        }
        Map map = jq8.a;
        gu3 gu3Var = gu3.a;
        LinkedHashMap linkedHashMapI = jq8.i(zb4Var, i, ga4Var, gu3.N(), this.g.a());
        return this.q.b(linkedHashMapI, z, new eo8(this, linkedHashMapI, z, ja3Var2, (byte) 1), ja3Var);
    }

    @Override // defpackage.w73
    public final Object o(String str, wh9 wh9Var, ja3 ja3Var) {
        return mp4.q;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object p(la3 la3Var, String str, boolean z) {
        mo8 mo8Var;
        vjh vjhVar;
        pw8 pw8Var;
        g gVar;
        if (la3Var instanceof mo8) {
            mo8Var = (mo8) la3Var;
            int i = mo8Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                mo8Var.B = i - Integer.MIN_VALUE;
            } else {
                mo8Var = new mo8(this, la3Var);
            }
        } else {
            mo8Var = new mo8(this, la3Var);
        }
        Object objT = mo8Var.z;
        int i2 = mo8Var.B;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objT);
            mo8Var.y = z;
            mo8Var.B = 1;
            objT = T(str, mo8Var);
            if (objT != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            z = mo8Var.y;
            d26.N(objT);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            pw8Var = mo8Var.x;
            vjhVar = mo8Var.w;
            gVar = mo8Var.v;
            d26.N(objT);
        }
        gVar.getClass();
        return g.v(vjhVar, pw8Var, (String) objT);
        k3b k3bVar = (k3b) objT;
        vjhVar = (vjh) k3bVar.q;
        pw8 pw8Var2 = (pw8) k3bVar.t;
        g gVar2 = g.P;
        mo8Var.v = gVar2;
        mo8Var.w = vjhVar;
        mo8Var.x = pw8Var2;
        mo8Var.y = z;
        mo8Var.B = 2;
        Object objW = v76.W(this.h, this.g, mo8Var);
        if (objW != obj) {
            objT = objW;
            pw8Var = pw8Var2;
            gVar = gVar2;
            gVar.getClass();
            return g.v(vjhVar, pw8Var, (String) objT);
        }
        return obj;
    }

    @Override // defpackage.w73
    public final wv0 q() {
        return wv0.w;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // defpackage.w73
    public final Object r(int i, la3 la3Var, Integer num, String str) {
        wo8 wo8Var;
        int iIntValue;
        int i2;
        ep8 ep8Var = this;
        String str2 = str;
        if (la3Var instanceof wo8) {
            wo8Var = (wo8) la3Var;
            int i3 = wo8Var.A;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wo8Var.A = i3 - Integer.MIN_VALUE;
            } else {
                wo8Var = new wo8(ep8Var, la3Var);
            }
        } else {
            wo8Var = new wo8(ep8Var, la3Var);
        }
        Object objI = wo8Var.y;
        int i4 = wo8Var.A;
        if (i4 == 0) {
            d26.N(objI);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                Integer numH0 = edg.H0(str2);
                if (numH0 == null) {
                    throw new IllegalStateException("MDBList show id is not a TMDB id: ".concat(str2).toString());
                }
                iIntValue = numH0.intValue();
            }
            String strB0 = ep8Var.b0();
            wo8Var.v = str2;
            wo8Var.w = ep8Var;
            wo8Var.x = i;
            wo8Var.A = 1;
            objI = ep8Var.b.i(iIntValue, i, wo8Var, strB0);
            jc3 jc3Var = jc3.q;
            if (objI == jc3Var) {
                return jc3Var;
            }
            i2 = i;
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i5 = wo8Var.x;
            ep8 ep8Var2 = wo8Var.w;
            str2 = wo8Var.v;
            d26.N(objI);
            i2 = i5;
            ep8Var = ep8Var2;
        }
        String str3 = str2;
        ep8Var.getClass();
        rmh rmhVar = (rmh) W((pbd) objI, "season detail");
        List listA = rmhVar.a();
        if (listA == null) {
            listA = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (((umh) obj).b() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i6 = 0;
        int i7 = 0;
        while (i7 < size) {
            Object obj2 = arrayList.get(i7);
            i7++;
            arrayList2.add(g.p(i2, (umh) obj2));
        }
        String strC = rmhVar.c();
        String str4 = (strC == null || xcg.X0(strC)) ? null : strC;
        String strD = rmhVar.d();
        String str5 = (strD == null || xcg.X0(strD)) ? null : strD;
        Integer num2 = new Integer(arrayList2.size());
        String strValueOf = String.valueOf(rmhVar.b());
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i6 < size2) {
            Object obj3 = arrayList2.get(i6);
            i6++;
            ea8 ea8VarB = ((nx4) obj3).b();
            if (ea8VarB != null) {
                arrayList3.add(ea8VarB);
            }
        }
        return new sud(str3, i2, str4, str5, (String) null, arrayList2, num2, strValueOf, (ea8) ql2.Z0(arrayList3), 512);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        if (r6 != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
    
        if (r6 == r1) goto L25;
     */
    @Override // defpackage.w73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(defpackage.la3 r6, defpackage.wh9 r7, java.lang.String r8) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.oo8
            if (r0 == 0) goto L13
            r0 = r6
            oo8 r0 = (defpackage.oo8) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            oo8 r0 = new oo8
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L33
            if (r1 == r3) goto L2f
            if (r1 != r2) goto L29
            defpackage.d26.N(r6)
            goto L52
        L29:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r5)
            return r4
        L2f:
            defpackage.d26.N(r6)
            goto L63
        L33:
            defpackage.d26.N(r6)
            int r6 = r7.ordinal()
            java.lang.String r7 = "ratings"
            jc3 r1 = defpackage.jc3.q
            if (r6 == 0) goto L55
            if (r6 == r3) goto L44
            r6 = r4
            goto L65
        L44:
            no8 r6 = new no8
            r3 = 3
            r6.<init>(r5, r8, r4, r3)
            r0.x = r2
            java.lang.Object r6 = r5.X(r7, r6, r0)
            if (r6 == r1) goto L62
        L52:
            pw8 r6 = (defpackage.pw8) r6
            goto L65
        L55:
            no8 r6 = new no8
            r6.<init>(r5, r8, r4, r2)
            r0.x = r3
            java.lang.Object r6 = r5.X(r7, r6, r0)
            if (r6 != r1) goto L63
        L62:
            return r1
        L63:
            pw8 r6 = (defpackage.pw8) r6
        L65:
            if (r6 == 0) goto Lac
            java.lang.Double r5 = defpackage.g.u(r6)
            if (r5 == 0) goto Lac
            double r7 = r5.doubleValue()
            java.util.List r5 = r6.a()
            if (r5 != 0) goto L79
            mp4 r5 = defpackage.mp4.q
        L79:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r5.iterator()
        L82:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L98
            java.lang.Object r0 = r5.next()
            f39 r0 = (defpackage.f39) r0
            java.lang.Integer r0 = r0.a()
            if (r0 == 0) goto L82
            r6.add(r0)
            goto L82
        L98:
            java.lang.Comparable r5 = defpackage.ql2.U0(r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto La5
            int r5 = r5.intValue()
            goto La6
        La5:
            r5 = 0
        La6:
            kf9 r6 = new kf9
            r6.<init>(r7, r5)
            return r6
        Lac:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep8.s(la3, wh9, java.lang.String):java.lang.Object");
    }

    @Override // defpackage.w73
    public final boolean v() {
        return false;
    }

    @Override // defpackage.w73
    public final Object y(String str, la3 la3Var) {
        return X("personDetail", new no8(str, this, (ja3) null, (byte) 0), la3Var);
    }

    @Override // defpackage.w73
    public final boolean z() {
        return true;
    }
}
