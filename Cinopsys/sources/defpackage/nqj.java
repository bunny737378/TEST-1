package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class nqj extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ xqj B;
    public int C;
    public ArrayList v;
    public List w;
    public Set x;
    public Collection y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nqj(xqj xqjVar, la3 la3Var) {
        super(la3Var);
        this.B = xqjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.h(null, this);
    }
}
