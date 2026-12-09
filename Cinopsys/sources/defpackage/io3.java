package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class io3 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ jo3 B;
    public int C;
    public zn3 v;
    public v4a w;
    public Serializable x;
    public Object y;
    public mp3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io3(jo3 jo3Var, la3 la3Var) {
        super(la3Var);
        this.B = jo3Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.a(null, this);
    }
}
