package defpackage;

import android.content.res.Resources;
import com.cinopsys.movieshows.R;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class xq implements sg5 {
    public final /* synthetic */ byte q;
    public final Object t;
    public final Object u;
    public final Object v;

    public xq(sg5 sg5Var, yb3 yb3Var) {
        this.q = (byte) 9;
        this.t = yb3Var;
        this.u = w7h.b(yb3Var);
        this.v = new sbe(sg5Var, null, (byte) 28);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object a(smd smdVar, ja3 ja3Var) {
        x7a x7aVar;
        String string;
        String str = (String) this.u;
        Resources resources = (Resources) this.t;
        if (ja3Var instanceof x7a) {
            x7aVar = (x7a) ja3Var;
            int i = x7aVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                x7aVar.x = i - Integer.MIN_VALUE;
            } else {
                x7aVar = new x7a(this, ja3Var);
            }
        } else {
            x7aVar = new x7a(this, ja3Var);
        }
        x7a x7aVar2 = x7aVar;
        Object obj = x7aVar2.v;
        int i2 = x7aVar2.x;
        if (i2 == 0) {
            d26.N(obj);
            String str2 = smdVar.a;
            if (str2 == null || (string = resources.getString(R.string.needs_attention_saved, str2, str)) == null) {
                string = resources.getString(R.string.needs_attention_saved_all, str);
                string.getClass();
            }
            String str3 = string;
            cyf cyfVar = (cyf) this.v;
            x7aVar2.x = 1;
            Object objB = cyf.b(cyfVar, str3, null, null, x7aVar2, 14);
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

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(boolean z, ja3 ja3Var) {
        okg okgVar;
        if (ja3Var instanceof okg) {
            okgVar = (okg) ja3Var;
            int i = okgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                okgVar.x = i - Integer.MIN_VALUE;
            } else {
                okgVar = new okg(this, ja3Var);
            }
        } else {
            okgVar = new okg(this, ja3Var);
        }
        okg okgVar2 = okgVar;
        Object obj = okgVar2.v;
        int i2 = okgVar2.x;
        if (i2 == 0) {
            d26.N(obj);
            cyf cyfVar = (cyf) this.t;
            String str = (String) (z ? this.u : this.v);
            okgVar2.x = 1;
            Object objB = cyf.b(cyfVar, str, null, null, okgVar2, 14);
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

    /* JADX WARN: Code duplicated, block: B:108:0x0233  */
    /* JADX WARN: Code duplicated, block: B:131:0x029c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0047  */
    /* JADX WARN: Code duplicated, block: B:33:0x010d  */
    /* JADX WARN: Code duplicated, block: B:46:0x013a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0188  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d8  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) throws Throwable {
        wq wqVar;
        j81 j81Var;
        qb1 qb1Var;
        mi5 mi5Var;
        o1d o1dVar;
        n18 n18Var;
        v18 v18Var;
        Object coeVar;
        xke xkeVar;
        Object obj2 = obj;
        byte b = this.q;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        Object obj4 = this.u;
        Object obj5 = this.t;
        switch (b) {
            case 0:
                o1d o1dVar2 = (o1d) obj5;
                if (ja3Var instanceof wq) {
                    wqVar = (wq) ja3Var;
                    int i = wqVar.y;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        wqVar.y = i - Integer.MIN_VALUE;
                    } else {
                        wqVar = new wq(this, ja3Var);
                    }
                } else {
                    wqVar = new wq(this, ja3Var);
                }
                Object obj6 = wqVar.w;
                int i2 = wqVar.y;
                if (i2 == 0) {
                    d26.N(obj6);
                    u97 u97Var = (u97) o1dVar2.q;
                    if (u97Var != null) {
                        u97Var.l(new mq());
                        wqVar.v = obj2;
                        wqVar.y = 1;
                        if (u97Var.v(wqVar) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = wqVar.v;
                    d26.N(obj6);
                }
                hc3 hc3Var = (hc3) obj4;
                o1dVar2.q = i53.A(hc3Var, null, lc3.v, new c0(obj3, obj2, (Object) hc3Var, (ja3) null, (byte) 1), 1);
                return woiVar;
            case 1:
                if (ja3Var instanceof j81) {
                    j81Var = (j81) ja3Var;
                    int i3 = j81Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        j81Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        j81Var = new j81(this, ja3Var);
                    }
                } else {
                    j81Var = new j81(this, ja3Var);
                }
                Object obj7 = j81Var.v;
                int i4 = j81Var.w;
                if (i4 == 0) {
                    d26.N(obj7);
                    sg5 sg5Var = (sg5) obj5;
                    Map map = (Map) obj2;
                    if (map != null) {
                        s6 s6Var = (s6) obj3;
                        Integer num = (Integer) map.get(s6Var);
                        qb1Var = g9.a(s6Var, num != null ? num.intValue() : 0);
                    } else {
                        qb1 qb1Var2 = (qb1) obj4;
                        s6 s6Var2 = qb1Var2.a;
                        int i5 = qb1Var2.b;
                        z8h z8hVar = qb1Var2.c;
                        Integer num2 = qb1Var2.e;
                        s6Var2.getClass();
                        qb1Var = new qb1(s6Var2, i5, z8hVar, null, num2);
                    }
                    j81Var.w = 1;
                    if (sg5Var.m(qb1Var, j81Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i4 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj7);
                }
                return woiVar;
            case 2:
                o1d o1dVar3 = (o1d) obj5;
                if (ja3Var instanceof mi5) {
                    mi5Var = (mi5) ja3Var;
                    int i6 = mi5Var.y;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        mi5Var.y = i6 - Integer.MIN_VALUE;
                    } else {
                        mi5Var = new mi5(this, ja3Var);
                    }
                } else {
                    mi5Var = new mi5(this, ja3Var);
                }
                Object objG = mi5Var.w;
                int i7 = mi5Var.y;
                if (i7 != 0) {
                    if (i7 == 1) {
                        o1dVar = mi5Var.v;
                        d26.N(objG);
                    } else {
                        if (i7 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(objG);
                    }
                    return woiVar;
                }
                d26.N(objG);
                Object obj8 = o1dVar3.q;
                if (obj8 == aka.a) {
                    objG = obj2;
                } else {
                    mi5Var.v = o1dVar3;
                    mi5Var.y = 1;
                    objG = ((vt5) obj4).g(obj8, obj2, mi5Var);
                    if (objG == jc3Var) {
                        return jc3Var;
                    }
                }
                o1dVar = o1dVar3;
                o1dVar.q = objG;
                Object obj9 = o1dVar3.q;
                mi5Var.v = null;
                mi5Var.y = 2;
                if (((sg5) obj3).m(obj9, mi5Var) == jc3Var) {
                    return jc3Var;
                }
                return woiVar;
            case 3:
                if (ja3Var instanceof n18) {
                    n18Var = (n18) ja3Var;
                    int i8 = n18Var.w;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        n18Var.w = i8 - Integer.MIN_VALUE;
                    } else {
                        n18Var = new n18(this, ja3Var);
                    }
                } else {
                    n18Var = new n18(this, ja3Var);
                }
                Object obj10 = n18Var.v;
                int i9 = n18Var.w;
                if (i9 == 0) {
                    d26.N(obj10);
                    sg5 sg5Var2 = (sg5) obj5;
                    iw7 iw7Var = (iw7) obj2;
                    String str = (String) obj4;
                    if (str != null ? iw7Var.a.equals(str) : e77.i(iw7Var.d, (String) obj3)) {
                        n18Var.w = 1;
                        if (sg5Var2.m(obj2, n18Var) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (i9 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj10);
                }
                return woiVar;
            case 4:
                if (ja3Var instanceof v18) {
                    v18Var = (v18) ja3Var;
                    int i10 = v18Var.w;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        v18Var.w = i10 - Integer.MIN_VALUE;
                    } else {
                        v18Var = new v18(this, ja3Var);
                    }
                } else {
                    v18Var = new v18(this, ja3Var);
                }
                Object obj11 = v18Var.v;
                int i11 = v18Var.w;
                if (i11 == 0) {
                    d26.N(obj11);
                    sg5 sg5Var3 = (sg5) obj5;
                    uoe uoeVarE = ((d28) obj4).n.e((String) obj3);
                    coeVar = uoeVarE != null ? new coe(uoeVarE.h, uoeVarE.i) : null;
                    v18Var.w = 1;
                    if (sg5Var3.m(coeVar, v18Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i11 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj11);
                }
                return woiVar;
            case 5:
                return a((smd) obj2, ja3Var);
            case 6:
                e4a e4aVar = (e4a) obj3;
                List list = (List) obj5;
                if (!((Boolean) ((e4a) obj4).getValue()).booleanValue()) {
                    cyb cybVarF = nxb.f(obj2, list, list);
                    if (cybVarF == null) {
                        coeVar = (cyb) ql2.M0(list);
                    } else {
                        coeVar = list.contains(cybVarF) ? cybVarF : null;
                        if (coeVar == null) {
                            coeVar = (cyb) ql2.M0(list);
                        }
                    }
                    if (coeVar != null && coeVar != ((cyb) e4aVar.getValue())) {
                        e4aVar.setValue(coeVar);
                    }
                }
                return woiVar;
            case 7:
                tje tjeVar = (tje) obj3;
                gle gleVar = (gle) obj4;
                if (ja3Var instanceof xke) {
                    xkeVar = (xke) ja3Var;
                    int i12 = xkeVar.w;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        xkeVar.w = i12 - Integer.MIN_VALUE;
                    } else {
                        xkeVar = new xke(this, ja3Var);
                    }
                } else {
                    xkeVar = new xke(this, ja3Var);
                }
                Object obj12 = xkeVar.v;
                int i13 = xkeVar.w;
                if (i13 == 0) {
                    d26.N(obj12);
                    t3a t3aVar = (t3a) obj2;
                    qpb qpbVar = gle.d;
                    gleVar.getClass();
                    String str2 = tjeVar.q;
                    String str3 = tjeVar.q;
                    mje mjeVar = new mje((String) tb2.j(t3aVar, str2.concat("_design")), (String) tb2.j(t3aVar, str3.concat("_format")), (String) tb2.j(t3aVar, str3.concat("_theme")), (String) tb2.j(t3aVar, str3.concat("_text")), (Boolean) tb2.j(t3aVar, str3.concat("_rating")), (Boolean) tb2.j(t3aVar, str3.concat("_other_ratings")), (Boolean) tb2.j(t3aVar, str3.concat("_watched_date")), (Boolean) tb2.j(t3aVar, str3.concat("_backdrop")));
                    xkeVar.w = 1;
                    if (((sg5) obj5).m(mjeVar, xkeVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i13 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj12);
                }
                return woiVar;
            case 8:
                return b(((Boolean) obj2).booleanValue(), ja3Var);
            default:
                Object objA0 = ez1.a0((yb3) obj5, obj2, obj4, (sbe) obj3, ja3Var);
                return objA0 == jc3Var ? objA0 : woiVar;
        }
    }

    public /* synthetic */ xq(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }
}
