package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class ufj extends la3 {
    public final /* synthetic */ wgj A;
    public int B;
    public long v;
    public String w;
    public ArrayList x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ufj(wgj wgjVar, la3 la3Var) {
        super(la3Var);
        this.A = wgjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.U(0L, this, null);
    }
}
