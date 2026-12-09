package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cpf extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ lpf z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cpf(lpf lpfVar, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = lpfVar;
        this.A = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        String str = (String) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((cpf) v(ja3Var, str)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                cpf cpfVar = new cpf(this.z, this.A, ja3Var, (byte) 0);
                cpfVar.y = obj;
                return cpfVar;
            default:
                cpf cpfVar2 = new cpf(this.z, this.A, ja3Var, (byte) 1);
                cpfVar2.y = obj;
                return cpfVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        lpf lpfVar = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                String str = (String) this.y;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ih0 ih0Var = new ih0((byte) 3);
                String strP = bjb.p("primaryMovie ", str);
                bpf bpfVar = new bpf(this.z, str, this.A, ih0Var, null, (byte) 0);
                this.y = null;
                this.x = true;
                int i = lpf.i;
                return lpfVar.a(ih0Var, strP, bpfVar, this) == jc3Var ? jc3Var : woiVar;
            default:
                String str2 = (String) this.y;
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
                ih0 ih0Var2 = new ih0((byte) 3);
                String strP2 = bjb.p("primaryShow ", str2);
                bpf bpfVar2 = new bpf(this.z, str2, this.A, ih0Var2, null, (byte) 1);
                this.y = null;
                this.x = true;
                int i2 = lpf.i;
                return lpfVar.a(ih0Var2, strP2, bpfVar2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
