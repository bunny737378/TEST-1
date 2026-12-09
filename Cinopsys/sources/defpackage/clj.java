package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class clj extends la3 {
    public int A;
    public List v;
    public ArrayList w;
    public Object x;
    public /* synthetic */ Object y;
    public final /* synthetic */ mlj z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public clj(mlj mljVar, la3 la3Var) {
        super(la3Var);
        this.z = mljVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.c(null, this);
    }
}
