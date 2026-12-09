package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class pc7 extends la3 {
    public final /* synthetic */ qc7 A;
    public int B;
    public sv3 v;
    public qc7 w;
    public LinkedHashMap x;
    public String y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc7(qc7 qc7Var, bd1 bd1Var) {
        super(bd1Var);
        this.A = qc7Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.c(null, this);
    }
}
