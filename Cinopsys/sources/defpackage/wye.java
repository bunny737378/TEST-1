package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class wye extends ojg implements vt5 {
    public /* synthetic */ Map w;
    public /* synthetic */ int x;
    public final /* synthetic */ nx4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wye(nx4 nx4Var, ja3 ja3Var) {
        super(3, ja3Var);
        this.y = nx4Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        wye wyeVar = new wye(this.y, (ja3) obj3);
        wyeVar.w = (Map) obj;
        wyeVar.x = iIntValue;
        return wyeVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Map map = this.w;
        int i = this.x;
        d26.N(obj);
        return new k3b(bjb.g(this.y.a, map), new Integer(i));
    }
}
