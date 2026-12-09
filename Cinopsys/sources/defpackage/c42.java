package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c42 extends ojg implements ut5 {
    public final /* synthetic */ sg5 A;
    public final /* synthetic */ byte w = 1;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ f42 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c42(f42 f42Var, sg5 sg5Var, Object obj, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = f42Var;
        this.A = sg5Var;
        this.y = obj;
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
        return ((c42) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        sg5 sg5Var = this.A;
        f42 f42Var = this.z;
        switch (b) {
            case 0:
                return new c42(f42Var, sg5Var, this.y, ja3Var);
            default:
                c42 c42Var = new c42(f42Var, sg5Var, ja3Var);
                c42Var.y = obj;
                return c42Var;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        sg5 sg5Var = this.A;
        f42 f42Var = this.z;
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
                vt5 vt5Var = f42Var.w;
                Object obj2 = this.y;
                this.x = true;
                return vt5Var.g(sg5Var, obj2, this) == jc3Var ? jc3Var : woiVar;
            default:
                hc3 hc3Var = (hc3) this.y;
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
                o1d o1dVar = new o1d();
                rg5 rg5Var = f42Var.v;
                e42 e42Var = new e42(o1dVar, hc3Var, f42Var, sg5Var);
                this.y = null;
                this.x = true;
                return rg5Var.a(e42Var, this) == jc3Var ? jc3Var : woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c42(f42 f42Var, sg5 sg5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = f42Var;
        this.A = sg5Var;
    }
}
