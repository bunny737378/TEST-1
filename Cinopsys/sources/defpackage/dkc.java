package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dkc extends ojg implements gt5 {
    public boolean w;

    public dkc() {
        super(1, null);
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((dkc) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new dkc(1, ja3Var);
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
        y9e y9eVar = pjc.u;
        pjc pjcVarD = bki.D();
        this.w = true;
        Object objP = jz1.p(pjcVarD, this);
        jc3 jc3Var = jc3.q;
        return objP == jc3Var ? jc3Var : objP;
    }
}
