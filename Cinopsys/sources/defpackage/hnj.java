package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class hnj extends la3 {
    public int A;
    public List v;
    public anj w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ rnj z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hnj(rnj rnjVar, la3 la3Var) {
        super(la3Var);
        this.z = rnjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.e(null, null, false, this);
    }
}
