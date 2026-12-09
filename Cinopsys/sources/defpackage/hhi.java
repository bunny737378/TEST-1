package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class hhi {
    public final zmh a;
    public final hg7 b;
    public Map c;
    public kb0 d;
    public Map e;
    public kb0 f;

    public hhi(zmh zmhVar, hg7 hg7Var) {
        zmhVar.getClass();
        hg7Var.getClass();
        this.a = zmhVar;
        this.b = hg7Var;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c1 A[Catch: Exception -> 0x0117, LOOP:0: B:49:0x00bb->B:51:0x00c1, LOOP_END, TryCatch #0 {Exception -> 0x0117, blocks: (B:13:0x0029, B:30:0x0079, B:32:0x0081, B:34:0x0087, B:37:0x008f, B:40:0x0096, B:42:0x009c, B:45:0x00a3, B:48:0x00b2, B:49:0x00bb, B:51:0x00c1, B:52:0x00d5, B:53:0x00de, B:55:0x00e4, B:57:0x00fb, B:59:0x0101, B:62:0x010e, B:63:0x0112, B:18:0x0037, B:26:0x005f, B:22:0x0042, B:24:0x0051, B:23:0x004a), top: B:68:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4 A[Catch: Exception -> 0x0117, TryCatch #0 {Exception -> 0x0117, blocks: (B:13:0x0029, B:30:0x0079, B:32:0x0081, B:34:0x0087, B:37:0x008f, B:40:0x0096, B:42:0x009c, B:45:0x00a3, B:48:0x00b2, B:49:0x00bb, B:51:0x00c1, B:52:0x00d5, B:53:0x00de, B:55:0x00e4, B:57:0x00fb, B:59:0x0101, B:62:0x010e, B:63:0x0112, B:18:0x0037, B:26:0x005f, B:22:0x0042, B:24:0x0051, B:23:0x004a), top: B:68:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x010b  */
    /* JADX WARN: Code duplicated, block: B:72:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(boolean z, la3 la3Var) {
        ygi ygiVar;
        Object obj;
        pbd pbdVar;
        pbd pbdVar2;
        oih oihVar;
        List list;
        List<lih> listA;
        oih oihVar2;
        int iQ;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList;
        lih lihVar;
        k3b k3bVar;
        String strB;
        List listA2;
        if (la3Var instanceof ygi) {
            ygiVar = (ygi) la3Var;
            int i = ygiVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                ygiVar.A = i - Integer.MIN_VALUE;
            } else {
                ygiVar = new ygi(this, la3Var);
            }
        } else {
            ygiVar = new ygi(this, la3Var);
        }
        Object objP = ygiVar.y;
        int i2 = ygiVar.A;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objP);
                zmh zmhVar = this.a;
                eb1 eb1Var = z ? new eb1(zmhVar, (byte) 25) : new eb1(zmhVar, (byte) 26);
                ygiVar.w = eb1Var;
                ygiVar.v = z;
                ygiVar.A = 1;
                objP = eb1Var.p("en-US", ygiVar);
                obj = eb1Var;
                if (objP != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 == 1) {
                z = ygiVar.v;
                fu5 fu5Var = ygiVar.w;
                d26.N(objP);
                obj = fu5Var;
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                pbdVar = ygiVar.x;
                d26.N(objP);
            }
            pbdVar2 = (pbd) objP;
            if (pbdVar.a() && pbdVar2.a()) {
                oihVar = (oih) pbdVar.d;
                list = mp4.q;
                if (oihVar != null || (listA = oihVar.a()) == null) {
                    listA = list;
                }
                oihVar2 = (oih) pbdVar2.d;
                if (oihVar2 != null && (listA2 = oihVar2.a()) != null) {
                    list = listA2;
                }
                iQ = kk8.Q(rl2.t0(list, 10));
                if (iQ < 16) {
                    iQ = 16;
                }
                linkedHashMap = new LinkedHashMap(iQ);
                for (Object obj2 : list) {
                    linkedHashMap.put(new Integer(((lih) obj2).a()), obj2);
                }
                arrayList = new ArrayList();
                for (lih lihVar2 : listA) {
                    lihVar = (lih) linkedHashMap.get(new Integer(lihVar2.a()));
                    if (lihVar != null || (strB = lihVar.b()) == null) {
                        k3bVar = null;
                    } else {
                        k3bVar = new k3b(lihVar2.b(), strB);
                    }
                    if (k3bVar != null) {
                        arrayList.add(k3bVar);
                    }
                }
                return jk8.b0(arrayList);
            }
            return np4.q;
            pbd pbdVar3 = (pbd) objP;
            String strK = k();
            ygiVar.w = null;
            ygiVar.x = pbdVar3;
            ygiVar.v = z;
            ygiVar.A = 2;
            Object objP2 = ((ut5) obj).p(strK, ygiVar);
            if (objP2 != jc3Var) {
                objP = objP2;
                pbdVar = pbdVar3;
                pbdVar2 = (pbd) objP;
                if (pbdVar.a()) {
                    oihVar = (oih) pbdVar.d;
                    list = mp4.q;
                    if (oihVar != null) {
                        listA = list;
                    } else {
                        listA = list;
                    }
                    oihVar2 = (oih) pbdVar2.d;
                    if (oihVar2 != null) {
                        list = listA2;
                    }
                    iQ = kk8.Q(rl2.t0(list, 10));
                    if (iQ < 16) {
                        iQ = 16;
                    }
                    linkedHashMap = new LinkedHashMap(iQ);
                    while (r9.hasNext()) {
                        linkedHashMap.put(new Integer(((lih) obj2).a()), obj2);
                    }
                    arrayList = new ArrayList();
                    while (r8.hasNext()) {
                        lihVar = (lih) linkedHashMap.get(new Integer(lihVar2.a()));
                        if (lihVar != null) {
                            k3bVar = null;
                        } else {
                            k3bVar = null;
                        }
                        if (k3bVar != null) {
                            arrayList.add(k3bVar);
                        }
                    }
                    return jk8.b0(arrayList);
                }
                return np4.q;
            }
            return jc3Var;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(int i, int i2, int i3, la3 la3Var) {
        zgi zgiVar;
        igh ighVar;
        if (la3Var instanceof zgi) {
            zgiVar = (zgi) la3Var;
            int i4 = zgiVar.x;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zgiVar.x = i4 - Integer.MIN_VALUE;
            } else {
                zgiVar = new zgi(this, la3Var);
            }
        } else {
            zgiVar = new zgi(this, la3Var);
        }
        zgi zgiVar2 = zgiVar;
        Object objB = zgiVar2.v;
        int i5 = zgiVar2.x;
        try {
            if (i5 == 0) {
                d26.N(objB);
                zmh zmhVar = this.a;
                String strK = k();
                zgiVar2.x = 1;
                objB = zmhVar.b(i, i2, i3, zgiVar2, strK);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i5 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objB);
            }
            pbd pbdVar = (pbd) objB;
            if (pbdVar.a() && (ighVar = (igh) pbdVar.d) != null) {
                return new qx4(ighVar.a(), ighVar.b());
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(int i, la3 la3Var) {
        ahi ahiVar;
        vjh vjhVar;
        if (la3Var instanceof ahi) {
            ahiVar = (ahi) la3Var;
            int i2 = ahiVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ahiVar.x = i2 - Integer.MIN_VALUE;
            } else {
                ahiVar = new ahi(this, la3Var);
            }
        } else {
            ahiVar = new ahi(this, la3Var);
        }
        Object objD = ahiVar.v;
        int i3 = ahiVar.x;
        try {
            if (i3 == 0) {
                d26.N(objD);
                zmh zmhVar = this.a;
                String strK = k();
                ahiVar.x = 1;
                objD = zmhVar.d(i, ahiVar, strK, null);
                jc3 jc3Var = jc3.q;
                if (objD == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objD);
            }
            pbd pbdVar = (pbd) objD;
            if (pbdVar.a() && (vjhVar = (vjh) pbdVar.d) != null) {
                return xuh.C(vjhVar);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(int i, la3 la3Var) {
        bhi bhiVar;
        tkh tkhVar;
        if (la3Var instanceof bhi) {
            bhiVar = (bhi) la3Var;
            int i2 = bhiVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bhiVar.x = i2 - Integer.MIN_VALUE;
            } else {
                bhiVar = new bhi(this, la3Var);
            }
        } else {
            bhiVar = new bhi(this, la3Var);
        }
        Object objH = bhiVar.v;
        int i3 = bhiVar.x;
        try {
            if (i3 == 0) {
                d26.N(objH);
                zmh zmhVar = this.a;
                String strK = k();
                bhiVar.x = 1;
                objH = zmhVar.h(i, bhiVar, strK, null);
                jc3 jc3Var = jc3.q;
                if (objH == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objH);
            }
            pbd pbdVar = (pbd) objH;
            if (pbdVar.a() && (tkhVar = (tkh) pbdVar.d) != null) {
                return new thb(tkhVar.e(), tkhVar.a(), tkhVar.f());
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable e(int i, int i2, la3 la3Var) {
        chi chiVar;
        rmh rmhVar;
        List<umh> listA;
        if (la3Var instanceof chi) {
            chiVar = (chi) la3Var;
            int i3 = chiVar.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                chiVar.x = i3 - Integer.MIN_VALUE;
            } else {
                chiVar = new chi(this, la3Var);
            }
        } else {
            chiVar = new chi(this, la3Var);
        }
        Object objI = chiVar.v;
        int i4 = chiVar.x;
        try {
            if (i4 == 0) {
                d26.N(objI);
                zmh zmhVar = this.a;
                String strK = k();
                chiVar.x = 1;
                objI = zmhVar.i(i, i2, chiVar, strK);
                jc3 jc3Var = jc3.q;
                if (objI == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i4 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objI);
            }
            pbd pbdVar = (pbd) objI;
            if (pbdVar.a() && (rmhVar = (rmh) pbdVar.d) != null && (listA = rmhVar.a()) != null) {
                int iQ = kk8.Q(rl2.t0(listA, 10));
                if (iQ < 16) {
                    iQ = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                for (umh umhVar : listA) {
                    linkedHashMap.put(new Integer(umhVar.b()), new qx4(umhVar.e(), umhVar.f()));
                }
                return linkedHashMap;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(int i, int i2, la3 la3Var) {
        dhi dhiVar;
        rmh rmhVar;
        if (la3Var instanceof dhi) {
            dhiVar = (dhi) la3Var;
            int i3 = dhiVar.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dhiVar.x = i3 - Integer.MIN_VALUE;
            } else {
                dhiVar = new dhi(this, la3Var);
            }
        } else {
            dhiVar = new dhi(this, la3Var);
        }
        Object objI = dhiVar.v;
        int i4 = dhiVar.x;
        try {
            if (i4 == 0) {
                d26.N(objI);
                zmh zmhVar = this.a;
                String strK = k();
                dhiVar.x = 1;
                objI = zmhVar.i(i, i2, dhiVar, strK);
                jc3 jc3Var = jc3.q;
                if (objI == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i4 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objI);
            }
            pbd pbdVar = (pbd) objI;
            if (pbdVar.a() && (rmhVar = (rmh) pbdVar.d) != null) {
                return new f0e(rmhVar.c(), rmhVar.d());
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(int i, la3 la3Var) {
        ehi ehiVar;
        cnh cnhVar;
        if (la3Var instanceof ehi) {
            ehiVar = (ehi) la3Var;
            int i2 = ehiVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ehiVar.x = i2 - Integer.MIN_VALUE;
            } else {
                ehiVar = new ehi(this, la3Var);
            }
        } else {
            ehiVar = new ehi(this, la3Var);
        }
        Object objJ = ehiVar.v;
        int i3 = ehiVar.x;
        try {
            if (i3 == 0) {
                d26.N(objJ);
                zmh zmhVar = this.a;
                String strK = k();
                ehiVar.x = 1;
                objJ = zmhVar.j(i, ehiVar, strK, null);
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
            if (pbdVar.a() && (cnhVar = (cnh) pbdVar.d) != null) {
                return xuh.D(cnhVar);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(la3 la3Var) {
        fhi fhiVar;
        kb0 kb0Var;
        if (la3Var instanceof fhi) {
            fhiVar = (fhi) la3Var;
            int i = fhiVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                fhiVar.y = i - Integer.MIN_VALUE;
            } else {
                fhiVar = new fhi(this, la3Var);
            }
        } else {
            fhiVar = new fhi(this, la3Var);
        }
        Object obj = fhiVar.w;
        int i2 = fhiVar.y;
        if (i2 == 0) {
            d26.N(obj);
            if (!i()) {
                return np4.q;
            }
            kb0 kb0Var2 = (kb0) this.b.e.q.getValue();
            Map map = this.c;
            if (map != null && this.d == kb0Var2) {
                return map;
            }
            fhiVar.v = kb0Var2;
            fhiVar.y = 1;
            Object objA = a(true, fhiVar);
            Object obj2 = jc3.q;
            if (objA == obj2) {
                return obj2;
            }
            kb0Var = kb0Var2;
            obj = objA;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kb0Var = fhiVar.v;
            d26.N(obj);
        }
        Map map2 = (Map) obj;
        this.c = map2;
        this.d = kb0Var;
        return map2;
    }

    public final boolean i() {
        return this.b.e.q.getValue() != kb0.ENGLISH;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(la3 la3Var) {
        ghi ghiVar;
        kb0 kb0Var;
        if (la3Var instanceof ghi) {
            ghiVar = (ghi) la3Var;
            int i = ghiVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                ghiVar.y = i - Integer.MIN_VALUE;
            } else {
                ghiVar = new ghi(this, la3Var);
            }
        } else {
            ghiVar = new ghi(this, la3Var);
        }
        Object obj = ghiVar.w;
        int i2 = ghiVar.y;
        if (i2 == 0) {
            d26.N(obj);
            if (!i()) {
                return np4.q;
            }
            kb0 kb0Var2 = (kb0) this.b.e.q.getValue();
            Map map = this.e;
            if (map != null && this.f == kb0Var2) {
                return map;
            }
            ghiVar.v = kb0Var2;
            ghiVar.y = 1;
            Object objA = a(false, ghiVar);
            Object obj2 = jc3.q;
            if (objA == obj2) {
                return obj2;
            }
            kb0Var = kb0Var2;
            obj = objA;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kb0Var = ghiVar.v;
            d26.N(obj);
        }
        Map map2 = (Map) obj;
        this.e = map2;
        this.f = kb0Var;
        return map2;
    }

    public final String k() {
        return ((kb0) this.b.e.q.getValue()).u;
    }

    public final String l() {
        return ql2.R0(ql2.y1(ql2.C1(bn1.O(xcg.t1(k(), '-'), "en", "null"))), ",", null, null, null, 62);
    }
}
