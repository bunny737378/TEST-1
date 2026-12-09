package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ib9 extends ojg implements gt5 {
    public boolean w;
    public final /* synthetic */ float x;
    public final /* synthetic */ float y;
    public final /* synthetic */ kb9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib9(float f, float f2, kb9 kb9Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = f;
        this.y = f2;
        this.z = kb9Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((ib9) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new ib9(this.x, this.y, this.z, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        ib9 ib9Var;
        boolean z = this.w;
        kb9 kb9Var = this.z;
        if (!z) {
            d26.N(obj);
            tji tjiVarO0 = ayc.o0(900, 0, ihk.g0, 2);
            hb9 hb9Var = new hb9(kb9Var, (byte) 0);
            this.w = true;
            ib9Var = this;
            Object objR = v76.r(this.x, this.y, tjiVarO0, hb9Var, ib9Var, 4);
            jc3 jc3Var = jc3.q;
            if (objR == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            ib9Var = this;
        }
        kb9Var.b(ib9Var.y);
        return woi.a;
    }
}
