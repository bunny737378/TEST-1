package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ckf extends la3 {
    public erf v;
    public List w;
    public /* synthetic */ Object x;
    public final /* synthetic */ jkf y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ckf(jkf jkfVar, la3 la3Var) {
        super(la3Var);
        this.y = jkfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.x(null, null, this);
    }
}
