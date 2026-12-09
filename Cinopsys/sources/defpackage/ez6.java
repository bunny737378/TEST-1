package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ez6 extends la3 {
    public int A;
    public gng v;
    public dhc w;
    public List x;
    public /* synthetic */ Object y;
    public final /* synthetic */ fz6 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez6(fz6 fz6Var, la3 la3Var) {
        super(la3Var);
        this.z = fz6Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.g(null, null, false, false, null, this);
    }
}
