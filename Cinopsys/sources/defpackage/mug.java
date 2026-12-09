package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mug extends ojg implements gt5 {
    public final /* synthetic */ lp6 A;
    public boolean w;
    public final /* synthetic */ pug x;
    public final /* synthetic */ cug y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mug(pug pugVar, cug cugVar, int i, lp6 lp6Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = pugVar;
        this.y = cugVar;
        this.z = i;
        this.A = lp6Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((mug) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new mug(this.x, this.y, this.z, this.A, ja3Var);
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
        ef8 ef8Var = pug.n;
        Object objA = this.x.a(this.y, this.z, this.A, this);
        jc3 jc3Var = jc3.q;
        return objA == jc3Var ? jc3Var : objA;
    }
}
