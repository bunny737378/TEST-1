package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public final class ls0 extends la3 {
    public final /* synthetic */ ms0 A;
    public int B;
    public cs0 v;
    public String w;
    public String x;
    public Bitmap y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls0(ms0 ms0Var, la3 la3Var) {
        super(la3Var);
        this.A = ms0Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.d(null, null, this);
    }
}
