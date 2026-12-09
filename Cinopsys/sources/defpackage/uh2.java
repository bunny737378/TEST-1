package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public class uh2 extends IllegalStateException {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh2(String str, Throwable th, byte b) {
        super("Concurrent " + str + " attempts", th);
        this.q = b;
        switch (b) {
            case 3:
                super(str, th);
                break;
            case 8:
                str.getClass();
                super("Fail to parse url: ".concat(str), th);
                break;
            default:
                str.getClass();
                break;
        }
    }

    public static IllegalStateException a(nfl nflVar) {
        String strConcat;
        if (!nflVar.i()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excG = nflVar.g();
        if (excG != null) {
            strConcat = "failure";
        } else if (nflVar.j()) {
            strConcat = "result ".concat(String.valueOf(nflVar.h()));
        } else {
            strConcat = nflVar.d ? "cancellation" : "unknown issue";
        }
        return new uh2("Complete with: ".concat(strConcat), excG, (byte) 3);
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        switch (this.q) {
            case 0:
                return null;
            default:
                return super.getCause();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh2() {
        super("Client already closed");
        this.q = (byte) 0;
    }

    public uh2(up6 up6Var, String str) {
        this.q = (byte) 6;
        up6Var.getClass();
        str.getClass();
        StringBuilder sb = new StringBuilder("Bad response: ");
        sb.append(up6Var);
        sb.append(". Text: \"");
        super(tb2.p(sb, str, '\"'));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uh2(String str, byte b) {
        super(str);
        this.q = b;
    }
}
