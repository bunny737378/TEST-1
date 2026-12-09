package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class jnj extends la3 {
    public final /* synthetic */ rnj A;
    public int B;
    public anj v;
    public List w;
    public stj x;
    public Iterator y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jnj(rnj rnjVar, la3 la3Var) {
        super(la3Var);
        this.A = rnjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.j(null, this);
    }
}
