package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class hmg extends la3 {
    public vtg A;
    public ArrayList B;
    public /* synthetic */ Object C;
    public final /* synthetic */ kmg D;
    public int E;
    public rmg v;
    public List w;
    public ArrayList x;
    public Iterator y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hmg(kmg kmgVar, la3 la3Var) {
        super(la3Var);
        this.D = kmgVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.p(null, null, this);
    }
}
