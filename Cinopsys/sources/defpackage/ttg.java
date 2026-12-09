package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ttg extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ttg(s3h s3hVar, omb ombVar, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.z = s3hVar;
        this.A = ombVar;
        this.x = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((ttg) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 1:
                return ((ttg) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((ttg) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((ttg) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((ttg) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 5:
                return ((ttg) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((ttg) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((ttg) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((ttg) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((ttg) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 10:
                return ((ttg) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 11:
                return ((ttg) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 12:
                return ((ttg) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((ttg) v((ja3) obj2, (String) obj)).x(woiVar);
            default:
                return ((ttg) v((ja3) obj2, (String) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        Object obj3 = this.z;
        switch (b) {
            case 0:
                ttg ttgVar = new ttg((byte) 0, ja3Var, obj3, obj2);
                ttgVar.y = obj;
                return ttgVar;
            case 1:
                return new ttg((s3h) this.y, (omb) obj3, (ghe) obj2, ja3Var, (byte) 1);
            case 2:
                ttg ttgVar2 = new ttg((s3h) obj3, (omb) obj2, this.x, ja3Var);
                ttgVar2.y = obj;
                return ttgVar2;
            case 3:
                ttg ttgVar3 = new ttg((byte) 3, ja3Var, obj3, obj2);
                ttgVar3.y = obj;
                return ttgVar3;
            case 4:
                ttg ttgVar4 = new ttg((byte) 4, ja3Var, obj3, obj2);
                ttgVar4.y = obj;
                return ttgVar4;
            case 5:
                return new ttg((jhh) this.y, (Integer) obj3, (String) obj2, ja3Var, (byte) 5);
            case 6:
                return new ttg((j8i) this.y, (String) obj3, (String) obj2, ja3Var, (byte) 6);
            case 7:
                return new ttg((odi) this.y, (skg) obj3, (String) obj2, ja3Var, (byte) 7);
            case 8:
                return new ttg((do7) this.y, (String) obj3, (c4b) obj2, ja3Var, (byte) 8);
            case 9:
                ttg ttgVar5 = new ttg((byte) 9, ja3Var, obj3, obj2);
                ttgVar5.y = obj;
                return ttgVar5;
            case 10:
                ttg ttgVar6 = new ttg((byte) 10, ja3Var, obj3, obj2);
                ttgVar6.y = obj;
                return ttgVar6;
            case 11:
                ttg ttgVar7 = new ttg((byte) 11, ja3Var, obj3, obj2);
                ttgVar7.y = obj;
                return ttgVar7;
            case 12:
                ttg ttgVar8 = new ttg((byte) 12, ja3Var, obj3, obj2);
                ttgVar8.y = obj;
                return ttgVar8;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ttg ttgVar9 = new ttg((byte) 13, ja3Var, obj3, obj2);
                ttgVar9.y = obj;
                return ttgVar9;
            default:
                ttg ttgVar10 = new ttg((byte) 14, ja3Var, obj3, obj2);
                ttgVar10.y = obj;
                return ttgVar10;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        AtomicReference atomicReference;
        Object objQ;
        Object objT;
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        Object obj2 = this.A;
        Object obj3 = this.z;
        byte b2 = 1;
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
                ((utg) obj3).b.U(bjdVar, (ArrayList) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                s3h s3hVar = (s3h) this.y;
                ghe gheVar = (ghe) obj2;
                this.x = true;
                s3hVar.getClass();
                Object objJ = h7e.J((omb) obj3, new g3h(s3hVar, gheVar), new h3h(s3hVar, gheVar), this);
                if (objJ != jc3Var) {
                    objJ = woiVar;
                }
                if (objJ != jc3Var) {
                    objJ = woiVar;
                }
                if (objJ != jc3Var) {
                    objJ = woiVar;
                }
                return objJ == jc3Var ? jc3Var : woiVar;
            case 2:
                hc3 hc3Var = (hc3) this.y;
                d26.N(obj);
                s3h s3hVar2 = (s3h) obj3;
                omb ombVar = (omb) obj2;
                f1h f1hVar = new f1h(s3hVar2, ombVar, ja3Var, (byte) 4);
                lc3 lc3Var = lc3.v;
                i53.A(hc3Var, null, lc3Var, f1hVar, 1);
                boolean z3 = this.x;
                i53.A(hc3Var, null, lc3Var, new q3h(ombVar, s3hVar2, z3, (ja3) null), 1).W(new df1(s3hVar2, (byte) 2));
                return i53.A(hc3Var, null, lc3Var, new q3h(s3hVar2, ombVar, z3, (ja3) null), 1);
            case 3:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    hc3 hc3Var2 = (hc3) this.y;
                    atomicReference = new AtomicReference(null);
                    ha haVar = new ha((rzd) obj3, (vbd) obj2, hc3Var2, atomicReference, null, (byte) 25);
                    this.y = atomicReference;
                    this.x = true;
                    objQ = bv3.q(this, haVar);
                    if (objQ == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AtomicReference atomicReference2 = (AtomicReference) this.y;
                    d26.N(obj);
                    atomicReference = atomicReference2;
                    objQ = obj;
                }
                u97 u97Var = (u97) atomicReference.get();
                if (u97Var != null) {
                    u97Var.l(null);
                }
                return objQ;
            case 4:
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
                ((fdh) obj3).b.U(bjdVar2, (ArrayList) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 5:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    this.x = true;
                    return ((jhh) this.y).f(((Integer) obj3).intValue(), this, (String) obj2) == jc3Var ? jc3Var : woiVar;
                }
                if (z6) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                j8i j8iVar = (j8i) this.y;
                boolean z7 = this.x;
                mp4 mp4Var = mp4.q;
                try {
                    if (!z7) {
                        d26.N(obj);
                        this.x = true;
                        objT = x9i.t(10, 10, this, j8iVar.a, (String) obj3, (String) obj2);
                        if (objT == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z7) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objT = obj;
                    }
                    List list = (List) ((pbd) objT).d;
                    if (list != null) {
                        return list;
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    e2.getMessage();
                }
                return mp4Var;
            case 7:
                skg skgVar = (skg) obj3;
                odi odiVar = (odi) this.y;
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    mmg mmgVar = odiVar.c;
                    gu3 gu3Var = gu3.a;
                    nmg nmgVar = new nmg(skgVar, (String) obj2, new Long(gu3.A()));
                    this.x = true;
                    if (mmgVar.c(nmgVar, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z8) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                Objects.toString(skgVar);
                return woiVar;
            case 8:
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
                ba0 ba0VarW = e77.W(new uch(this.y, obj3, (byte) 3));
                b6e b6eVar = new b6e((c4b) obj2, b2);
                this.x = true;
                return ba0VarW.a(b6eVar, this) == jc3Var ? jc3Var : woiVar;
            case 9:
                bjd bjdVar3 = (bjd) this.y;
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
                this.y = null;
                this.x = true;
                ((nqi) obj3).b.V(bjdVar3, (oqi) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 10:
                bjd bjdVar4 = (bjd) this.y;
                boolean z11 = this.x;
                if (z11) {
                    if (z11) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((pti) obj3).b.V(bjdVar4, (rti) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 11:
                bjd bjdVar5 = (bjd) this.y;
                boolean z12 = this.x;
                if (z12) {
                    if (z12) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((w1j) obj3).b.V(bjdVar5, (x1j) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 12:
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
                ((y2j) obj3).b.U(bjdVar6, (List) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                String str = (String) this.y;
                boolean z14 = this.x;
                if (z14) {
                    if (z14) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                n2k n2kVar = ((xqj) obj3).a;
                this.y = null;
                this.x = true;
                bm2 bm2Var = n2kVar.a;
                Object objE = bm2Var.e(qo6.b, "sync/ratings/all", new rdi(str, (String) obj2, (byte) 8), new m2k(bm2Var, (byte) 0), this);
                return objE == jc3Var ? jc3Var : objE;
            default:
                String str2 = (String) this.y;
                boolean z15 = this.x;
                if (!z15) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    return ((etj) obj3).h(str2, (zrj) obj2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z15) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ttg(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ttg(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }
}
