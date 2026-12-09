package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class mzj extends la3 {
    public List v;
    public ArrayList w;
    public /* synthetic */ Object x;
    public final /* synthetic */ pzj y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mzj(pzj pzjVar, la3 la3Var) {
        super(la3Var);
        this.y = pzjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        Object objC = this.y.c(null, null, this);
        return objC == jc3.q ? objC : new dcd(objC);
    }
}
