package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class dxj extends la3 {
    public List A;
    public Iterator B;
    public boolean C;
    public /* synthetic */ Object D;
    public final /* synthetic */ ixj E;
    public int F;
    public z6k v;
    public ut5 w;
    public List x;
    public List y;
    public ArrayList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dxj(ixj ixjVar, la3 la3Var) {
        super(la3Var);
        this.E = ixjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.B(null, null, false, null, this);
    }
}
