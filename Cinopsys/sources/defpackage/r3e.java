package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class r3e implements sg5 {
    public final /* synthetic */ sg5 q;
    public final /* synthetic */ pe6 t;
    public final /* synthetic */ int u;

    public r3e(sg5 sg5Var, pe6 pe6Var, int i) {
        this.q = sg5Var;
        this.t = pe6Var;
        this.u = i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        q3e q3eVar;
        if (ja3Var instanceof q3e) {
            q3eVar = (q3e) ja3Var;
            int i = q3eVar.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                q3eVar.w = i - Integer.MIN_VALUE;
            } else {
                q3eVar = new q3e(this, ja3Var);
            }
        } else {
            q3eVar = new q3e(this, ja3Var);
        }
        Object obj2 = q3eVar.v;
        int i2 = q3eVar.w;
        if (i2 == 0) {
            d26.N(obj2);
            t2e t2eVar = new t2e(this.t, (List) obj, this.u);
            q3eVar.w = 1;
            Object objM = this.q.m(t2eVar, q3eVar);
            jc3 jc3Var = jc3.q;
            if (objM == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj2);
        }
        return woi.a;
    }
}
