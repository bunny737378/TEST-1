package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class dlj extends la3 {
    public final /* synthetic */ mlj A;
    public int B;
    public ArrayList v;
    public ArrayList w;
    public int x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dlj(mlj mljVar, la3 la3Var) {
        super(la3Var);
        this.A = mljVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.d(null, this);
    }
}
