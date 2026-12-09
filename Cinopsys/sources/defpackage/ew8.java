package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ew8 extends la3 {
    public Set A;
    public ArrayList B;
    public ArrayList C;
    public boolean D;
    public boolean E;
    public boolean F;
    public /* synthetic */ Object G;
    public final /* synthetic */ gw8 H;
    public int I;
    public String v;
    public List w;
    public List x;
    public n1d y;
    public LinkedHashMap z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew8(gw8 gw8Var, la3 la3Var) {
        super(la3Var);
        this.H = gw8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.z(null, null, false, this);
    }
}
