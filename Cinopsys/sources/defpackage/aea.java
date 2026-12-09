package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class aea {
    public final tgd a;
    public final hi2 c = new hi2((byte) 3);
    public final ts0 b = new ts0(this, (byte) 24);
    public final ts0 d = new ts0(this, (byte) 25);
    public final jk2 e = new jk2(4);

    public aea(tgd tgdVar) {
        this.a = tgdVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object d(aea aeaVar, List list, la3 la3Var) {
        rda rdaVar;
        aea aeaVar2;
        Iterator it;
        Object obj;
        jc3 jc3Var;
        if (la3Var instanceof rda) {
            rdaVar = (rda) la3Var;
            int i = rdaVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                rdaVar.z = i - Integer.MIN_VALUE;
            } else {
                rdaVar = new rda(aeaVar, la3Var);
            }
        } else {
            rdaVar = new rda(aeaVar, la3Var);
        }
        Object obj2 = rdaVar.x;
        int i2 = rdaVar.z;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj2);
            Iterator it2 = ql2.D0(list, 999).iterator();
            aeaVar2 = aeaVar;
            it = it2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = rdaVar.w;
            aeaVar2 = rdaVar.v;
            d26.N(obj2);
        }
        do {
            boolean zHasNext = it.hasNext();
            obj = woi.a;
            if (!zHasNext) {
                return obj;
            }
            List list2 = (List) it.next();
            rdaVar.v = aeaVar2;
            rdaVar.w = it;
            rdaVar.z = 1;
            aeaVar2.getClass();
            StringBuilder sb = new StringBuilder();
            sb.append("DELETE FROM notes WHERE id IN (");
            String strQ = lra.q(")", sb, list2);
            Object objM0 = leg.M0(rdaVar, new nw1(strQ, list2, ja3Var, (byte) 25), aeaVar2.a, false, true);
            jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                obj = objM0;
            }
        } while (obj != jc3Var);
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[LOOP:0: B:25:0x0092->B:35:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
    
        if (r10 != r5) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object e(defpackage.aea r8, java.util.List r9, defpackage.la3 r10) {
        /*
            boolean r0 = r10 instanceof defpackage.sda
            if (r0 == 0) goto L13
            r0 = r10
            sda r0 = (defpackage.sda) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            sda r0 = new sda
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.y
            int r1 = r0.A
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L40
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2f
            java.util.Iterator r8 = r0.x
            aea r9 = r0.v
            defpackage.d26.N(r10)
            goto L92
        L2f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r4
        L35:
            java.util.HashSet r8 = r0.w
            aea r9 = r0.v
            defpackage.d26.N(r10)
            r7 = r9
            r9 = r8
            r8 = r7
            goto L5b
        L40:
            defpackage.d26.N(r10)
            java.util.HashSet r9 = defpackage.ql2.w1(r9)
            r0.v = r8
            r0.w = r9
            r0.A = r3
            tgd r10 = r8.a
            fv9 r1 = new fv9
            r1.<init>(r4, r3)
            r6 = 0
            java.lang.Object r10 = defpackage.leg.M0(r0, r1, r10, r3, r6)
            if (r10 == r5) goto Lac
        L5b:
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r10 = r10.iterator()
        L66:
            boolean r3 = r10.hasNext()
            if (r3 == 0) goto L7d
            java.lang.Object r3 = r10.next()
            r6 = r3
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = r9.contains(r6)
            if (r6 != 0) goto L66
            r1.add(r3)
            goto L66
        L7d:
            java.util.Set r9 = defpackage.ql2.C1(r1)
            java.util.List r9 = defpackage.ql2.y1(r9)
            r10 = 999(0x3e7, float:1.4E-42)
            java.util.ArrayList r9 = defpackage.ql2.D0(r9, r10)
            java.util.Iterator r9 = r9.iterator()
            r7 = r9
            r9 = r8
            r8 = r7
        L92:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto Lad
            java.lang.Object r10 = r8.next()
            java.util.List r10 = (java.util.List) r10
            r0.v = r9
            r0.w = r4
            r0.x = r8
            r0.A = r2
            java.lang.Object r10 = r9.b(r10, r0)
            if (r10 != r5) goto L92
        Lac:
            return r5
        Lad:
            woi r8 = defpackage.woi.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aea.e(aea, java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object j(aea aeaVar, ArrayList arrayList, la3 la3Var) {
        tda tdaVar;
        aea aeaVar2;
        Iterator it;
        Object obj;
        jc3 jc3Var;
        if (la3Var instanceof tda) {
            tdaVar = (tda) la3Var;
            int i = tdaVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                tdaVar.z = i - Integer.MIN_VALUE;
            } else {
                tdaVar = new tda(aeaVar, la3Var);
            }
        } else {
            tdaVar = new tda(aeaVar, la3Var);
        }
        Object obj2 = tdaVar.x;
        int i2 = tdaVar.z;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj2);
            Iterator it2 = ql2.D0(arrayList, 999).iterator();
            aeaVar2 = aeaVar;
            it = it2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = tdaVar.w;
            aeaVar2 = tdaVar.v;
            d26.N(obj2);
        }
        do {
            boolean zHasNext = it.hasNext();
            obj = woi.a;
            if (!zHasNext) {
                return obj;
            }
            List list = (List) it.next();
            tdaVar.v = aeaVar2;
            tdaVar.w = it;
            tdaVar.z = 1;
            aeaVar2.getClass();
            StringBuilder sb = new StringBuilder();
            sb.append("UPDATE notes SET season_number = -id, episode_number = -id WHERE id IN (");
            String strQ = lra.q(")", sb, list);
            Object objM0 = leg.M0(tdaVar, new nw1(strQ, list, ja3Var, (byte) 26), aeaVar2.a, false, true);
            jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                obj = objM0;
            }
        } while (obj != jc3Var);
        return jc3Var;
    }

    public final Object a(la3 la3Var, wh9 wh9Var, String str) {
        Object objM0 = leg.M0(la3Var, new uda(this, wh9Var, str, null, (byte) 0), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object b(List list, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new nw1(lra.q(")", q8k.h("DELETE FROM notes WHERE backend_note_id IN ("), list), list, null, (byte) 24), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object c(List list, g1f g1fVar) {
        Object objL0 = leg.L0(g1fVar, new vda(this, list, null, (byte) 0), this.a);
        return objL0 == jc3.q ? objL0 : woi.a;
    }

    public final Object f(la3 la3Var) {
        return leg.M0(la3Var, new yda(this, null, (byte) 0), this.a, true, false);
    }

    public final Object g(String str, g1f g1fVar) {
        return leg.M0(g1fVar, new iw1((byte) 21, (ja3) null, (Object) str, (Object) this), this.a, true, false);
    }

    public final Object h(la3 la3Var, wh9 wh9Var, String str) {
        return leg.M0(la3Var, new uda(this, wh9Var, str, null, (byte) 1), this.a, true, false);
    }

    public final Object i(ArrayList arrayList, g1f g1fVar) {
        Object objL0 = leg.L0(g1fVar, new c8((byte) 16, null, this, arrayList), this.a);
        return objL0 == jc3.q ? objL0 : woi.a;
    }

    public final c83 k(wh9 wh9Var) {
        dc1 dc1Var = new dc1((byte) 9, (ja3) null, (Object) this, (Object) wh9Var);
        return jn4.D(this.a, new String[]{"notes"}, dc1Var);
    }

    public final c83 l(wh9 wh9Var, String str) {
        str.getClass();
        uda udaVar = new uda(this, wh9Var, str, null, (byte) 2);
        return jn4.D(this.a, new String[]{"notes"}, udaVar);
    }

    public final Object m(List list, g1f g1fVar) {
        Object objM0 = leg.M0(g1fVar, new it7((byte) 24, null, this, list), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object n(cea ceaVar, la3 la3Var) {
        return leg.M0(la3Var, new it7((byte) 25, null, this, ceaVar), this.a, false, true);
    }
}
