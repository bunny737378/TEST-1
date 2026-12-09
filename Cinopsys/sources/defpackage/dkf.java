package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class dkf extends la3 {
    public Iterator v;
    public /* synthetic */ Object w;
    public final /* synthetic */ jkf x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dkf(jkf jkfVar, la3 la3Var) {
        super(la3Var);
        this.x = jkfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.y(this, null, null, null);
    }
}
