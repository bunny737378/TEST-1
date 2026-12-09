package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m45 {
    public final tgd a;
    public final hi2 c = new hi2((byte) 3);
    public final ts0 b = new ts0(this, (byte) 7);

    public m45(tgd tgdVar) {
        this.a = tgdVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object k(m45 m45Var, ArrayList arrayList, la3 la3Var) {
        e45 e45Var;
        m45 m45Var2;
        Iterator it;
        Object obj;
        jc3 jc3Var;
        if (la3Var instanceof e45) {
            e45Var = (e45) la3Var;
            int i = e45Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                e45Var.z = i - Integer.MIN_VALUE;
            } else {
                e45Var = new e45(m45Var, la3Var);
            }
        } else {
            e45Var = new e45(m45Var, la3Var);
        }
        Object obj2 = e45Var.x;
        int i2 = e45Var.z;
        if (i2 == 0) {
            d26.N(obj2);
            m45Var2 = m45Var;
            it = arrayList.iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = e45Var.w;
            m45 m45Var3 = e45Var.v;
            d26.N(obj2);
            m45Var2 = m45Var3;
        }
        do {
            boolean zHasNext = it.hasNext();
            obj = woi.a;
            if (!zHasNext) {
                return obj;
            }
            iji ijiVar = (iji) it.next();
            String str = (String) ijiVar.q;
            wh9 wh9Var = (wh9) ijiVar.t;
            int iIntValue = ((Number) ijiVar.u).intValue();
            e45Var.v = m45Var2;
            e45Var.w = it;
            e45Var.z = 1;
            Object objM0 = leg.M0(e45Var, new k45(iIntValue, str, (Object) m45Var2, wh9Var, (ja3) null, (byte) 0), m45Var2.a, false, true);
            jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                obj = objM0;
            }
        } while (obj != jc3Var);
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static Object l(m45 m45Var, n45 n45Var, la3 la3Var) {
        f45 f45Var;
        m45 m45Var2 = m45Var;
        n45 n45Var2 = n45Var;
        if (la3Var instanceof f45) {
            f45Var = (f45) la3Var;
            int i = f45Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                f45Var.z = i - Integer.MIN_VALUE;
            } else {
                f45Var = new f45(m45Var2, la3Var);
            }
        } else {
            f45Var = new f45(m45Var2, la3Var);
        }
        Object obj = f45Var.x;
        int i2 = f45Var.z;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            f45Var.v = m45Var2;
            f45Var.w = n45Var2;
            f45Var.z = 1;
            if (m45Var2.d(n45Var2, f45Var) != jc3Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n45 n45Var3 = f45Var.w;
        m45 m45Var3 = f45Var.v;
        d26.N(obj);
        n45Var2 = n45Var3;
        m45Var2 = m45Var3;
        String strA = n45Var2.a();
        wh9 wh9VarB = n45Var2.b();
        String strD = n45Var2.d();
        String strE = n45Var2.e();
        int iF = n45Var2.f();
        Long lC = n45Var2.c();
        f45Var.v = null;
        f45Var.w = null;
        f45Var.z = 2;
        Object objM0 = leg.M0(f45Var, new j45(strD, strE, iF, lC, strA, m45Var2, wh9VarB, (ja3) null), m45Var2.a, false, true);
        if (objM0 != jc3Var) {
            objM0 = woiVar;
        }
        return objM0 == jc3Var ? jc3Var : woiVar;
    }

    public final Object a(String str, wh9 wh9Var, ojg ojgVar) {
        Object objM0 = leg.M0(ojgVar, new g45(str, this, wh9Var, null, (byte) 0), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object b(List list, wh9 wh9Var, la3 la3Var) {
        StringBuilder sbH = q8k.h("DELETE FROM favourite_items WHERE backend_id IN (");
        int size = list.size();
        qgl.h(size, sbH);
        sbH.append(") AND item_media_type = ");
        sbH.append("?");
        Object objM0 = leg.M0(la3Var, new h45(sbH.toString(), list, size, this, wh9Var, null, (byte) 0), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object c(wh9 wh9Var, la3 la3Var) {
        return leg.M0(la3Var, new iw1((byte) 5, (ja3) null, (Object) this, (Object) wh9Var), this.a, true, false);
    }

    public final Object d(n45 n45Var, la3 la3Var) {
        return leg.M0(la3Var, new xg3((byte) 9, null, this, n45Var), this.a, false, true);
    }

    public final Object e(ArrayList arrayList, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new xg3((byte) 10, null, this, arrayList), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object f(List list, wh9 wh9Var, la3 la3Var) {
        StringBuilder sbH = q8k.h("UPDATE favourite_items SET remote_confirmed = 1 WHERE backend_id IN (");
        int size = list.size();
        qgl.h(size, sbH);
        sbH.append(") AND item_media_type = ");
        sbH.append("?");
        Object objM0 = leg.M0(la3Var, new h45(sbH.toString(), list, size, this, wh9Var, null, (byte) 1), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final c83 g(wh9 wh9Var) {
        dc1 dc1Var = new dc1((byte) 5, (ja3) null, (Object) this, (Object) wh9Var);
        return jn4.D(this.a, new String[]{"favourite_items"}, dc1Var);
    }

    public final c83 h(wh9 wh9Var, String str) {
        str.getClass();
        g45 g45Var = new g45(str, this, wh9Var, null, (byte) 1);
        return jn4.D(this.a, new String[]{"favourite_items"}, g45Var);
    }

    public final Object i(List list, i6i i6iVar) {
        StringBuilder sbH = q8k.h("\n        UPDATE favourite_items SET remote_confirmed = 0\n        WHERE backend_id IN (");
        qgl.h(list.size(), sbH);
        sbH.append(")");
        sbH.append("\n");
        sbH.append("        AND item_media_type = 'MOVIE'");
        Object objM0 = leg.M0(i6iVar, new nw1(cg5.r(sbH, "\n", "        AND NOT EXISTS (SELECT 1 FROM movies m WHERE m.backend_id = favourite_items.backend_id)", "\n", "        "), list, null, (byte) 10), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object j(List list, i6i i6iVar) {
        StringBuilder sbH = q8k.h("\n        UPDATE favourite_items SET remote_confirmed = 0\n        WHERE backend_id IN (");
        qgl.h(list.size(), sbH);
        sbH.append(")");
        sbH.append("\n");
        sbH.append("        AND item_media_type = 'SHOW'");
        Object objM0 = leg.M0(i6iVar, new nw1(cg5.r(sbH, "\n", "        AND NOT EXISTS (SELECT 1 FROM shows s WHERE s.backend_id = favourite_items.backend_id)", "\n", "        "), list, null, (byte) 11), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }
}
