package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class klj extends la3 {
    public final /* synthetic */ mlj A;
    public int B;
    public String v;
    public Iterator w;
    public List x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public klj(mlj mljVar, la3 la3Var) {
        super(la3Var);
        this.A = mljVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.k(null, null, null, this);
    }
}
