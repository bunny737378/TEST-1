package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class aaf extends la3 {
    public int A;
    public ArrayList v;
    public boolean w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ daf z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aaf(daf dafVar, la3 la3Var) {
        super(la3Var);
        this.z = dafVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.d(null, false, false, this);
    }
}
