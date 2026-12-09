package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class l99 {
    public static final ArrayList b;
    public final mmg a;

    static {
        ws4 ws4Var = ip8.y;
        ArrayList arrayListU = tb2.u(ws4Var);
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            vl2.x0(arrayListU, ((ip8) g2Var.next()).q);
        }
        b = arrayListU;
    }

    public l99(mmg mmgVar) {
        mmgVar.getClass();
        this.a = mmgVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        f99 f99Var;
        if (la3Var instanceof f99) {
            f99Var = (f99) la3Var;
            int i = f99Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                f99Var.x = i - Integer.MIN_VALUE;
            } else {
                f99Var = new f99(this, la3Var);
            }
        } else {
            f99Var = new f99(this, la3Var);
        }
        Object objB = f99Var.v;
        int i2 = f99Var.x;
        if (i2 == 0) {
            d26.N(objB);
            f99Var.x = 1;
            objB = this.a.b(skg.b0, f99Var);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
        }
        nmg nmgVar = (nmg) objB;
        if (nmgVar != null) {
            return nmgVar.b;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(la3 la3Var) {
        g99 g99Var;
        Iterator it;
        if (la3Var instanceof g99) {
            g99Var = (g99) la3Var;
            int i = g99Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                g99Var.y = i - Integer.MIN_VALUE;
            } else {
                g99Var = new g99(this, la3Var);
            }
        } else {
            g99Var = new g99(this, la3Var);
        }
        Object obj = g99Var.w;
        int i2 = g99Var.y;
        if (i2 == 0) {
            d26.N(obj);
            it = ql2.g1(ql2.g1(ql2.g1(ql2.g1(ql2.g1(b, skg.a0), skg.b0), skg.Z), skg.c0), skg.d0).iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = g99Var.v;
            d26.N(obj);
        }
        while (it.hasNext()) {
            skg skgVar = (skg) it.next();
            g99Var.v = it;
            g99Var.y = 1;
            Object objA = this.a.a(skgVar, g99Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    public final Object c(ku8 ku8Var, Set set, la3 la3Var) {
        boolean zIsEmpty = set.isEmpty();
        woi woiVar = woi.a;
        if (!zIsEmpty) {
            gu3 gu3Var = gu3.a;
            long jA = gu3.A();
            ArrayList arrayList = new ArrayList();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                vl2.x0(arrayList, ((ip8) it.next()).q);
            }
            ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                skg skgVar = (skg) obj;
                arrayList2.add(new nmg(skgVar, gk7.O(ku8Var, skgVar), new Long(jA)));
            }
            mmg mmgVar = this.a;
            Object objM0 = leg.M0(la3Var, new rzd((byte) 28, (ja3) null, (Object) mmgVar, (Object) arrayList2), mmgVar.a, false, true);
            jc3 jc3Var = jc3.q;
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 == jc3Var) {
                return objM0;
            }
        }
        return woiVar;
    }

    public final Object d(ku8 ku8Var, String str, rp8 rp8Var) {
        if (str != null || (str = ku8Var.c()) != null) {
            gu3 gu3Var = gu3.a;
            Object objC = this.a.c(new nmg(skg.a0, str, new Long(gu3.A())), rp8Var);
            if (objC == jc3.q) {
                return objC;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(la3 la3Var) {
        h99 h99Var;
        if (la3Var instanceof h99) {
            h99Var = (h99) la3Var;
            int i = h99Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                h99Var.x = i - Integer.MIN_VALUE;
            } else {
                h99Var = new h99(this, la3Var);
            }
        } else {
            h99Var = new h99(this, la3Var);
        }
        Object objB = h99Var.v;
        int i2 = h99Var.x;
        if (i2 == 0) {
            d26.N(objB);
            h99Var.x = 1;
            objB = this.a.b(skg.Z, h99Var);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
        }
        nmg nmgVar = (nmg) objB;
        if (nmgVar != null) {
            return nmgVar.b;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object f(la3 la3Var) {
        i99 i99Var;
        if (la3Var instanceof i99) {
            i99Var = (i99) la3Var;
            int i = i99Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                i99Var.x = i - Integer.MIN_VALUE;
            } else {
                i99Var = new i99(this, la3Var);
            }
        } else {
            i99Var = new i99(this, la3Var);
        }
        Object objM0 = i99Var.v;
        int i2 = i99Var.x;
        int i3 = 0;
        Object[] objArr = 0;
        if (i2 == 0) {
            d26.N(objM0);
            i99Var.x = 1;
            mmg mmgVar = this.a;
            objM0 = leg.M0(i99Var, new vi(mmgVar, objArr == true ? 1 : 0, (byte) 20), mmgVar.a, true, false);
            jc3 jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objM0);
        }
        Iterable iterable = (Iterable) objM0;
        int iQ = kk8.Q(rl2.t0(iterable, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Object obj : iterable) {
            linkedHashMap.put(((nmg) obj).a, obj);
        }
        ArrayList arrayList = b;
        skg skgVar = skg.a0;
        ArrayList arrayListG1 = ql2.g1(arrayList, skgVar);
        int iQ2 = kk8.Q(rl2.t0(arrayListG1, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ2 >= 16 ? iQ2 : 16);
        int size = arrayListG1.size();
        while (i3 < size) {
            Object obj2 = arrayListG1.get(i3);
            i3++;
            nmg nmgVar = (nmg) linkedHashMap.get((skg) obj2);
            linkedHashMap2.put(obj2, nmgVar != null ? nmgVar.b : null);
        }
        nmg nmgVar2 = (nmg) linkedHashMap.get(skgVar);
        return new e99(nmgVar2 != null ? nmgVar2.b : null, linkedHashMap2);
    }

    public final Object g(String str, la3 la3Var) {
        gu3 gu3Var = gu3.a;
        Object objC = this.a.c(new nmg(skg.Z, str, new Long(gu3.A())), la3Var);
        return objC == jc3.q ? objC : woi.a;
    }

    public final Object h(j69 j69Var) {
        gu3 gu3Var = gu3.a;
        Object objC = this.a.c(new nmg(skg.d0, null, new Long(gu3.A())), j69Var);
        return objC == jc3.q ? objC : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(la3 la3Var) {
        j99 j99Var;
        if (la3Var instanceof j99) {
            j99Var = (j99) la3Var;
            int i = j99Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                j99Var.x = i - Integer.MIN_VALUE;
            } else {
                j99Var = new j99(this, la3Var);
            }
        } else {
            j99Var = new j99(this, la3Var);
        }
        Object objB = j99Var.v;
        int i2 = j99Var.x;
        if (i2 == 0) {
            d26.N(objB);
            j99Var.x = 1;
            objB = this.a.b(skg.d0, j99Var);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
        }
        nmg nmgVar = (nmg) objB;
        if (nmgVar != null) {
            return nmgVar.c;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(la3 la3Var) {
        k99 k99Var;
        if (la3Var instanceof k99) {
            k99Var = (k99) la3Var;
            int i = k99Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                k99Var.x = i - Integer.MIN_VALUE;
            } else {
                k99Var = new k99(this, la3Var);
            }
        } else {
            k99Var = new k99(this, la3Var);
        }
        Object objB = k99Var.v;
        int i2 = k99Var.x;
        if (i2 == 0) {
            d26.N(objB);
            k99Var.x = 1;
            objB = this.a.b(skg.c0, k99Var);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
        }
        nmg nmgVar = (nmg) objB;
        if (nmgVar != null) {
            return nmgVar.c;
        }
        return null;
    }
}
