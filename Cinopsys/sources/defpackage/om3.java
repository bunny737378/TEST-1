package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class om3 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ut5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om3(ja3 ja3Var, ut5 ut5Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.z = ut5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((om3) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 1:
                return ((om3) v((ja3) obj2, (pfi) obj)).x(woiVar);
            case 2:
                return ((om3) v((ja3) obj2, (t3a) obj)).x(woiVar);
            case 3:
                return ((om3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((om3) v((ja3) obj2, (sfi) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        ut5 ut5Var = this.z;
        switch (b) {
            case 0:
                om3 om3Var = new om3(ut5Var, ja3Var, (byte) 0);
                om3Var.y = obj;
                return om3Var;
            case 1:
                om3 om3Var2 = new om3(ja3Var, ut5Var);
                om3Var2.y = obj;
                return om3Var2;
            case 2:
                om3 om3Var3 = new om3(ut5Var, ja3Var, (byte) 2);
                om3Var3.y = obj;
                return om3Var3;
            case 3:
                om3 om3Var4 = new om3(ut5Var, ja3Var, (byte) 3);
                om3Var4.y = obj;
                return om3Var4;
            default:
                om3 om3Var5 = new om3(ut5Var, ja3Var, (byte) 4);
                om3Var5.y = obj;
                return om3Var5;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        ut5 ut5Var = this.z;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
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
                bjd bjdVar = (bjd) this.y;
                this.x = true;
                Object objP = ut5Var.p(bjdVar, this);
                return objP == jc3Var ? jc3Var : objP;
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
                pfi pfiVar = (pfi) this.y;
                pfiVar.getClass();
                om3 om3Var = new om3(ut5Var, ja3Var, (byte) 0);
                this.x = true;
                Object objB = ((sxc) pfiVar).b(om3Var, this);
                return objB == jc3Var ? jc3Var : objB;
            case 2:
                t3a t3aVar = (t3a) this.y;
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    obj = ut5Var.p(t3aVar, this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                t3a t3aVar2 = (t3a) obj;
                t3aVar2.getClass();
                ((AtomicBoolean) t3aVar2.b.t).set(true);
                return t3aVar2;
            case 3:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    hc3 hc3Var = (hc3) this.y;
                    this.x = true;
                    if (ut5Var.p(hc3Var, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
            default:
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                sfi sfiVar = (sfi) this.y;
                this.x = true;
                Object objA = sfiVar.a(qfi.t, ut5Var, this);
                return objA == jc3Var ? jc3Var : objA;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ om3(ut5 ut5Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = ut5Var;
    }
}
