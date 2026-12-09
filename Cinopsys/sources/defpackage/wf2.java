package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class wf2 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ut5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf2(ut5 ut5Var, Object obj, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.z = ut5Var;
        this.y = obj;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((wf2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((wf2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((wf2) v((ja3) obj2, (List) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        ut5 ut5Var = this.z;
        switch (b) {
            case 0:
                return new wf2(ut5Var, this.y, ja3Var);
            case 1:
                wf2 wf2Var = new wf2(ut5Var, ja3Var, (byte) 1);
                wf2Var.y = obj;
                return wf2Var;
            default:
                wf2 wf2Var2 = new wf2(ut5Var, ja3Var, (byte) 2);
                wf2Var2.y = obj;
                return wf2Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        ut5 ut5Var = this.z;
        jc3 jc3Var = jc3.q;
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
                Object obj2 = this.y;
                this.x = true;
                Object objP = ut5Var.p(obj2, this);
                return objP == jc3Var ? jc3Var : objP;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    hc3 hc3Var = (hc3) this.y;
                    this.x = true;
                    if (ut5Var.p(hc3Var, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
            default:
                List list = (List) this.y;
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
                this.y = null;
                this.x = true;
                Object objP2 = ut5Var.p(list, this);
                return objP2 == jc3Var ? jc3Var : objP2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wf2(ut5 ut5Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = ut5Var;
    }
}
