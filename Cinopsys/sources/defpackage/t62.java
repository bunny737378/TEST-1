package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class t62 extends la3 {
    public pp6 v;
    public Context w;
    public /* synthetic */ Object x;
    public final /* synthetic */ w62 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t62(w62 w62Var, la3 la3Var) {
        super(la3Var);
        this.y = w62Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.c(this);
    }
}
