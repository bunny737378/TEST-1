package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ylc extends zg1 {
    public final zlc f;
    public final gt5 g;
    public final gt5 h;

    public ylc(zlc zlcVar, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, ut5 ut5Var) {
        super(zlcVar, gt5Var2, ut5Var);
        this.f = zlcVar;
        this.g = gt5Var;
        this.h = gt5Var3;
    }

    @Override // defpackage.zg1
    public final void a() {
        this.h.j(new njc(this, (byte) 2));
    }

    @Override // defpackage.zg1
    public final void d(Object obj) {
        Object obj2 = (List) obj;
        if (obj2 == null) {
            obj2 = mp4.q;
        }
        this.g.j(obj2);
    }
}
