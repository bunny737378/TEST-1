package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f4e extends la3 {
    public final /* synthetic */ j4e A;
    public int B;
    public wv0 v;
    public List w;
    public List x;
    public long y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4e(j4e j4eVar, la3 la3Var) {
        super(la3Var);
        this.A = j4eVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.f(null, null, this);
    }
}
