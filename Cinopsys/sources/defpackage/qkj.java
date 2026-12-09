package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class qkj extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ rkj B;
    public int C;
    public ArrayList v;
    public ArrayList w;
    public ArrayList x;
    public Iterator y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qkj(rkj rkjVar, la3 la3Var) {
        super(la3Var);
        this.B = rkjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.g(null, this);
    }
}
