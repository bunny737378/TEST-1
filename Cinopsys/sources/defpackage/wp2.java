package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class wp2 extends la3 {
    public final /* synthetic */ bq2 A;
    public int B;
    public String v;
    public List w;
    public List x;
    public bq2 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wp2(bq2 bq2Var, la3 la3Var) {
        super(la3Var);
        this.A = bq2Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.d(this, null, null, null);
    }
}
