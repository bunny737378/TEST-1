package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class at4 extends la3 {
    public wv0 v;
    public List w;
    public /* synthetic */ Object x;
    public final /* synthetic */ ct4 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at4(ct4 ct4Var, la3 la3Var) {
        super(la3Var);
        this.y = ct4Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.a(null, null, this);
    }
}
