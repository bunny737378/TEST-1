package defpackage;

import android.view.textclassifier.TextClassifier;

/* JADX INFO: loaded from: classes2.dex */
public final class xjb extends ojg implements ut5 {
    public final /* synthetic */ long A;
    public boolean w;
    public /* synthetic */ Object x;
    public final /* synthetic */ bkb y;
    public final /* synthetic */ CharSequence z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xjb(long j, ja3 ja3Var, bkb bkbVar, CharSequence charSequence) {
        super(2, ja3Var);
        this.y = bkbVar;
        this.z = charSequence;
        this.A = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((xjb) v((ja3) obj2, vm4.h(obj))).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        xjb xjbVar = new xjb(this.A, ja3Var, this.y, this.z);
        xjbVar.x = obj;
        return xjbVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        TextClassifier textClassifierH = vm4.h(this.x);
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            this.x = null;
            this.w = true;
            Object objB = this.y.b(this.z, this.A, textClassifierH, this);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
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
