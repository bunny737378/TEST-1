package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class eld implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public eld(j1d j1dVar, sg5 sg5Var) {
        this.q = (byte) 8;
        this.u = j1dVar;
        this.t = sg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i, ja3 ja3Var) {
        y4g y4gVar;
        if (ja3Var instanceof y4g) {
            y4gVar = (y4g) ja3Var;
            int i2 = y4gVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                y4gVar.x = i2 - Integer.MIN_VALUE;
            } else {
                y4gVar = new y4g(this, ja3Var);
            }
        } else {
            y4gVar = new y4g(this, ja3Var);
        }
        Object obj = y4gVar.v;
        int i3 = y4gVar.x;
        woi woiVar = woi.a;
        if (i3 != 0) {
            if (i3 == 1) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        if (i > 0) {
            j1d j1dVar = (j1d) this.u;
            if (!j1dVar.q) {
                j1dVar.q = true;
                sg5 sg5Var = (sg5) this.t;
                y4gVar.x = 1;
                Object objM = sg5Var.m(mqe.q, y4gVar);
                jc3 jc3Var = jc3.q;
                if (objM == jc3Var) {
                    return jc3Var;
                }
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:158:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x0180  */
    /* JADX WARN: Code duplicated, block: B:89:0x01db  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        dld dldVar;
        int i;
        ef6 ef6Var;
        snf snfVar;
        ewf ewfVar;
        mbg mbgVar;
        sg5 sg5Var;
        ls9 ls9Var;
        byte b = this.q;
        jc3 jc3Var = jc3.q;
        Object obj2 = null;
        woi woiVar = woi.a;
        Object obj3 = this.u;
        Object obj4 = this.t;
        switch (b) {
            case 0:
                if (ja3Var instanceof dld) {
                    dldVar = (dld) ja3Var;
                    int i2 = dldVar.w;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        dldVar.w = i2 - Integer.MIN_VALUE;
                    } else {
                        dldVar = new dld(this, ja3Var);
                    }
                } else {
                    dldVar = new dld(this, ja3Var);
                }
                Object obj5 = dldVar.v;
                int i3 = dldVar.w;
                if (i3 == 0) {
                    d26.N(obj5);
                    sg5 sg5Var2 = (sg5) obj4;
                    for (Object obj6 : (List) obj) {
                        if (e77.i(((yld) obj6).b, ((jld) obj3).b.a)) {
                            obj2 = obj6;
                            dldVar.w = 1;
                            if (sg5Var2.m(obj2, dldVar) == jc3Var) {
                                return jc3Var;
                            }
                        }
                    }
                    dldVar.w = 1;
                    if (sg5Var2.m(obj2, dldVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i3 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj5);
                }
                return woiVar;
            case 1:
                pl2 pl2Var = (pl2) ql2.N0(((Number) obj).intValue(), (mx6) obj4);
                if (pl2Var != null) {
                    z3e z3eVar = (z3e) obj3;
                    n5g n5gVar = z3eVar.J;
                    if (((p2e) n5gVar.getValue()).n != pl2Var) {
                        while (true) {
                            Object value = n5gVar.getValue();
                            pl2 pl2Var2 = pl2Var;
                            if (!n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, null, null, null, null, null, null, null, null, pl2Var2, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -16393, 16383))) {
                                pl2Var = pl2Var2;
                            } else if (z3eVar.H) {
                                bre breVar = (bre) ((p2e) n5gVar.getValue()).j.get(pl2Var2);
                                if (breVar == null || ((i = breVar.a) == 0 && !breVar.c)) {
                                    z3eVar.q(pl2Var2, 1);
                                } else if (i > 0) {
                                    z3eVar.i(pl2Var2);
                                }
                            }
                        }
                    }
                }
                return woiVar;
            case 2:
                pe6 pe6Var = (pe6) ql2.N0(((Number) obj).intValue(), (List) obj4);
                if (pe6Var != null) {
                    z3e z3eVar2 = (z3e) obj3;
                    n5g n5gVar2 = z3eVar2.J;
                    if (((p2e) n5gVar2.getValue()).C != pe6Var) {
                        while (true) {
                            Object value2 = n5gVar2.getValue();
                            pe6 pe6Var2 = pe6Var;
                            if (!n5gVar2.i(value2, p2e.a((p2e) value2, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, pe6Var2, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -536870921, 16383))) {
                                pe6Var = pe6Var2;
                            } else if (!z3eVar2.G && ((ef6Var = (ef6) ((p2e) n5gVar2.getValue()).u.get(pe6Var2)) == null || (ef6Var.c == 0 && !ef6Var.e))) {
                                z3eVar2.o(pe6Var2, 1);
                            }
                        }
                    }
                }
                return woiVar;
            case 3:
                rma rmaVar = (rma) obj;
                long j = rmaVar.a;
                yz yzVar = (yz) obj4;
                if ((((rma) yzVar.d()).a & 9223372034707292159L) == 9205357640488583168L || (9223372034707292159L & j) == 9205357640488583168L || Float.intBitsToFloat((int) (((rma) yzVar.d()).a & 4294967295L)) == Float.intBitsToFloat((int) (4294967295L & j))) {
                    Object objF = yzVar.f(ja3Var, rmaVar);
                    return objF == jc3Var ? objF : woiVar;
                }
                i53.A((hc3) obj3, null, null, new iu6(yzVar, j, null, (byte) 3), 3);
                return woiVar;
            case 4:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                j1d j1dVar = (j1d) obj4;
                if (!zBooleanValue && j1dVar.q) {
                    ((cpe) obj3).d();
                }
                j1dVar.q = zBooleanValue;
                return woiVar;
            case 5:
                if (ja3Var instanceof snf) {
                    snfVar = (snf) ja3Var;
                    int i4 = snfVar.w;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        snfVar.w = i4 - Integer.MIN_VALUE;
                    } else {
                        snfVar = new snf(this, ja3Var);
                    }
                } else {
                    snfVar = new snf(this, ja3Var);
                }
                Object obj7 = snfVar.v;
                int i5 = snfVar.w;
                if (i5 == 0) {
                    d26.N(obj7);
                    Object objC = ((t3a) obj).c(((cof) obj3).b);
                    snfVar.w = 1;
                    if (((sg5) obj4).m(objC, snfVar) == jc3Var) {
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
            case 6:
                if (ja3Var instanceof ewf) {
                    ewfVar = (ewf) ja3Var;
                    int i6 = ewfVar.w;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        ewfVar.w = i6 - Integer.MIN_VALUE;
                    } else {
                        ewfVar = new ewf(this, ja3Var);
                    }
                } else {
                    ewfVar = new ewf(this, ja3Var);
                }
                Object obj8 = ewfVar.v;
                int i7 = ewfVar.w;
                if (i7 == 0) {
                    d26.N(obj8);
                    sg5 sg5Var3 = (sg5) obj4;
                    for (Object obj9 : (List) obj) {
                        if (e77.i(((jwf) obj9).b, ((hwf) obj3).b.a)) {
                            obj2 = obj9;
                            ewfVar.w = 1;
                            if (sg5Var3.m(obj2, ewfVar) == jc3Var) {
                                return jc3Var;
                            }
                        }
                    }
                    ewfVar.w = 1;
                    if (sg5Var3.m(obj2, ewfVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i7 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj8);
                }
                return woiVar;
            case 7:
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(c2i.C((x0g) it.next()));
                }
                ((t0g) obj4).h((i0g) obj3, new nu(arrayList, (byte) 13));
                return woiVar;
            case 8:
                return a(((Number) obj).intValue(), ja3Var);
            case 9:
                nbg nbgVar = (nbg) obj3;
                if (ja3Var instanceof mbg) {
                    mbgVar = (mbg) ja3Var;
                    int i8 = mbgVar.w;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        mbgVar.w = i8 - Integer.MIN_VALUE;
                    } else {
                        mbgVar = new mbg(this, ja3Var);
                    }
                } else {
                    mbgVar = new mbg(this, ja3Var);
                }
                Object objE = mbgVar.v;
                int i9 = mbgVar.w;
                if (i9 != 0) {
                    if (i9 == 1) {
                        ls9Var = mbgVar.z;
                        sg5Var = mbgVar.x;
                        d26.N(objE);
                    } else {
                        if (i9 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(objE);
                    }
                    return woiVar;
                }
                d26.N(objE);
                sg5Var = (sg5) obj4;
                k3b k3bVar = (k3b) obj;
                ls9Var = (ls9) k3bVar.q;
                if (!((Boolean) k3bVar.t).booleanValue()) {
                    int i10 = ls9Var.c;
                    mbgVar.x = sg5Var;
                    mbgVar.z = ls9Var;
                    mbgVar.w = 1;
                    objE = nbgVar.e(i10, mbgVar);
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                }
                mbgVar.x = null;
                mbgVar.z = null;
                mbgVar.w = 2;
                if (sg5Var.m(ls9Var, mbgVar) == jc3Var) {
                    return jc3Var;
                }
                return woiVar;
                Integer num = (Integer) objE;
                if (num != null) {
                    int iIntValue = num.intValue();
                    n5g n5gVar3 = nbgVar.e;
                    Integer num2 = new Integer(iIntValue);
                    n5gVar3.getClass();
                    n5gVar3.n(null, num2);
                }
                mbgVar.x = null;
                mbgVar.z = null;
                mbgVar.w = 2;
                if (sg5Var.m(ls9Var, mbgVar) == jc3Var) {
                    return jc3Var;
                }
                return woiVar;
            case 10:
                rma rmaVar2 = (rma) obj;
                long j2 = rmaVar2.a;
                j2h j2hVar = (j2h) obj4;
                yz yzVar2 = j2hVar.N;
                if ((((rma) yzVar2.d()).a & 9223372034707292159L) == 9205357640488583168L || (9223372034707292159L & j2) == 9205357640488583168L || Float.intBitsToFloat((int) (((rma) yzVar2.d()).a & 4294967295L)) == Float.intBitsToFloat((int) (4294967295L & j2))) {
                    Object objF2 = yzVar2.f(ja3Var, rmaVar2);
                    return objF2 == jc3Var ? objF2 : woiVar;
                }
                i53.A((hc3) obj3, null, null, new jz((byte) 5, j2, null, j2hVar), 3);
                return woiVar;
            default:
                s57 s57Var = (s57) obj;
                m1d m1dVar = (m1d) obj4;
                if (s57Var instanceof oqb) {
                    m1dVar.q++;
                } else if ((s57Var instanceof pqb) || (s57Var instanceof nqb)) {
                    m1dVar.q--;
                }
                boolean z = m1dVar.q > 0;
                n8h n8hVar = (n8h) obj3;
                if (n8hVar.J != z) {
                    n8hVar.J = z;
                    bf3.L(n8hVar);
                }
                return woiVar;
        }
    }

    public /* synthetic */ eld(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
