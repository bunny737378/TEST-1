package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r31 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Context t;

    public /* synthetic */ r31(Context context, byte b) {
        this.q = b;
        this.t = context;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        Context context = this.t;
        switch (b) {
            case 0:
                Uri uri = (Uri) obj;
                uri.getClass();
                a7e.b1(context, uri);
                break;
            case 1:
                String str = (String) obj;
                str.getClass();
                ez1.P(context, str);
                break;
            case 2:
                String str2 = (String) obj;
                str2.getClass();
                ez1.P(context, str2);
                break;
            case 3:
                String str3 = (String) obj;
                str3.getClass();
                context.getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", str3);
                context.startActivity(Intent.createChooser(intent, null));
                break;
            default:
                String str4 = (String) obj;
                str4.getClass();
                ez1.P(context, str4);
                break;
        }
        return woiVar;
    }
}
