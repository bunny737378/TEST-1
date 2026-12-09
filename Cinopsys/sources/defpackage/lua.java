package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class lua extends la3 {
    public wv0 A;
    public /* synthetic */ Object B;
    public final /* synthetic */ mua C;
    public int D;
    public wv0 v;
    public Set w;
    public ArrayList x;
    public Iterator y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lua(mua muaVar, la3 la3Var) {
        super(la3Var);
        this.C = muaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.e(null, this);
    }
}
