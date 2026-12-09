package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class nc0 extends la3 {
    public int A;
    public Object v;
    public Context w;
    public bo4 x;
    public /* synthetic */ Object y;
    public final /* synthetic */ rc0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc0(rc0 rc0Var, la3 la3Var) {
        super(la3Var);
        this.z = rc0Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return rc0.b(this.z, null, null, this);
    }
}
