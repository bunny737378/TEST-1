package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class fyj extends la3 {
    public String A;
    public Collection B;
    public Iterator C;
    public /* synthetic */ Object D;
    public final /* synthetic */ lyj E;
    public int F;
    public long v;
    public long w;
    public int x;
    public lyj y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fyj(lyj lyjVar, la3 la3Var) {
        super(la3Var);
        this.E = lyjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        Object objG = this.E.g(0L, 0, null, null, null, this);
        return objG == jc3.q ? objG : new dcd(objG);
    }
}
