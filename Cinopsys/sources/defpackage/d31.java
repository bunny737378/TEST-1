package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d31 extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d31(Object obj, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = obj;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
        }
        return ((d31) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.y;
        switch (b) {
            case 0:
                return new d31((y01) obj, ja3Var, (byte) 0);
            case 1:
                return new d31((xn3) obj, ja3Var, (byte) 1);
            case 2:
                return new d31((dp3) obj, ja3Var, (byte) 2);
            case 3:
                return new d31((ia5) obj, ja3Var, (byte) 3);
            case 4:
                return new d31((hs8) obj, ja3Var, (byte) 4);
            case 5:
                return new d31((p09) obj, ja3Var, (byte) 5);
            case 6:
                return new d31((uva) obj, ja3Var, (byte) 6);
            case 7:
                return new d31((ymb) obj, ja3Var, (byte) 7);
            case 8:
                return new d31((kie) obj, ja3Var, (byte) 8);
            case 9:
                return new d31((qgh) obj, ja3Var, (byte) 9);
            case 10:
                return new d31((lqh) obj, ja3Var, (byte) 10);
            case 11:
                return new d31((hs8) obj, ja3Var, (byte) 11);
            default:
                return new d31((poj) obj, ja3Var, (byte) 12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r7v0, types: [mp4] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v4 */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws IOException {
        Object objA;
        Object objA2;
        Object objJ;
        Object objE;
        byte b = this.w;
        int i = 2;
        ?? r7 = mp4.q;
        woi woiVar = woi.a;
        boolean z = false;
        Object obj2 = this.y;
        jc3 jc3Var = jc3.q;
        ?? r12 = 0;
        switch (b) {
            case 0:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    Object objD = ((y01) obj2).d(false, this);
                    return objD == jc3Var ? jc3Var : objD;
                }
                if (z2) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    ((xn3) obj2).a();
                    return woiVar == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    this.x = true;
                    Object objJ2 = ((dp3) obj2).j(this);
                    return objJ2 == jc3Var ? jc3Var : objJ2;
                }
                if (z4) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    this.x = true;
                    objA = ((ia5) obj2).a(this);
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
                return Boolean.valueOf(objA != null);
            case 4:
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        objA2 = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                ao8 ao8Var = (ao8) ((hs8) obj2).f;
                this.x = true;
                objA2 = ao8.a(ao8Var, 15, null, this, 6);
                if (objA2 == jc3Var) {
                    return jc3Var;
                }
                pbd pbdVar = (pbd) objA2;
                if (!pbdVar.a()) {
                    w46.k(bjb.C(pbdVar.a, "rail refresh failed: HTTP "));
                    return null;
                }
                ns8 ns8Var = (ns8) pbdVar.d;
                r12 = ns8Var != null ? ns8Var.a : 0;
                if (r12 != 0) {
                    r7 = r12;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = r7.iterator();
                while (it.hasNext()) {
                    eg egVarT = k2a.T((ks8) it.next());
                    if (egVarT != null) {
                        arrayList.add(egVarT);
                    }
                }
                return new fs5(ayc.h0(arrayList), false, true);
            case 5:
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
                sc6 sc6Var = ((p09) obj2).j;
                this.x = true;
                Object objM0 = leg.M0(this, new lc6(sc6Var, r12, (byte) 3), sc6Var.a, false, true);
                if (objM0 != jc3Var) {
                    objM0 = woiVar;
                }
                return objM0 == jc3Var ? jc3Var : woiVar;
            case 6:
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
                vp9 vp9Var = ((uva) obj2).b;
                this.x = true;
                Object objF0 = ul8.f0(vp9Var.a, new om3(new nq6(i, r12), null, (byte) 4), this);
                if (objF0 != jc3Var) {
                    objF0 = woiVar;
                }
                return objF0 == jc3Var ? jc3Var : woiVar;
            case 7:
                ymb ymbVar = (ymb) obj2;
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    gt5 gt5Var = ymbVar.b;
                    this.x = true;
                    objJ = gt5Var.j(this);
                    if (objJ == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z9) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objJ = obj;
                }
                bjd bjdVar = (bjd) objJ;
                bjdVar.getClass();
                return new e53(bjdVar);
            case 8:
                kie kieVar = (kie) obj2;
                boolean z10 = this.x;
                if (!z10) {
                    d26.N(obj);
                    cd9 cd9Var = kieVar.F;
                    this.x = true;
                    if (cd9Var.m(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z10) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                hhi hhiVar = kieVar.G;
                hhiVar.c = null;
                hhiVar.d = null;
                hhiVar.e = null;
                hhiVar.f = null;
                return woiVar;
            case 9:
                boolean z11 = this.x;
                if (!z11) {
                    d26.N(obj);
                    ob8 ob8Var = ((qgh) obj2).f;
                    this.x = true;
                    return leg.M0(this, new db8(i, r12, z ? 1 : 0), ob8Var.a, false, true) == jc3Var ? jc3Var : woiVar;
                }
                if (z11) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 10:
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
                lqh lqhVar = (lqh) obj2;
                this.x = true;
                fy1 fy1Var = new fy1(1, ayc.J(this));
                fy1Var.w();
                lqhVar.c.b0(Boolean.TRUE);
                lqhVar.d = fy1Var;
                return fy1Var.t() == jc3Var ? jc3Var : woiVar;
            case 11:
                boolean z13 = this.x;
                if (z13) {
                    if (z13) {
                        d26.N(obj);
                        objE = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                tzj tzjVar = (tzj) ((hs8) obj2).f;
                this.x = true;
                bm2 bm2Var = tzjVar.a;
                objE = bm2Var.e(qo6.b, "account/friends/feed", new jw4(15, (byte) 1), new drj(bm2Var, (byte) 11), this);
                if (objE == jc3Var) {
                    return jc3Var;
                }
                pbd pbdVar2 = (pbd) objE;
                if (!pbdVar2.a()) {
                    w46.k(bjb.C(pbdVar2.a, "rail refresh failed: HTTP "));
                    return null;
                }
                pjj pjjVar = (pjj) pbdVar2.d;
                List list = pjjVar != null ? pjjVar.a : null;
                if (list != null) {
                    r7 = list;
                }
                return new fs5(ayc.h0(sqh.J(r7)), false, true);
            default:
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
                erj erjVar = ((poj) obj2).a;
                this.x = true;
                Object objE2 = erjVar.e(this);
                return objE2 == jc3Var ? jc3Var : objE2;
        }
    }
}
