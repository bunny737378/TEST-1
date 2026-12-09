package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nef extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ qef B;
    public int C;
    public z7f v;
    public za8 w;
    public String x;
    public List y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nef(qef qefVar, la3 la3Var) {
        super(la3Var);
        this.B = qefVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.E(this, null, null, null);
    }
}
