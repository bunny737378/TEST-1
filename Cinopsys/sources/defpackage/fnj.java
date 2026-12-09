package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class fnj extends la3 {
    public List v;
    public long w;
    public /* synthetic */ Object x;
    public final /* synthetic */ rnj y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fnj(rnj rnjVar, la3 la3Var) {
        super(la3Var);
        this.y = rnjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.c(null, 0L, null, this);
    }
}
