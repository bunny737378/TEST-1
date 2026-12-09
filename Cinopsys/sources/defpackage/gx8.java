package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gx8 extends ojg implements ut5 {
    public final /* synthetic */ ax8 A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ xx8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gx8(xx8 xx8Var, ax8 ax8Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = xx8Var;
        this.A = ax8Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((gx8) v((ja3) obj2, (n0a) obj)).x(woiVar);
            default:
                return ((gx8) v((ja3) obj2, (cze) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                gx8 gx8Var = new gx8(this.z, this.A, ja3Var, (byte) 0);
                gx8Var.y = obj;
                return gx8Var;
            default:
                gx8 gx8Var2 = new gx8(this.z, this.A, ja3Var, (byte) 1);
                gx8Var2.y = obj;
                return gx8Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ax8 ax8Var = this.A;
        xx8 xx8Var = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                n0a n0aVar = (n0a) this.y;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    return xx8Var.h(n0aVar, ax8Var, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                cze czeVar = (cze) this.y;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    return xx8Var.i(czeVar, ax8Var, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
