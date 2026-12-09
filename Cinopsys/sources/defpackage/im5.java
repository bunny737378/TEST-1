package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class im5 extends la3 {
    public int A;
    public List v;
    public Collection w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ jm5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im5(jm5 jm5Var, la3 la3Var) {
        super(la3Var);
        this.z = jm5Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.c(this);
    }
}
