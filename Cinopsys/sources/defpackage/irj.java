package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class irj extends la3 {
    public final /* synthetic */ mrj A;
    public int B;
    public zvj v;
    public String w;
    public ArrayList x;
    public String y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public irj(mrj mrjVar, la3 la3Var) {
        super(la3Var);
        this.A = mrjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.e(this, null, null, null);
    }
}
