package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w94 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ ea4 y;
    public final /* synthetic */ bx1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w94(ea4 ea4Var, bx1 bx1Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = ea4Var;
        this.z = bx1Var;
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
        return ((w94) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new w94(this.y, this.z, ja3Var, (byte) 0);
            default:
                return new w94(this.y, this.z, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        bx1 bx1Var = this.z;
        ea4 ea4Var = this.y;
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
                tw1 tw1Var = ea4Var.f;
                String strName = bx1Var.name();
                this.x = true;
                return tw1Var.b(strName, this) == jc3Var ? jc3Var : woiVar;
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
                tw1 tw1Var2 = ea4Var.f;
                String strName2 = bx1Var.name();
                this.x = true;
                return tw1Var2.h(strName2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
