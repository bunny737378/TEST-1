package defpackage;

import android.view.textclassifier.TextClassifier;

/* JADX INFO: loaded from: classes2.dex */
public final class yjb extends ojg implements ut5 {
    public boolean w;
    public final /* synthetic */ TextClassifier x;
    public final /* synthetic */ ut5 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yjb(TextClassifier textClassifier, ut5 ut5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = textClassifier;
        this.y = ut5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((yjb) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new yjb(this.x, this.y, ja3Var);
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
        TextClassifier textClassifier = this.x;
        if (textClassifier == null) {
            return null;
        }
        this.w = true;
        Object objP = this.y.p(textClassifier, this);
        jc3 jc3Var = jc3.q;
        return objP == jc3Var ? jc3Var : objP;
    }
}
