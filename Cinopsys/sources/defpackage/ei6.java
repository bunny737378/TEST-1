package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ei6 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ ki6 B;
    public int C;
    public tbi v;
    public List w;
    public rc5 x;
    public int y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei6(ki6 ki6Var, la3 la3Var) {
        super(la3Var);
        this.B = ki6Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.f(null, 0, null, null, null, false, this);
    }
}
