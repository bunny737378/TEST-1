package defpackage;

import com.cinopsys.movieshows.CinopsysApp;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class ub2 extends ojg implements ut5 {
    public Object A;
    public Object B;
    public final /* synthetic */ byte w;
    public boolean x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ub2(Object obj, Object obj2, Object obj3, Object obj4, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
        this.B = obj4;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((ub2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                Object obj3 = ((j42) obj).a;
                ub2 ub2Var = new ub2((byte) 1, (ja3) obj2, (o1d) this.A, (sg5) this.B);
                ub2Var.z = obj3;
                return ub2Var.x(woiVar);
            case 2:
                return ((ub2) v((ja3) obj2, (mqe) obj)).x(woiVar);
            case 3:
                return ((ub2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((ub2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((ub2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((ub2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((ub2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((ub2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((ub2) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new ub2((CinopsysApp) this.z, ja3Var);
            case 1:
                ub2 ub2Var = new ub2((byte) 1, ja3Var, (o1d) this.A, (sg5) this.B);
                ub2Var.z = ((j42) obj).a;
                return ub2Var;
            case 2:
                ub2 ub2Var2 = new ub2((rg5) this.z, (n5g) this.A, this.B, ja3Var, (byte) 2);
                ub2Var2.y = obj;
                return ub2Var2;
            case 3:
                return new ub2((qx3) this.y, (rk6) this.z, (List) this.A, (gt5) this.B, ja3Var, (byte) 3);
            case 4:
                return new ub2((byte) 4, ja3Var, (hn9) this.A, (et5) this.B);
            case 5:
                return new ub2((g4d) this.y, (l4d) this.z, (String) this.A, (gt5) this.B, ja3Var, (byte) 5);
            case 6:
                return new ub2((g4d) this.y, (l4d) this.z, (List) this.A, (uo1) this.B, ja3Var, (byte) 6);
            case 7:
                ub2 ub2Var3 = new ub2((ss7) this.z, (ds7) this.A, (ut5) this.B, ja3Var, (byte) 7);
                ub2Var3.y = obj;
                return ub2Var3;
            case 8:
                ub2 ub2Var4 = new ub2((tgd) this.z, (fy1) this.A, (vt) this.B, ja3Var, (byte) 8);
                ub2Var4.y = obj;
                return ub2Var4;
            default:
                return new ub2((o1d) this.y, (p0d) this.z, (ns7) this.A, (cbk) this.B, ja3Var, (byte) 9);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:160:0x02e0 -> B:149:0x02b2). Please report as a decompilation issue!!! */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        Iterator itE;
        CinopsysApp cinopsysApp;
        wv0 wv0Var;
        o1d o1dVar;
        o1d o1dVar2;
        et5 et5Var;
        v4a v4aVar;
        ja3 ja3Var;
        byte b = this.w;
        byte b2 = 2;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    ws4 ws4Var = wv0.z;
                    CinopsysApp cinopsysApp2 = (CinopsysApp) this.z;
                    itE = tb2.e(ws4Var, ws4Var);
                    cinopsysApp = cinopsysApp2;
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wv0Var = (wv0) this.B;
                    itE = (Iterator) this.A;
                    cinopsysApp = (CinopsysApp) this.y;
                    try {
                        d26.N(obj);
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Exception e2) {
                        leg.g0("CinopsysApp", "Failed to move the " + wv0Var + " seed ledger", e2);
                    }
                }
                while (itE.hasNext()) {
                    wv0Var = (wv0) itE.next();
                    zj7 zj7Var = cinopsysApp.C;
                    if (zj7Var == null) {
                        e77.X("seedLedger");
                        throw null;
                    }
                    j4e j4eVar = (j4e) zj7Var.getValue();
                    this.y = cinopsysApp;
                    this.A = itE;
                    this.B = wv0Var;
                    this.x = true;
                    if (j4eVar.e(wv0Var, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woiVar;
            case 1:
                Object obj2 = this.z;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    o1dVar = (o1d) this.A;
                    boolean z3 = obj2 instanceof i42;
                    if (!z3) {
                        o1dVar.q = obj2;
                    }
                    sg5 sg5Var = (sg5) this.B;
                    if (!z3) {
                        return woiVar;
                    }
                    h42 h42Var = obj2 instanceof h42 ? (h42) obj2 : null;
                    Throwable th = h42Var != null ? h42Var.a : null;
                    if (th != null) {
                        throw th;
                    }
                    Object obj3 = o1dVar.q;
                    if (obj3 != null) {
                        if (obj3 == aka.a) {
                            obj3 = null;
                        }
                        this.z = null;
                        this.y = o1dVar;
                        this.x = true;
                        if (sg5Var.m(obj3, this) == jc3Var) {
                            return jc3Var;
                        }
                        o1dVar2 = o1dVar;
                    }
                    o1dVar.q = aka.c;
                    return woiVar;
                }
                if (!z2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                o1dVar2 = (o1d) this.y;
                d26.N(obj);
                o1dVar = o1dVar2;
                o1dVar.q = aka.c;
                return woiVar;
            case 2:
                n5g n5gVar = (n5g) this.A;
                mqe mqeVar = (mqe) this.y;
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    int iOrdinal = mqeVar.ordinal();
                    if (iOrdinal == 0) {
                        rg5 rg5Var = (rg5) this.z;
                        this.y = null;
                        this.x = true;
                        return rg5Var.a(n5gVar, this) == jc3Var ? jc3Var : woiVar;
                    }
                    if (iOrdinal == 1) {
                        return woiVar;
                    }
                    if (iOrdinal == 2) {
                        Object obj4 = this.B;
                        if (obj4 != soe.a) {
                            n5gVar.j(obj4);
                            return woiVar;
                        }
                        n5gVar.k();
                        throw null;
                    }
                    qp3.c();
                } else {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            case 3:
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
                ba0 ba0VarW = e77.W(new bf0((qx3) this.y, (byte) 21));
                f83 f83Var = new f83(this.z, this.A, this.B, (byte) 4);
                this.x = true;
                Object objA = ba0VarW.a(new b83((Serializable) new m1d(), (sg5) f83Var, b2), this);
                if (objA != jc3Var) {
                    objA = woiVar;
                }
                return objA == jc3Var ? jc3Var : woiVar;
            case 4:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    v4a v4aVar2 = ((hn9) this.A).c;
                    et5Var = (et5) this.B;
                    this.y = v4aVar2;
                    this.z = et5Var;
                    this.x = true;
                    if (v4aVar2.c(this) == jc3Var) {
                        return jc3Var;
                    }
                    v4aVar = v4aVar2;
                } else {
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et5Var = (et5) this.z;
                    v4aVar = (v4a) this.y;
                    d26.N(obj);
                }
                try {
                    return et5Var.b();
                } finally {
                    v4aVar.g(null);
                }
            case 5:
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                g4d g4dVar = (g4d) this.y;
                l4d l4dVar = (l4d) this.z;
                String str = (String) this.A;
                this.x = true;
                int i = g4d.x;
                obj = g4dVar.l(l4dVar, str, this);
                if (obj == jc3Var) {
                    return jc3Var;
                }
                byte[] bArr = (byte[]) obj;
                if (bArr != null) {
                    return ((gt5) this.B).j(bArr);
                }
                return null;
            case 6:
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                g4d g4dVar2 = (g4d) this.y;
                l4d l4dVar2 = (l4d) this.z;
                List list = (List) this.A;
                this.x = true;
                int i2 = g4d.x;
                obj = g4dVar2.g(l4dVar2, list, this);
                if (obj == jc3Var) {
                    return jc3Var;
                }
                pb7 pb7Var = (pb7) obj;
                if (pb7Var != null) {
                    return ((uo1) this.B).j(pb7Var);
                }
                return null;
            case 7:
                boolean z9 = this.x;
                if (z9) {
                    if (z9) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                hc3 hc3Var = (hc3) this.y;
                ay3 ay3Var = xc4.a;
                e76 e76Var = ji8.a.x;
                m0d m0dVar = new m0d((ss7) this.z, (ds7) this.A, hc3Var, (ut5) this.B, null);
                this.x = true;
                return i53.T(e76Var, m0dVar, this) == jc3Var ? jc3Var : woiVar;
            case 8:
                boolean z10 = this.x;
                if (!z10) {
                    d26.N(obj);
                    wb3 wb3VarR = ((hc3) this.y).i().R(xe8.L);
                    wb3VarR.getClass();
                    ac3 ac3Var = (ac3) wb3VarR;
                    tgd tgdVar = (tgd) this.z;
                    yb3 yb3VarG = i53.G(ac3Var, new nfi(ac3Var));
                    yb3 yb3VarO = yb3VarG.O(new z7h(yb3VarG, tgdVar.f));
                    fy1 fy1Var = (fy1) this.A;
                    vt vtVar = (vt) this.B;
                    this.y = fy1Var;
                    this.x = true;
                    obj = i53.T(yb3VarO, vtVar, this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                    ja3Var = fy1Var;
                } else {
                    if (!z10) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ja3Var = (ja3) this.y;
                    d26.N(obj);
                }
                ja3Var.f(obj);
                return woiVar;
            default:
                cbk cbkVar = (cbk) this.B;
                ns7 ns7Var = (ns7) this.A;
                p0d p0dVar = (p0d) this.z;
                boolean z11 = this.x;
                try {
                    if (!z11) {
                        d26.N(obj);
                        at9 at9Var = (at9) ((o1d) this.y).q;
                        if (at9Var != null) {
                            at9Var.t = bv3.a(p0dVar.y);
                        }
                        this.x = true;
                        if (p0dVar.S(this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z11) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    ns7Var.h().f(cbkVar);
                    return woiVar;
                } catch (Throwable th2) {
                    ns7Var.h().f(cbkVar);
                    throw th2;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub2(CinopsysApp cinopsysApp, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.z = cinopsysApp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ub2(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
        this.B = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ub2(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.A = obj;
        this.B = obj2;
    }
}
