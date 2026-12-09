package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class pzj implements dpe {
    public final erj a;
    public final ef8 b;

    public pzj(erj erjVar) {
        erjVar.getClass();
        this.a = erjVar;
        this.b = new ef8("WetrakrSharedLists");
    }

    public static o6k d(ArrayList arrayList) {
        return new o6k(e(arrayList, wh9.t), e(arrayList, wh9.u), e(arrayList, wh9.v), e(arrayList, wh9.w), e(arrayList, wh9.z), (Boolean) null, 32);
    }

    public static final ArrayList e(ArrayList arrayList, wh9 wh9Var) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((pz7) obj).b == wh9Var) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            Long lJ0 = edg.J0(((pz7) obj2).a);
            if (lJ0 != null) {
                arrayList3.add(lJ0);
            }
        }
        List listY1 = ql2.y1(ql2.C1(arrayList3));
        ArrayList arrayList4 = new ArrayList(rl2.t0(listY1, 10));
        Iterator it = listY1.iterator();
        while (it.hasNext()) {
            arrayList4.add(new v6k(Long.valueOf(((Number) it.next()).longValue()), null, null, null, null, null, null, 254));
        }
        if (arrayList4.isEmpty()) {
            return null;
        }
        return arrayList4;
    }

    public static int f(z6k z6kVar) {
        if (z6kVar == null) {
            return 0;
        }
        int size = rqh.J(z6kVar.a).size();
        List listJ = rqh.J(z6kVar.b);
        Set set = wnj.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : listJ) {
            if (!wnj.b((s6k) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList.size() + size;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.dpe
    public final Object a(uoe uoeVar, List list, ja3 ja3Var) {
        ozj ozjVar;
        if (ja3Var instanceof ozj) {
            ozjVar = (ozj) ja3Var;
            int i = ozjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ozjVar.x = i - Integer.MIN_VALUE;
            } else {
                ozjVar = new ozj(this, (la3) ja3Var);
            }
        } else {
            ozjVar = new ozj(this, (la3) ja3Var);
        }
        ozj ozjVar2 = ozjVar;
        Object objE = ozjVar2.v;
        int i2 = ozjVar2.x;
        try {
            if (i2 == 0) {
                d26.N(objE);
                Long lJ0 = edg.J0(uoeVar.a);
                if (lJ0 == null) {
                    return new acd(new IllegalArgumentException("Not a WeTrakr list id"));
                }
                long jLongValue = lJ0.longValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    pz7 pz7Var = (pz7) obj;
                    if (edg.J0(pz7Var.a) != null) {
                        Set set = wnj.a;
                        if (wnj.c(pz7Var.b)) {
                            arrayList.add(obj);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    erj erjVar = this.a;
                    o6k o6kVarD = d(arrayList);
                    String strX = wj7.X(edg.v0("shared-list|" + bn1.Y()));
                    ozjVar2.x = 1;
                    erjVar.getClass();
                    bm2 bm2Var = erjVar.a;
                    objE = bm2Var.e(qo6.c, "sync/lists/" + jLongValue + "/items/remove", new crj(strX, o6kVarD, (byte) 0), new drj(bm2Var, (byte) 6), ozjVar2);
                    jc3 jc3Var = jc3.q;
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                }
                return woi.a;
            }
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objE);
            pbd pbdVar = (pbd) objE;
            uij uijVarB = pbdVar.a() ? null : wij.b(pbdVar);
            if (uijVarB != null) {
                return uijVarB.b() == 403 ? new acd(new voe()) : new acd(new o71(uijVarB.b()));
            }
            return woi.a;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new acd(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // defpackage.dpe
    public final Serializable b(la3 la3Var) {
        nzj nzjVar;
        if (la3Var instanceof nzj) {
            nzjVar = (nzj) la3Var;
            int i = nzjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                nzjVar.x = i - Integer.MIN_VALUE;
            } else {
                nzjVar = new nzj(this, la3Var);
            }
        } else {
            nzjVar = new nzj(this, la3Var);
        }
        Object objE = nzjVar.v;
        int i2 = nzjVar.x;
        try {
            if (i2 == 0) {
                d26.N(objE);
                erj erjVar = this.a;
                nzjVar.x = 1;
                objE = erjVar.e(nzjVar);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            Object obj = pbdVar.d;
            int i3 = pbdVar.a;
            List list = (List) obj;
            if (!pbdVar.a() || list == null) {
                this.b.b("Lists index failed: " + i3);
                return new acd(new o71(i3));
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                uoe uoeVarB = c2i.B((kmj) it.next());
                if (uoeVarB != null) {
                    arrayList.add(uoeVarB);
                }
            }
            return arrayList;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new acd(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.dpe
    public final Object c(uoe uoeVar, List list, ja3 ja3Var) {
        mzj mzjVar;
        ArrayList arrayList;
        int size;
        Integer numA;
        if (ja3Var instanceof mzj) {
            mzjVar = (mzj) ja3Var;
            int i = mzjVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                mzjVar.z = i - Integer.MIN_VALUE;
            } else {
                mzjVar = new mzj(this, (la3) ja3Var);
            }
        } else {
            mzjVar = new mzj(this, (la3) ja3Var);
        }
        mzj mzjVar2 = mzjVar;
        Object objE = mzjVar2.x;
        int i2 = mzjVar2.z;
        byte b = 0;
        try {
            if (i2 == 0) {
                d26.N(objE);
                Long lJ0 = edg.J0(uoeVar.a);
                if (lJ0 == null) {
                    return new acd(new IllegalArgumentException("Not a WeTrakr list id"));
                }
                long jLongValue = lJ0.longValue();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    pz7 pz7Var = (pz7) obj;
                    if (edg.J0(pz7Var.a) != null) {
                        Set set = wnj.a;
                        if (wnj.c(pz7Var.b)) {
                            arrayList2.add(obj);
                        }
                    }
                }
                if (arrayList2.isEmpty()) {
                    return new doe(0, 0, list.size());
                }
                erj erjVar = this.a;
                o6k o6kVarD = d(arrayList2);
                String strX = wj7.X(edg.v0("shared-list|" + bn1.Y()));
                mzjVar2.v = list;
                mzjVar2.w = arrayList2;
                mzjVar2.z = 1;
                erjVar.getClass();
                bm2 bm2Var = erjVar.a;
                objE = bm2Var.e(qo6.c, "sync/lists/" + jLongValue + "/items", new crj(strX, o6kVarD, b), new drj(bm2Var, (byte) 6), mzjVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
                arrayList = arrayList2;
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                arrayList = mzjVar2.w;
                list = mzjVar2.v;
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            uij uijVarB = pbdVar.a() ? null : wij.b(pbdVar);
            if (uijVarB != null) {
                if (uijVarB instanceof pij) {
                    return new doe(0, list.size(), 0);
                }
                return uijVarB.b() == 403 ? new acd(new voe()) : new acd(new o71(uijVarB.b()));
            }
            z6k z6kVar = (z6k) pbdVar.d;
            int iF = f(z6kVar);
            if (z6kVar == null || (numA = z6kVar.a()) == null) {
                size = arrayList.size() - iF;
                if (size < 0) {
                    size = 0;
                }
            } else {
                size = numA.intValue();
            }
            return new doe(size, 0, (list.size() - arrayList.size()) + iF);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new acd(e2);
        }
    }
}
