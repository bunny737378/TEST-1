package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ci2 extends uh2 {
    public final /* synthetic */ byte t;
    public final String u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci2(up6 up6Var, String str, byte b) {
        super(up6Var, str);
        this.t = b;
        up6Var.getClass();
        str.getClass();
        switch (b) {
            case 1:
                super(up6Var, str);
                this.u = "Unhandled redirect: " + up6Var.N().c().g().a + ' ' + up6Var.N().c().y() + ". Status: " + up6Var.e() + ". Text: \"" + str + '\"';
                break;
            case 2:
                super(up6Var, str);
                this.u = "Server error(" + up6Var.N().c().g().a + ' ' + up6Var.N().c().y() + ": " + up6Var.e() + ". Text: \"" + str + '\"';
                break;
            default:
                this.u = "Client request(" + up6Var.N().c().g().a + ' ' + up6Var.N().c().y() + ") invalid: " + up6Var.e() + ". Text: \"" + str + '\"';
                break;
        }
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        switch (this.t) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.u;
    }
}
