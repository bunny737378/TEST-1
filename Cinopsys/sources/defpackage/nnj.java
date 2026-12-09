package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nnj extends la3 {
    public final /* synthetic */ rnj A;
    public int B;
    public ArrayList v;
    public List w;
    public String x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nnj(rnj rnjVar, la3 la3Var) {
        super(la3Var);
        this.A = rnjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.n(null, false, this);
    }
}
