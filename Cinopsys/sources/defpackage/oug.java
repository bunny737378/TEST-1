package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oug extends ojg implements gt5 {
    public boolean w;
    public final /* synthetic */ y01 x;
    public final /* synthetic */ boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oug(y01 y01Var, boolean z, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = y01Var;
        this.y = z;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((oug) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new oug(this.x, this.y, ja3Var);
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
        this.w = true;
        Object objD = this.x.d(this.y, this);
        jc3 jc3Var = jc3.q;
        return objD == jc3Var ? jc3Var : objD;
    }
}
