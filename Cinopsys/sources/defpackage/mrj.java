package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class mrj {
    public final ha7 a;
    public final utg b;
    public final l6k c;
    public final ixj d;
    public final ef8 e;

    public mrj(ha7 ha7Var, utg utgVar, l6k l6kVar, ixj ixjVar) {
        ha7Var.getClass();
        utgVar.getClass();
        l6kVar.getClass();
        ixjVar.getClass();
        this.a = ha7Var;
        this.b = utgVar;
        this.c = l6kVar;
        this.d = ixjVar;
        this.e = new ef8("WetrakrListSupport");
    }

    public static uij c(pbd pbdVar) {
        pbdVar.getClass();
        if (pbdVar.a()) {
            return null;
        }
        return wij.b(pbdVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(gt5 gt5Var, la3 la3Var) {
        frj frjVar;
        if (la3Var instanceof frj) {
            frjVar = (frj) la3Var;
            int i = frjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                frjVar.x = i - Integer.MIN_VALUE;
            } else {
                frjVar = new frj(this, la3Var);
            }
        } else {
            frjVar = new frj(this, la3Var);
        }
        Object objJ = frjVar.v;
        int i2 = frjVar.x;
        try {
            if (i2 == 0) {
                d26.N(objJ);
                frjVar.x = 1;
                objJ = gt5Var.j(frjVar);
                Object obj = jc3.q;
                if (objJ == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objJ);
            }
            return new ncj((pbd) objJ);
        } catch (IOException e) {
            String message = e.getMessage();
            if (message == null && (message = r1d.a(e.getClass()).d()) == null) {
                message = "";
            }
            return new ocj(message);
        } catch (o9e e2) {
            return new ocj(bjb.p("unreadable response: ", e2.getMessage()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(List list, la3 la3Var) {
        grj grjVar;
        Iterator it;
        if (la3Var instanceof grj) {
            grjVar = (grj) la3Var;
            int i = grjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                grjVar.y = i - Integer.MIN_VALUE;
            } else {
                grjVar = new grj(this, la3Var);
            }
        } else {
            grjVar = new grj(this, la3Var);
        }
        Object obj = grjVar.w;
        int i2 = grjVar.y;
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
            it = grjVar.v;
            d26.N(obj);
        }
        while (it.hasNext()) {
            List list2 = (List) it.next();
            grjVar.v = it;
            grjVar.y = 1;
            Object objE = this.b.e(list2, grjVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(List list, uij uijVar, String str, la3 la3Var) {
        hrj hrjVar;
        if (la3Var instanceof hrj) {
            hrjVar = (hrj) la3Var;
            int i = hrjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                hrjVar.y = i - Integer.MIN_VALUE;
            } else {
                hrjVar = new hrj(this, la3Var);
            }
        } else {
            hrjVar = new hrj(this, la3Var);
        }
        Object obj = hrjVar.w;
        int i2 = hrjVar.y;
        if (i2 == 0) {
            d26.N(obj);
            if (uijVar instanceof qij) {
                return new stj(0, 0, 11);
            }
            int iB = uijVar.b();
            String strA = uijVar.a();
            if (strA == null) {
                strA = "";
            }
            leg.X0(this.e.a, null, str + " failed: HTTP " + iB + " " + strA, false);
            int iB2 = uijVar.b();
            String strA2 = uijVar.a();
            String string = xcg.y1("HTTP " + iB2 + " " + (strA2 != null ? strA2 : "")).toString();
            hrjVar.v = list;
            hrjVar.y = 1;
            Object objG = g(hrjVar, string, list);
            Object obj2 = jc3.q;
            if (objG == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = hrjVar.v;
            d26.N(obj);
        }
        return new stj(0, list.size(), 13);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(la3 la3Var, String str, String str2, List list) {
        irj irjVar;
        zvj zvjVar;
        ArrayList arrayList;
        if (la3Var instanceof irj) {
            irjVar = (irj) la3Var;
            int i = irjVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                irjVar.B = i - Integer.MIN_VALUE;
            } else {
                irjVar = new irj(this, la3Var);
            }
        } else {
            irjVar = new irj(this, la3Var);
        }
        Object obj = irjVar.z;
        int i2 = irjVar.B;
        if (i2 == 0) {
            d26.N(obj);
            zvj zvjVar2 = zvj.a;
            ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                bjb.x(((vtg) it.next()).g(), arrayList2);
            }
            irjVar.v = zvjVar2;
            irjVar.w = str;
            irjVar.x = arrayList2;
            irjVar.y = str2;
            irjVar.B = 1;
            Object objF = this.d.F(irjVar);
            jc3 jc3Var = jc3.q;
            if (objF == jc3Var) {
                return jc3Var;
            }
            zvjVar = zvjVar2;
            obj = objF;
            arrayList = arrayList2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = irjVar.y;
            arrayList = irjVar.x;
            str = irjVar.w;
            zvjVar = irjVar.v;
            d26.N(obj);
        }
        int iIntValue = ((Number) obj).intValue();
        zvjVar.getClass();
        return zvj.e(iIntValue, str, str2, arrayList);
    }

    public final Object f(long j, la3 la3Var) {
        Object objR = this.c.r(ual.a0(new Long(j)), la3Var);
        return objR == jc3.q ? objR : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(la3 la3Var, String str, List list) {
        jrj jrjVar;
        Iterator it;
        String str2;
        if (la3Var instanceof jrj) {
            jrjVar = (jrj) la3Var;
            int i = jrjVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                jrjVar.z = i - Integer.MIN_VALUE;
            } else {
                jrjVar = new jrj(this, la3Var);
            }
        } else {
            jrjVar = new jrj(this, la3Var);
        }
        Object obj = jrjVar.x;
        int i2 = jrjVar.z;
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
            it = jrjVar.w;
            String str3 = jrjVar.v;
            d26.N(obj);
            str2 = str3;
        }
        while (it.hasNext()) {
            List list2 = (List) it.next();
            jrjVar.v = str2;
            jrjVar.w = it;
            jrjVar.z = 1;
            Object objW = this.b.w(jrjVar, str2, list2);
            jc3 jc3Var = jc3.q;
            if (objW == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(la3 la3Var, String str, List list) {
        krj krjVar;
        Iterator it;
        String str2;
        if (la3Var instanceof krj) {
            krjVar = (krj) la3Var;
            int i = krjVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                krjVar.z = i - Integer.MIN_VALUE;
            } else {
                krjVar = new krj(this, la3Var);
            }
        } else {
            krjVar = new krj(this, la3Var);
        }
        Object obj = krjVar.x;
        int i2 = krjVar.z;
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
            it = krjVar.w;
            String str3 = krjVar.v;
            d26.N(obj);
            str2 = str3;
        }
        while (it.hasNext()) {
            List list2 = (List) it.next();
            krjVar.v = str2;
            krjVar.w = it;
            krjVar.z = 1;
            Object objX = this.b.x(krjVar, str2, list2);
            jc3 jc3Var = jc3.q;
            if (objX == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(List list, ocj ocjVar, String str, la3 la3Var) {
        lrj lrjVar;
        if (la3Var instanceof lrj) {
            lrjVar = (lrj) la3Var;
            int i = lrjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                lrjVar.y = i - Integer.MIN_VALUE;
            } else {
                lrjVar = new lrj(this, la3Var);
            }
        } else {
            lrjVar = new lrj(this, la3Var);
        }
        Object obj = lrjVar.w;
        int i2 = lrjVar.y;
        if (i2 == 0) {
            d26.N(obj);
            leg.X0(this.e.a, null, cg5.m(str, " threw: ", ocjVar.a()), false);
            String strA = ocjVar.a();
            lrjVar.v = list;
            lrjVar.y = 1;
            Object objG = g(lrjVar, strA, list);
            Object obj2 = jc3.q;
            if (objG == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = lrjVar.v;
            d26.N(obj);
        }
        return new stj(0, list.size(), 13);
    }
}
