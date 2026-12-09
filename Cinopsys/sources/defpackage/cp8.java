package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class cp8 extends la3 {
    public int A;
    public int B;
    public boolean C;
    public /* synthetic */ Object D;
    public final /* synthetic */ ep8 E;
    public int F;
    public String v;
    public String w;
    public Map x;
    public ep8 y;
    public ep8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cp8(ep8 ep8Var, la3 la3Var) {
        super(la3Var);
        this.E = ep8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.e0(null, 0, false, this);
    }
}
