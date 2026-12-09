package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class o59 extends la3 {
    public int A;
    public int B;
    public /* synthetic */ Object C;
    public final /* synthetic */ w59 D;
    public int E;
    public List v;
    public List w;
    public gt5 x;
    public ArrayList y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o59(w59 w59Var, la3 la3Var) {
        super(la3Var);
        this.D = w59Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.c(null, 0, null, null, null, this);
    }
}
