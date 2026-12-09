package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class hm5 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ jm5 B;
    public int C;
    public int v;
    public long w;
    public LinkedHashSet x;
    public Iterator y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm5(jm5 jm5Var, la3 la3Var) {
        super(la3Var);
        this.B = jm5Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.b(0L, this);
    }
}
