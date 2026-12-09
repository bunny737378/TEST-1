package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class tda extends la3 {
    public aea v;
    public Iterator w;
    public /* synthetic */ Object x;
    public final /* synthetic */ aea y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tda(aea aeaVar, la3 la3Var) {
        super(la3Var);
        this.y = aeaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return aea.j(this.y, null, this);
    }
}
