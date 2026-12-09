package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class vg4 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ c3a y;
    public final /* synthetic */ e4a z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vg4(c3a c3aVar, e4a e4aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = c3aVar;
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
        return ((vg4) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new vg4(this.y, this.z, ja3Var, (byte) 0);
            default:
                return new vg4(this.y, this.z, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        byte b = this.w;
        woi woiVar = woi.a;
        e4a e4aVar = this.z;
        c3a c3aVar = this.y;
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
                roe roeVar = c3aVar.a;
                kf4 kf4Var = new kf4(arrayListV, e4aVar, (byte) 1);
                this.x = true;
                roe.n(roeVar, kf4Var, this);
                return jc3Var;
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
                d26.N(obj);
                z2a z2aVar = oah.a;
                pqb pqbVar = new pqb(new oqb(((rma) e4aVar.getValue()).a));
                this.x = true;
                return c3aVar.b(pqbVar, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
