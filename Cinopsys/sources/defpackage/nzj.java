package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class nzj extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ pzj w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nzj(pzj pzjVar, la3 la3Var) {
        super(la3Var);
        this.w = pzjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        Serializable serializableB = this.w.b(this);
        return serializableB == jc3.q ? serializableB : new dcd(serializableB);
    }
}
