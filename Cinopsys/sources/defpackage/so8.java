package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class so8 extends la3 {
    public int A;
    public String v;
    public Map w;
    public ep8 x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ep8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so8(ep8 ep8Var, la3 la3Var) {
        super(la3Var);
        this.z = ep8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.H(null, null, this);
    }
}
