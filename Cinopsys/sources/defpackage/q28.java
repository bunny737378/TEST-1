package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class q28 extends la3 {
    public Iterator A;
    public pz7 B;
    public /* synthetic */ Object C;
    public final /* synthetic */ g38 D;
    public int E;
    public String v;
    public String w;
    public ArrayList x;
    public m1d y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q28(g38 g38Var, la3 la3Var) {
        super(la3Var);
        this.D = g38Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.i(null, null, null, this);
    }
}
