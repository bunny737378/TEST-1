package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class aq2 extends la3 {
    public int A;
    public String v;
    public List w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ bq2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq2(bq2 bq2Var, la3 la3Var) {
        super(la3Var);
        this.z = bq2Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.f(this, null, null);
    }
}
