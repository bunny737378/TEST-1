package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class tqi extends la3 {
    public int A;
    public boolean B;
    public /* synthetic */ Object C;
    public final /* synthetic */ uqi D;
    public int E;
    public cn9 v;
    public Collection w;
    public nqi x;
    public ArrayList y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tqi(uqi uqiVar, la3 la3Var) {
        super(la3Var);
        this.D = uqiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.i(null, 0, false, null, null, this);
    }
}
