package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class y32 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ y32(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object a(rg5 rg5Var, ja3 ja3Var) {
        x32 x32Var;
        q8e q8eVar = (q8e) this.u;
        if (ja3Var instanceof x32) {
            x32Var = (x32) ja3Var;
            int i = x32Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                x32Var.y = i - Integer.MIN_VALUE;
            } else {
                x32Var = new x32(this, ja3Var);
            }
        } else {
            x32Var = new x32(this, ja3Var);
        }
        Object obj = x32Var.w;
        int i2 = x32Var.y;
        if (i2 == 0) {
            d26.N(obj);
            u97 u97Var = (u97) this.t;
            if (u97Var != null && !u97Var.c()) {
                throw u97Var.z();
            }
            x32Var.v = rg5Var;
            x32Var.y = 1;
            Object objA = q8eVar.a(x32Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rg5Var = x32Var.v;
            d26.N(obj);
        }
        i53.A((vsb) this.v, null, null, new c0((Object) rg5Var, this.w, (Object) q8eVar, (ja3) null, (byte) 18), 3);
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x02de  */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:64:0x015b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0035  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        yp2 yp2Var;
        cyb cybVarF;
        emg emgVar;
        sg5 sg5Var;
        qug qugVar;
        y50 y50Var;
        k3b k3bVar;
        xog xogVar;
        byte b = this.q;
        jc3 jc3Var = jc3.q;
        boolean z = false;
        boolean z2 = false;
        z = false;
        boolean z3 = true;
        Object hngVar = null;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        Object obj3 = this.u;
        Object obj4 = this.v;
        Object obj5 = this.w;
        switch (b) {
            case 0:
                return a((rg5) obj, ja3Var);
            case 1:
                if (ja3Var instanceof yp2) {
                    yp2Var = (yp2) ja3Var;
                    int i = yp2Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        yp2Var.w = i - Integer.MIN_VALUE;
                    } else {
                        yp2Var = new yp2(this, ja3Var);
                    }
                } else {
                    yp2Var = new yp2(this, ja3Var);
                }
                Object obj6 = yp2Var.v;
                int i2 = yp2Var.w;
                if (i2 == 0) {
                    d26.N(obj6);
                    sg5 sg5Var2 = (sg5) obj2;
                    List list = (List) obj;
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((bq2) obj3).getClass();
                            if (bq2.e((mj1) it.next(), (String) obj4, (List) obj5)) {
                                z = true;
                            }
                        }
                    }
                    Boolean boolValueOf = Boolean.valueOf(z);
                    yp2Var.w = 1;
                    if (sg5Var2.m(boolValueOf, yp2Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i2 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj6);
                }
                return woiVar;
            case 2:
                z2h z2hVar = (z2h) obj4;
                eq7 eq7Var = (eq7) obj2;
                if (((Boolean) obj).booleanValue() && eq7Var.c()) {
                    yy1.H0((i4h) obj3, eq7Var, z2hVar.l(), (ww6) obj5, z2hVar.b);
                } else {
                    yy1.a0(eq7Var);
                }
                return woiVar;
            case 3:
                ((Number) obj).intValue();
                do7 do7Var = (do7) obj2;
                ((gt5) obj3).j(new Long(((vv1) obj4).e(((u47) obj5).q + (((c4b) do7Var.d.b).h() / 12), (((c4b) do7Var.d.b).h() % 12) + 1).e));
                return woiVar;
            case 4:
                s57 s57Var = (s57) obj;
                m1d m1dVar = (m1d) obj4;
                m1d m1dVar2 = (m1d) obj3;
                m1d m1dVar3 = (m1d) obj2;
                if (s57Var instanceof oqb) {
                    m1dVar3.q++;
                } else if ((s57Var instanceof pqb) || (s57Var instanceof nqb)) {
                    m1dVar3.q--;
                } else if (s57Var instanceof jl6) {
                    m1dVar2.q++;
                } else if (s57Var instanceof kl6) {
                    m1dVar2.q--;
                } else if (s57Var instanceof mj5) {
                    m1dVar.q++;
                } else if (s57Var instanceof nj5) {
                    m1dVar.q--;
                }
                boolean z4 = m1dVar3.q > 0;
                boolean z5 = m1dVar2.q > 0;
                boolean z6 = m1dVar.q > 0;
                ow3 ow3Var = (ow3) obj5;
                if (ow3Var.H != z4) {
                    ow3Var.H = z4;
                    z2 = true;
                }
                boolean z7 = z2;
                if (ow3Var.I != z5) {
                    ow3Var.I = z5;
                    z7 = true;
                }
                if (ow3Var.J != z6) {
                    ow3Var.J = z6;
                } else {
                    z3 = z7;
                }
                if (z3) {
                    leg.u0(ow3Var);
                }
                return woiVar;
            case 5:
                e4a e4aVar = (e4a) obj5;
                if (!((Boolean) ((e4a) obj4).getValue()).booleanValue() && (cybVarF = nxb.f(obj, (List) obj2, (List) obj3)) != null && cybVarF != ((cyb) e4aVar.getValue())) {
                    e4aVar.setValue(cybVarF);
                }
                return woiVar;
            case 6:
                ((Boolean) obj).getClass();
                x3g x3gVar = mbc.a;
                Object objN0 = ql2.N0(((c4b) ((qx3) obj2).e.u).h(), (List) ((e4a) obj3).getValue());
                if (objN0 != null) {
                    hngVar = objN0.equals(((e4a) obj4).getValue()) ? null : objN0;
                    if (hngVar != null) {
                        ((gt5) ((e4a) obj5).getValue()).j(hngVar);
                    }
                }
                return woiVar;
            case 7:
                kmg kmgVar = (kmg) obj3;
                if (ja3Var instanceof emg) {
                    emgVar = (emg) ja3Var;
                    int i3 = emgVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        emgVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        emgVar = new emg(this, ja3Var);
                    }
                } else {
                    emgVar = new emg(this, ja3Var);
                }
                Object objP = emgVar.v;
                switch (emgVar.w) {
                    case 0:
                        d26.N(objP);
                        sg5Var = (sg5) obj2;
                        qugVar = (qug) obj;
                        boolean z8 = qugVar.d;
                        rmg rmgVar = qugVar.a;
                        List list2 = qugVar.b;
                        if (z8) {
                            vtg vtgVar = (vtg) ql2.K0(list2);
                            emgVar.x = sg5Var;
                            emgVar.z = qugVar;
                            emgVar.w = 1;
                            objP = kmgVar.k(vtgVar, emgVar);
                            if (objP == jc3Var) {
                                return jc3Var;
                            }
                        } else {
                            if (qugVar.e) {
                                vtg vtgVar2 = (vtg) ql2.K0(list2);
                                emgVar.x = sg5Var;
                                emgVar.z = qugVar;
                                emgVar.w = 2;
                                objP = kmgVar.m(vtgVar2, emgVar);
                                if (objP == jc3Var) {
                                    return jc3Var;
                                }
                                y50Var = (y50) objP;
                                ((m1d) obj4).q++;
                                if (y50Var.c) {
                                    ((j1d) obj5).q = true;
                                    leg.X0(kmgVar.u.a, null, bjb.k(y50Var.d / 1000, "Rate limited (Retry-After ", "s); stopping drain after this batch"), false);
                                }
                                k3bVar = new k3b(qugVar, y50Var);
                                emgVar.x = null;
                                emgVar.z = null;
                                emgVar.w = 6;
                                if (sg5Var.m(k3bVar, emgVar) == jc3Var) {
                                    return jc3Var;
                                }
                                return woiVar;
                            }
                            if (qugVar.f) {
                                vtg vtgVar3 = (vtg) ql2.K0(list2);
                                emgVar.x = sg5Var;
                                emgVar.z = qugVar;
                                emgVar.w = 3;
                                objP = kmgVar.q(vtgVar3, emgVar);
                                if (objP == jc3Var) {
                                    return jc3Var;
                                }
                                y50Var = (y50) objP;
                                ((m1d) obj4).q++;
                                if (y50Var.c) {
                                    ((j1d) obj5).q = true;
                                    leg.X0(kmgVar.u.a, null, bjb.k(y50Var.d / 1000, "Rate limited (Retry-After ", "s); stopping drain after this batch"), false);
                                }
                                k3bVar = new k3b(qugVar, y50Var);
                                emgVar.x = null;
                                emgVar.z = null;
                                emgVar.w = 6;
                                if (sg5Var.m(k3bVar, emgVar) == jc3Var) {
                                    return jc3Var;
                                }
                                return woiVar;
                            }
                            if (ys4.b(rmgVar)) {
                                emgVar.x = sg5Var;
                                emgVar.z = qugVar;
                                emgVar.w = 4;
                                objP = kmgVar.l(rmgVar, list2, emgVar);
                                if (objP == jc3Var) {
                                    return jc3Var;
                                }
                                y50Var = (y50) objP;
                                ((m1d) obj4).q++;
                                if (y50Var.c) {
                                    ((j1d) obj5).q = true;
                                    leg.X0(kmgVar.u.a, null, bjb.k(y50Var.d / 1000, "Rate limited (Retry-After ", "s); stopping drain after this batch"), false);
                                }
                                k3bVar = new k3b(qugVar, y50Var);
                                emgVar.x = null;
                                emgVar.z = null;
                                emgVar.w = 6;
                                if (sg5Var.m(k3bVar, emgVar) == jc3Var) {
                                    return jc3Var;
                                }
                                return woiVar;
                            }
                            emgVar.x = sg5Var;
                            emgVar.z = qugVar;
                            emgVar.w = 5;
                            objP = kmgVar.p(rmgVar, list2, emgVar);
                            if (objP == jc3Var) {
                                return jc3Var;
                            }
                        }
                        y50Var = (y50) objP;
                        ((m1d) obj4).q++;
                        if (y50Var.c) {
                            ((j1d) obj5).q = true;
                            leg.X0(kmgVar.u.a, null, bjb.k(y50Var.d / 1000, "Rate limited (Retry-After ", "s); stopping drain after this batch"), false);
                        }
                        k3bVar = new k3b(qugVar, y50Var);
                        emgVar.x = null;
                        emgVar.z = null;
                        emgVar.w = 6;
                        if (sg5Var.m(k3bVar, emgVar) == jc3Var) {
                            return jc3Var;
                        }
                        return woiVar;
                    case 1:
                    case 5:
                        qugVar = emgVar.z;
                        sg5Var = emgVar.x;
                        d26.N(objP);
                        y50Var = (y50) objP;
                        ((m1d) obj4).q++;
                        if (y50Var.c) {
                            ((j1d) obj5).q = true;
                            leg.X0(kmgVar.u.a, null, bjb.k(y50Var.d / 1000, "Rate limited (Retry-After ", "s); stopping drain after this batch"), false);
                        }
                        k3bVar = new k3b(qugVar, y50Var);
                        emgVar.x = null;
                        emgVar.z = null;
                        emgVar.w = 6;
                        if (sg5Var.m(k3bVar, emgVar) == jc3Var) {
                            return jc3Var;
                        }
                        return woiVar;
                    case 2:
                        qugVar = emgVar.z;
                        sg5Var = emgVar.x;
                        d26.N(objP);
                        y50Var = (y50) objP;
                        ((m1d) obj4).q++;
                        if (y50Var.c) {
                            ((j1d) obj5).q = true;
                            leg.X0(kmgVar.u.a, null, bjb.k(y50Var.d / 1000, "Rate limited (Retry-After ", "s); stopping drain after this batch"), false);
                        }
                        k3bVar = new k3b(qugVar, y50Var);
                        emgVar.x = null;
                        emgVar.z = null;
                        emgVar.w = 6;
                        if (sg5Var.m(k3bVar, emgVar) == jc3Var) {
                            return jc3Var;
                        }
                        return woiVar;
                    case 3:
                        qugVar = emgVar.z;
                        sg5Var = emgVar.x;
                        d26.N(objP);
                        y50Var = (y50) objP;
                        ((m1d) obj4).q++;
                        if (y50Var.c) {
                            ((j1d) obj5).q = true;
                            leg.X0(kmgVar.u.a, null, bjb.k(y50Var.d / 1000, "Rate limited (Retry-After ", "s); stopping drain after this batch"), false);
                        }
                        k3bVar = new k3b(qugVar, y50Var);
                        emgVar.x = null;
                        emgVar.z = null;
                        emgVar.w = 6;
                        if (sg5Var.m(k3bVar, emgVar) == jc3Var) {
                            return jc3Var;
                        }
                        return woiVar;
                    case 4:
                        qugVar = emgVar.z;
                        sg5Var = emgVar.x;
                        d26.N(objP);
                        y50Var = (y50) objP;
                        ((m1d) obj4).q++;
                        if (y50Var.c) {
                            ((j1d) obj5).q = true;
                            leg.X0(kmgVar.u.a, null, bjb.k(y50Var.d / 1000, "Rate limited (Retry-After ", "s); stopping drain after this batch"), false);
                        }
                        k3bVar = new k3b(qugVar, y50Var);
                        emgVar.x = null;
                        emgVar.z = null;
                        emgVar.w = 6;
                        if (sg5Var.m(k3bVar, emgVar) == jc3Var) {
                            return jc3Var;
                        }
                        return woiVar;
                    case 6:
                        d26.N(objP);
                        return woiVar;
                    default:
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            default:
                String str = (String) obj5;
                wv0 wv0Var = (wv0) obj4;
                zsg zsgVar = (zsg) obj3;
                if (ja3Var instanceof xog) {
                    xogVar = (xog) ja3Var;
                    int i4 = xogVar.w;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        xogVar.w = i4 - Integer.MIN_VALUE;
                    } else {
                        xogVar = new xog(this, ja3Var);
                    }
                } else {
                    xogVar = new xog(this, ja3Var);
                }
                Object obj7 = xogVar.v;
                int i5 = xogVar.w;
                if (i5 == 0) {
                    d26.N(obj7);
                    sg5 sg5Var3 = (sg5) obj2;
                    t3a t3aVar = (t3a) obj;
                    qpb qpbVar = zsg.p;
                    zsgVar.getClass();
                    Integer num = (Integer) t3aVar.c(zsg.P(wv0Var, str));
                    if (num != null) {
                        int iIntValue = num.intValue();
                        Integer num2 = (Integer) t3aVar.c(zsg.O(wv0Var, str));
                        hngVar = new hng(iIntValue, num2 != null ? num2.intValue() : 0);
                    }
                    xogVar.w = 1;
                    if (sg5Var3.m(hngVar, xogVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i5 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj7);
                }
                return woiVar;
        }
    }
}
