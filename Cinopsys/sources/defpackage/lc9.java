package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lc9 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ String B;
    public boolean w;
    public final /* synthetic */ cd9 x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc9(cd9 cd9Var, int i, int i2, int i3, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = cd9Var;
        this.y = i;
        this.z = i2;
        this.A = i3;
        this.B = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((lc9) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new lc9(this.x, this.y, this.z, this.A, this.B, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (z) {
            if (z) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        String str = this.B;
        cd9 cd9Var = this.x;
        kc9 kc9Var = new kc9(cd9Var, this.y, this.z, this.A, str, null);
        this.w = true;
        Object objV = cd9Var.v(tb9.t, kc9Var, this);
        jc3 jc3Var = jc3.q;
        return objV == jc3Var ? jc3Var : objV;
    }
}
