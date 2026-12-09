package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a38 extends la3 {
    public final /* synthetic */ g38 A;
    public int B;
    public String v;
    public List w;
    public wv0 x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a38(g38 g38Var, la3 la3Var) {
        super(la3Var);
        this.A = g38Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        Object objP = this.A.p(this, null, null);
        return objP == jc3.q ? objP : new dcd(objP);
    }
}
