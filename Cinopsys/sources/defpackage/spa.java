package defpackage;

import android.content.Context;
import android.widget.Toast;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class spa implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Context t;
    public final /* synthetic */ String u;
    public final /* synthetic */ String v;

    public /* synthetic */ spa(Context context, String str, String str2, byte b) {
        this.q = b;
        this.t = context;
        this.u = str;
        this.v = str2;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.v;
        String str2 = this.u;
        Context context = this.t;
        switch (b) {
            case 0:
                if (!k2a.R(context, str2, "com.stremio.one")) {
                    Toast.makeText(context, str, 0).show();
                }
                break;
            default:
                if (!k2a.R(context, str2, null)) {
                    Toast.makeText(context, str, 0).show();
                }
                break;
        }
        return woiVar;
    }
}
