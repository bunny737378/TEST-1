package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class i0e extends la3 {
    public boolean A;
    public /* synthetic */ Object B;
    public final /* synthetic */ q0e C;
    public int D;
    public String v;
    public yyh w;
    public ArrayList x;
    public String y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0e(q0e q0eVar, la3 la3Var) {
        super(la3Var);
        this.C = q0eVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.a(null, null, false, this);
    }
}
