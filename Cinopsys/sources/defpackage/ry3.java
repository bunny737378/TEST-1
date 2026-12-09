package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ry3 extends qua {
    public final /* synthetic */ byte a = 0;
    public final Long b;
    public final o83 c;
    public final /* synthetic */ Object d;

    public ry3(dib dibVar, o83 o83Var, Object obj) {
        this.d = obj;
        String strN = ((ip6) dibVar.q).c.n("Content-Length");
        this.b = strN != null ? Long.valueOf(Long.parseLong(strN)) : null;
        this.c = o83Var == null ? k83.b : o83Var;
    }

    @Override // defpackage.qua
    public final Long a() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // defpackage.qua
    public final o83 b() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.c;
    }

    public ry3(ip6 ip6Var, o83 o83Var, Object obj) {
        this.d = obj;
        String strN = ip6Var.c.n("Content-Length");
        this.b = strN != null ? Long.valueOf(Long.parseLong(strN)) : null;
        this.c = o83Var == null ? k83.b : o83Var;
    }
}
