package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wxg extends ybd implements ut5 {
    public final /* synthetic */ gt5 A;
    public boolean u;
    public /* synthetic */ Object v;
    public final /* synthetic */ hc3 w;
    public final /* synthetic */ mqb x;
    public final /* synthetic */ gt5 y;
    public final /* synthetic */ vt5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wxg(hc3 hc3Var, mqb mqbVar, gt5 gt5Var, vt5 vt5Var, gt5 gt5Var2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = hc3Var;
        this.x = mqbVar;
        this.y = gt5Var;
        this.z = vt5Var;
        this.A = gt5Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((wxg) v((ja3) obj2, (ujg) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        wxg wxgVar = new wxg(this.w, this.x, this.y, this.z, this.A, ja3Var);
        wxgVar.v = obj;
        return wxgVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        ujg ujgVar = (ujg) this.v;
        boolean z = this.u;
        if (!z) {
            d26.N(obj);
            this.v = null;
            this.u = true;
            Object objH = ayg.h(ujgVar, this.w, this.x, this.y, this.z, this.A, this);
            jc3 jc3Var = jc3.q;
            if (objH == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
