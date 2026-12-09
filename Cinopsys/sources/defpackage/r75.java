package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r75 extends ojg implements ut5 {
    public g75 A;
    public byte B;
    public byte C;
    public /* synthetic */ Object D;
    public final /* synthetic */ x75 E;
    public az3 w;
    public az3 x;
    public k3b[] y;
    public k3b[] z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r75(x75 x75Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.E = x75Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((r75) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        r75 r75Var = new r75(this.E, ja3Var);
        r75Var.D = obj;
        return r75Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00c8  */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        az3 az3VarC;
        az3 az3Var;
        byte b;
        k3b[] k3bVarArr;
        g75 g75Var;
        k3b[] k3bVarArr2;
        g75 g75Var2;
        k3b[] k3bVarArr3;
        k3b[] k3bVarArr4;
        az3 az3Var2;
        g75 g75Var3;
        k3b[] k3bVarArr5;
        k3b[] k3bVarArr6;
        hc3 hc3Var = (hc3) this.D;
        byte b2 = this.C;
        byte b3 = 2;
        byte b4 = 1;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (b2 == 0) {
            d26.N(obj);
            x75 x75Var = this.E;
            az3 az3VarC2 = i53.c(hc3Var, null, new q75(x75Var, ja3Var, (byte) 0), 3);
            az3VarC = i53.c(hc3Var, null, new q75(x75Var, ja3Var, b4), 3);
            az3 az3VarC3 = i53.c(hc3Var, null, new q75(x75Var, ja3Var, b3), 3);
            k3b[] k3bVarArr7 = new k3b[3];
            this.D = null;
            this.w = az3VarC;
            this.x = az3VarC3;
            this.y = k3bVarArr7;
            this.z = k3bVarArr7;
            g75 g75Var4 = g75.q;
            this.A = g75Var4;
            this.B = (byte) 0;
            this.C = (byte) 1;
            obj = az3VarC2.C(this);
            if (obj != jc3Var) {
                az3Var = az3VarC3;
                b = 0;
                k3bVarArr = k3bVarArr7;
                g75Var = g75Var4;
                k3bVarArr2 = k3bVarArr;
            }
            return jc3Var;
        }
        if (b2 == 1) {
            b = this.B;
            g75Var = this.A;
            k3bVarArr = this.z;
            k3bVarArr2 = this.y;
            az3Var = this.x;
            az3VarC = this.w;
            d26.N(obj);
        } else {
            if (b2 == 2) {
                b4 = this.B;
                g75Var2 = this.A;
                k3bVarArr3 = this.z;
                k3bVarArr4 = this.y;
                az3Var2 = this.x;
                d26.N(obj);
                k3bVarArr3[b4] = new k3b(g75Var2, obj);
                this.D = null;
                this.w = null;
                this.x = null;
                this.y = k3bVarArr4;
                this.z = k3bVarArr4;
                g75Var3 = g75.u;
                this.A = g75Var3;
                this.B = (byte) 2;
                this.C = (byte) 3;
                obj = az3Var2.T(this);
                if (obj != jc3Var) {
                    k3bVarArr5 = k3bVarArr4;
                    k3bVarArr6 = k3bVarArr5;
                }
                return jc3Var;
            }
            if (b2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b3 = this.B;
            g75Var3 = this.A;
            k3bVarArr6 = this.z;
            k3bVarArr5 = this.y;
            d26.N(obj);
        }
        k3bVarArr6[b3] = new k3b(g75Var3, obj);
        return jk8.S(k3bVarArr5);
        k3bVarArr[b] = new k3b(g75Var, obj);
        this.D = null;
        this.w = null;
        this.x = az3Var;
        this.y = k3bVarArr2;
        this.z = k3bVarArr2;
        g75Var2 = g75.t;
        this.A = g75Var2;
        this.B = (byte) 1;
        this.C = (byte) 2;
        obj = az3VarC.T(this);
        if (obj != jc3Var) {
            k3bVarArr3 = k3bVarArr2;
            k3bVarArr4 = k3bVarArr3;
            az3Var2 = az3Var;
            k3bVarArr3[b4] = new k3b(g75Var2, obj);
            this.D = null;
            this.w = null;
            this.x = null;
            this.y = k3bVarArr4;
            this.z = k3bVarArr4;
            g75Var3 = g75.u;
            this.A = g75Var3;
            this.B = (byte) 2;
            this.C = (byte) 3;
            obj = az3Var2.T(this);
            if (obj != jc3Var) {
                k3bVarArr5 = k3bVarArr4;
                k3bVarArr6 = k3bVarArr5;
                k3bVarArr6[b3] = new k3b(g75Var3, obj);
                return jk8.S(k3bVarArr5);
            }
        }
        return jc3Var;
    }
}
