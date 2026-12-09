package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class ijj extends la3 {
    public final /* synthetic */ jjj A;
    public int B;
    public wh9 v;
    public ArrayList w;
    public Iterator x;
    public long y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ijj(jjj jjjVar, la3 la3Var) {
        super(la3Var);
        this.A = jjjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.f(null, null, 0L, this);
    }
}
