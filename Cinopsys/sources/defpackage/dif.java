package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class dif extends la3 {
    public Object A;
    public Object B;
    public Object C;
    public Object D;
    public boolean E;
    public int F;
    public /* synthetic */ Object G;
    public final /* synthetic */ gjf H;
    public int I;
    public String v;
    public ArrayList w;
    public Set x;
    public Set y;
    public Collection z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dif(gjf gjfVar, la3 la3Var) {
        super(la3Var);
        this.H = gjfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.b(this, null, null);
    }
}
