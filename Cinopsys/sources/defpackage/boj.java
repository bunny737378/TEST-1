package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class boj extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ poj B;
    public int C;
    public vtg v;
    public String w;
    public Iterator x;
    public Object y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public boj(poj pojVar, la3 la3Var) {
        super(la3Var);
        this.B = pojVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.a(null, null, null, null, this);
    }
}
