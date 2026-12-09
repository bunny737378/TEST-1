package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f38 extends la3 {
    public String v;
    public List w;
    public /* synthetic */ Object x;
    public final /* synthetic */ g38 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f38(g38 g38Var, la3 la3Var) {
        super(la3Var);
        this.y = g38Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.t(this, null, null);
    }
}
