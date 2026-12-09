package defpackage;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class hif extends la3 {
    public LinkedHashMap A;
    public Set B;
    public Set C;
    public Set D;
    public Set E;
    public Set F;
    public LinkedHashSet G;
    public boolean H;
    public boolean I;
    public /* synthetic */ Object J;
    public final /* synthetic */ gjf K;
    public int L;
    public List v;
    public emf w;
    public List x;
    public List y;
    public Map z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hif(gjf gjfVar, la3 la3Var) {
        super(la3Var);
        this.K = gjfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.J = obj;
        this.L |= Integer.MIN_VALUE;
        return this.K.e(null, false, false, null, this);
    }
}
