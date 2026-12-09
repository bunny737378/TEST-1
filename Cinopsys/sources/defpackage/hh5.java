package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class hh5 extends la3 {
    public /* synthetic */ Object v;
    public int w;
    public final /* synthetic */ ih5 x;
    public sg5 y;
    public Serializable z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh5(ih5 ih5Var, ja3 ja3Var) {
        super(ja3Var);
        this.x = ih5Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.w |= Integer.MIN_VALUE;
        return this.x.a(null, this);
    }
}
