package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class lf4 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ u57 y;
    public final /* synthetic */ e4a z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lf4(u57 u57Var, e4a e4aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = u57Var;
        this.z = e4aVar;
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
        return ((lf4) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new lf4(this.y, this.z, ja3Var, (byte) 0);
            default:
                return new lf4(this.y, this.z, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        e4a e4aVar = this.z;
        u57 u57Var = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ArrayList arrayListV = tb2.v(obj);
                rg5 rg5VarA = u57Var.a();
                kf4 kf4Var = new kf4(arrayListV, e4aVar, (byte) 0);
                this.x = true;
                return rg5VarA.a(kf4Var, this) == jc3Var ? jc3Var : woiVar;
            default:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ArrayList arrayListV2 = tb2.v(obj);
                rg5 rg5VarA2 = u57Var.a();
                kf4 kf4Var2 = new kf4(arrayListV2, e4aVar, (byte) 2);
                this.x = true;
                return rg5VarA2.a(kf4Var2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
