package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class g1a extends la3 {
    public int A;
    public /* synthetic */ Object B;
    public final /* synthetic */ i1a C;
    public int D;
    public l7k v;
    public mv9 w;
    public String x;
    public String y;
    public ArrayList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1a(i1a i1aVar, la3 la3Var) {
        super(la3Var);
        this.C = i1aVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.z(null, 0, this);
    }
}
