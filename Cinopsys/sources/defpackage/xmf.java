package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class xmf extends la3 {
    public List v;
    public ArrayList w;
    public /* synthetic */ Object x;
    public final /* synthetic */ s49 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xmf(s49 s49Var, la3 la3Var) {
        super(la3Var);
        this.y = s49Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        Object objC = this.y.c(null, null, this);
        return objC == jc3.q ? objC : new dcd(objC);
    }
}
