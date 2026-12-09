package defpackage;

import java.util.AbstractList;

/* JADX INFO: loaded from: classes2.dex */
public final class g4e extends la3 {
    public int A;
    public wv0 v;
    public AbstractList w;
    public long x;
    public /* synthetic */ Object y;
    public final /* synthetic */ j4e z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4e(j4e j4eVar, ja3 ja3Var) {
        super(ja3Var);
        this.z = j4eVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.g(null, null, this);
    }
}
