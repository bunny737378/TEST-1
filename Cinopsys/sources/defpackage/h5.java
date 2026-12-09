package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h5 implements ls7 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ h5(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.ls7
    public final void c(ns7 ns7Var, cs7 cs7Var) {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                ((gt5) obj).j(cs7Var);
                break;
            case 1:
                rja rjaVar = (rja) obj;
                if (cs7Var == cs7.ON_RESUME) {
                    kck kckVar = (kck) rjaVar.f;
                    boolean zA = ad4.a(kckVar.a);
                    boolean z = !zA;
                    boolean zB = kckVar.b();
                    n5g n5gVar = rjaVar.g;
                    if (((mja) n5gVar.getValue()).m && zA && ((mja) n5gVar.getValue()).a) {
                        kckVar.c();
                    }
                    while (true) {
                        Object value = n5gVar.getValue();
                        n5g n5gVar2 = n5gVar;
                        if (n5gVar2.i(value, mja.a((mja) value, false, null, false, false, false, false, false, false, false, false, 0, false, z, false, zB, 12287))) {
                            i53.A(e9e.r(rjaVar), null, null, new nja(rjaVar, null, (byte) 9), 3);
                        } else {
                            n5gVar = n5gVar2;
                        }
                    }
                }
                break;
            case 2:
                yec yecVar = (yec) obj;
                int i = g9c.b[cs7Var.ordinal()];
                if (i == 1) {
                    yecVar.B(m1c.a);
                } else if (i == 2) {
                    yecVar.B(r0c.a);
                }
                break;
            case 3:
                wzd wzdVar = (wzd) obj;
                int i2 = qyd.a[cs7Var.ordinal()];
                if (i2 == 1) {
                    wzdVar.z(zvd.a);
                } else if (i2 == 2) {
                    wzdVar.z(jvd.a);
                }
                break;
            default:
                bze bzeVar = (bze) obj;
                if (cs7Var == cs7.ON_RESUME) {
                    bzeVar.V(hve.a);
                }
                break;
        }
    }
}
