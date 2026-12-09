package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class o09 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ p09 B;
    public int C;
    public Set v;
    public Set w;
    public LinkedHashSet x;
    public Iterator y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o09(p09 p09Var, la3 la3Var) {
        super(la3Var);
        this.B = p09Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.m(null, null, this);
    }
}
