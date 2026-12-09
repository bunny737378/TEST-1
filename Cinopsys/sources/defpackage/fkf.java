package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class fkf extends la3 {
    public Object A;
    public cze B;
    public /* synthetic */ Object C;
    public final /* synthetic */ jkf D;
    public int E;
    public ArrayList v;
    public Iterator w;
    public vtg x;
    public Integer y;
    public Integer z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fkf(jkf jkfVar, la3 la3Var) {
        super(la3Var);
        this.D = jkfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.A(null, this);
    }
}
