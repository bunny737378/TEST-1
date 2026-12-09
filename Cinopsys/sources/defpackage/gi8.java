package defpackage;

import com.cinopsys.movieshows.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class gi8 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ MainActivity y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gi8(MainActivity mainActivity, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = mainActivity;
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
        return ((gi8) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        MainActivity mainActivity = this.y;
        switch (b) {
            case 0:
                return new gi8(mainActivity, ja3Var, (byte) 0);
            default:
                return new gi8(mainActivity, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = 1;
        ja3 ja3Var = null;
        switch (this.w) {
            case 0:
                jc3 jc3Var = jc3.q;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    if (bf3.p(3000L, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                hdd hddVar = this.y.i0;
                if (hddVar != null) {
                    i53.A(hddVar.e, null, null, new x40(hddVar, ja3Var, (byte) 15), 3);
                    return woi.a;
                }
                e77.X("billing");
                throw null;
            default:
                jc3 jc3Var2 = jc3.q;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    ay3 ay3Var = xc4.a;
                    gx3 gx3Var = gx3.u;
                    ai8 ai8Var = new ai8(this.y, ja3Var, b);
                    this.x = true;
                    obj = i53.T(gx3Var, ai8Var, this);
                    if (obj == jc3Var2) {
                        return jc3Var2;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                v7k v7kVar = this.y.C0;
                if (v7kVar == null) {
                    e77.X("widgetPresence");
                    throw null;
                }
                v7kVar.a = bool;
                if (zBooleanValue) {
                    bch bchVar = this.y.A0;
                    if (bchVar == null) {
                        e77.X("tipCoordinator");
                        throw null;
                    }
                    bchVar.d(g85.U);
                }
                return woi.a;
        }
    }
}
