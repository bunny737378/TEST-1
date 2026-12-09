package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class i7k extends la3 {
    public bgd v;
    public Context w;
    public /* synthetic */ Object x;
    public final /* synthetic */ j7k y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7k(j7k j7kVar, la3 la3Var) {
        super(la3Var);
        this.y = j7kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.d(null, null, this);
    }
}
