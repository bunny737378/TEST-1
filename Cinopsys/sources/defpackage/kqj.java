package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class kqj extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ xqj B;
    public int C;
    public ArrayList v;
    public ArrayList w;
    public s2k x;
    public ArrayList y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kqj(xqj xqjVar, la3 la3Var) {
        super(la3Var);
        this.B = xqjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.c(null, this);
    }
}
