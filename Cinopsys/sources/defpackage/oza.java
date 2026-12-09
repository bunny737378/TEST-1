package defpackage;

import android.database.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class oza extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public boolean x;
    public Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oza(cyf cyfVar, String str, qza qzaVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 9;
        this.y = cyfVar;
        this.A = str;
        this.z = qzaVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3.q;
            case 1:
                return ((oza) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 2:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((oza) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 6:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((oza) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 9:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                return ((oza) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 15:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 16:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 17:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 18:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 19:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 20:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 21:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 22:
                return ((oza) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 23:
                return ((oza) v((ja3) obj2, (krd) obj)).x(woiVar);
            case 24:
                return ((oza) v((ja3) obj2, (hqd) obj)).x(woiVar);
            case 25:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 26:
                return ((oza) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 27:
                return ((oza) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 28:
                return ((oza) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                return ((oza) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        Object obj3 = this.z;
        switch (b) {
            case 0:
                return new oza((n5g) this.y, (qza) obj3, (rxa) obj2, ja3Var, (byte) 0);
            case 1:
                oza ozaVar = new oza((byte) 1, ja3Var, obj3, obj2);
                ozaVar.y = obj;
                return ozaVar;
            case 2:
                return new oza((igb) this.y, (gc5) obj3, (e4a) obj2, ja3Var, (byte) 2);
            case 3:
                oza ozaVar2 = new oza((byte) 3, ja3Var, obj3, obj2);
                ozaVar2.y = obj;
                return ozaVar2;
            case 4:
                oza ozaVar3 = new oza((byte) 4, ja3Var, obj3, obj2);
                ozaVar3.y = obj;
                return ozaVar3;
            case 5:
                oza ozaVar4 = new oza((byte) 5, ja3Var, obj3, obj2);
                ozaVar4.y = obj;
                return ozaVar4;
            case 6:
                return new oza((byte) 6, ja3Var, obj3, obj2);
            case 7:
                return new oza((inb) this.y, (j1d) obj3, (o1d) obj2, ja3Var, (byte) 7);
            case 8:
                oza ozaVar5 = new oza((byte) 8, ja3Var, obj3, obj2);
                ozaVar5.y = obj;
                return ozaVar5;
            case 9:
                return new oza((cyf) this.y, (String) obj2, (qza) obj3, ja3Var);
            case 10:
                return new oza((List) this.y, (qx3) obj3, (gt5) obj2, ja3Var, (byte) 10);
            case 11:
                return new oza((ooe) this.y, (List) obj3, (qx3) obj2, ja3Var, (byte) 11);
            case 12:
                return new oza((yec) this.y, (String) obj3, (z2c) obj2, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new oza((yec) this.y, (ev1) obj3, (String) obj2, ja3Var, (byte) 13);
            case 14:
                oza ozaVar6 = new oza((byte) 14, ja3Var, obj3, obj2);
                ozaVar6.y = obj;
                return ozaVar6;
            case 15:
                return new oza((qnc) this.y, (snc) obj3, (e4a) obj2, ja3Var, (byte) 15);
            case 16:
                return new oza((yz) this.y, (k1d) obj3, (ok5) obj2, ja3Var, (byte) 16);
            case 17:
                oza ozaVar7 = new oza((byte) 17, ja3Var, obj3, obj2);
                ozaVar7.y = obj;
                return ozaVar7;
            case 18:
                oza ozaVar8 = new oza((byte) 18, ja3Var, obj3, obj2);
                ozaVar8.y = obj;
                return ozaVar8;
            case 19:
                return new oza((u6d) this.y, (s6d) obj3, (mx6) obj2, ja3Var, (byte) 19);
            case 20:
                return new oza((u6d) this.y, (s6d) obj3, (deb) obj2, ja3Var, (byte) 20);
            case 21:
                return new oza((l8d) this.y, (e4a) obj3, (e4a) obj2, ja3Var, (byte) 21);
            case 22:
                oza ozaVar9 = new oza((byte) 22, ja3Var, obj3, obj2);
                ozaVar9.y = obj;
                return ozaVar9;
            case 23:
                oza ozaVar10 = new oza((byte) 23, ja3Var, obj3, obj2);
                ozaVar10.y = obj;
                return ozaVar10;
            case 24:
                oza ozaVar11 = new oza((byte) 24, ja3Var, obj3, obj2);
                ozaVar11.y = obj;
                return ozaVar11;
            case 25:
                return new oza((do7) this.y, (e4a) obj3, (e4a) obj2, ja3Var, (byte) 25);
            case 26:
                return new oza((xtd) this.y, (String) obj3, (qh9) obj2, ja3Var, (byte) 26);
            case 27:
                oza ozaVar12 = new oza((byte) 27, ja3Var, obj3, obj2);
                ozaVar12.y = obj;
                return ozaVar12;
            case 28:
                oza ozaVar13 = new oza((byte) 28, ja3Var, obj3, obj2);
                ozaVar13.y = obj;
                return ozaVar13;
            default:
                oza ozaVar14 = new oza((byte) 29, ja3Var, obj3, obj2);
                ozaVar14.y = obj;
                return ozaVar14;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objW;
        Object objI;
        Object acdVar;
        Object value;
        Object acdVar2;
        o1d o1dVar;
        Object objA;
        Object value2;
        Object value3;
        lcc lccVar;
        Object value4;
        lcc lccVar2;
        Object objT;
        Object objW2;
        Object objW3;
        byte b = this.w;
        byte b2 = 4;
        byte b3 = 27;
        boolean z = false;
        Object obj2 = woi.a;
        Object obj3 = this.A;
        Object obj4 = this.z;
        jc3 jc3Var = jc3.q;
        byte b4 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z2 = this.x;
                if (z2) {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        d26.N(obj);
                    }
                    return null;
                }
                d26.N(obj);
                n5g n5gVar = (n5g) this.y;
                it7 it7Var = new it7((byte) 29, ja3Var, (qza) obj4, (rxa) obj3);
                n5gVar.getClass();
                this.x = true;
                if (ual.u(n5gVar, it7Var, this) == jc3Var) {
                    return jc3Var;
                }
                ds.r("SharedFlow never completes, this call should never return.");
                return null;
            case 1:
                bjd bjdVar = (bjd) this.y;
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    objW = ((jbb) obj4).b.W(bjdVar, (jgb) obj3, this);
                    if (objW == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objW = obj;
                }
                return new Long(((Number) objW).longValue());
            case 2:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    this.x = true;
                    objI = ((igb) this.y).i((gc5) obj4, this);
                    if (objI == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objI = obj;
                }
                snc sncVar = (snc) objI;
                if (sncVar == null) {
                    return obj2;
                }
                ((e4a) obj3).setValue(sncVar);
                return obj2;
            case 3:
                String str = (String) obj3;
                igb igbVar = (igb) obj4;
                boolean z5 = this.x;
                try {
                    if (!z5) {
                        d26.N(obj);
                        kfa kfaVar = igbVar.d;
                        this.y = null;
                        this.x = true;
                        if (kfaVar.j(this, str, true) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z5) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    acdVar = obj2;
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                Throwable thA = dcd.a(acdVar);
                if (thA != null) {
                    leg.g0(igbVar.j.a, "deletePersonNote failed for ".concat(str), thA);
                }
                n5g n5gVar2 = igbVar.m;
                do {
                    value = n5gVar2.getValue();
                } while (!n5gVar2.i(value, bgb.a((bgb) value, false, null, null, null, null, null, null, null, false, null, false, false, false, false, false, false, false, null, 522239)));
                return obj2;
            case 4:
                String str2 = (String) obj3;
                vgb vgbVar = (vgb) obj4;
                boolean z6 = this.x;
                try {
                    if (!z6) {
                        d26.N(obj);
                        kfa kfaVar2 = vgbVar.d;
                        this.y = null;
                        this.x = true;
                        if (kfaVar2.j(this, str2, true) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z6) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    acdVar2 = obj2;
                    break;
                } catch (Throwable th2) {
                    acdVar2 = new acd(th2);
                }
                Throwable thA2 = dcd.a(acdVar2);
                if (thA2 != null) {
                    leg.g0(vgbVar.j.a, "deletePersonNote failed for ".concat(str2), thA2);
                }
                vgbVar.e();
                return obj2;
            case 5:
                bjd bjdVar2 = (bjd) this.y;
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    return ((rhb) obj4).b.J(bjdVar2, (List) obj3, this) == jc3Var ? jc3Var : obj2;
                }
                if (z7) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    o1dVar = (o1d) obj4;
                    this.y = o1dVar;
                    this.x = true;
                    objA = ((ymb) obj3).a(this);
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z8) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    o1dVar = (o1d) this.y;
                    d26.N(obj);
                    objA = obj;
                }
                o1dVar.q = objA;
                return obj2;
            case 7:
                boolean z9 = this.x;
                try {
                    if (!z9) {
                        d26.N(obj);
                        inb inbVar = (inb) this.y;
                        boolean z10 = ((j1d) obj4).q;
                        this.x = true;
                        if (inbVar.f(z10, this) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z9) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (SQLException e) {
                    Throwable th3 = (Throwable) ((o1d) obj3).q;
                    if (th3 == null) {
                        throw e;
                    }
                    gq4.G(th3, e);
                    return obj2;
                }
            case 8:
                bjd bjdVar3 = (bjd) this.y;
                boolean z11 = this.x;
                if (z11) {
                    if (z11) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((stb) obj4).b.U(bjdVar3, (List) obj3);
                return obj2 == jc3Var ? jc3Var : obj2;
            case 9:
                boolean z12 = this.x;
                if (!z12) {
                    d26.N(obj);
                    this.x = true;
                    if (cyf.b((cyf) this.y, (String) obj3, null, null, this, 14) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z12) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                n5g n5gVar3 = ((qza) obj4).L;
                do {
                    value2 = n5gVar3.getValue();
                } while (!n5gVar3.i(value2, pxa.a((pxa) value2, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -1, 33554427)));
                return obj2;
            case 10:
                boolean z13 = this.x;
                if (z13) {
                    if (z13) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ba0 ba0VarW = e77.W(new d8c((List) this.y, (qx3) obj4, (byte) 5));
                m7 m7Var = new m7((gt5) obj3, (byte) 12);
                this.x = true;
                return ba0VarW.a(m7Var, this) == jc3Var ? jc3Var : obj2;
            case 11:
                boolean z14 = this.x;
                if (z14) {
                    if (!z14) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        d26.N(obj);
                    }
                    return null;
                }
                d26.N(obj);
                ooe ooeVar = (ooe) this.y;
                if (ooeVar == null) {
                    return obj2;
                }
                ly0 ly0Var = new ly0((List) obj4, (qx3) obj3, b3);
                this.x = true;
                if (ooeVar.a(ly0Var, this) == jc3Var) {
                    return jc3Var;
                }
                qp3.j();
                return null;
            case 12:
                boolean z15 = this.x;
                if (!z15) {
                    d26.N(obj);
                    String strName = ((izb) ((z2c) obj3)).a.name();
                    this.x = true;
                    return ((yec) this.y).h.v((String) obj4, strName, this) == jc3Var ? jc3Var : obj2;
                }
                if (z15) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ev1 ev1Var = (ev1) obj4;
                String str3 = (String) obj3;
                yec yecVar = (yec) this.y;
                n5g n5gVar4 = yecVar.R;
                boolean z16 = this.x;
                try {
                    if (!z16) {
                        d26.N(obj);
                        do {
                            value4 = n5gVar4.getValue();
                            lccVar2 = (lcc) value4;
                        } while (!n5gVar4.i(value4, lcc.b(lccVar2, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, lccVar2.g0.d(str3), false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1073741825, -1, -1, 7)));
                        fx4 fx4Var = yecVar.x;
                        String str4 = ev1Var.a;
                        String str5 = ev1Var.c;
                        hx4 hx4Var = new hx4(str4, str5, ev1Var.i, dvf.t, ev1Var.f, ev1Var.e, ev1Var.b, ev1Var.d, str5, 1984);
                        Integer num = new Integer(ev1Var.j);
                        this.x = true;
                        if (fx4Var.o(hx4Var, num, 0, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z16) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    break;
                } catch (Exception unused) {
                }
                do {
                    value3 = n5gVar4.getValue();
                    lccVar = (lcc) value3;
                } while (!n5gVar4.i(value3, lcc.b(lccVar, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, lccVar.g0.l(str3), false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1073741825, -1, -1, 7)));
                return obj2;
            case 14:
                bjd bjdVar4 = (bjd) this.y;
                boolean z17 = this.x;
                if (z17) {
                    if (z17) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((mgc) obj4).b.U(bjdVar4, (pw7) obj3);
                return obj2 == jc3Var ? jc3Var : obj2;
            case 15:
                boolean z18 = this.x;
                if (z18) {
                    if (z18) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                qnc qncVar = (qnc) this.y;
                snc sncVar2 = (snc) obj4;
                wh9 wh9Var = sncVar2.b;
                String str6 = sncVar2.a;
                qncVar.getClass();
                wh9Var.getClass();
                str6.getClass();
                wh9 wh9Var2 = wh9.t;
                kfa kfaVar3 = qncVar.m;
                c83 c83VarL = wh9Var == wh9Var2 ? kfaVar3.b.l(wh9Var2, str6) : kfaVar3.v(str6);
                ze2 ze2Var = new ze2((e4a) obj3, b2);
                this.x = true;
                return c83VarL.a(ze2Var, this) == jc3Var ? jc3Var : obj2;
            case 16:
                boolean z19 = this.x;
                if (z19) {
                    if (z19) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yz yzVar = (yz) this.y;
                Float f = new Float(((Number) ((ok5) obj3).b()).floatValue() * (((float) Math.ceil(((k1d) obj4).q)) - 0.5f));
                x3g x3gVarE0 = ayc.e0(0.85f, 320.0f, null, 4);
                this.x = true;
                return yz.a(yzVar, f, x3gVarE0, null, null, this, 12) == jc3Var ? jc3Var : obj2;
            case 17:
                kv6 kv6Var = (kv6) obj3;
                bzc bzcVar = (bzc) obj4;
                hc3 hc3Var = (hc3) this.y;
                boolean z20 = this.x;
                if (z20) {
                    if (z20) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                az3 az3VarC = i53.c(hc3Var, (yb3) bzcVar.a.c.getValue(), new zyc(bzcVar, kv6Var, ja3Var, b4), 2);
                gi2 gi2Var = kv6Var.c;
                zy3 zy3VarE = (gi2Var instanceof l0j ? rqh.y(((l0j) gi2Var).getView()).a(az3VarC) : new vjk(az3VarC)).e();
                this.y = null;
                this.x = true;
                Object objT2 = zy3VarE.T(this);
                return objT2 == jc3Var ? jc3Var : objT2;
            case 18:
                boolean z21 = this.x;
                if (!z21) {
                    d26.N(obj);
                    hc3 hc3Var2 = (hc3) this.y;
                    ArrayList arrayList = (ArrayList) obj4;
                    k3d k3dVar = (k3d) obj3;
                    ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        arrayList2.add(i53.c(hc3Var2, null, new lbc((byte) 6, ja3Var, (Object) k3dVar, obj5), 3));
                    }
                    this.x = true;
                    objT = jn4.t(arrayList2, this);
                    if (objT == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z21) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objT = obj;
                }
                Iterable iterable = (Iterable) objT;
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    z = true;
                } else {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (!((Boolean) it.next()).booleanValue()) {
                        }
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            case 19:
                boolean z22 = this.x;
                if (z22) {
                    if (z22) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                s24 s24Var = ((u6d) this.y).b;
                boolean z23 = ((s6d) obj4).a;
                String strR0 = ql2.R0((mx6) obj3, ",", null, null, new ysc((byte) 19), 30);
                this.x = true;
                return s24Var.h(this, strR0, z23) == jc3Var ? jc3Var : obj2;
            case 20:
                boolean z24 = this.x;
                if (z24) {
                    if (z24) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                s24 s24Var2 = ((u6d) this.y).b;
                boolean z25 = ((s6d) obj4).a;
                String strR1 = ql2.R0((deb) obj3, ",", null, null, new ysc((byte) 20), 30);
                this.x = true;
                return s24Var2.g(this, strR1, z25) == jc3Var ? jc3Var : obj2;
            case 21:
                e4a e4aVar = (e4a) obj3;
                l8d l8dVar = (l8d) this.y;
                boolean z26 = this.x;
                if (z26) {
                    if (z26) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                long jH = rma.h(((rma) ((e4a) obj4).getValue()).a, ((rma) l8dVar.c.b()).a);
                long jI = xg7.I((((int) (((a57) e4aVar.getValue()).a >> 32)) / 2.0f) + rma.f(jH), (((int) (((a57) e4aVar.getValue()).a & 4294967295L)) / 2.0f) + rma.g(jH));
                z8d z8dVar = l8dVar.a;
                String str7 = l8dVar.b;
                this.x = true;
                return z8dVar.g(jI, this, str7) == jc3Var ? jc3Var : obj2;
            case 22:
                bjd bjdVar5 = (bjd) this.y;
                boolean z27 = this.x;
                if (!z27) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    objW2 = ((tkd) obj4).b.W(bjdVar5, (yld) obj3, this);
                    if (objW2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z27) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objW2 = obj;
                }
                return new Long(((Number) objW2).longValue());
            case 23:
                krd krdVar = (krd) this.y;
                boolean z28 = this.x;
                if (z28) {
                    if (z28) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                xva xvaVar = new xva(krdVar, (nrd) obj3, b3);
                this.y = null;
                this.x = true;
                return ((kd) obj4).p(xvaVar, this) == jc3Var ? jc3Var : obj2;
            case 24:
                hqd hqdVar = (hqd) this.y;
                boolean z29 = this.x;
                if (z29) {
                    if (z29) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                nrd nrdVar = (nrd) obj4;
                nrdVar.k = hqdVar;
                krd krdVar2 = nrdVar.l;
                this.y = null;
                this.x = true;
                return ((ut5) obj3).p(krdVar2, this) == jc3Var ? jc3Var : obj2;
            case 25:
                e4a e4aVar2 = (e4a) obj3;
                e4a e4aVar3 = (e4a) obj4;
                boolean z30 = this.x;
                if (z30) {
                    if (z30) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (e77.i(((jtd) e4aVar3.getValue()).j.name(), (String) e4aVar2.getValue())) {
                    return obj2;
                }
                e4aVar2.setValue(((jtd) e4aVar3.getValue()).j.name());
                do7 do7Var = (do7) this.y;
                this.x = true;
                return do7.k(do7Var, 0, this) == jc3Var ? jc3Var : obj2;
            case 26:
                boolean z31 = this.x;
                if (z31) {
                    if (z31) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                lei leiVar = ((xtd) this.y).j;
                String str8 = (String) obj4;
                qh9 qh9Var = (qh9) obj3;
                String str9 = qh9Var.a;
                String str10 = qh9Var.b == wh9.t ? "movies" : "shows";
                this.x = true;
                return leiVar.b(str8, str9, str10, this) == jc3Var ? jc3Var : obj2;
            case 27:
                bjd bjdVar6 = (bjd) this.y;
                boolean z32 = this.x;
                if (z32) {
                    if (z32) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((rud) obj4).b.U(bjdVar6, (List) obj3);
                return obj2 == jc3Var ? jc3Var : obj2;
            case 28:
                bjd bjdVar7 = (bjd) this.y;
                boolean z33 = this.x;
                if (z33) {
                    if (z33) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((rud) obj4).c.V(bjdVar7, (cze) obj3);
                return obj2 == jc3Var ? jc3Var : obj2;
            default:
                bjd bjdVar8 = (bjd) this.y;
                boolean z34 = this.x;
                if (!z34) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    objW3 = ((rud) obj4).b.W(bjdVar8, (xzd) obj3, this);
                    if (objW3 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z34) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objW3 = obj;
                }
                return new Long(((Number) objW3).longValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oza(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oza(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }
}
