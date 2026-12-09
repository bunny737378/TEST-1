package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yoc extends ojg implements vt5 {
    public final /* synthetic */ bpc A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yoc(byte b, ja3 ja3Var, bpc bpcVar) {
        super(3, ja3Var);
        this.w = b;
        this.A = bpcVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        bpc bpcVar = this.A;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                yoc yocVar = new yoc((byte) 0, ja3Var, bpcVar);
                yocVar.y = sg5Var;
                yocVar.z = obj2;
                return yocVar.x(woiVar);
            default:
                yoc yocVar2 = new yoc((byte) 1, ja3Var, bpcVar);
                yocVar2.y = sg5Var;
                yocVar2.z = obj2;
                return yocVar2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        bpc bpcVar = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                sg5 sg5Var = this.y;
                Object obj2 = this.z;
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
                l5g l5gVarC = bpcVar.l.c((wv0) obj2);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var, l5gVarC, this) == jc3Var ? jc3Var : woiVar;
            default:
                sg5 sg5Var2 = this.y;
                Object obj3 = this.z;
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
                c83 c83VarB = bpcVar.k.b();
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, c83VarB, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
