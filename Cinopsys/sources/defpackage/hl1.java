package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hl1 implements gt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ float t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ hl1(hc3 hc3Var, go goVar, float f, e4a e4aVar, e4a e4aVar2) {
        this.u = hc3Var;
        this.v = goVar;
        this.t = f;
        this.w = e4aVar;
        this.x = e4aVar2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj2 = this.x;
        Object obj3 = this.w;
        Object obj4 = this.v;
        Object obj5 = this.u;
        switch (b) {
            case 0:
                b1d b1dVar = (b1d) obj5;
                rua ruaVar = (rua) obj4;
                xo1 xo1Var = (xo1) obj3;
                float f = this.t;
                ew ewVar = (ew) obj2;
                ph4 ph4Var = (ph4) obj;
                float f2 = -b1dVar.a;
                float f3 = -b1dVar.b;
                ((p26) ph4Var.E0().t).E(f2, f3);
                try {
                    ph4.z0(ph4Var, ruaVar.a, xo1Var, 0.0f, new gdg(f * 2.0f, 0.0f, 0, 0, null, 30), 0, 52);
                    float fIntBitsToFloat = (Float.intBitsToFloat((int) (ph4Var.i() >> 32)) + 1.0f) / Float.intBitsToFloat((int) (ph4Var.i() >> 32));
                    float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L));
                    long jQ0 = ph4Var.Q0();
                    ai2 ai2VarE0 = ph4Var.E0();
                    long jO = ai2VarE0.O();
                    ai2VarE0.H().j();
                    try {
                        ((p26) ai2VarE0.t).A(fIntBitsToFloat, fIntBitsToFloat2, jQ0);
                        ph4.z0(ph4Var, ewVar, xo1Var, 0.0f, null, 0, 28);
                        ai2VarE0.H().q();
                        ai2VarE0.j0(jO);
                        ((p26) ph4Var.E0().t).E(-f2, -f3);
                        return woiVar;
                    } catch (Throwable th) {
                        ai2VarE0.H().q();
                        ai2VarE0.j0(jO);
                        throw th;
                    }
                } catch (Throwable th2) {
                    ((p26) ph4Var.E0().t).E(-f2, -f3);
                    throw th2;
                }
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                i53.A((hc3) obj5, null, null, new mah((go) obj4, this.t, zBooleanValue, (e4a) obj3, (e4a) obj2, null), 3);
                return woiVar;
        }
    }

    public /* synthetic */ hl1(b1d b1dVar, rua ruaVar, xo1 xo1Var, float f, ew ewVar) {
        this.u = b1dVar;
        this.v = ruaVar;
        this.w = xo1Var;
        this.t = f;
        this.x = ewVar;
    }
}
