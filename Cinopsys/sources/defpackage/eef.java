package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class eef extends la3 {
    public List A;
    public boolean B;
    public /* synthetic */ Object C;
    public final /* synthetic */ qef D;
    public int E;
    public List v;
    public String w;
    public String x;
    public Long y;
    public LinkedHashMap z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eef(qef qefVar, la3 la3Var) {
        super(la3Var);
        this.D = qefVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.t(null, false, this);
    }
}
