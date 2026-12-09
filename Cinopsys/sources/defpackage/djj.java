package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class djj extends la3 {
    public int A;
    public List v;
    public List w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ jjj z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public djj(jjj jjjVar, la3 la3Var) {
        super(la3Var);
        this.z = jjjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.b(null, this);
    }
}
