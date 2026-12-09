package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class blj extends la3 {
    public final /* synthetic */ mlj A;
    public int B;
    public Iterator v;
    public wh9 w;
    public List x;
    public Iterator y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public blj(mlj mljVar, la3 la3Var) {
        super(la3Var);
        this.A = mljVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.b(null, this);
    }
}
