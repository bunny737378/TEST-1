package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class w19 extends la3 {
    public Object A;
    public u09 B;
    public /* synthetic */ Object C;
    public final /* synthetic */ e29 D;
    public int E;
    public v09 v;
    public Iterator w;
    public List x;
    public ArrayList y;
    public ArrayList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w19(e29 e29Var, la3 la3Var) {
        super(la3Var);
        this.D = e29Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.t(null, this);
    }
}
