package defpackage;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b08 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Context t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ b08(Context context, e4a e4aVar) {
        this.q = (byte) 1;
        this.t = context;
        this.u = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        String str;
        byte b = this.q;
        Context context = this.t;
        woi woiVar = woi.a;
        e4a e4aVar = this.u;
        switch (b) {
            case 0:
                e28 e28Var = ((d18) e4aVar.getValue()).a;
                if (e28Var != null) {
                    String strP = e28Var.d;
                    String str2 = e28Var.g;
                    context.getClass();
                    strP.getClass();
                    String str3 = bne.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (str2.length() > 0) {
                        strP = lra.p(strP, "\n", str2);
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", strP);
                    context.startActivity(Intent.createChooser(intent, null));
                }
                break;
            case 1:
                e28 e28Var2 = ((d18) e4aVar.getValue()).a;
                if (e28Var2 != null && (str = e28Var2.g) != null) {
                    ez1.P(context, str);
                }
                break;
            default:
                teb tebVar = ((bgb) e4aVar.getValue()).c;
                if (tebVar != null) {
                    bgd.B.S(this.t, tebVar.b, dbb.M(tebVar), dbb.P(tebVar), dbb.O(tebVar));
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ b08(byte b, e4a e4aVar, Context context) {
        this.q = b;
        this.u = e4aVar;
        this.t = context;
    }
}
