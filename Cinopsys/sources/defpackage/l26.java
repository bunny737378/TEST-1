package defpackage;

import android.util.Log;
import com.cinopsys.movieshows.data.worker.DriveBackupWorker;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class l26 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l26(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Throwable {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 1:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 2:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 3:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 4:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 5:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 6:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 7:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 8:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 9:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 10:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 11:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 12:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 14:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 15:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 16:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 17:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 18:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 19:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 20:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 21:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 22:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 23:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 24:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 25:
                ((l26) v(ja3Var, hc3Var)).x(woiVar);
                return jc3.q;
            case 26:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 27:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            case 28:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
            default:
                return ((l26) v(ja3Var, hc3Var)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                return new l26((yqd) obj2, ja3Var, (byte) 0);
            case 1:
                return new l26((c96) obj2, ja3Var, (byte) 1);
            case 2:
                return new l26((z7) obj2, ja3Var, (byte) 2);
            case 3:
                return new l26((vu6) obj2, ja3Var, (byte) 3);
            case 4:
                return new l26((qx3) obj2, ja3Var, (byte) 4);
            case 5:
                return new l26((j87) obj2, ja3Var, (byte) 5);
            case 6:
                return new l26((q97) obj2, ja3Var, (byte) 6);
            case 7:
                return new l26((vf7) obj2, ja3Var, (byte) 7);
            case 8:
                return new l26((ml7) obj2, ja3Var, (byte) 8);
            case 9:
                return new l26((pq6) obj2, ja3Var, (byte) 9);
            case 10:
                return new l26((d98) obj2, ja3Var, (byte) 10);
            case 11:
                return new l26((qi8) obj2, ja3Var, (byte) 11);
            case 12:
                return new l26((ui9) obj2, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new l26((pt9) obj2, ja3Var, (byte) 13);
            case 14:
                return new l26((f5a) obj2, ja3Var, (byte) 14);
            case 15:
                return new l26((eu0) obj2, ja3Var, (byte) 15);
            case 16:
                return new l26((thc) obj2, ja3Var, (byte) 16);
            case 17:
                return new l26((n6d) obj2, ja3Var, (byte) 17);
            case 18:
                return new l26((i7d) obj2, ja3Var, (byte) 18);
            case 19:
                return new l26((e8d) obj2, ja3Var, (byte) 19);
            case 20:
                return new l26((z8d) obj2, ja3Var, (byte) 20);
            case 21:
                return new l26((ex) obj2, ja3Var, (byte) 21);
            case 22:
                return new l26((o5e) obj2, ja3Var, (byte) 22);
            case 23:
                return new l26((zy3) obj2, ja3Var, (byte) 23);
            case 24:
                return new l26((tme) obj2, ja3Var, (byte) 24);
            case 25:
                return new l26((cpe) obj2, ja3Var, (byte) 25);
            case 26:
                return new l26((vpe) obj2, ja3Var, (byte) 26);
            case 27:
                return new l26((w0h) obj2, ja3Var, (byte) 27);
            case 28:
                return new l26((bi3) obj2, ja3Var, (byte) 28);
            default:
                return new l26((j2h) obj2, ja3Var, (byte) 29);
        }
    }

    /* JADX WARN: Code duplicated, block: B:363:0x06cf  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        Object objF;
        Object objA;
        List<ejh> list;
        k3b k3bVar;
        Object objV;
        Object objX;
        Object objV2;
        Object objM0;
        Object objR;
        Object value;
        ome omeVar;
        byte b = this.w;
        k4a k4aVar = k4a.q;
        boolean z = false;
        byte b2 = 6;
        byte b3 = 4;
        byte b4 = 5;
        byte b5 = 2;
        Object obj2 = woi.a;
        Object obj3 = this.y;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yqd yqdVar = (yqd) obj3;
                this.x = true;
                zk4 zk4Var = m26.a;
                if (yqdVar instanceof do7) {
                    pq6 pq6Var = do7.w;
                    objF = ((do7) yqdVar).f(0, 0, this);
                    if (objF != jc3Var) {
                        objF = obj2;
                    }
                } else if (yqdVar instanceof ml7) {
                    objF = ml7.f((ml7) yqdVar, this);
                    if (objF != jc3Var) {
                        objF = obj2;
                    }
                } else if (yqdVar instanceof fp7) {
                    fp7 fp7Var = (fp7) yqdVar;
                    yo7 yo7Var = (yo7) fp7Var.d.getValue();
                    objF = fp7Var.b(k4aVar, new ps3((Object) fp7Var, ((int[]) yo7Var.i.u).length * 100, (Object) yo7Var, (ja3) null, (byte) 2), this);
                    if (objF != jc3Var) {
                        objF = obj2;
                    }
                    if (objF != jc3Var) {
                        objF = obj2;
                    }
                } else if (!(yqdVar instanceof lqd) || (objF = ((lqd) yqdVar).f(0, new x3g(7, null), this)) != jc3Var) {
                    objF = obj2;
                }
                return objF == jc3Var ? jc3Var : obj2;
            case 1:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    if (s06.x0(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ((c96) obj3).I1();
                return obj2;
            case 2:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    this.x = true;
                    ((z7) obj3).j(this);
                    return obj2 == jc3Var ? jc3Var : obj2;
                }
                if (z4) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                vu6 vu6Var = (vu6) obj3;
                n5g n5gVar = vu6Var.i;
                n5g n5gVar2 = vu6Var.l;
                boolean z5 = this.x;
                try {
                    if (!z5) {
                        d26.N(obj);
                        iih iihVar = vu6Var.c;
                        wh9 wh9Var = vu6Var.f;
                        int i = vu6Var.e;
                        this.x = true;
                        objA = iihVar.a(wh9Var, i, this);
                        if (objA == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z5) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objA = obj;
                    }
                    gih gihVar = (gih) objA;
                    int iOrdinal = vu6Var.g.ordinal();
                    if (iOrdinal == 0) {
                        list = gihVar.a;
                    } else {
                        if (iOrdinal != 1) {
                            throw new wv2();
                        }
                        list = gihVar.b;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (ejh ejhVar : list) {
                        String strA = ejhVar.a("w780");
                        if (strA == null) {
                            k3bVar = null;
                        } else {
                            Double d = ejhVar.a;
                            k3bVar = new k3b(strA, new Float(d != null ? (float) d.doubleValue() : (d != null ? d.doubleValue() : 0.667d) < 1.0d ? 0.6666667f : 1.7777778f));
                        }
                        if (k3bVar != null) {
                            arrayList.add(k3bVar);
                        }
                    }
                    n5gVar.getClass();
                    n5gVar.n(null, arrayList);
                } catch (Exception unused) {
                    Object obj4 = mp4.q;
                    n5gVar.getClass();
                    n5gVar.n(null, obj4);
                    vu6Var.p.l(new ru6(ji3.q));
                } finally {
                    Boolean bool = Boolean.FALSE;
                    n5gVar2.getClass();
                    n5gVar2.n(null, bool);
                }
                return obj2;
            case 4:
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                qx3 qx3Var = (qx3) obj3;
                int iH = ((c4b) qx3Var.e.u).h() + 1;
                this.x = true;
                return qx3Var.f(iH, ayc.e0(0.0f, 0.0f, null, 7), this) == jc3Var ? jc3Var : obj2;
            case 5:
                j87 j87Var = (j87) obj3;
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    nj njVar = j87Var.c.d;
                    this.x = true;
                    objV = bf3.v(njVar, this);
                    if (objV == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z7) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objV = obj;
                }
                i41 i41Var = (i41) objV;
                fck fckVar = j87Var.e;
                fckVar.getClass();
                i41Var.getClass();
                ef8 ef8Var = DriveBackupWorker.j;
                ae0.o(fckVar.a, i41Var, x05.q);
                return obj2;
            case 6:
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    rg5 rg5VarB = ((q97) obj3).c.b();
                    this.x = true;
                    objX = bf3.x(rg5VarB, this);
                    if (objX == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z8) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objX = obj;
                }
                t3a t3aVar = (t3a) objX;
                return t3aVar != null ? t3aVar.a() : np4.q;
            case 7:
                vf7 vf7Var = (vf7) obj3;
                boolean z9 = this.x;
                if (z9) {
                    if (z9) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rg5 rg5VarA0 = leg.a0(vf7Var.d.f);
                m7 m7Var = new m7(vf7Var, (byte) 9);
                this.x = true;
                Object objA2 = rg5VarA0.a(new b83((Serializable) new m1d(), (sg5) m7Var, b5), this);
                if (objA2 != jc3Var) {
                    objA2 = obj2;
                }
                return objA2 == jc3Var ? jc3Var : obj2;
            case 8:
                boolean z10 = this.x;
                if (z10) {
                    if (z10) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.x = true;
                Object objB = ((ml7) obj3).b(k4aVar, new sy(b5, ja3Var, b2), this);
                if (objB != jc3Var) {
                    objB = obj2;
                }
                return objB == jc3Var ? jc3Var : obj2;
            case 9:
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
                c30 c30Var = (c30) ((pq6) obj3).u;
                Float f = new Float(0.0f);
                x3g x3gVarE0 = ayc.e0(0.0f, 400.0f, new Float(0.5f), 1);
                this.x = true;
                return v76.u(c30Var, f, x3gVarE0, true, null, this, 8) == jc3Var ? jc3Var : obj2;
            case 10:
                boolean z12 = this.x;
                if (!z12) {
                    d26.N(obj);
                    cc8 cc8Var = ((d98) obj3).b.f;
                    this.x = true;
                    objV2 = bf3.v(cc8Var, this);
                    if (objV2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z12) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objV2 = obj;
                }
                String str = (String) objV2;
                if (str != null && new File(str).exists()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 11:
                boolean z13 = this.x;
                if (!z13) {
                    d26.N(obj);
                    o72 o72Var = ((qi8) obj3).b;
                    this.x = true;
                    return o72Var.b(this) == jc3Var ? jc3Var : obj2;
                }
                if (z13) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 12:
                boolean z14 = this.x;
                String str2 = null;
                Object[] objArr = 0;
                if (!z14) {
                    d26.N(obj);
                    w1j w1jVar = ((ui9) obj3).a;
                    this.x = true;
                    objM0 = leg.M0(this, new p1j("1971-01-01T00:00:00Z", str2, 0, objArr == true ? 1 : 0, (byte) 3), w1jVar.a, true, false);
                    if (objM0 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z14) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objM0 = obj;
                }
                String str3 = (String) objM0;
                if (str3 != null) {
                    gu3 gu3Var = gu3.a;
                    o37 o37VarE = gu3.E(str3);
                    if (o37VarE != null) {
                        return rn3.b0(o37VarE, gu3.J()).a();
                    }
                }
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                boolean z15 = this.x;
                if (z15) {
                    if (z15) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rp1 rp1Var = ((pt9) obj3).i;
                this.x = true;
                Object objQ = bv3.q(this, new it7(rp1Var, null));
                return objQ == jc3Var ? jc3Var : objQ;
            case 14:
                f5a f5aVar = (f5a) obj3;
                boolean z16 = this.x;
                if (z16) {
                    if (z16) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ixb ixbVar = f5aVar.d;
                c83 c83VarD = jn4.D(f5aVar.b.a, new String[]{"user_comments"}, new mqi(b5, ja3Var, b2));
                ixbVar.getClass();
                f42 f42VarB = di5.b(c83VarD, new swb(ja3Var, ixbVar, b4));
                m7 m7Var2 = new m7(f5aVar, (byte) 10);
                this.x = true;
                return f42VarB.a(m7Var2, this) == jc3Var ? jc3Var : obj2;
            case 15:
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
                yz yzVar = ((eu0) obj3).e;
                rma rmaVar = new rma(0L);
                x3g x3gVarE1 = ayc.e0(0.8f, 400.0f, null, 4);
                this.x = true;
                return yz.a(yzVar, rmaVar, x3gVarE1, null, null, this, 12) == jc3Var ? jc3Var : obj2;
            case 16:
                thc thcVar = (thc) obj3;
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
                if (thcVar.L.a.e()) {
                    return obj2;
                }
                whc whcVar = thcVar.L;
                float fH = thcVar.O.h() / thcVar.z1();
                this.x = true;
                Object objF2 = whcVar.a.f(this, new Float(fH));
                if (objF2 != jc3Var) {
                    objF2 = obj2;
                }
                return objF2 == jc3Var ? jc3Var : obj2;
            case 17:
                boolean z19 = this.x;
                if (!z19) {
                    d26.N(obj);
                    id idVar = ((n6d) obj3).b;
                    this.x = true;
                    return idVar.b(this) == jc3Var ? jc3Var : obj2;
                }
                if (z19) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 18:
                boolean z20 = this.x;
                if (!z20) {
                    d26.N(obj);
                    jwb jwbVar = ((i7d) obj3).c;
                    this.x = true;
                    return jwbVar.c(this) == jc3Var ? jc3Var : obj2;
                }
                if (z20) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 19:
                boolean z21 = this.x;
                if (!z21) {
                    d26.N(obj);
                    nuc nucVar = ((e8d) obj3).b;
                    this.x = true;
                    return nucVar.a(this) == jc3Var ? jc3Var : obj2;
                }
                if (z21) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 20:
                boolean z22 = this.x;
                if (!z22) {
                    d26.N(obj);
                    uh5 uh5VarO = i53.O(((z8d) obj3).u, 2);
                    this.x = true;
                    return ual.t(uh5VarO, this) == jc3Var ? jc3Var : obj2;
                }
                if (z22) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 21:
                boolean z23 = this.x;
                if (z23) {
                    if (z23) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yz yzVar2 = ((ex) obj3).N;
                Float f2 = new Float(0.0f);
                this.x = true;
                return yzVar2.f(this, f2) == jc3Var ? jc3Var : obj2;
            case 22:
                boolean z24 = this.x;
                if (!z24) {
                    d26.N(obj);
                    this.x = true;
                    return ((o5e) obj3).f0(this) == jc3Var ? jc3Var : obj2;
                }
                if (z24) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 23:
                boolean z25 = this.x;
                if (!z25) {
                    d26.N(obj);
                    this.x = true;
                    Object objT = ((zy3) obj3).T(this);
                    return objT == jc3Var ? jc3Var : objT;
                }
                if (z25) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 24:
                tme tmeVar = (tme) obj3;
                boolean z26 = this.x;
                if (!z26) {
                    d26.N(obj);
                    cme cmeVar = tmeVar.c;
                    this.x = true;
                    objR = cmeVar.r(this);
                    if (objR == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z26) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objR = obj;
                }
                mx6 mx6VarH0 = ayc.h0((Iterable) objR);
                n5g n5gVar3 = tmeVar.i;
                do {
                    value = n5gVar3.getValue();
                    omeVar = (ome) value;
                } while (!n5gVar3.i(value, ome.b(omeVar, false, null, 0, null, null, null, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, null, false, false, null, null, null, w21.a(omeVar.O, null, null, mx6VarH0, false, false, 27), null, null, false, null, false, -1, 16127)));
                return obj2;
            case 25:
                cpe cpeVar = (cpe) obj3;
                boolean z27 = this.x;
                if (z27) {
                    if (!z27) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        d26.N(obj);
                    }
                    return null;
                }
                d26.N(obj);
                j1d j1dVar = new j1d();
                l5g l5gVarC = cpeVar.d.c(cpeVar.a);
                eld eldVar = new eld(j1dVar, cpeVar, b3);
                this.x = true;
                if (l5gVarC.a(eldVar, this) == jc3Var) {
                    return jc3Var;
                }
                qp3.j();
                return null;
            case 26:
                vpe vpeVar = (vpe) obj3;
                boolean z28 = this.x;
                try {
                    if (!z28) {
                        d26.N(obj);
                        eo3 eo3Var = vpeVar.e;
                        t6a t6aVar = new t6a(vpeVar, ja3Var, (byte) 20);
                        this.x = true;
                        if (eo3Var.c(this, t6aVar) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z28) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    hae haeVar = vpeVar.h;
                    if (haeVar == null) {
                        e77.X("localSessionData");
                        throw null;
                    }
                    vpeVar.d.getClass();
                    vpeVar.h = hae.a(haeVar, null, sah.a(), null, 5);
                    return obj2;
                }
            case 27:
                w0h w0hVar = (w0h) obj3;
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
                m1d m1dVar = new m1d();
                m1dVar.q = 1;
                ba0 ba0VarW = e77.W(new ghe((Object) w0hVar, (Object) m1dVar, (byte) 26));
                fl0 fl0Var = new fl0((Object) w0hVar, ja3Var, (byte) 14);
                this.x = true;
                return ual.u(ba0VarW, fl0Var, this) == jc3Var ? jc3Var : obj2;
            case 28:
                boolean z30 = this.x;
                if (!z30) {
                    d26.N(obj);
                    this.x = true;
                    return ((bi3) obj3).a(this) == jc3Var ? jc3Var : obj2;
                }
                if (z30) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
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
                yz yzVar3 = ((j2h) obj3).N;
                rma rmaVar2 = new rma(9205357640488583168L);
                this.x = true;
                return yzVar3.f(this, rmaVar2) == jc3Var ? jc3Var : obj2;
        }
    }
}
