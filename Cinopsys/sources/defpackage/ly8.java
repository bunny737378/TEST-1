package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ly8 extends la3 {
    public Map A;
    public Iterator B;
    public int C;
    public int D;
    public /* synthetic */ Object E;
    public final /* synthetic */ my8 F;
    public int G;
    public Set v;
    public Iterator w;
    public ey8 x;
    public List y;
    public mt8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly8(my8 my8Var, la3 la3Var) {
        super(la3Var);
        this.F = my8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.g(this);
    }
}
