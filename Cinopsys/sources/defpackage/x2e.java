package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x2e extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ z3e y;
    public final /* synthetic */ iqh z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x2e(z3e z3eVar, iqh iqhVar, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = z3eVar;
        this.z = iqhVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((x2e) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        iqh iqhVar = this.z;
        z3e z3eVar = this.y;
        switch (b) {
            case 0:
                return new x2e(z3eVar, iqhVar, ja3Var, (byte) 0);
            default:
                return new x2e(z3eVar, iqhVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        iqh iqhVar = this.z;
        z3e z3eVar = this.y;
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
                d26.N(obj);
                this.x = true;
                Object objH = z3eVar.g.H((String) iqhVar.a, (String) iqhVar.b, (String) iqhVar.c, (String) iqhVar.d, (Integer) iqhVar.e, (Integer) iqhVar.f, (String) iqhVar.g, true, this);
                if (objH != jc3Var) {
                    objH = woiVar;
                }
                return objH == jc3Var ? jc3Var : woiVar;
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
                lxc lxcVar = z3eVar.i;
                String str = (String) iqhVar.b;
                String str2 = (String) iqhVar.c;
                String str3 = (String) iqhVar.d;
                Integer num = (Integer) iqhVar.e;
                Integer num2 = (Integer) iqhVar.f;
                this.x = true;
                return lxcVar.A(this, num, num2, str, str2, str3) == jc3Var ? jc3Var : woiVar;
        }
    }
}
