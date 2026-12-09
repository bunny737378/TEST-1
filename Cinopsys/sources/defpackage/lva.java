package defpackage;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class lva extends la3 {
    public HashMap A;
    public String B;
    public uva C;
    public ym9 D;
    public int E;
    public /* synthetic */ Object F;
    public final /* synthetic */ uva G;
    public int H;
    public HashMap v;
    public HashMap w;
    public Iterator x;
    public vva y;
    public ym9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lva(uva uvaVar, la3 la3Var) {
        super(la3Var);
        this.G = uvaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.F = obj;
        this.H |= Integer.MIN_VALUE;
        return this.G.b(null, this);
    }
}
