package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qrd extends ojg implements ut5 {
    public int w;
    public trd x;
    public boolean y;
    public final /* synthetic */ trd z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qrd(trd trdVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = trdVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((qrd) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new qrd(this.z, ja3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        trd trdVar;
        int i;
        jc3 jc3Var = jc3.q;
        boolean z = this.y;
        Object[] objArr = 0;
        if (!z) {
            d26.N(obj);
            int i2 = this.z.a.u.get();
            trdVar = this.z;
            g4d g4dVar = trdVar.a;
            l4d l4dVar = l4d.SdkSettings;
            this.x = trdVar;
            this.w = i2;
            this.y = true;
            Object objT = i53.T(g4dVar.f, new a4d(g4dVar, l4dVar, objArr == true ? 1 : 0, (byte) 0), this);
            if (objT == jc3Var) {
                return jc3Var;
            }
            i = i2;
            obj = objT;
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.w;
            trdVar = this.x;
            d26.N(obj);
        }
        j33 j33Var = (j33) obj;
        q4d q4dVar = j33Var != null ? (q4d) j33Var.get("default") : null;
        trdVar.getClass();
        prd prdVarF = trd.f(q4dVar);
        vkc vkcVar = this.z.f;
        if (vkcVar != null) {
            this.z.c(i, prdVarF, vkcVar);
        }
        return woi.a;
    }
}
