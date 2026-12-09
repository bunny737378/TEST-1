package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class i6b extends la3 {
    public Object v;
    public Serializable w;
    public /* synthetic */ Object x;
    public final /* synthetic */ k6b y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6b(k6b k6bVar, la3 la3Var) {
        super(la3Var);
        this.y = k6bVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.e(null, null, this);
    }
}
