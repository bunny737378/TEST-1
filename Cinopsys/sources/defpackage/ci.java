package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public final class ci implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;

    public /* synthetic */ ci(String str, byte b) {
        this.q = b;
        this.t = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        String str = this.t;
        switch (b) {
            case 0:
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.a(l8eVar);
                j8e.u(l8eVar, str);
                return woi.a;
            default:
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                try {
                    hb7 hb7Var = hc7.a;
                    String strT0 = edg.t0(bArr);
                    hb7Var.getClass();
                    return hb7Var.b(i92.Companion.serializer(), strT0);
                } catch (o9e e) {
                    Log.e("[Purchases] - ERROR", "Failed to parse remote config blob for item '" + str + "' as JSON.", e);
                    return null;
                }
        }
    }
}
