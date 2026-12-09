package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class fua extends pzi {
    public final wv0 b;
    public final ixb c;
    public final Map d;
    public final a6a e;
    public final lxc f;
    public final k65 g;
    public final cd9 h;
    public final ce5 i;
    public final gw0 j;
    public final j6h k;
    public final bq2 l;
    public final ef8 m = new ef8("OtherUserProfileVM");
    public final String n;
    public final boolean o;
    public final boolean p;
    public final n5g q;
    public final oyc r;
    public p4g s;

    public fua(wv0 wv0Var, qvb qvbVar, ixb ixbVar, Map map, a6a a6aVar, lxc lxcVar, k65 k65Var, cd9 cd9Var, ce5 ce5Var, gw0 gw0Var, j6h j6hVar, bq2 bq2Var) {
        this.b = wv0Var;
        this.c = ixbVar;
        this.d = map;
        this.e = a6aVar;
        this.f = lxcVar;
        this.g = k65Var;
        this.h = cd9Var;
        this.i = ce5Var;
        this.j = gw0Var;
        this.k = j6hVar;
        this.l = bq2Var;
        String str = qvbVar.a;
        str = str == null ? "" : str;
        this.n = str;
        Set set = gw0.b;
        boolean z = true;
        byte b = 0;
        this.o = wv0Var == wv0.w;
        if (wv0Var != wv0.u && wv0Var != wv0.x) {
            z = false;
        }
        this.p = z;
        h3j h3jVar = new h3j(0, 0, 0, 0, 0, 0, 127, 0);
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        stc stcVar = new stc();
        wv0.Companion.getClass();
        wv0 wv0Var2 = wv0.q;
        deb debVar = deb.v;
        vdbVar.getClass();
        mp4 mp4Var = mp4.q;
        n5g n5gVarA = o5g.a(new fta(true, false, false, false, false, false, false, false, false, null, h3jVar, true, mp4Var, mp4Var, mp4Var, mp4Var, false, null, mp4Var, null, mp4Var, false, mp4Var, mp4Var, vdbVar, mp4Var, pl5.a, 0, 0, 0, false, stcVar, null, null, null, dvf.t, false, false, false, null, true, wv0Var2, debVar, vdbVar, debVar, true, true, true, null, null));
        this.q = n5gVarA;
        this.r = rn3.s(n5gVarA);
        ja3 ja3Var = null;
        i53.A(e9e.r(this), null, null, new kta(this, ja3Var, (byte) 13), 3);
        y0g y0gVar = (y0g) map.get(wv0Var);
        if (y0gVar != null) {
            i53.A(e9e.r(this), null, null, new jta(y0gVar, this, ja3Var, b), 3);
        }
        i53.A(e9e.r(this), null, null, new kta(this, ja3Var, b), 3);
        i53.A(e9e.r(this), null, null, new kta(this, ja3Var, (byte) 15), 3);
        ual.Q(new kh5(di5.b(leg.a0(new vd3(n5gVarA, (byte) 2)), new yq(ja3Var, (Object) this, (byte) 7)), new kta(this, ja3Var, (byte) 14), (byte) 2), e9e.r(this));
        if (str.length() > 0) {
            i53.A(e9e.r(this), null, null, new nq6(this, ja3Var, (byte) 23), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(la3 la3Var) {
        lta ltaVar;
        Object value;
        fta ftaVar;
        ArrayList arrayList;
        if (la3Var instanceof lta) {
            ltaVar = (lta) la3Var;
            int i = ltaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ltaVar.x = i - Integer.MIN_VALUE;
            } else {
                ltaVar = new lta(this, la3Var);
            }
        } else {
            ltaVar = new lta(this, la3Var);
        }
        Object objT = ltaVar.v;
        int i2 = ltaVar.x;
        n5g n5gVar = this.q;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objT);
            List list = ((fta) n5gVar.getValue()).m;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                rvb rvbVar = (rvb) obj;
                if (rvbVar.l && (rvbVar.d == null || rvbVar.e == null)) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                ay3 ay3Var = xc4.a;
                gx3 gx3Var = gx3.u;
                nq6 nq6Var = new nq6((byte) 22, ja3Var, (Object) arrayList2, (Object) this);
                ltaVar.x = 1;
                objT = i53.T(gx3Var, nq6Var, ltaVar);
                jc3 jc3Var = jc3.q;
                if (objT == jc3Var) {
                    return jc3Var;
                }
            }
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objT);
        Map map = (Map) objT;
        if (!map.isEmpty()) {
            do {
                value = n5gVar.getValue();
                ftaVar = (fta) value;
                List<rvb> list2 = ftaVar.m;
                arrayList = new ArrayList(rl2.t0(list2, 10));
                for (rvb rvbVarA : list2) {
                    rb9 rb9Var = rvbVarA.l ? (rb9) map.get(rvbVarA.a) : null;
                    if (rb9Var != null) {
                        String str = rvbVarA.d;
                        if (str == null) {
                            str = rb9Var.m;
                        }
                        String str2 = str;
                        String str3 = rvbVarA.e;
                        if (str3 == null) {
                            str3 = rb9Var.n;
                        }
                        String str4 = str3;
                        String str5 = rvbVarA.f;
                        if (str5 == null) {
                            str5 = rb9Var.i;
                        }
                        rvbVarA = rvb.a(rvbVarA, null, str2, str4, str5, 65479);
                    }
                    arrayList.add(rvbVarA);
                }
            } while (!n5gVar.i(value, fta.a(ftaVar, false, false, false, false, false, false, false, false, false, null, null, false, arrayList, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -4097, 262143)));
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object f(la3 la3Var) {
        mta mtaVar;
        fua fuaVar = this;
        if (la3Var instanceof mta) {
            mtaVar = (mta) la3Var;
            int i = mtaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                mtaVar.x = i - Integer.MIN_VALUE;
            } else {
                mtaVar = new mta(fuaVar, la3Var);
            }
        } else {
            mtaVar = new mta(fuaVar, la3Var);
        }
        Object objC = mtaVar.v;
        int i2 = mtaVar.x;
        if (i2 == 0) {
            d26.N(objC);
            mtaVar.x = 1;
            objC = fuaVar.c.f().c(fuaVar.n, mtaVar);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objC);
        }
        List list = (List) objC;
        while (true) {
            n5g n5gVar = fuaVar.q;
            Object value = n5gVar.getValue();
            if (n5gVar.i(value, fta.a((fta) value, false, false, false, false, false, false, false, false, false, null, null, false, null, null, list, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -16417, 262143))) {
                return woi.a;
            }
            fuaVar = this;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00dd, code lost:
    
        if (r0 != r13) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0108, code lost:
    
        if (r0 == r13) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x010a, code lost:
    
        return r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.la3 r68) {
        /*
            Method dump skipped, instruction units count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fua.g(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        if (r0 != r11) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ea, code lost:
    
        if (r0 == r11) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.la3 r65) {
        /*
            Method dump skipped, instruction units count: 711
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fua.h(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
    
        if (r1 == r7) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.la3 r57) {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fua.i(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object j(la3 la3Var) {
        qta qtaVar;
        xe6 xe6Var;
        n5g n5gVar;
        Object value;
        if (la3Var instanceof qta) {
            qtaVar = (qta) la3Var;
            int i = qtaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qtaVar.x = i - Integer.MIN_VALUE;
            } else {
                qtaVar = new qta(this, la3Var);
            }
        } else {
            qtaVar = new qta(this, la3Var);
        }
        qta qtaVar2 = qtaVar;
        Object objK = qtaVar2.v;
        int i2 = qtaVar2.x;
        try {
            if (i2 == 0) {
                d26.N(objK);
                ixb ixbVar = this.c;
                String str = this.n;
                qtaVar2.x = 1;
                objK = ixbVar.f().k(1, 10, qtaVar2, str, null);
                jc3 jc3Var = jc3.q;
                if (objK == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objK);
            }
            xe6Var = (xe6) objK;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(this.m.a, bjb.p("Failed to load history for ", this.n), e2);
            xe6Var = new xe6();
        }
        do {
            n5gVar = this.q;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, fta.a((fta) value, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, xe6Var.a, xe6Var.b, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -3145793, 262143)));
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object k(la3 la3Var) {
        rta rtaVar;
        n5g n5gVar;
        Object value;
        if (la3Var instanceof rta) {
            rtaVar = (rta) la3Var;
            int i = rtaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                rtaVar.x = i - Integer.MIN_VALUE;
            } else {
                rtaVar = new rta(this, la3Var);
            }
        } else {
            rtaVar = new rta(this, la3Var);
        }
        Object objN = rtaVar.v;
        int i2 = rtaVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objN);
            if (this.p) {
                gt5 c7aVar = new c7a((byte) 29);
                gt5 staVar = new sta(this, ja3Var, (byte) 0);
                rtaVar.x = 1;
                objN = n(ce6.y, c7aVar, staVar, rtaVar);
                Object obj = jc3.q;
                if (objN == obj) {
                    return obj;
                }
            }
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objN);
        z2b z2bVar = (z2b) objN;
        if (z2bVar != null) {
            do {
                n5gVar = this.q;
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, fta.a((fta) value, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, (List) z2bVar.a, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -8388865, 262143)));
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object l(la3 la3Var) {
        tta ttaVar;
        List list;
        if (la3Var instanceof tta) {
            ttaVar = (tta) la3Var;
            int i = ttaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ttaVar.x = i - Integer.MIN_VALUE;
            } else {
                ttaVar = new tta(this, la3Var);
            }
        } else {
            ttaVar = new tta(this, la3Var);
        }
        Object objN = ttaVar.v;
        int i2 = ttaVar.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i2 == 0) {
            d26.N(objN);
            gt5 c7aVar = new c7a((byte) 28);
            gt5 staVar = new sta(this, ja3Var, b);
            ttaVar.x = 1;
            objN = n(ce6.u, c7aVar, staVar, ttaVar);
            Object obj = jc3.q;
            if (objN == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objN);
        }
        z2b z2bVar = (z2b) objN;
        woi woiVar = woi.a;
        if (z2bVar == null) {
            return woiVar;
        }
        List<ka4> list2 = (List) z2bVar.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (ka4 ka4Var : list2) {
            List list3 = ka4Var.j;
            ArrayList arrayList = new ArrayList(rl2.t0(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(new rqb(null, null, (String) it.next(), null));
            }
            mx6 mx6VarH0 = ayc.h0(arrayList);
            if (!mx6VarH0.isEmpty()) {
                linkedHashMap.put(ka4Var.a, mx6VarH0);
            }
        }
        while (true) {
            n5g n5gVar = this.q;
            Object value = n5gVar.getValue();
            list = list2;
            if (n5gVar.i(value, fta.a((fta) value, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, list2, null, ayc.l0(linkedHashMap), null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -20971537, 262143))) {
                break;
            }
            list2 = list;
        }
        a6a a6aVar = this.e;
        a6aVar.getClass();
        ehd ehdVar = a6aVar.c;
        String str = this.n;
        ehdVar.E(str == null ? "me" : str, list);
        ehd ehdVar2 = a6aVar.d;
        if (str == null) {
            str = "me";
        }
        ehdVar2.E(str, linkedHashMap);
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object m(la3 la3Var) {
        uta utaVar;
        n5g n5gVar;
        Object value;
        if (la3Var instanceof uta) {
            utaVar = (uta) la3Var;
            int i = utaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                utaVar.x = i - Integer.MIN_VALUE;
            } else {
                utaVar = new uta(this, la3Var);
            }
        } else {
            utaVar = new uta(this, la3Var);
        }
        Object objN = utaVar.v;
        int i2 = utaVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objN);
            if (this.o) {
                gt5 c7aVar = new c7a((byte) 26);
                gt5 staVar = new sta(this, ja3Var, (byte) 2);
                utaVar.x = 1;
                objN = n(ce6.x, c7aVar, staVar, utaVar);
                Object obj = jc3.q;
                if (objN == obj) {
                    return obj;
                }
            }
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objN);
        z2b z2bVar = (z2b) objN;
        if (z2bVar != null) {
            do {
                n5gVar = this.q;
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, fta.a((fta) value, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, (List) z2bVar.a, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -262273, 262143)));
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object n(ce6 ce6Var, gt5 gt5Var, gt5 gt5Var2, la3 la3Var) {
        vta vtaVar;
        ce6 ce6Var2;
        gt5 gt5Var3;
        ce6 ce6Var3;
        gt5 gt5Var4;
        Object value;
        fta ftaVar;
        Object value2;
        fta ftaVar2;
        if (la3Var instanceof vta) {
            vtaVar = (vta) la3Var;
            int i = vtaVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                vtaVar.z = i - Integer.MIN_VALUE;
            } else {
                vtaVar = new vta(this, la3Var);
            }
        } else {
            vtaVar = new vta(this, la3Var);
        }
        Object obj = vtaVar.x;
        int i2 = vtaVar.z;
        n5g n5gVar = this.q;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gt5 gt5Var5 = vtaVar.w;
                ce6Var3 = vtaVar.v;
                try {
                    d26.N(obj);
                    return obj;
                } catch (dyb unused) {
                    gt5Var3 = gt5Var5;
                    ce6Var2 = ce6Var3;
                    do {
                        value2 = n5gVar.getValue();
                        ftaVar2 = (fta) value2;
                    } while (!n5gVar.i(value2, fta.a((fta) gt5Var3.j(ftaVar2), false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, ftaVar2.Q.d(ce6Var2), null, null, false, false, false, null, null, -1, 261119)));
                    return null;
                } catch (Exception e) {
                    e = e;
                    gt5Var4 = gt5Var5;
                    leg.g0(this.m.a, ce6Var3 + " failed for " + this.n, e);
                    do {
                        value = n5gVar.getValue();
                        ftaVar = (fta) value;
                    } while (!n5gVar.i(value, fta.a((fta) gt5Var4.j(ftaVar), false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, ftaVar.S.d(ce6Var3), false, false, false, null, null, -1, 258047)));
                    return null;
                }
            }
            d26.N(obj);
            ce6Var2 = ce6Var;
            try {
                vtaVar.v = ce6Var2;
                gt5Var3 = gt5Var;
                try {
                    vtaVar.w = gt5Var3;
                    vtaVar.z = 1;
                    Object objJ = gt5Var2.j(vtaVar);
                    Object obj2 = jc3.q;
                    return objJ == obj2 ? obj2 : objJ;
                } catch (dyb unused2) {
                    do {
                        value2 = n5gVar.getValue();
                        ftaVar2 = (fta) value2;
                    } while (!n5gVar.i(value2, fta.a((fta) gt5Var3.j(ftaVar2), false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, ftaVar2.Q.d(ce6Var2), null, null, false, false, false, null, null, -1, 261119)));
                    return null;
                } catch (Exception e2) {
                    e = e2;
                    ce6Var3 = ce6Var2;
                    gt5Var4 = gt5Var3;
                    leg.g0(this.m.a, ce6Var3 + " failed for " + this.n, e);
                    do {
                        value = n5gVar.getValue();
                        ftaVar = (fta) value;
                    } while (!n5gVar.i(value, fta.a((fta) gt5Var4.j(ftaVar), false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, ftaVar.S.d(ce6Var3), false, false, false, null, null, -1, 258047)));
                    return null;
                }
            } catch (dyb unused3) {
                gt5Var3 = gt5Var;
            } catch (Exception e3) {
                e = e3;
                gt5Var3 = gt5Var;
            }
            return null;
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object o(la3 la3Var) {
        wta wtaVar;
        n5g n5gVar;
        Object value;
        fta ftaVar;
        stc stcVar;
        Integer num;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        h3j h3jVar;
        if (la3Var instanceof wta) {
            wtaVar = (wta) la3Var;
            int i4 = wtaVar.x;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                wtaVar.x = i4 - Integer.MIN_VALUE;
            } else {
                wtaVar = new wta(this, la3Var);
            }
        } else {
            wtaVar = new wta(this, la3Var);
        }
        Object objN = wtaVar.v;
        int i5 = wtaVar.x;
        if (i5 == 0) {
            d26.N(objN);
            wtaVar.x = 1;
            objN = this.c.f().n(this.n, wtaVar);
            jc3 jc3Var = jc3.q;
            if (objN == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i5 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objN);
        }
        uui uuiVar = (uui) objN;
        do {
            n5gVar = this.q;
            value = n5gVar.getValue();
            ftaVar = (fta) value;
            if (uuiVar != null) {
                h3j h3jVar2 = uuiVar.a;
                int i6 = uuiVar.b;
                int i7 = uuiVar.c;
                boolean z4 = uuiVar.f;
                boolean z5 = uuiVar.g;
                int i8 = uuiVar.d;
                Integer num2 = uuiVar.h;
                stcVar = uuiVar.e;
                z3 = true;
                h3jVar = h3jVar2;
                i = i6;
                i2 = i7;
                z = z4;
                z2 = z5;
                i3 = i8;
                num = num2;
            } else {
                h3j h3jVar3 = new h3j(0, 0, 0, 0, 0, 0, 127, 0);
                stcVar = new stc();
                num = null;
                z = true;
                z2 = true;
                z3 = false;
                i = 0;
                i2 = 0;
                i3 = 0;
                h3jVar = h3jVar3;
            }
        } while (!n5gVar.i(value, fta.a(ftaVar, false, false, false, false, false, false, false, false, false, null, h3jVar, z3, null, null, null, null, false, null, null, num, null, false, null, null, null, null, null, i, i2, i3, false, stcVar, null, null, null, null, false, false, false, null, false, null, null, null, null, z, z2, false, null, null, 1207432189, 237567)));
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object p(la3 la3Var) {
        xta xtaVar;
        n5g n5gVar;
        Object value;
        zwh zwhVar;
        Object zeVar;
        String str;
        bzh bzhVar;
        yyh yyhVar;
        yyh yyhVar2;
        bzh bzhVar2;
        String str2;
        String strA;
        if (la3Var instanceof xta) {
            xtaVar = (xta) la3Var;
            int i = xtaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                xtaVar.x = i - Integer.MIN_VALUE;
            } else {
                xtaVar = new xta(this, la3Var);
            }
        } else {
            xtaVar = new xta(this, la3Var);
        }
        Object objA = xtaVar.v;
        int i2 = xtaVar.x;
        Object obj = null;
        if (i2 == 0) {
            d26.N(objA);
            xtaVar.x = 1;
            objA = this.c.f().a(this.n, xtaVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objA);
        }
        b7j b7jVar = (b7j) objA;
        if (b7jVar != null) {
            hai haiVar = b7jVar.g;
            gu3 gu3Var = gu3.a;
            Long lK = gu3.K(b7jVar.b);
            long jLongValue = lK != null ? lK.longValue() : gu3.A();
            Long lK2 = gu3.K(b7jVar.a);
            long jLongValue2 = lK2 != null ? lK2.longValue() : 3600000 + jLongValue;
            boolean zJ = b7jVar.j();
            y62 y62Var = y62.t;
            if (zJ) {
                l1i l1iVar = b7jVar.e;
                if (l1iVar != null) {
                    bzh bzhVar3 = l1iVar.u;
                    yyh yyhVar3 = l1iVar.c;
                    wv0 wv0Var = wv0.u;
                    String strValueOf = String.valueOf(yyhVar3.a);
                    String str3 = l1iVar.a;
                    if (bzhVar3 != null) {
                        String strB = bzhVar3.b();
                        strA = bzhVar3.a();
                        str2 = strB;
                    } else {
                        str2 = null;
                        strA = null;
                    }
                    zeVar = new ze(wv0Var, strValueOf, "movie", str3, str2, strA, jLongValue, jLongValue2, l1iVar.f, null, null, null, yyhVar3.d, y62Var, null, b7jVar.c, 19968);
                    obj = zeVar;
                }
            } else if (b7jVar.i() && (zwhVar = b7jVar.f) != null) {
                int i3 = zwhVar.b;
                int i4 = zwhVar.a;
                wv0 wv0Var2 = wv0.u;
                String strValueOf2 = String.valueOf(zwhVar.f.a);
                String strX = zwhVar.d;
                if (strX == null) {
                    strX = lt4.x(i4, i3);
                }
                String str4 = strX;
                String strB2 = (haiVar == null || (bzhVar2 = haiVar.u) == null) ? null : bzhVar2.b();
                bzh bzhVar4 = zwhVar.r;
                if (bzhVar4 != null && (strA = bzhVar4.d()) != null) {
                    str = strA;
                } else if (haiVar == null || (bzhVar = haiVar.u) == null) {
                    str = null;
                } else {
                    String strA2 = bzhVar.a();
                    str = strA2;
                }
                Integer num = zwhVar.h;
                String strValueOf3 = (haiVar == null || (yyhVar2 = haiVar.c) == null) ? null : String.valueOf(yyhVar2.a);
                Integer numValueOf = Integer.valueOf(i4);
                Integer numValueOf2 = Integer.valueOf(i3);
                if (haiVar != null && (yyhVar = haiVar.c) != null) {
                    obj = yyhVar.d;
                }
                zeVar = new ze(wv0Var2, strValueOf2, "episode", str4, strB2, str, jLongValue, jLongValue2, num, strValueOf3, numValueOf, numValueOf2, obj, y62Var, null, b7jVar.c, 16384);
                obj = zeVar;
            }
        }
        ze zeVar2 = obj;
        do {
            n5gVar = this.q;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, fta.a((fta) value, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, zeVar2, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -1, 262139)));
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object q(la3 la3Var) {
        yta ytaVar;
        n5g n5gVar;
        Object value;
        fta ftaVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        if (la3Var instanceof yta) {
            ytaVar = (yta) la3Var;
            int i = ytaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ytaVar.x = i - Integer.MIN_VALUE;
            } else {
                ytaVar = new yta(this, la3Var);
            }
        } else {
            ytaVar = new yta(this, la3Var);
        }
        Object objN = ytaVar.v;
        int i2 = ytaVar.x;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objN);
            gt5 c7aVar = new c7a((byte) 27);
            gt5 staVar = new sta(this, ja3Var, (byte) 3);
            ytaVar.x = 1;
            objN = n(ce6.q, c7aVar, staVar, ytaVar);
            if (objN != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objN);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objN);
        i3j i3jVar = (i3j) objN;
        if (i3jVar != null) {
            do {
                n5gVar = this.q;
                value = n5gVar.getValue();
                ftaVar = (fta) value;
                List<b4j> listQ1 = ql2.q1(i3jVar.a, 6);
                arrayList = new ArrayList(rl2.t0(listQ1, 10));
                for (b4j b4jVar : listQ1) {
                    arrayList.add(new k3b(b4jVar.a, b4jVar.c));
                }
                List<r3j> listQ2 = ql2.q1(i3jVar.b, 6);
                arrayList2 = new ArrayList(rl2.t0(listQ2, 10));
                for (r3j r3jVar : listQ2) {
                    arrayList2.add(new k3b(r3jVar.a, r3jVar.d));
                }
            } while (!n5gVar.i(value, fta.a(ftaVar, false, false, false, false, false, false, false, false, false, null, null, false, dbb.Y(ql2.f1(arrayList, arrayList2)), null, null, null, false, null, null, null, null, false, null, null, null, ftaVar.z.isEmpty() ? i3jVar.c : ftaVar.z, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -33558537, 262143)));
            ytaVar.x = 2;
            if (e(ytaVar) == obj) {
                return obj;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object r(la3 la3Var) {
        zta ztaVar;
        n5g n5gVar;
        Object value;
        fta ftaVar;
        if (la3Var instanceof zta) {
            ztaVar = (zta) la3Var;
            int i = ztaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ztaVar.x = i - Integer.MIN_VALUE;
            } else {
                ztaVar = new zta(this, la3Var);
            }
        } else {
            ztaVar = new zta(this, la3Var);
        }
        Object objN = ztaVar.v;
        int i2 = ztaVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objN);
            gt5 c7aVar = new c7a((byte) 24);
            gt5 staVar = new sta(this, ja3Var, (byte) 4);
            ztaVar.x = 1;
            objN = n(ce6.t, c7aVar, staVar, ztaVar);
            Object obj = jc3.q;
            if (objN == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objN);
        }
        y7j y7jVar = (y7j) objN;
        if (y7jVar != null) {
            do {
                n5gVar = this.q;
                value = n5gVar.getValue();
                ftaVar = (fta) value;
            } while (!n5gVar.i(value, fta.a(ftaVar, false, false, false, false, false, false, false, false, false, null, null, false, null, y7jVar.a, null, null, false, null, null, null, null, false, null, null, null, ftaVar.z.isEmpty() ? y7jVar.b : ftaVar.z, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -33562629, 262143)));
        }
        return woi.a;
    }

    public final void s(qsa qsaVar) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        fta ftaVar;
        Object value5;
        Object value6;
        ja3 ja3Var = null;
        if (qsaVar.equals(ksa.a)) {
            i53.A(e9e.r(this), null, null, new nq6(this, ja3Var, (byte) 23), 3);
            return;
        }
        boolean zEquals = qsaVar.equals(lsa.a);
        n5g n5gVar = this.q;
        if (zEquals) {
            do {
                value6 = n5gVar.getValue();
            } while (!n5gVar.i(value6, fta.a((fta) value6, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, true, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -196609, 262143)));
            i53.A(e9e.r(this), null, null, new kta(this, ja3Var, (byte) 16), 3);
            return;
        }
        boolean zEquals2 = qsaVar.equals(jsa.a);
        wv0 wv0Var = this.b;
        Map map = this.d;
        if (zEquals2) {
            y0g y0gVar = (y0g) map.get(wv0Var);
            if (y0gVar != null) {
                i53.A(e9e.r(this), null, null, new jta(y0gVar, this, ja3Var, (byte) 1), 3);
                return;
            }
            return;
        }
        if (qsaVar.equals(psa.a)) {
            y0g y0gVar2 = (y0g) map.get(wv0Var);
            if (y0gVar2 != null) {
                i53.A(e9e.r(this), null, null, new jta(y0gVar2, this, ja3Var, (byte) 2), 3);
                return;
            }
            return;
        }
        if (qsaVar.equals(hsa.a)) {
            do {
                value5 = n5gVar.getValue();
            } while (!n5gVar.i(value5, fta.a((fta) value5, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -1, 131071)));
            return;
        }
        if (qsaVar instanceof msa) {
            ce6 ce6Var = ((msa) qsaVar).a;
            do {
                value4 = n5gVar.getValue();
                ftaVar = (fta) value4;
            } while (!n5gVar.i(value4, fta.a(ftaVar, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, ftaVar.S.l(ce6Var), false, false, false, null, null, -1, 258047)));
            i53.A(e9e.r(this), null, null, new cr((byte) 25, ja3Var, ce6Var, this), 3);
            return;
        }
        if (qsaVar instanceof nsa) {
            int i = ((nsa) qsaVar).a;
            Integer num = (Integer) ((fta) n5gVar.getValue()).F.b.get(Integer.valueOf(i));
            int iIntValue = num != null ? num.intValue() : 0;
            p4g p4gVar = this.s;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            do {
                value3 = n5gVar.getValue();
            } while (!n5gVar.i(value3, fta.a((fta) value3, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, new ltc(i, iIntValue, 0, 0, 0, 0, 188), Integer.valueOf(i), null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -1, 262140)));
            this.s = i53.A(e9e.r(this), null, null, new k44((Object) this, i, iIntValue, ja3Var, (byte) 4), 3);
            return;
        }
        if (qsaVar.equals(isa.a)) {
            p4g p4gVar2 = this.s;
            if (p4gVar2 != null) {
                p4gVar2.l(null);
            }
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, fta.a((fta) value2, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -1, 262140)));
            return;
        }
        if (qsaVar.equals(fsa.a)) {
            if (xcg.X0(this.n)) {
                return;
            }
            i53.A(e9e.r(this), null, null, new cr(this, ja3Var, (byte) 24), 3);
        } else if (qsaVar.equals(osa.a)) {
            i53.A(e9e.r(this), null, null, new k62(this, ja3Var, (byte) 9), 3);
        } else if (!qsaVar.equals(gsa.a)) {
            qp3.c();
        } else {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, fta.a((fta) value, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -1, 262015)));
        }
    }

    public final List t() {
        String str = this.n;
        if (xcg.X0(str)) {
            str = null;
        }
        sui suiVar = ((fta) this.q.getValue()).j;
        return ze0.M0(new String[]{str, suiVar != null ? suiVar.a : null});
    }
}
