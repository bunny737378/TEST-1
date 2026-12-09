package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class bmc extends zg1 {
    public final cmc f;
    public final gt5 g;
    public final gt5 h;

    public bmc(cmc cmcVar, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, ut5 ut5Var) {
        super(cmcVar, gt5Var2, ut5Var);
        this.f = cmcVar;
        this.g = gt5Var;
        this.h = gt5Var3;
    }

    @Override // defpackage.zg1
    public final void a() {
        this.h.j(new njc(this, (byte) 3));
    }

    @Override // defpackage.zg1
    public final String c() {
        return "Error when querying purchases of type ".concat(this.f.d);
    }

    @Override // defpackage.zg1
    public final void d(Object obj) {
        Map map = (Map) obj;
        map.getClass();
        this.g.j(map);
    }
}
