package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class gya extends la3 {
    public final /* synthetic */ qza A;
    public int B;
    public rxa v;
    public List w;
    public j1d x;
    public Map y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gya(qza qzaVar, la3 la3Var) {
        super(la3Var);
        this.A = qzaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.i(null, null, this);
    }
}
