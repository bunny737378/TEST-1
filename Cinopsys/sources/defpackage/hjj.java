package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class hjj extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ jjj B;
    public int C;
    public j1d v;
    public ArrayList w;
    public Iterator x;
    public Object y;
    public ajj z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hjj(jjj jjjVar, la3 la3Var) {
        super(la3Var);
        this.B = jjjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.e(null, this);
    }
}
