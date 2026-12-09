package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class rtd extends la3 {
    public wh9 v;
    public List w;
    public /* synthetic */ Object x;
    public final /* synthetic */ xtd y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rtd(xtd xtdVar, la3 la3Var) {
        super(la3Var);
        this.y = xtdVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.h(null, this);
    }
}
