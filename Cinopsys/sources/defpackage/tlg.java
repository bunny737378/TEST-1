package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class tlg extends la3 {
    public List A;
    public List B;
    public Object C;
    public ArrayList D;
    public boolean E;
    public boolean F;
    public /* synthetic */ Object G;
    public final /* synthetic */ kmg H;
    public int I;
    public rmg v;
    public List w;
    public fug x;
    public Set y;
    public Set z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tlg(kmg kmgVar, la3 la3Var) {
        super(la3Var);
        this.H = kmgVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.a(null, null, null, this);
    }
}
