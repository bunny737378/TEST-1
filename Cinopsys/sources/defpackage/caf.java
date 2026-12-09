package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class caf extends la3 {
    public final /* synthetic */ daf A;
    public int B;
    public wh9 v;
    public ArrayList w;
    public Iterator x;
    public long y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public caf(daf dafVar, la3 la3Var) {
        super(la3Var);
        this.A = dafVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.c(null, null, 0L, this);
    }
}
