package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ikf extends la3 {
    public long A;
    public int B;
    public int C;
    public /* synthetic */ Object D;
    public final /* synthetic */ jkf E;
    public int F;
    public List v;
    public ArrayList w;
    public Set x;
    public Iterator y;
    public fmc z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ikf(jkf jkfVar, la3 la3Var) {
        super(la3Var);
        this.E = jkfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.D(null, 0L, this);
    }
}
