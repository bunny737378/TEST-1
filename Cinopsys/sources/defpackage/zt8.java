package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zt8 extends la3 {
    public List A;
    public Collection B;
    public boolean C;
    public int D;
    public int E;
    public int F;
    public /* synthetic */ Object G;
    public final /* synthetic */ au8 H;
    public int I;
    public String v;
    public String w;
    public LinkedHashSet x;
    public ArrayList y;
    public eu8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt8(au8 au8Var, la3 la3Var) {
        super(la3Var);
        this.H = au8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.d(this, null, false);
    }
}
