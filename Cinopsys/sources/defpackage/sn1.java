package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class sn1 implements wa9 {
    public static final sn1 b = new sn1(0);
    public static final sn1 c = new sn1(1);
    public static final xd2 d = new xd2((byte) 23);
    public static final sn1 e = new sn1(2);
    public static final sn1 f = new sn1(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ sn1(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, long j) {
        byte b2 = this.a;
        np4 np4Var = np4.q;
        switch (b2) {
            case 0:
                return ab9Var.a0(g63.j(j), g63.i(j), np4Var, new n3((byte) 21));
            case 1:
                return ab9Var.a0(g63.h(j), g63.g(j), np4Var, d);
            case 2:
                return ab9Var.a0(g63.f(j) ? g63.h(j) : 0, g63.e(j) ? g63.g(j) : 0, np4Var, new hnd((byte) 22));
            default:
                return ab9Var.a0(g63.j(j), g63.i(j), np4Var, new n4i((byte) 13));
        }
    }
}
