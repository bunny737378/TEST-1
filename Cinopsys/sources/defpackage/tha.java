package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class tha implements sg5 {
    public final /* synthetic */ sg5 q;
    public final /* synthetic */ int t;

    public tha(sg5 sg5Var, int i) {
        this.q = sg5Var;
        this.t = i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        sha shaVar;
        if (ja3Var instanceof sha) {
            shaVar = (sha) ja3Var;
            int i = shaVar.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                shaVar.w = i - Integer.MIN_VALUE;
            } else {
                shaVar = new sha(this, ja3Var);
            }
        } else {
            shaVar = new sha(this, ja3Var);
        }
        Object obj2 = shaVar.v;
        int i2 = shaVar.w;
        if (i2 == 0) {
            d26.N(obj2);
            Boolean boolValueOf = Boolean.valueOf(((Map) obj).containsKey(new Integer(this.t)));
            shaVar.w = 1;
            Object objM = this.q.m(boolValueOf, shaVar);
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
