package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class c69 extends la3 {
    public String A;
    public rm8 B;
    public int C;
    public int D;
    public int E;
    public int F;
    public /* synthetic */ Object G;
    public final /* synthetic */ m69 H;
    public int I;
    public boolean v;
    public String w;
    public List x;
    public ArrayList y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c69(m69 m69Var, la3 la3Var) {
        super(la3Var);
        this.H = m69Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.d(false, this);
    }
}
