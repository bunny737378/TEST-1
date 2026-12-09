package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class pc0 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ rc0 B;
    public int C;
    public rc0 v;
    public rc0 w;
    public List x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc0(rc0 rc0Var, la3 la3Var) {
        super(la3Var);
        this.B = rc0Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return rc0.e(this.B, null, this);
    }
}
