package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class sme extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ tme y;
    public final /* synthetic */ zne z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sme(tme tmeVar, zne zneVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = tmeVar;
        this.z = zneVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((sme) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        zne zneVar = this.z;
        tme tmeVar = this.y;
        switch (b) {
            case 0:
                return new sme(tmeVar, zneVar, ja3Var, (byte) 0);
            case 1:
                return new sme(tmeVar, zneVar, ja3Var, (byte) 1);
            case 2:
                return new sme(tmeVar, zneVar, ja3Var, (byte) 2);
            case 3:
                return new sme(tmeVar, zneVar, ja3Var, (byte) 3);
            default:
                return new sme(tmeVar, zneVar, ja3Var, (byte) 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        Object objE;
        Object objA;
        byte b = this.w;
        zne zneVar = this.z;
        jc3 jc3Var = jc3.q;
        tme tmeVar = this.y;
        byte b2 = 1;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                boolean z = this.x;
                mp4 mp4Var = mp4.q;
                try {
                    if (!z) {
                        d26.N(obj);
                        cme cmeVar = tmeVar.c;
                        this.x = true;
                        objE = cmeVar.e(zneVar, this);
                        if (objE == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objE = obj;
                    }
                    s25 s25Var = (s25) objE;
                    List listB = s25Var != null ? aoe.b(s25Var.a, s25Var.c, s25Var.b, s25Var.e, s25Var.j, null, s25Var.d) : null;
                    if (listB != null) {
                        return listB;
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    ef8 ef8Var = tmeVar.k;
                    ef8Var.getClass();
                    leg.X0(ef8Var.a, e2, "Ratings lookup failed", true);
                }
                return mp4Var;
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                cme cmeVar2 = tmeVar.c;
                kb0 kb0Var = ((ome) tmeVar.i.getValue()).g;
                this.x = true;
                Object objA2 = cmeVar2.a(zneVar, kb0Var, this);
                return objA2 == jc3Var ? jc3Var : objA2;
            case 2:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                sme smeVar = new sme(tmeVar, zneVar, objArr == true ? 1 : 0, b2);
                this.x = true;
                Object objW = bv3.W(2000L, smeVar, this);
                return objW == jc3Var ? jc3Var : objW;
            case 3:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    this.x = true;
                    Object objF = tmeVar.f(zneVar, this);
                    return objF == jc3Var ? jc3Var : objF;
                }
                if (z4) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    cme cmeVar3 = tmeVar.c;
                    kb0 kb0Var2 = ((ome) tmeVar.i.getValue()).g;
                    this.x = true;
                    objA = cmeVar3.a(zneVar, kb0Var2, this);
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
                lje ljeVar = (lje) objA;
                woi woiVar = woi.a;
                if (ljeVar == null) {
                    return woiVar;
                }
                edh edhVar = tmeVar.m;
                tmeVar.m = edhVar != null ? tme.m(edhVar, ljeVar, false) : null;
                tmeVar.i();
                return woiVar;
        }
    }
}
