package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class omc extends ojg implements yt5 {
    public /* synthetic */ int A;
    public final /* synthetic */ int B;
    public /* synthetic */ snc w;
    public /* synthetic */ Map x;
    public /* synthetic */ Map y;
    public /* synthetic */ Map z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public omc(int i, ja3 ja3Var) {
        super(6, ja3Var);
        this.B = i;
    }

    @Override // defpackage.yt5
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        int iIntValue = ((Number) obj5).intValue();
        omc omcVar = new omc(this.B, (ja3) obj6);
        omcVar.w = (snc) obj;
        omcVar.x = (Map) obj2;
        omcVar.y = (Map) obj3;
        omcVar.z = (Map) obj4;
        omcVar.A = iIntValue;
        return omcVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        snc sncVar = this.w;
        Map map = this.x;
        Map map2 = this.y;
        Map map3 = this.z;
        int i = this.A;
        d26.N(obj);
        int i2 = this.B;
        Double d = (Double) bjb.g(i2, map3);
        return snc.a(sncVar, null, null, null, null, null, null, null, null, null, null, 0, 0, e77.i(bjb.g(i2, map), Boolean.TRUE), null, d != null ? new Integer(ul8.Q(d.doubleValue())) : null, (d == null || d.doubleValue() % 1.0d == 0.0d) ? null : d, null, i, (String) bjb.g(i2, map2), null, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, null, null, false, false, false, null, false, false, false, false, false, 0, 0, 939524095, -7, 63);
    }
}
