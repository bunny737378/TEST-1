package defpackage;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class bkf extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ jkf B;
    public int C;
    public HashMap v;
    public HashMap w;
    public Iterator x;
    public fmc y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bkf(jkf jkfVar, la3 la3Var) {
        super(la3Var);
        this.B = jkfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.w(null, null, this);
    }
}
