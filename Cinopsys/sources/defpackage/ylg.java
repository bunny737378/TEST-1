package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ylg extends la3 {
    public Iterator A;
    public Iterator B;
    public /* synthetic */ Object C;
    public final /* synthetic */ kmg D;
    public int E;
    public rmg v;
    public List w;
    public Object x;
    public Iterator y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ylg(kmg kmgVar, la3 la3Var) {
        super(la3Var);
        this.D = kmgVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.j(null, null, this);
    }
}
