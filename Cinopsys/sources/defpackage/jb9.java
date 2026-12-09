package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jb9 extends ojg implements gt5 {
    public final /* synthetic */ x3g A;
    public final /* synthetic */ kb9 B;
    public boolean w;
    public final /* synthetic */ float x;
    public final /* synthetic */ float y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb9(float f, float f2, float f3, x3g x3gVar, kb9 kb9Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = f;
        this.y = f2;
        this.z = f3;
        this.A = x3gVar;
        this.B = kb9Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((jb9) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new jb9(this.x, this.y, this.z, this.A, this.B, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        jb9 jb9Var;
        boolean z = this.w;
        kb9 kb9Var = this.B;
        byte b = 1;
        if (!z) {
            d26.N(obj);
            hb9 hb9Var = new hb9(kb9Var, b);
            this.w = true;
            jb9Var = this;
            Object objP = v76.p(this.x, this.y, this.z, this.A, hb9Var, jb9Var);
            jc3 jc3Var = jc3.q;
            if (objP == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            jb9Var = this;
        }
        kb9Var.b(jb9Var.y);
        return woi.a;
    }
}
