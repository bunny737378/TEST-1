package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class iwj extends la3 {
    public int A;
    public Iterator v;
    public k3b w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ixj z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iwj(ixj ixjVar, ja3 ja3Var) {
        super(ja3Var);
        this.z = ixjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.e(null, this);
    }
}
