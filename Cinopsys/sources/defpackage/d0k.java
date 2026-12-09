package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class d0k extends la3 {
    public boolean v;
    public /* synthetic */ Object w;
    public final /* synthetic */ k0k x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0k(k0k k0kVar, la3 la3Var) {
        super(la3Var);
        this.x = k0kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        Serializable serializableP = this.x.p(false, null, this);
        return serializableP == jc3.q ? serializableP : new dcd(serializableP);
    }
}
