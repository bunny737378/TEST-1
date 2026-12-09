package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class gma extends la3 {
    public Map v;
    public /* synthetic */ Object w;
    public final /* synthetic */ nma x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gma(nma nmaVar, la3 la3Var) {
        super(la3Var);
        this.x = nmaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.l(null, this);
    }
}
