package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class ilj extends la3 {
    public Collection v;
    public Iterator w;
    public /* synthetic */ Object x;
    public final /* synthetic */ mlj y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ilj(mlj mljVar, la3 la3Var) {
        super(la3Var);
        this.y = mljVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.j(null, this);
    }
}
