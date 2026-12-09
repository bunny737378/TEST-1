package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class r7 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ w7 B;
    public int C;
    public o7 v;
    public o1d w;
    public Map x;
    public Set y;
    public dd3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(w7 w7Var, la3 la3Var) {
        super(la3Var);
        this.B = w7Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.b(null, this);
    }
}
