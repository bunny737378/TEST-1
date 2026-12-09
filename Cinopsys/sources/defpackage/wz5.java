package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wz5 implements ut5 {
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ boolean v;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wz5(sr9 sr9Var, cz2 cz2Var, int i, int i2) {
        this.t = sr9Var;
        this.u = cz2Var;
        this.v = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.u;
        boolean z = this.v;
        Object obj4 = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                g06.b(z, (sr9) obj4, (cz2) obj3, (uu5) obj, nal.K(385));
                break;
            case 1:
                ((Integer) obj2).getClass();
                m26.f((sr9) obj4, (cz2) obj3, (uu5) obj, nal.K(49), z ? 1 : 0);
                break;
            default:
                ((Integer) obj2).getClass();
                u9g.a((View) obj4, z, (s9g) obj3, (uu5) obj, nal.K(385));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ wz5(View view, boolean z, s9g s9gVar, int i) {
        this.t = view;
        this.v = z;
        this.u = s9gVar;
    }

    public /* synthetic */ wz5(boolean z, sr9 sr9Var, cz2 cz2Var, int i) {
        this.v = z;
        this.t = sr9Var;
        this.u = cz2Var;
    }
}
