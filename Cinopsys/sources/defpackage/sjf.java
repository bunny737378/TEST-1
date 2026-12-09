package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class sjf extends la3 {
    public final /* synthetic */ jkf A;
    public int B;
    public de6 v;
    public List w;
    public List x;
    public Iterator y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sjf(jkf jkfVar, la3 la3Var) {
        super(la3Var);
        this.A = jkfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.l(null, null, null, this);
    }
}
