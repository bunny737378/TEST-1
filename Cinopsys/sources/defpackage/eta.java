package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class eta extends ojg implements ut5 {
    public final /* synthetic */ List A;
    public final /* synthetic */ do7 B;
    public final /* synthetic */ float C;
    public final /* synthetic */ e4a D;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ cyb y;
    public final /* synthetic */ List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eta(cyb cybVar, List list, List list2, do7 do7Var, float f, e4a e4aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = cybVar;
        this.z = list;
        this.A = list2;
        this.B = do7Var;
        this.C = f;
        this.D = e4aVar;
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
        }
        return ((eta) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new eta(this.y, this.z, this.A, this.B, this.C, this.D, ja3Var, (byte) 0);
            default:
                return new eta(this.y, this.z, this.A, this.B, this.C, this.D, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i;
        byte b = this.w;
        woi woiVar = woi.a;
        e4a e4aVar = this.D;
        float f = this.C;
        do7 do7Var = this.B;
        List list = this.A;
        List list2 = this.z;
        cyb cybVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    Integer numE = nxb.e(cybVar, list2, list);
                    if (numE != null) {
                        int iIntValue = numE.intValue();
                        i = iIntValue != 0 ? -((int) f) : 0;
                        this.x = true;
                        if (do7Var.f(iIntValue, i, this) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    Integer numE2 = nxb.e(cybVar, list2, list);
                    if (numE2 != null) {
                        int iIntValue2 = numE2.intValue();
                        i = iIntValue2 != 0 ? -((int) f) : 0;
                        this.x = true;
                        if (do7Var.f(iIntValue2, i, this) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
        }
    }
}
