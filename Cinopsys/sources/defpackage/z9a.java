package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class z9a extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ ne4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z9a(ne4 ne4Var, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = ne4Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((z9a) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new z9a(this.y, ja3Var, (byte) 0);
            case 1:
                return new z9a(this.y, ja3Var, (byte) 1);
            default:
                return new z9a(this.y, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        ne4 ne4Var = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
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
                this.x = true;
                h79Var.getClass();
                Object objA = a25.a(h79Var, this);
                return objA == jc3Var ? jc3Var : objA;
            case 1:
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
                this.x = true;
                rpfVar.getClass();
                Object objA2 = a25.a(rpfVar, this);
                return objA2 == jc3Var ? jc3Var : objA2;
            default:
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
                this.x = true;
                b3kVar.getClass();
                Object objA3 = a25.a(b3kVar, this);
                return objA3 == jc3Var ? jc3Var : objA3;
        }
    }
}
