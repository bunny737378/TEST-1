package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class o8 extends la3 {
    public k3b[] A;
    public k3b[] B;
    public s6 C;
    public t8 D;
    public /* synthetic */ Object E;
    public final /* synthetic */ t8 F;
    public int G;
    public int v;
    public byte w;
    public String x;
    public List y;
    public List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8(t8 t8Var, la3 la3Var) {
        super(la3Var);
        this.F = t8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.b(0, this, null);
    }
}
