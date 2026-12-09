package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vz8 extends la3 {
    public Iterator v;
    public List w;
    public /* synthetic */ Object x;
    public final /* synthetic */ p09 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz8(p09 p09Var, la3 la3Var) {
        super(la3Var);
        this.y = p09Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.a(null, this);
    }
}
