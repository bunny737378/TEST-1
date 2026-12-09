package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class aaa extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ne4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aaa(ne4 ne4Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = ne4Var;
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
            case 1:
                break;
        }
        return ((aaa) v(ja3Var, str)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                aaa aaaVar = new aaa(this.z, ja3Var, (byte) 0);
                aaaVar.y = obj;
                return aaaVar;
            case 1:
                aaa aaaVar2 = new aaa(this.z, ja3Var, (byte) 1);
                aaaVar2.y = obj;
                return aaaVar2;
            default:
                aaa aaaVar3 = new aaa(this.z, ja3Var, (byte) 2);
                aaaVar3.y = obj;
                return aaaVar3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        byte b = this.w;
        ne4 ne4Var = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                String str = (String) this.y;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                h79 h79Var = (h79) ne4Var.getValue();
                this.y = null;
                this.x = true;
                h79Var.getClass();
                Object objI = a25.i(h79Var, str, this);
                return objI == jc3Var ? jc3Var : objI;
            case 1:
                String str2 = (String) this.y;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rpf rpfVar = (rpf) ne4Var.getValue();
                this.y = null;
                this.x = true;
                rpfVar.getClass();
                Object objI2 = a25.i(rpfVar, str2, this);
                return objI2 == jc3Var ? jc3Var : objI2;
            default:
                String str3 = (String) this.y;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                b3k b3kVar = (b3k) ne4Var.getValue();
                this.y = null;
                this.x = true;
                b3kVar.getClass();
                Object objI3 = a25.i(b3kVar, str3, this);
                return objI3 == jc3Var ? jc3Var : objI3;
        }
    }
}
