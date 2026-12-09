package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class ule extends la3 {
    public boolean A;
    public boolean B;
    public /* synthetic */ Object C;
    public final /* synthetic */ cme D;
    public int E;
    public ArrayList v;
    public Iterator w;
    public wv0 x;
    public Serializable y;
    public Collection z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ule(cme cmeVar, la3 la3Var) {
        super(la3Var);
        this.D = cmeVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.n(this);
    }
}
