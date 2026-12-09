package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oa extends ojg implements ut5 {
    public int A;
    public float B;
    public byte C;
    public /* synthetic */ Object D;
    public final /* synthetic */ int E;
    public final /* synthetic */ float F;
    public final /* synthetic */ w81 G;
    public final /* synthetic */ boolean H;
    public final /* synthetic */ x9 I;
    public final /* synthetic */ et5 J;
    public az3 w;
    public az3 x;
    public x9 y;
    public b35 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa(int i, float f, w81 w81Var, boolean z, x9 x9Var, et5 et5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.E = i;
        this.F = f;
        this.G = w81Var;
        this.H = z;
        this.I = x9Var;
        this.J = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((oa) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        oa oaVar = new oa(this.E, this.F, this.G, this.H, this.I, this.J, ja3Var);
        oaVar.D = obj;
        return oaVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int iU;
        az3 az3VarC;
        az3 az3Var;
        float f;
        Object objT;
        az3 az3Var2;
        float f2;
        az3 az3Var3;
        x9 x9Var;
        b35 b35Var;
        rg5 rg5VarL;
        la laVar;
        hc3 hc3Var = (hc3) this.D;
        byte b = this.C;
        x9 x9Var2 = this.I;
        jc3 jc3Var = jc3.q;
        if (b != 0) {
            if (b == 1) {
                f2 = this.B;
                int i = this.A;
                b35Var = this.z;
                x9Var = this.y;
                az3Var3 = this.x;
                az3Var2 = this.w;
                d26.N(obj);
                iU = i;
                objT = obj;
            } else {
                if (b != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
            return woi.a;
        }
        d26.N(obj);
        float f3 = this.F;
        int i2 = this.E;
        iU = zsk.u(ul8.R((i2 / f3) * 1.0f), 2, Math.max(2, i2));
        float f4 = this.F;
        int i3 = this.E;
        float f5 = (iU * f4) / i3;
        az3 az3VarC2 = i53.c(hc3Var, null, new na(f4, i3, this.G, null, this.H), 3);
        az3VarC = i53.c(hc3Var, null, new ma(az3VarC2, this.G, this.E, this.H, this.F, null), 3);
        s81 s81Var = t81.a;
        if (t81.a(this.G, i2, this.H, true) == null) {
            ay3 ay3Var = xc4.a;
            y9 y9Var = new y9(f5, iU, this.G, null, this.H);
            this.D = hc3Var;
            this.w = az3VarC2;
            this.x = az3VarC;
            this.y = x9Var2;
            b35 b35Var2 = b35.d;
            this.z = b35Var2;
            this.A = iU;
            this.B = f5;
            this.C = (byte) 1;
            objT = i53.T(ay3Var, y9Var, this);
            if (objT == jc3Var) {
                return jc3Var;
            }
            az3Var2 = az3VarC2;
            f2 = f5;
            az3Var3 = az3VarC;
            x9Var = x9Var2;
            b35Var = b35Var2;
        } else {
            az3Var = az3VarC2;
            f = f5;
        }
        o1d o1dVar = new o1d();
        rg5VarL = qgl.l(e77.W(new ga(this.J, (byte) 0)), -1);
        laVar = new la(o1dVar, az3Var, az3VarC, hc3Var, x9Var2, this.G, this.H, iU, f, this.E, this.F);
        this.D = null;
        this.w = null;
        this.x = null;
        this.y = null;
        this.z = null;
        this.A = iU;
        this.B = f;
        this.C = (byte) 2;
        if (rg5VarL.a(laVar, this) == jc3Var) {
            return jc3Var;
        }
        return woi.a;
        x9Var.p(b35Var, objT);
        f = f2;
        az3VarC = az3Var3;
        az3Var = az3Var2;
        o1d o1dVar2 = new o1d();
        rg5VarL = qgl.l(e77.W(new ga(this.J, (byte) 0)), -1);
        laVar = new la(o1dVar2, az3Var, az3VarC, hc3Var, x9Var2, this.G, this.H, iU, f, this.E, this.F);
        this.D = null;
        this.w = null;
        this.x = null;
        this.y = null;
        this.z = null;
        this.A = iU;
        this.B = f;
        this.C = (byte) 2;
        if (rg5VarL.a(laVar, this) == jc3Var) {
            return jc3Var;
        }
        return woi.a;
    }
}
