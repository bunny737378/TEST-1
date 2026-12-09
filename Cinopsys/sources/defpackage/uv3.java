package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class uv3 extends la3 {
    public final /* synthetic */ vv3 A;
    public int B;
    public psi v;
    public String w;
    public wv0 x;
    public LinkedHashMap y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv3(vv3 vv3Var, la3 la3Var) {
        super(la3Var);
        this.A = vv3Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.e(null, null, null, false, this);
    }
}
