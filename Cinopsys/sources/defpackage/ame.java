package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ame extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ cme B;
    public int C;
    public cme v;
    public List w;
    public List x;
    public Map y;
    public ArrayList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ame(cme cmeVar, la3 la3Var) {
        super(la3Var);
        this.B = cmeVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.r(this);
    }
}
