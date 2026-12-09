package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ewh extends la3 {
    public cte v;
    public List w;
    public /* synthetic */ Object x;
    public final /* synthetic */ gwh y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ewh(gwh gwhVar, la3 la3Var) {
        super(la3Var);
        this.y = gwhVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.O(null, this);
    }
}
