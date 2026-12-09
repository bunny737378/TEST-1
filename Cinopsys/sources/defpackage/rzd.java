package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.glance.session.SessionWorker;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class rzd extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public boolean x;
    public Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rzd(v2 v2Var, tdb tdbVar, boolean z, Integer num, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 11;
        this.y = v2Var;
        this.z = tdbVar;
        this.x = z;
        this.A = num;
    }

    private final Object A(Object obj) {
        boolean z = this.x;
        if (z) {
            if (z) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        gjf gjfVar = ((rof) this.y).c;
        String str = ((shf) ((List) this.z).get(0)).a;
        emf emfVar = (emf) this.A;
        this.x = true;
        Object objC = gjfVar.c(str, null, emfVar, this);
        jc3 jc3Var = jc3.q;
        return objC == jc3Var ? jc3Var : objC;
    }

    private final Object B(Object obj) {
        bjd bjdVar = (bjd) this.y;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            lud ludVar = ((rvf) this.z).b;
            jwf jwfVar = (jwf) this.A;
            this.y = null;
            this.x = true;
            obj = ludVar.W(bjdVar, jwfVar, this);
            jc3 jc3Var = jc3.q;
            if (obj == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return new Long(((Number) obj).longValue());
    }

    private final Object C(Object obj) {
        rzd rzdVar;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            cyf cyfVar = (cyf) this.y;
            String str = (String) this.A;
            this.x = true;
            rzdVar = this;
            Object objB = cyf.b(cyfVar, str, null, null, rzdVar, 14);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            rzdVar = this;
        }
        ((t0g) rzdVar.z).g(szf.a);
        return woi.a;
    }

    private final Object E(Object obj) {
        c83 c83VarD;
        t0g t0gVar = (t0g) this.A;
        w0g w0gVar = t0gVar.e;
        i0g i0gVar = (i0g) this.z;
        boolean z = this.x;
        ja3 ja3Var = null;
        if (!z) {
            d26.N(obj);
            int iOrdinal = i0gVar.ordinal();
            byte b = 2;
            if (iOrdinal == 0) {
                c83VarD = jn4.D(w0gVar.a, new String[]{"social_relationships"}, new v0g(w0gVar, ja3Var, b));
            } else if (iOrdinal == 1) {
                c83VarD = jn4.D(w0gVar.a, new String[]{"social_relationships"}, new v0g(w0gVar, ja3Var, (byte) 3));
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return null;
                }
                c83VarD = w0gVar.e();
            }
            eld eldVar = new eld(t0gVar, i0gVar, (byte) 7);
            this.y = null;
            this.x = true;
            Object objA = c83VarD.a(eldVar, this);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    private final Object F(Object obj) {
        bjd bjdVar = (bjd) this.y;
        boolean z = this.x;
        woi woiVar = woi.a;
        if (!z) {
            d26.N(obj);
            lud ludVar = ((w0g) this.z).b;
            x0g x0gVar = (x0g) this.A;
            this.y = null;
            this.x = true;
            ludVar.V(bjdVar, x0gVar);
            jc3 jc3Var = jc3.q;
            if (woiVar == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woiVar;
    }

    private final Object G(Object obj) {
        bjd bjdVar = (bjd) this.y;
        boolean z = this.x;
        woi woiVar = woi.a;
        if (!z) {
            d26.N(obj);
            lud ludVar = ((w0g) this.z).b;
            ArrayList arrayList = (ArrayList) this.A;
            this.y = null;
            this.x = true;
            ludVar.U(bjdVar, arrayList);
            jc3 jc3Var = jc3.q;
            if (woiVar == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woiVar;
    }

    private final Object H(Object obj) {
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            if (!((ccg) ((e4a) this.z).getValue()).e.isEmpty() && !((Boolean) ((e4a) this.A).getValue()).booleanValue()) {
                ml7 ml7Var = (ml7) this.y;
                this.x = true;
                Object objK = ml7.k(ml7Var, 0, this);
                jc3 jc3Var = jc3.q;
                if (objK == jc3Var) {
                    return jc3Var;
                }
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    private final Object I(Object obj) {
        Object objM0;
        Object value;
        dcg dcgVar = (dcg) this.y;
        boolean z = this.x;
        ja3 ja3Var = null;
        if (!z) {
            d26.N(obj);
            pgc pgcVar = dcgVar.b;
            Set set = (Set) this.z;
            this.x = true;
            pgcVar.getClass();
            if (set.isEmpty()) {
                objM0 = mp4.q;
            } else {
                mgc mgcVar = pgcVar.b;
                mgcVar.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT * FROM provider_catalog WHERE provider_id IN (");
                qgl.h(set.size(), sb);
                sb.append(") GROUP BY provider_id");
                objM0 = leg.M0(this, new iw1((byte) 25, ja3Var, (Object) sb.toString(), (Object) set), mgcVar.a, true, false);
            }
            jc3 jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            objM0 = obj;
        }
        Iterable iterable = (Iterable) objM0;
        int iQ = kk8.Q(rl2.t0(iterable, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Object obj2 : iterable) {
            linkedHashMap.put(new Integer(((ngc) obj2).d), obj2);
        }
        n5g n5gVar = dcgVar.d;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.A;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, ccg.a((ccg) value, null, null, null, null, dcg.h(ql2.f1(linkedHashMap2.values(), linkedHashMap.values())), null, false, false, false, null, 1007)));
        return woi.a;
    }

    private final Object J(Object obj) {
        ohg ohgVar = (ohg) this.z;
        e4a e4aVar = (e4a) this.A;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            Set set = mhg.a;
            if (((ph1) e4aVar.getValue()) instanceof nh1) {
                ph1 ph1Var = (ph1) e4aVar.getValue();
                ph1Var.getClass();
                nh1 nh1Var = (nh1) ph1Var;
                ((l76) this.y).a(16);
                String str = nh1Var.a;
                boolean z2 = nh1Var.b;
                ohgVar.getClass();
                str.getClass();
                ce5 ce5Var = ohgVar.c;
                String str2 = ohgVar.e;
                ce5Var.b(z2 ? new pp(str, str2) : new bq(str, str2));
                this.x = true;
                Object objP = bf3.p(3500L, this);
                jc3 jc3Var = jc3.q;
                if (objP == jc3Var) {
                    return jc3Var;
                }
            }
            return woi.a;
        }
        if (!z) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        hdd hddVar = ohgVar.b;
        hddVar.g.n(null, ((add) hddVar.i.getValue()).f ? hddVar.d() : mh1.a);
        return woi.a;
    }

    private final Object K(Object obj) {
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            Object obj2 = this.A;
            if (((String) obj2) != null) {
                ((kie) this.y).c.d.j(null);
                this.x = true;
                Object objB = cyf.b((cyf) this.z, (String) obj2, null, null, this, 14);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    private final Object L(Object obj) {
        e4a e4aVar = (e4a) this.A;
        d26.N(obj);
        if (this.x) {
            ArrayList arrayList = qkg.a;
            if (!((Boolean) e4aVar.getValue()).booleanValue()) {
                e4aVar.setValue(Boolean.TRUE);
                ((e4a) this.y).setValue((wv0) this.z);
            }
        }
        return woi.a;
    }

    private final Object M(Object obj) {
        bjd bjdVar = (bjd) this.y;
        boolean z = this.x;
        woi woiVar = woi.a;
        if (!z) {
            d26.N(obj);
            lud ludVar = ((mmg) this.z).b;
            nmg nmgVar = (nmg) this.A;
            this.y = null;
            this.x = true;
            ludVar.V(bjdVar, nmgVar);
            jc3 jc3Var = jc3.q;
            if (woiVar == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woiVar;
    }

    private final Object N(Object obj) {
        bjd bjdVar = (bjd) this.y;
        boolean z = this.x;
        woi woiVar = woi.a;
        if (!z) {
            d26.N(obj);
            lud ludVar = ((mmg) this.z).b;
            ArrayList arrayList = (ArrayList) this.A;
            this.y = null;
            this.x = true;
            ludVar.U(bjdVar, arrayList);
            jc3 jc3Var = jc3.q;
            if (woiVar == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woiVar;
    }

    private final Object z(Object obj) {
        String str;
        Integer num;
        Integer num2;
        String str2;
        Double d;
        Integer numX;
        Boolean boolValueOf;
        Object objK;
        Object value;
        bze bzeVar = (bze) this.y;
        cte cteVar = (cte) this.A;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            w6j w6jVar = bzeVar.l;
            String str3 = bzeVar.F;
            euf eufVar = (euf) this.z;
            int i = eufVar.a;
            int i2 = eufVar.b;
            String str4 = eufVar.c;
            boolean z2 = eufVar.d;
            if (cteVar != null) {
                String strX0 = bzeVar.x0(cteVar);
                num2 = cteVar.c;
                Integer numW = h7e.W(cteVar);
                String strP = h7e.P(cteVar);
                numX = h7e.X(cteVar);
                d = cteVar.h;
                str = strX0;
                num = numW;
                str2 = strP;
            } else {
                str = null;
                num = null;
                num2 = null;
                str2 = null;
                d = null;
                numX = null;
            }
            Boolean bool = bzeVar.G;
            if (bool == null) {
                boolValueOf = cteVar != null ? Boolean.valueOf(cteVar.q) : null;
            } else {
                boolValueOf = bool;
            }
            this.x = true;
            objK = w6jVar.k(str3, i, i2, ok8.a, str4, z2, str, num2, num, str2, numX, d, boolValueOf, this);
            jc3 jc3Var = jc3.q;
            if (objK == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            objK = obj;
        }
        wk8 wk8Var = (wk8) objK;
        if (wk8Var instanceof uk8) {
            n5g n5gVar = bzeVar.W;
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, ((uk8) wk8Var).a, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -524289, 67108863)));
        } else {
            bzeVar.D.d(g85.w);
        }
        return woi.a;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((rzd) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 4:
                return ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((rzd) v((ja3) obj2, (rbh) obj)).x(woiVar);
            case 6:
                return ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((rzd) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 10:
                return ((rzd) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 11:
                return ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                return ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 15:
                return ((rzd) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 16:
                return ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 17:
                return ((rzd) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 18:
                return ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 19:
                return ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 20:
                return ((rzd) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 21:
                return ((rzd) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 22:
                return ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 23:
                return ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 24:
                return ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 25:
                return ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 26:
                ((rzd) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 27:
                return ((rzd) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 28:
                return ((rzd) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                return ((rzd) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        Object obj3 = this.z;
        switch (b) {
            case 0:
                rzd rzdVar = new rzd((byte) 0, ja3Var, obj3, obj2);
                rzdVar.y = obj;
                return rzdVar;
            case 1:
                return new rzd(this.y, obj3, obj2, ja3Var, (byte) 1);
            case 2:
                return new rzd(this.y, obj3, obj2, ja3Var, (byte) 2);
            case 3:
                rzd rzdVar2 = new rzd((byte) 3, ja3Var, obj3, obj2);
                rzdVar2.y = obj;
                return rzdVar2;
            case 4:
                rzd rzdVar3 = new rzd((byte) 4, ja3Var, obj3, obj2);
                rzdVar3.y = obj;
                return rzdVar3;
            case 5:
                rzd rzdVar4 = new rzd((byte) 5, ja3Var, obj3, obj2);
                rzdVar4.y = obj;
                return rzdVar4;
            case 6:
                return new rzd((byte) 6, ja3Var, obj3, obj2);
            case 7:
                return new rzd((byte) 7, ja3Var, obj3, obj2);
            case 8:
                return new rzd((byte) 8, ja3Var, obj3, obj2);
            case 9:
                rzd rzdVar5 = new rzd((byte) 9, ja3Var, obj3, obj2);
                rzdVar5.y = obj;
                return rzdVar5;
            case 10:
                rzd rzdVar6 = new rzd((byte) 10, ja3Var, obj3, obj2);
                rzdVar6.y = obj;
                return rzdVar6;
            case 11:
                return new rzd((v2) this.y, (tdb) obj3, this.x, (Integer) obj2, ja3Var);
            case 12:
                rzd rzdVar7 = new rzd((byte) 12, ja3Var, obj3, obj2);
                rzdVar7.y = obj;
                return rzdVar7;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                rzd rzdVar8 = new rzd((byte) 13, ja3Var, obj3, obj2);
                rzdVar8.y = obj;
                return rzdVar8;
            case 14:
                return new rzd(this.y, obj3, obj2, ja3Var, (byte) 14);
            case 15:
                rzd rzdVar9 = new rzd((byte) 15, ja3Var, obj3, obj2);
                rzdVar9.y = obj;
                return rzdVar9;
            case 16:
                return new rzd(this.y, obj3, obj2, ja3Var, (byte) 16);
            case 17:
                rzd rzdVar10 = new rzd((byte) 17, ja3Var, obj3, obj2);
                rzdVar10.y = obj;
                return rzdVar10;
            case 18:
                return new rzd((cyf) this.y, (String) obj2, (t0g) obj3, ja3Var);
            case 19:
                rzd rzdVar11 = new rzd((byte) 19, ja3Var, obj3, obj2);
                rzdVar11.y = obj;
                return rzdVar11;
            case 20:
                rzd rzdVar12 = new rzd((byte) 20, ja3Var, obj3, obj2);
                rzdVar12.y = obj;
                return rzdVar12;
            case 21:
                rzd rzdVar13 = new rzd((byte) 21, ja3Var, obj3, obj2);
                rzdVar13.y = obj;
                return rzdVar13;
            case 22:
                return new rzd(this.y, obj3, obj2, ja3Var, (byte) 22);
            case 23:
                return new rzd(this.y, obj3, obj2, ja3Var, (byte) 23);
            case 24:
                return new rzd(this.y, obj3, obj2, ja3Var, (byte) 24);
            case 25:
                return new rzd((String) obj2, (kie) this.y, (cyf) obj3, ja3Var);
            case 26:
                return new rzd(this.x, (e4a) this.y, (wv0) obj3, (e4a) obj2, ja3Var);
            case 27:
                rzd rzdVar14 = new rzd((byte) 27, ja3Var, obj3, obj2);
                rzdVar14.y = obj;
                return rzdVar14;
            case 28:
                rzd rzdVar15 = new rzd((byte) 28, ja3Var, obj3, obj2);
                rzdVar15.y = obj;
                return rzdVar15;
            default:
                rzd rzdVar16 = new rzd((byte) 29, ja3Var, obj3, obj2);
                rzdVar16.y = obj;
                return rzdVar16;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object acdVar;
        Object value;
        Object value2;
        kie kieVar;
        Object objL;
        j1d j1dVar;
        Object objT;
        Iterable iterable;
        Object value3;
        tme tmeVar;
        Object objT2;
        Object value4;
        Object objW;
        Object acdVar2;
        Object value5;
        Object value6;
        Object value7;
        Object acdVar3;
        Object objJ;
        Object objW2;
        rzd rzdVar = this;
        byte b = rzdVar.w;
        byte b2 = 2;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        Object obj2 = rzdVar.A;
        Object obj3 = rzdVar.z;
        byte b3 = 1;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                wzd wzdVar = (wzd) obj3;
                n5g n5gVar = wzdVar.z;
                boolean z = rzdVar.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        while (true) {
                            Object value8 = n5gVar.getValue();
                            if (n5gVar.i(value8, tyd.a((tyd) value8, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, true, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -1048577, 536870911))) {
                                String str = (String) obj2;
                                kfa kfaVar = wzdVar.m;
                                String str2 = wzdVar.v;
                                int iM = wzdVar.m();
                                rzdVar.y = null;
                                rzdVar.x = true;
                                List list = kfa.r;
                                if (kfaVar.B(str2, iM, str, true, rzdVar) == jc3Var) {
                                    return jc3Var;
                                }
                            } else {
                                rzdVar = this;
                            }
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    acdVar = woiVar;
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                if (!(acdVar instanceof acd)) {
                    do {
                        value2 = n5gVar.getValue();
                    } while (!n5gVar.i(value2, tyd.a((tyd) value2, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -1572865, 536870911)));
                }
                if (dcd.a(acdVar) == null) {
                    return woiVar;
                }
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, tyd.a((tyd) value, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -1048577, 536870911)));
                return woiVar;
            case 1:
                boolean z2 = rzdVar.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ba0 ba0VarW = e77.W(new z34((qx3) rzdVar.y, (byte) 12));
                eld eldVar = new eld((mx6) obj3, (z3e) obj2, b3);
                rzdVar.x = true;
                return ba0VarW.a(eldVar, rzdVar) == jc3Var ? jc3Var : woiVar;
            case 2:
                boolean z3 = rzdVar.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                qx3 qx3Var = (qx3) rzdVar.y;
                int iIndexOf = ((mx6) obj3).indexOf((pl2) obj2);
                rzdVar.x = true;
                return qx3Var.f(iIndexOf, ayc.e0(0.0f, 0.0f, null, 7), rzdVar) == jc3Var ? jc3Var : woiVar;
            case 3:
                bjd bjdVar = (bjd) rzdVar.y;
                boolean z4 = rzdVar.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rzdVar.y = null;
                rzdVar.x = true;
                ((l4e) obj3).b.U(bjdVar, (ArrayList) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 4:
                hc3 hc3Var = (hc3) rzdVar.y;
                boolean z5 = rzdVar.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ba0 ba0VarW2 = e77.W(new ta((d5g) obj3, (byte) 6));
                eld eldVar2 = new eld((yz) obj2, hc3Var, (byte) 3);
                rzdVar.y = null;
                rzdVar.x = true;
                return ba0VarW2.a(eldVar2, rzdVar) == jc3Var ? jc3Var : woiVar;
            case 5:
                SessionWorker sessionWorker = (SessionWorker) obj3;
                boolean z6 = rzdVar.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rbh rbhVar = (rbh) rzdVar.y;
                Context context = sessionWorker.a;
                ja3 ja3Var = null;
                z7 z7Var = new z7(b2, ja3Var, rbhVar, sessionWorker);
                hr hrVar = new hr(rbhVar, sessionWorker, (rc0) obj2, ja3Var, (byte) 11);
                rzdVar.x = true;
                Object objQ = bv3.q(rzdVar, new kd(context, hrVar, z7Var, (ja3) null));
                return objQ == jc3Var ? jc3Var : objQ;
            case 6:
                boolean z7 = rzdVar.x;
                if (!z7) {
                    d26.N(obj);
                    kieVar = (kie) obj3;
                    mi4 mi4Var = kieVar.L;
                    Intent intent = ((ede) ((pfe) obj2)).a;
                    rzdVar.y = kieVar;
                    rzdVar.x = true;
                    objL = ((c46) mi4Var).l(intent, rzdVar);
                    if (objL == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z7) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kieVar = (kie) rzdVar.y;
                    d26.N(obj);
                    objL = obj;
                }
                kieVar.i(((Boolean) objL).booleanValue());
                return woiVar;
            case 7:
                kie kieVar2 = (kie) obj3;
                boolean z8 = rzdVar.x;
                if (!z8) {
                    d26.N(obj);
                    j1d j1dVar2 = new j1d();
                    try {
                        s98 s98Var = kieVar2.M;
                        rzdVar.y = j1dVar2;
                        rzdVar.x = true;
                        s98Var.getClass();
                        Uri uri = Uri.parse((String) obj2);
                        uri.getClass();
                        ay3 ay3Var = xc4.a;
                        objT = i53.T(gx3.u, new o98(s98Var, uri, objArr == true ? 1 : 0, b2), rzdVar);
                        if (objT == jc3Var) {
                            return jc3Var;
                        }
                        j1dVar = j1dVar2;
                    } catch (Throwable th2) {
                        th = th2;
                        j1dVar = j1dVar2;
                        leg.g0(kieVar2.g0.a, "Failed to list local backups", th);
                        j1dVar.q = true;
                        iterable = mp4.q;
                    }
                } else {
                    if (!z8) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j1dVar = (j1d) rzdVar.y;
                    try {
                        d26.N(obj);
                        objT = obj;
                    } catch (Throwable th3) {
                        th = th3;
                        leg.g0(kieVar2.g0.a, "Failed to list local backups", th);
                        j1dVar.q = true;
                        iterable = mp4.q;
                    }
                }
                iterable = (List) objT;
                n5g n5gVar2 = kieVar2.h0;
                do {
                    value3 = n5gVar2.getValue();
                } while (!n5gVar2.i(value3, lhe.a((lhe) value3, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, ayc.k0(iterable), false, null, null, j1dVar.q, false, -1, -1, -1, 12320767)));
                return woiVar;
            case 8:
                boolean z9 = rzdVar.x;
                if (!z9) {
                    d26.N(obj);
                    tmeVar = (tme) obj3;
                    rzdVar.y = tmeVar;
                    rzdVar.x = true;
                    objT2 = ((zy3) obj2).T(rzdVar);
                    if (objT2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z9) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tmeVar = (tme) rzdVar.y;
                    d26.N(obj);
                    objT2 = obj;
                }
                List list2 = (List) objT2;
                tmeVar.getClass();
                if (list2.isEmpty()) {
                    return woiVar;
                }
                edh edhVar = tmeVar.m;
                tmeVar.m = edhVar != null ? edh.a(edhVar, null, false, false, list2, null, null, null, 15871) : null;
                n5g n5gVar3 = tmeVar.i;
                do {
                    value4 = n5gVar3.getValue();
                } while (!n5gVar3.i(value4, ome.b((ome) value4, false, null, 0, null, null, null, null, null, null, null, false, false, true, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, null, false, false, null, null, null, null, null, null, false, null, false, -8193, 16383)));
                tmeVar.i();
                return woiVar;
            case 9:
                bjd bjdVar2 = (bjd) rzdVar.y;
                boolean z10 = rzdVar.x;
                if (z10) {
                    if (z10) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rzdVar.y = null;
                rzdVar.x = true;
                ((ate) obj3).c.U(bjdVar2, (List) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 10:
                bjd bjdVar3 = (bjd) rzdVar.y;
                boolean z11 = rzdVar.x;
                if (!z11) {
                    d26.N(obj);
                    rzdVar.y = null;
                    rzdVar.x = true;
                    objW = ((ate) obj3).b.W(bjdVar3, (cze) obj2, rzdVar);
                    if (objW == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z11) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objW = obj;
                }
                return new Long(((Number) objW).longValue());
            case 11:
                d26.N(obj);
                return new Integer(p7b.l0((v2) rzdVar.y, (tdb) obj3, rzdVar.x, (Integer) obj2, true));
            case 12:
                bze bzeVar = (bze) obj3;
                n5g n5gVar4 = bzeVar.W;
                boolean z12 = rzdVar.x;
                try {
                    if (!z12) {
                        d26.N(obj);
                        do {
                            value7 = n5gVar4.getValue();
                        } while (!n5gVar4.i(value7, nxe.a((nxe) value7, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, true, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -2097153, -1, 67108863)));
                        nx4 nx4Var = (nx4) obj2;
                        kfa kfaVar2 = bzeVar.o;
                        String str3 = bzeVar.F;
                        int i = nx4Var.e;
                        int i2 = nx4Var.a;
                        boolean z13 = ((nxe) n5gVar4.getValue()).k0;
                        rzdVar.y = null;
                        rzdVar.x = true;
                        List list3 = kfa.r;
                        if (kfaVar2.d(str3, i, i2, z13, true, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z12) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    acdVar2 = woiVar;
                    break;
                } catch (Throwable th4) {
                    acdVar2 = new acd(th4);
                }
                if (!(acdVar2 instanceof acd)) {
                    do {
                        value6 = n5gVar4.getValue();
                    } while (!n5gVar4.i(value6, nxe.a((nxe) value6, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -2621441, -1, 67108863)));
                }
                if (dcd.a(acdVar2) == null) {
                    return woiVar;
                }
                do {
                    value5 = n5gVar4.getValue();
                } while (!n5gVar4.i(value5, nxe.a((nxe) value5, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -2097153, -1, 67108863)));
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                boolean z14 = rzdVar.x;
                try {
                    if (!z14) {
                        d26.N(obj);
                        w73 w73Var = (w73) obj3;
                        String str4 = ((bze) obj2).F;
                        wh9 wh9Var = wh9.u;
                        rzdVar.y = null;
                        rzdVar.x = true;
                        objJ = w73Var.J(str4, wh9Var, rzdVar);
                        if (objJ == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z14) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objJ = obj;
                    }
                    acdVar3 = (List) objJ;
                    break;
                } catch (Throwable th5) {
                    acdVar3 = new acd(th5);
                }
                return new dcd(acdVar3);
            case 14:
                return z(obj);
            case 15:
                bjd bjdVar4 = (bjd) rzdVar.y;
                boolean z15 = rzdVar.x;
                if (z15) {
                    if (z15) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rzdVar.y = null;
                rzdVar.x = true;
                ((r1f) obj3).b.U(bjdVar4, (List) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 16:
                return A(obj);
            case 17:
                return B(obj);
            case 18:
                return C(obj);
            case 19:
                return E(obj);
            case 20:
                return F(obj);
            case 21:
                return G(obj);
            case 22:
                return H(obj);
            case 23:
                return I(obj);
            case 24:
                return J(obj);
            case 25:
                return K(obj);
            case 26:
                return L(obj);
            case 27:
                return M(obj);
            case 28:
                return N(obj);
            default:
                bjd bjdVar5 = (bjd) rzdVar.y;
                boolean z16 = rzdVar.x;
                if (!z16) {
                    d26.N(obj);
                    rzdVar.y = null;
                    rzdVar.x = true;
                    objW2 = ((utg) obj3).b.W(bjdVar5, (vtg) obj2, rzdVar);
                    if (objW2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z16) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objW2 = obj;
                }
                return new Long(((Number) objW2).longValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rzd(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rzd(cyf cyfVar, String str, t0g t0gVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 18;
        this.y = cyfVar;
        this.A = str;
        this.z = t0gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rzd(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rzd(String str, kie kieVar, cyf cyfVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 25;
        this.A = str;
        this.y = kieVar;
        this.z = cyfVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rzd(boolean z, e4a e4aVar, wv0 wv0Var, e4a e4aVar2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 26;
        this.x = z;
        this.y = e4aVar;
        this.z = wv0Var;
        this.A = e4aVar2;
    }
}
