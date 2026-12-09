package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class gnj extends la3 {
    public final /* synthetic */ rnj A;
    public int B;
    public ArrayList v;
    public boolean w;
    public boolean x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gnj(rnj rnjVar, la3 la3Var) {
        super(la3Var);
        this.A = rnjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.d(null, null, false, false, 0, this);
    }
}
