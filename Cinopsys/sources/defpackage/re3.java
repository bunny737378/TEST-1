package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class re3 extends ze8 {
    public static final re3 b = new re3();
    public final /* synthetic */ byte a = 0;

    public /* synthetic */ re3() {
    }

    @Override // defpackage.ze8
    public final void a(nie nieVar, String str, String str2, Throwable th) {
        byte b2 = this.a;
        str.getClass();
        switch (b2) {
            case 0:
                gjb gjbVar = gjb.a;
                String strN = cg5.n("[", str2, "] ", str);
                qe3 qe3Var = ((od5) gjb.b.getValue()).a;
                ((eg3) qe3Var.o.t).b(new oe3(qe3Var, System.currentTimeMillis() - qe3Var.d, strN));
                if (nieVar.compareTo(nie.u) >= 0 && th != null) {
                    gjbVar.a(th);
                    break;
                }
                break;
            default:
                StringBuilder sb = new StringBuilder();
                sb.append(nieVar);
                sb.append(':');
                StringBuilder sb2 = new StringBuilder(sb.toString());
                sb2.append(" ");
                if (str2.length() > 0) {
                    sb2.append("(" + str2 + ')');
                    sb2.append(" ");
                }
                sb2.append(str);
                System.out.println((Object) sb2.toString());
                if (th != null) {
                    th.printStackTrace();
                }
                break;
        }
    }

    public re3(akd akdVar) {
    }
}
