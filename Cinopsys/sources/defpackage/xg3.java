package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class xg3 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xg3(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((xg3) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 1:
                return ((xg3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((xg3) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 3:
                return ((xg3) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 4:
                return ((xg3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((xg3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((xg3) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 7:
                return ((xg3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((xg3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((xg3) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 10:
                return ((xg3) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 11:
                return ((xg3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((xg3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((xg3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                return ((xg3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 15:
                return ((xg3) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 16:
                return ((xg3) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 17:
                return ((xg3) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 18:
                return ((xg3) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 19:
                return ((xg3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 20:
                return ((xg3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 21:
                return ((xg3) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 22:
                return ((xg3) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 23:
                return ((xg3) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 24:
                return ((xg3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 25:
                return ((xg3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 26:
                return ((xg3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 27:
                return ((xg3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 28:
                return ((xg3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((xg3) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        Object obj3 = this.z;
        switch (b) {
            case 0:
                xg3 xg3Var = new xg3((byte) 0, ja3Var, (yg3) obj3, (List) obj2);
                xg3Var.y = obj;
                return xg3Var;
            case 1:
                return new xg3((fj3) this.y, (String) obj3, (jg3) obj2, ja3Var, (byte) 1);
            case 2:
                xg3 xg3Var2 = new xg3((byte) 2, ja3Var, (qk3) obj3, (List) obj2);
                xg3Var2.y = obj;
                return xg3Var2;
            case 3:
                xg3 xg3Var3 = new xg3((byte) 3, ja3Var, (qk3) obj3, (rk3) obj2);
                xg3Var3.y = obj;
                return xg3Var3;
            case 4:
                return new xg3((do7) this.y, (yj2) obj3, (e4a) obj2, ja3Var, (byte) 4);
            case 5:
                return new xg3((rg5) this.y, (e4a) obj3, (e4a) obj2, ja3Var, (byte) 5);
            case 6:
                xg3 xg3Var4 = new xg3((byte) 6, ja3Var, (wu4) obj3, (lv4) obj2);
                xg3Var4.y = obj;
                return xg3Var4;
            case 7:
                return new xg3((qx3) this.y, (mpi) obj3, (kpi) obj2, ja3Var, (byte) 7);
            case 8:
                return new xg3((fx4) this.y, (zwh) obj3, (hx4) obj2, ja3Var, (byte) 8);
            case 9:
                xg3 xg3Var5 = new xg3((byte) 9, ja3Var, (m45) obj3, (n45) obj2);
                xg3Var5.y = obj;
                return xg3Var5;
            case 10:
                xg3 xg3Var6 = new xg3((byte) 10, ja3Var, (m45) obj3, (ArrayList) obj2);
                xg3Var6.y = obj;
                return xg3Var6;
            case 11:
                return new xg3((h75) this.y, (qx3) obj3, (e4a) obj2, ja3Var, (byte) 11);
            case 12:
                return new xg3((qx3) this.y, (g75) obj3, (e4a) obj2, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new xg3((x75) this.y, (g75) obj3, (String) obj2, ja3Var, (byte) 13);
            case 14:
                return new xg3((c3a) this.y, (oj5) obj3, (md4) obj2, ja3Var, (byte) 14);
            case 15:
                xg3 xg3Var7 = new xg3((byte) 15, ja3Var, (am5) obj3, (bm5) obj2);
                xg3Var7.y = obj;
                return xg3Var7;
            case 16:
                xg3 xg3Var8 = new xg3((byte) 16, ja3Var, (am5) obj3, (ArrayList) obj2);
                xg3Var8.y = obj;
                return xg3Var8;
            case 17:
                xg3 xg3Var9 = new xg3((byte) 17, ja3Var, (zr5) obj3, (ArrayList) obj2);
                xg3Var9.y = obj;
                return xg3Var9;
            case 18:
                xg3 xg3Var10 = new xg3((byte) 18, ja3Var, (ew5) obj3, (List) obj2);
                xg3Var10.y = obj;
                return xg3Var10;
            case 19:
                xg3 xg3Var11 = new xg3((byte) 19, ja3Var, (c46) obj3, (gt5) obj2);
                xg3Var11.y = obj;
                return xg3Var11;
            case 20:
                xg3 xg3Var12 = new xg3((byte) 20, ja3Var, (c46) obj3, (al) obj2);
                xg3Var12.y = obj;
                return xg3Var12;
            case 21:
                xg3 xg3Var13 = new xg3((byte) 21, ja3Var, (sc6) obj3, (ArrayList) obj2);
                xg3Var13.y = obj;
                return xg3Var13;
            case 22:
                xg3 xg3Var14 = new xg3((byte) 22, ja3Var, (sc6) obj3, (tc6) obj2);
                xg3Var14.y = obj;
                return xg3Var14;
            case 23:
                xg3 xg3Var15 = new xg3((byte) 23, ja3Var, (sc6) obj3, (List) obj2);
                xg3Var15.y = obj;
                return xg3Var15;
            case 24:
                return new xg3((Long) this.y, (ip6) obj3, (ufg) obj2, ja3Var, (byte) 24);
            case 25:
                return new xg3((d5g) this.y, (qx3) obj3, (e4a) obj2, ja3Var, (byte) 25);
            case 26:
                return new xg3((qx3) this.y, (do7) obj3, (e4a) obj2, ja3Var, (byte) 26);
            case 27:
                return new xg3((yz) this.y, (yz) obj3, (e4a) obj2, ja3Var, (byte) 27);
            case 28:
                return new xg3((j87) this.y, (hyd) obj3, (fng) obj2, ja3Var, (byte) 28);
            default:
                return new xg3((fm7) this.y, (d35) obj3, (j56) obj2, ja3Var, (byte) 29);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object objQ;
        Object value2;
        Object value3;
        Object objW;
        Object objV;
        Object objW2;
        Object value4;
        Object value5;
        Object objL;
        Object value6;
        Object objK;
        Object objK2;
        mj4 mj4Var;
        Object objT;
        byte b = this.w;
        byte b2 = 10;
        byte b3 = 4;
        byte b4 = 2;
        woi woiVar = woi.a;
        Object obj2 = this.A;
        jc3 jc3Var = jc3.q;
        Object obj3 = this.z;
        byte b5 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.y;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((yg3) obj3).b.U(bjdVar, (List) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 1:
                fj3 fj3Var = (fj3) this.y;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        objQ = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                n5g n5gVar = fj3Var.i;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, null, null, false, true, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33554303)));
                nma nmaVar = fj3Var.c;
                String str = (String) obj3;
                jg3 jg3Var = (jg3) obj2;
                String str2 = jg3Var.a;
                String str3 = jg3Var.b;
                String str4 = jg3Var.c.q;
                boolean z3 = jg3Var.d;
                boolean z4 = jg3Var.e;
                String str5 = jg3Var.f.q;
                String str6 = jg3Var.g.q;
                this.x = true;
                objQ = nmaVar.q(this, str, str2, str3, str4, str5, str6, z3, z4);
                if (objQ == jc3Var) {
                    return jc3Var;
                }
                qma qmaVar = (qma) objQ;
                if (qmaVar instanceof pma) {
                    n5g n5gVar2 = fj3Var.i;
                    do {
                        value3 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value3, yj3.a((yj3) value3, false, null, null, null, null, false, false, false, false, null, null, null, "List updated", false, false, false, false, false, false, false, false, null, null, null, 33545087)));
                    return woiVar;
                }
                if (!(qmaVar instanceof oma)) {
                    qp3.c();
                    return null;
                }
                n5g n5gVar3 = fj3Var.i;
                do {
                    value2 = n5gVar3.getValue();
                } while (!n5gVar3.i(value2, yj3.a((yj3) value2, false, null, null, null, null, false, false, false, false, null, null, ((oma) qmaVar).a, null, false, false, false, false, false, false, false, false, null, null, null, 33550207)));
                return woiVar;
            case 2:
                bjd bjdVar2 = (bjd) this.y;
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((qk3) obj3).b.U(bjdVar2, (List) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 3:
                bjd bjdVar3 = (bjd) this.y;
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((qk3) obj3).b.V(bjdVar3, (rk3) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 4:
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ba0 ba0VarW = e77.W(new i52((do7) this.y, b3));
                ly0 ly0Var = new ly0((yj2) obj3, (e4a) obj2, b3);
                this.x = true;
                return ba0VarW.a(ly0Var, this) == jc3Var ? jc3Var : woiVar;
            case 5:
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rg5 rg5Var = (rg5) this.y;
                ly0 ly0Var2 = new ly0(obj3, obj2, (byte) 6);
                this.x = true;
                return rg5Var.a(ly0Var2, this) == jc3Var ? jc3Var : woiVar;
            case 6:
                bjd bjdVar4 = (bjd) this.y;
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    objW = ((wu4) obj3).b.W(bjdVar4, (lv4) obj2, this);
                    if (objW == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z9) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objW = obj;
                }
                return new Long(((Number) objW).longValue());
            case 7:
                boolean z10 = this.x;
                if (z10) {
                    if (z10) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ba0 ba0VarW2 = e77.W(new z34((qx3) this.y, b4));
                ly0 ly0Var3 = new ly0(obj3, obj2, (byte) 7);
                this.x = true;
                Object objA = ba0VarW2.a(new b83((Serializable) new m1d(), (sg5) ly0Var3, b4), this);
                if (objA != jc3Var) {
                    objA = woiVar;
                }
                return objA == jc3Var ? jc3Var : woiVar;
            case 8:
                fx4 fx4Var = (fx4) this.y;
                boolean z11 = this.x;
                if (z11) {
                    if (z11) {
                        d26.N(obj);
                        objV = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                xrb xrbVar = fx4Var.g.c;
                this.x = true;
                objV = bf3.v(xrbVar, this);
                if (objV == jc3Var) {
                    return jc3Var;
                }
                zwh zwhVar = (zwh) obj3;
                String strB = zwhVar.l;
                hx4 hx4Var = (hx4) obj2;
                int iOrdinal = ((ws3) objV).ordinal();
                if (iOrdinal == 0) {
                    gu3 gu3Var = gu3.a;
                    fx4Var.a(hx4Var, zwhVar, gu3.B());
                    return woiVar;
                }
                if (iOrdinal == 1) {
                    if (strB == null) {
                        gu3 gu3Var2 = gu3.a;
                        strB = gu3.B();
                    }
                    fx4Var.a(hx4Var, zwhVar, strB);
                    return woiVar;
                }
                if (iOrdinal != 2) {
                    qp3.c();
                    return null;
                }
                eb1 eb1Var = fx4Var.o;
                if (eb1Var != null) {
                    eb1Var.p(hx4Var, zwhVar);
                    return woiVar;
                }
                gu3 gu3Var3 = gu3.a;
                fx4Var.a(hx4Var, zwhVar, gu3.B());
                return woiVar;
            case 9:
                bjd bjdVar5 = (bjd) this.y;
                boolean z12 = this.x;
                if (!z12) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    objW2 = ((m45) obj3).b.W(bjdVar5, (n45) obj2, this);
                    if (objW2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z12) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objW2 = obj;
                }
                return new Long(((Number) objW2).longValue());
            case 10:
                bjd bjdVar6 = (bjd) this.y;
                boolean z13 = this.x;
                if (z13) {
                    if (z13) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((m45) obj3).b.U(bjdVar6, (ArrayList) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 11:
                qx3 qx3Var = (qx3) obj3;
                boolean z14 = this.x;
                if (z14) {
                    if (z14) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                int iIndexOf = ((mx6) ((e4a) obj2).getValue()).indexOf(((h75) this.y).c);
                if (iIndexOf < 0 || iIndexOf == ((c4b) qx3Var.e.u).h() || qx3Var.l.a()) {
                    return woiVar;
                }
                this.x = true;
                return u2b.u(qx3Var, iIndexOf, this) == jc3Var ? jc3Var : woiVar;
            case 12:
                boolean z15 = this.x;
                if (z15) {
                    if (z15) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                qx3 qx3Var2 = (qx3) this.y;
                int iIndexOf2 = ((mx6) ((e4a) obj2).getValue()).indexOf((g75) obj3);
                this.x = true;
                return qx3Var2.f(iIndexOf2, ayc.e0(0.0f, 0.0f, null, 7), this) == jc3Var ? jc3Var : woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                g75 g75Var = (g75) obj3;
                x75 x75Var = (x75) this.y;
                boolean z16 = this.x;
                try {
                    if (!z16) {
                        d26.N(obj);
                        ixb ixbVar = x75Var.d;
                        String str7 = x75Var.h;
                        str7.getClass();
                        this.x = true;
                        objL = ixbVar.f().l(str7, x75.p(g75Var), (String) obj2, this);
                        if (objL == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z16) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objL = obj;
                    }
                    esa esaVar = (esa) objL;
                    String str8 = esaVar.b;
                    if (str8 != null) {
                        x75Var.p.put(g75Var, str8);
                    } else {
                        x75Var.p.remove(g75Var);
                    }
                    n5g n5gVar4 = x75Var.k;
                    do {
                        value6 = n5gVar4.getValue();
                    } while (!n5gVar4.i(value6, x75.s((h75) value6, g75Var, new zh1(esaVar, x75Var, (byte) 23))));
                    return woiVar;
                } catch (dyb unused) {
                    x75Var.p.remove(g75Var);
                    n5g n5gVar5 = x75Var.k;
                    do {
                        value5 = n5gVar5.getValue();
                    } while (!n5gVar5.i(value5, h75.a(x75.s((h75) value5, g75Var, new fw4((byte) 9)), null, null, null, null, null, false, false, null, null, 0, 0, false, null, false, null, false, false, false, false, false, false, true, false, null, 62914559)));
                    return woiVar;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    leg.g0(x75Var.j.a, bjb.p("loading more favourites failed for ", x75Var.h), e2);
                    n5g n5gVar6 = x75Var.k;
                    do {
                        value4 = n5gVar6.getValue();
                    } while (!n5gVar6.i(value4, x75.s((h75) value4, g75Var, new fw4(b2))));
                    return woiVar;
                }
            case 14:
                boolean z17 = this.x;
                if (!z17) {
                    d26.N(obj);
                    this.x = true;
                    if (((c3a) this.y).b((oj5) obj3, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z17) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                md4 md4Var = (md4) obj2;
                if (md4Var == null) {
                    return woiVar;
                }
                md4Var.a();
                return woiVar;
            case 15:
                bjd bjdVar7 = (bjd) this.y;
                boolean z18 = this.x;
                if (z18) {
                    if (z18) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((am5) obj3).b.V(bjdVar7, (bm5) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 16:
                bjd bjdVar8 = (bjd) this.y;
                boolean z19 = this.x;
                if (z19) {
                    if (z19) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((am5) obj3).b.U(bjdVar8, (ArrayList) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 17:
                bjd bjdVar9 = (bjd) this.y;
                boolean z20 = this.x;
                if (z20) {
                    if (z20) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((zr5) obj3).b.U(bjdVar9, (ArrayList) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 18:
                bjd bjdVar10 = (bjd) this.y;
                boolean z21 = this.x;
                if (z21) {
                    if (z21) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((ew5) obj3).b.U(bjdVar10, (List) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 19:
                c46 c46Var = (c46) obj3;
                gt5 gt5Var = (gt5) obj2;
                hc3 hc3Var = (hc3) this.y;
                boolean z22 = this.x;
                try {
                    if (!z22) {
                        d26.N(obj);
                        this.y = hc3Var;
                        this.x = true;
                        objK = c46Var.k(this);
                        if (objK == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z22) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objK = obj;
                    }
                    String str9 = (String) objK;
                    if (str9 == null) {
                        gt5Var.j(null);
                        return woiVar;
                    }
                    c46Var.e.getClass();
                    gt5Var.j(d46.d(str9));
                    return woiVar;
                } catch (Exception e3) {
                    leg.g0(c46.n.a, "Failed to fetch backup info", e3);
                    gt5Var.j(null);
                    return woiVar;
                }
            case 20:
                al alVar = (al) obj2;
                c46 c46Var2 = (c46) obj3;
                hc3 hc3Var2 = (hc3) this.y;
                boolean z23 = this.x;
                try {
                    if (!z23) {
                        d26.N(obj);
                        this.y = hc3Var2;
                        this.x = true;
                        objK2 = c46Var2.k(this);
                        if (objK2 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z23) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objK2 = obj;
                    }
                    String str10 = (String) objK2;
                    if (str10 == null) {
                        alVar.j(null);
                        return woiVar;
                    }
                    c46Var2.e.getClass();
                    ni4 ni4VarA0 = sy1.a0(d46.e(d46.a(str10)));
                    if (ni4VarA0 == null) {
                        mj4Var = null;
                    } else {
                        mj4Var = new mj4(ni4VarA0.c, ni4VarA0.d, ni4VarA0.a, ni4VarA0.b, ni4VarA0.e);
                    }
                    alVar.j(mj4Var);
                    return woiVar;
                } catch (Exception e4) {
                    leg.g0(c46.n.a, "Failed to fetch legacy backup info", e4);
                    alVar.j(null);
                    return woiVar;
                }
            case 21:
                bjd bjdVar11 = (bjd) this.y;
                boolean z24 = this.x;
                if (z24) {
                    if (z24) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((sc6) obj3).d.U(bjdVar11, (ArrayList) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 22:
                bjd bjdVar12 = (bjd) this.y;
                boolean z25 = this.x;
                if (z25) {
                    if (z25) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((sc6) obj3).b.V(bjdVar12, (tc6) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 23:
                bjd bjdVar13 = (bjd) this.y;
                boolean z26 = this.x;
                if (z26) {
                    if (z26) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((sc6) obj3).b.U(bjdVar13, (List) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 24:
                ip6 ip6Var = (ip6) obj3;
                boolean z27 = this.x;
                if (!z27) {
                    d26.N(obj);
                    xw2 xw2Var = uk4.t;
                    long jE0 = bki.e0(((Long) this.y).longValue(), yk4.MILLISECONDS);
                    this.x = true;
                    if (bf3.q(jE0, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z27) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ip6Var.getClass();
                nli nliVar = ip6Var.a;
                String strC = nliVar.c();
                Map map = (Map) ip6Var.f.d(un6.a);
                uq6 uq6Var = (uq6) (map != null ? map.get(tq6.a) : null);
                sp6 sp6Var = new sp6(strC, uq6Var != null ? uq6Var.a : null, null);
                ff8 ff8Var = xq6.a;
                if (v7h.d0(ff8Var)) {
                    ff8Var.i("Request timeout: " + nliVar);
                }
                String message = sp6Var.getMessage();
                message.getClass();
                ((ufg) obj2).l(v76.b(message, sp6Var));
                return woiVar;
            case 25:
                boolean z28 = this.x;
                if (z28) {
                    if (z28) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rg5 rg5VarA0 = leg.a0(e77.W(new ta((d5g) this.y, (byte) 5)));
                hu6 hu6Var = new hu6((qx3) obj3, (e4a) obj2, null);
                this.x = true;
                return ual.u(rg5VarA0, hu6Var, this) == jc3Var ? jc3Var : woiVar;
            case 26:
                boolean z29 = this.x;
                if (z29) {
                    if (z29) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rg5 rg5VarA1 = leg.a0(e77.W(new z34((qx3) this.y, b3)));
                p12 p12Var = new p12((byte) 8, ja3Var, obj3, obj2);
                this.x = true;
                return ual.u(rg5VarA1, p12Var, this) == jc3Var ? jc3Var : woiVar;
            case 27:
                boolean z30 = this.x;
                if (z30) {
                    if (z30) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ba0 ba0VarW3 = e77.W(new ik5((yz) this.y, (yz) obj3, b2));
                ze2 ze2Var = new ze2((e4a) obj2, b4);
                this.x = true;
                Object objA2 = ba0VarW3.a(new b83((Serializable) new m1d(), (sg5) ze2Var, b4), this);
                if (objA2 != jc3Var) {
                    objA2 = woiVar;
                }
                return objA2 == jc3Var ? jc3Var : woiVar;
            case 28:
                fng fngVar = (fng) obj2;
                j87 j87Var = (j87) this.y;
                boolean z31 = this.x;
                if (z31) {
                    if (z31) {
                        d26.N(obj);
                        objT = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                mi4 mi4Var = j87Var.b;
                this.x = true;
                objT = ((c46) mi4Var).t(this);
                if (objT == jc3Var) {
                    return jc3Var;
                }
                li4 li4Var = (li4) objT;
                if (li4Var instanceof ki4) {
                    ((hyd) obj3).j(((ki4) li4Var).a);
                    return woiVar;
                }
                if (e77.i(li4Var, ji4.a)) {
                    j87Var.e(fngVar, true);
                    return woiVar;
                }
                if (e77.i(li4Var, ii4.a)) {
                    j87Var.e(fngVar, false);
                    return woiVar;
                }
                qp3.c();
                return null;
            default:
                d35 d35Var = (d35) obj3;
                fm7 fm7Var = (fm7) this.y;
                f4b f4bVar = fm7Var.j;
                boolean z32 = this.x;
                try {
                    if (!z32) {
                        d26.N(obj);
                        yz yzVar = fm7Var.q;
                        Float f = new Float(d35Var.a);
                        id5 id5Var = d35Var.b;
                        dm7 dm7Var = new dm7((j56) obj2, fm7Var, b5);
                        this.x = true;
                        if (yz.a(yzVar, f, id5Var, null, dm7Var, this, 4) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z32) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    fm7Var.k.setValue(Boolean.TRUE);
                    f4bVar.setValue(Boolean.FALSE);
                    return woiVar;
                } catch (Throwable th) {
                    f4bVar.setValue(Boolean.FALSE);
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xg3(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
    }
}
