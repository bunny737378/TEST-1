package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a4d extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ g4d y;
    public final /* synthetic */ l4d z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a4d(g4d g4dVar, l4d l4dVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = g4dVar;
        this.z = l4dVar;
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
        return ((a4d) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        l4d l4dVar = this.z;
        g4d g4dVar = this.y;
        switch (b) {
            case 0:
                return new a4d(g4dVar, l4dVar, ja3Var, (byte) 0);
            default:
                return new a4d(g4dVar, l4dVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        l4d l4dVar = this.z;
        g4d g4dVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                this.x = true;
                int i = g4d.x;
                if (g4dVar.b(this) == jc3Var) {
                    return jc3Var;
                }
                if (g4dVar.l) {
                    return g4dVar.g.a(l4dVar);
                }
                return null;
            default:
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
                this.x = true;
                int i2 = g4d.x;
                Object objD = g4dVar.d(l4dVar, this);
                return objD == jc3Var ? jc3Var : objD;
        }
    }
}
