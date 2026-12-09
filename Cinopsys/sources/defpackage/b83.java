package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b83 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public b83(sg5 sg5Var, i83 i83Var, ybe ybeVar) {
        this.q = (byte) 0;
        this.t = sg5Var;
        this.u = ybeVar;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0244  */
    /* JADX WARN: Code duplicated, block: B:11:0x0038  */
    /* JADX WARN: Code duplicated, block: B:132:0x0299  */
    /* JADX WARN: Code duplicated, block: B:151:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:174:0x033f  */
    /* JADX WARN: Code duplicated, block: B:193:0x0380  */
    /* JADX WARN: Code duplicated, block: B:213:0x03be  */
    /* JADX WARN: Code duplicated, block: B:37:0x0118  */
    /* JADX WARN: Code duplicated, block: B:66:0x0192  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        a83 a83Var;
        Set setD1;
        Object acdVar;
        nh5 nh5Var;
        qh5 qh5Var;
        yh5 yh5Var;
        fi5 fi5Var;
        li5 li5Var;
        sg5 sg5Var;
        tj6 tj6Var;
        int iIntValue;
        Object objF;
        oc8 oc8Var;
        hxb hxbVar;
        Object value;
        rnc rncVar;
        kth kthVar;
        String str;
        Long l;
        Object obj2 = obj;
        byte b = this.q;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        Object obj3 = this.u;
        Object obj4 = this.t;
        abgVar = null;
        abgVar = null;
        abg abgVar = null;
        str = null;
        String str2 = null;
        switch (b) {
            case 0:
                Set set = (ybe) obj3;
                if (ja3Var instanceof a83) {
                    a83Var = (a83) ja3Var;
                    int i = a83Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        a83Var.w = i - Integer.MIN_VALUE;
                    } else {
                        a83Var = new a83(this, ja3Var);
                    }
                } else {
                    a83Var = new a83(this, ja3Var);
                }
                Object obj5 = a83Var.v;
                int i2 = a83Var.w;
                if (i2 == 0) {
                    d26.N(obj5);
                    sg5 sg5Var2 = (sg5) obj4;
                    String str3 = (String) obj2;
                    if (str3 != null) {
                        List listM1 = xcg.m1(str3, new String[]{","}, 6);
                        ArrayList arrayList = new ArrayList();
                        Iterator it = listM1.iterator();
                        while (it.hasNext()) {
                            try {
                                acdVar = x73.valueOf(xcg.y1((String) it.next()).toString());
                            } catch (Throwable th) {
                                acdVar = new acd(th);
                            }
                            boolean z = acdVar instanceof acd;
                            Object obj6 = acdVar;
                            if (z) {
                                obj6 = null;
                            }
                            x73 x73Var = (x73) obj6;
                            if (x73Var != null) {
                                arrayList.add(x73Var);
                            }
                            break;
                        }
                        setD1 = ql2.D1(arrayList);
                    } else {
                        setD1 = set;
                    }
                    LinkedHashSet linkedHashSetO0 = ql2.O0(setD1, set);
                    if (!linkedHashSetO0.isEmpty()) {
                        set = linkedHashSetO0;
                    }
                    a83Var.w = 1;
                    if (sg5Var2.m(set, a83Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i2 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj5);
                }
                return woiVar;
            case 1:
                if (ja3Var instanceof nh5) {
                    nh5Var = (nh5) ja3Var;
                    int i3 = nh5Var.x;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        nh5Var.x = i3 - Integer.MIN_VALUE;
                    } else {
                        nh5Var = new nh5(this, ja3Var);
                    }
                } else {
                    nh5Var = new nh5(this, ja3Var);
                }
                Object obj7 = nh5Var.v;
                int i4 = nh5Var.x;
                try {
                    if (i4 == 0) {
                        d26.N(obj7);
                        nh5Var.x = 1;
                        if (((sg5) obj4).m(obj2, nh5Var) == jc3Var) {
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
                } catch (Throwable th2) {
                    ((o1d) obj3).q = th2;
                    throw th2;
                }
            case 2:
                if (ja3Var instanceof qh5) {
                    qh5Var = (qh5) ja3Var;
                    int i5 = qh5Var.x;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        qh5Var.x = i5 - Integer.MIN_VALUE;
                    } else {
                        qh5Var = new qh5(this, ja3Var);
                    }
                } else {
                    qh5Var = new qh5(this, ja3Var);
                }
                Object obj8 = qh5Var.v;
                int i6 = qh5Var.x;
                if (i6 == 0) {
                    d26.N(obj8);
                    m1d m1dVar = (m1d) obj3;
                    int i7 = m1dVar.q;
                    if (i7 >= 1) {
                        qh5Var.x = 1;
                        if (((sg5) obj4).m(obj2, qh5Var) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        m1dVar.q = i7 + 1;
                    }
                } else {
                    if (i6 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj8);
                }
                return woiVar;
            case 3:
                if (ja3Var instanceof yh5) {
                    yh5Var = (yh5) ja3Var;
                    int i8 = yh5Var.w;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        yh5Var.w = i8 - Integer.MIN_VALUE;
                    } else {
                        yh5Var = new yh5(this, ja3Var);
                    }
                } else {
                    yh5Var = new yh5(this, ja3Var);
                }
                Object objP = yh5Var.v;
                int i9 = yh5Var.w;
                if (i9 != 0) {
                    if (i9 == 1) {
                        obj2 = yh5Var.y;
                        d26.N(objP);
                    } else {
                        if (i9 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(objP);
                    }
                    return woiVar;
                }
                d26.N(objP);
                yh5Var.y = obj2;
                yh5Var.w = 1;
                objP = ((p90) obj3).p(obj2, yh5Var);
                if (objP == jc3Var) {
                    return jc3Var;
                }
                if (!((Boolean) objP).booleanValue()) {
                    throw new k(this);
                }
                yh5Var.y = null;
                yh5Var.w = 2;
                if (((sg5) obj4).m(obj2, yh5Var) == jc3Var) {
                    return jc3Var;
                }
                return woiVar;
            case 4:
                if (ja3Var instanceof fi5) {
                    fi5Var = (fi5) ja3Var;
                    int i10 = fi5Var.w;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        fi5Var.w = i10 - Integer.MIN_VALUE;
                    } else {
                        fi5Var = new fi5(this, ja3Var);
                    }
                } else {
                    fi5Var = new fi5(this, ja3Var);
                }
                Object objP2 = fi5Var.v;
                int i11 = fi5Var.w;
                if (i11 == 0) {
                    d26.N(objP2);
                    fi5Var.y = obj2;
                    fi5Var.w = 1;
                    objP2 = ((ut5) obj4).p(obj2, fi5Var);
                    if (objP2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i11 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = fi5Var.y;
                    d26.N(objP2);
                }
                if (!((Boolean) objP2).booleanValue()) {
                    return woiVar;
                }
                ((o1d) obj3).q = obj2;
                throw new k(this);
            case 5:
                if (ja3Var instanceof li5) {
                    li5Var = (li5) ja3Var;
                    int i12 = li5Var.w;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        li5Var.w = i12 - Integer.MIN_VALUE;
                    } else {
                        li5Var = new li5(this, ja3Var);
                    }
                } else {
                    li5Var = new li5(this, ja3Var);
                }
                Object obj9 = li5Var.v;
                int i13 = li5Var.w;
                if (i13 != 0) {
                    if (i13 == 1) {
                        sg5 sg5Var3 = li5Var.z;
                        Object obj10 = li5Var.y;
                        d26.N(obj9);
                        sg5Var = sg5Var3;
                        obj2 = obj10;
                    } else {
                        if (i13 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj9);
                    }
                    return woiVar;
                }
                d26.N(obj9);
                sg5Var = (sg5) obj4;
                li5Var.y = obj2;
                li5Var.z = sg5Var;
                li5Var.w = 1;
                if (((ut5) obj3).p(obj2, li5Var) == jc3Var) {
                    return jc3Var;
                }
                li5Var.y = null;
                li5Var.z = null;
                li5Var.w = 2;
                if (sg5Var.m(obj2, li5Var) == jc3Var) {
                    return jc3Var;
                }
                return woiVar;
            case 6:
                qx3 qx3Var = (qx3) obj3;
                sh9 sh9Var = (sh9) obj2;
                List list = (List) obj4;
                float f = sj6.a;
                int iOrdinal = sh9Var.ordinal();
                if (iOrdinal == 0) {
                    tj6Var = tj6.q;
                } else if (iOrdinal == 1) {
                    tj6Var = tj6.t;
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                    tj6Var = tj6.u;
                }
                int iIndexOf = list.indexOf(tj6Var);
                Integer numValueOf = iIndexOf >= 0 ? Integer.valueOf(iIndexOf) : null;
                return (numValueOf == null || (iIntValue = numValueOf.intValue()) == ((c4b) qx3Var.e.u).h() || (objF = qx3Var.f(iIntValue, ayc.e0(0.0f, 0.0f, null, 7), ja3Var)) != jc3Var) ? woiVar : objF;
            case 7:
                j1d j1dVar = (j1d) obj4;
                if (!((Boolean) obj2).booleanValue()) {
                    j1dVar.q = true;
                    return woiVar;
                }
                if (!j1dVar.q) {
                    return woiVar;
                }
                j1dVar.q = false;
                Set set2 = rk6.D;
                Object objE = ((rk6) obj3).E(ja3Var);
                return objE == jc3Var ? objE : woiVar;
            case 8:
                if (ja3Var instanceof oc8) {
                    oc8Var = (oc8) ja3Var;
                    int i14 = oc8Var.w;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        oc8Var.w = i14 - Integer.MIN_VALUE;
                    } else {
                        oc8Var = new oc8(this, ja3Var);
                    }
                } else {
                    oc8Var = new oc8(this, ja3Var);
                }
                Object obj11 = oc8Var.v;
                int i15 = oc8Var.w;
                if (i15 == 0) {
                    d26.N(obj11);
                    sg5 sg5Var4 = (sg5) obj4;
                    String str4 = (String) ((t3a) obj2).c(((vc8) obj3).b);
                    if (str4 != null && !xcg.X0(str4)) {
                        str2 = str4;
                    }
                    oc8Var.w = 1;
                    if (sg5Var4.m(str2, oc8Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i15 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj11);
                }
                return woiVar;
            case 9:
                s57 s57Var = (s57) obj2;
                ArrayList arrayList2 = (ArrayList) obj4;
                if (s57Var instanceof oqb) {
                    arrayList2.add(s57Var);
                } else if (s57Var instanceof pqb) {
                    arrayList2.remove(((pqb) s57Var).a());
                } else if (s57Var instanceof nqb) {
                    arrayList2.remove(((nqb) s57Var).a());
                }
                ((e4a) obj3).setValue(Boolean.valueOf(!arrayList2.isEmpty()));
                return woiVar;
            case 10:
                if (ja3Var instanceof hxb) {
                    hxbVar = (hxb) ja3Var;
                    int i16 = hxbVar.w;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        hxbVar.w = i16 - Integer.MIN_VALUE;
                    } else {
                        hxbVar = new hxb(this, ja3Var);
                    }
                } else {
                    hxbVar = new hxb(this, ja3Var);
                }
                Object obj12 = hxbVar.v;
                int i17 = hxbVar.w;
                if (i17 == 0) {
                    d26.N(obj12);
                    sg5 sg5Var5 = (sg5) obj4;
                    wv0 wv0Var = ((Boolean) obj2).booleanValue() ? ((ixb) obj3).a : null;
                    hxbVar.w = 1;
                    if (sg5Var5.m(wv0Var, hxbVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i17 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj12);
                }
                return woiVar;
            case 11:
                List list2 = (List) obj2;
                n5g n5gVar = ((bpc) obj4).n;
                de6 de6Var = (de6) obj3;
                do {
                    value = n5gVar.getValue();
                    rncVar = (rnc) value;
                } while (!n5gVar.i(value, rnc.a(rncVar, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, rncVar.q.i(de6Var, ayc.m0(list2)), null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -65537, 4095)));
                return woiVar;
            case 12:
                lth lthVar = (lth) obj3;
                if (ja3Var instanceof kth) {
                    kthVar = (kth) ja3Var;
                    int i18 = kthVar.w;
                    if ((i18 & Integer.MIN_VALUE) != 0) {
                        kthVar.w = i18 - Integer.MIN_VALUE;
                    } else {
                        kthVar = new kth(this, ja3Var);
                    }
                } else {
                    kthVar = new kth(this, ja3Var);
                }
                Object obj13 = kthVar.v;
                int i19 = kthVar.w;
                if (i19 == 0) {
                    d26.N(obj13);
                    sg5 sg5Var6 = (sg5) obj4;
                    t3a t3aVar = (t3a) obj2;
                    String str5 = (String) t3aVar.c(lthVar.b);
                    if (str5 != null && (str = (String) t3aVar.c(lthVar.p)) != null && (l = (Long) t3aVar.c(lthVar.q)) != null) {
                        abgVar = new abg(l.longValue(), str5, str);
                    }
                    kthVar.w = 1;
                    if (sg5Var6.m(abgVar, kthVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i19 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj13);
                }
                return woiVar;
            default:
                ((loa) obj4).a((bdk) obj3, (m63) obj2);
                return woiVar;
        }
    }

    public /* synthetic */ b83(Serializable serializable, sg5 sg5Var, byte b) {
        this.q = b;
        this.u = serializable;
        this.t = sg5Var;
    }

    public /* synthetic */ b83(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
