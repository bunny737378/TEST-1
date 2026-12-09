package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class glj extends la3 {
    public List v;
    public Iterator w;
    public /* synthetic */ Object x;
    public final /* synthetic */ mlj y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public glj(mlj mljVar, la3 la3Var) {
        super(la3Var);
        this.y = mljVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.g(null, this);
    }
}
