package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class r8f extends la3 {
    public Collection v;
    public Iterator w;
    public /* synthetic */ Object x;
    public final /* synthetic */ x8f y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8f(x8f x8fVar, la3 la3Var) {
        super(la3Var);
        this.y = x8fVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.l(null, this);
    }
}
