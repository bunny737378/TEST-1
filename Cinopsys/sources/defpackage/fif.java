package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class fif extends la3 {
    public LinkedHashMap A;
    public Set B;
    public Set C;
    public boolean D;
    public /* synthetic */ Object E;
    public final /* synthetic */ gjf F;
    public int G;
    public List v;
    public emf w;
    public List x;
    public List y;
    public Map z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fif(gjf gjfVar, la3 la3Var) {
        super(la3Var);
        this.F = gjfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.d(null, false, null, this);
    }
}
