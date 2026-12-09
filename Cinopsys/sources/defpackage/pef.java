package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class pef extends la3 {
    public Object A;
    public ArrayList B;
    public ArrayList C;
    public boolean D;
    public boolean E;
    public boolean F;
    public /* synthetic */ Object G;
    public final /* synthetic */ qef H;
    public int I;
    public String v;
    public List w;
    public List x;
    public LinkedHashMap y;
    public Set z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pef(qef qefVar, la3 la3Var) {
        super(la3Var);
        this.H = qefVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.H(this, null, null, false, false);
    }
}
