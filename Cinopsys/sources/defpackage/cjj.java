package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class cjj extends la3 {
    public Set A;
    public Iterator B;
    public boolean C;
    public /* synthetic */ Object D;
    public final /* synthetic */ jjj E;
    public int F;
    public Map v;
    public j1d w;
    public Iterator x;
    public wh9 y;
    public Set z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cjj(jjj jjjVar, la3 la3Var) {
        super(la3Var);
        this.E = jjjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.a(null, false, this);
    }
}
